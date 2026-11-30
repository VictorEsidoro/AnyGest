# HyperOS Recents with a third-party launcher

On HyperOS, with a third-party launcher (Nova, Lawnchair, Niagara...) set as the default Home, picking an app from the system's Recents shows the old app and the new one stacked for a moment ("an app inside another app"). Opening Recents looks right; only the switch from a card is wrong. With the system launcher as the default Home the same switch is clean.

The cause was found by Victor Eduardo ([@victoresidoro](https://github.com/victoresidoro)) by cross-checking a static analysis of the HyperOS launcher APK with logcat captured on the device. As far as we could find, it was not documented anywhere before.

## Device

- POCO `25102PCBEG`, HyperOS OS4.0, Android 17, no root
- System launcher `com.mi.android.globallauncher`, `RELEASE-8.01.02.9262-261013-11161943-R` (process `hyper_launcher_app`, written in Rust and Flutter: the APK has no `classes.dex`, the code is in `libapp_launcher.so` and `libapp.so`)
- Third-party Home: Nova Launcher (`com.teslacoilsw.launcher`)

## Cause

The system launcher decides at run time whether it is the default Home, and with a third-party Home it deliberately starts the picked task without a remote animation.

1. `BaseRecentsImpl::update_default_home_flag` calls `FallbackHomeCompat::get_default_home_resolve_info`, which resolves `ACTION_MAIN` + `CATEGORY_HOME` through `PackageManager.resolveActivity` and compares the package with its own. The result sets the default-home and home-and-overview-same flags. It is a package comparison, not a setting, so nothing outside the launcher can change it without root.
2. With the flag false, Recents is opened as an ordinary activity:

   ```text
   [RecentsActivity] onOverviewToggle is_home_and_overview_same=false
   [RecentsActivity] start_recents_activity_foreground (is_default_home=false)
   ```

3. When a card is picked, `activity_manager_wrapper::start_activity_from_recents` takes a branch on the same flag and builds plain `ActivityOptions` (`SceneTransaction_ActivityOptions_make_basic`) instead of the remote animation:

   ```text
   start_activity_from_recents: third-party default home, use basic ActivityOptions, task_id=84450
   ```

4. No transition handler in WM Shell claims that transition, so the stock task animation plays:

   ```text
   MultiTaskingTransitionHandler: startAnimation no handler
   Transition: calculateTargets isHomeOpen = false, isHomeLaunchApp = false
   TransitionAnimationHelper: load default animation type = 2 ... isTask = true
   ```

   The closing Recents task and the opening app overlap, which is the stacked frame.

With the system launcher as the default Home the same tap logs `onOverviewToggle is_home_and_overview_same=true`, has no "third-party default home" line, and runs through `IRecentsAnimationRunner` (`onAnimationStart apps=2, wallpapers=1`, `isHomeOpen = true`), so the launcher drives the window animation and the switch is clean.

## What was tested (no root)

| Test | Result |
| --- | --- |
| System launcher as Home, Recents from the accessibility service (`GLOBAL_ACTION_RECENTS`), from Home and from inside apps, gesture and button navigation | Clean every time |
| Nova as Home, the same Recents | Opening fine, switching from a card stacked |
| App opened directly with `startActivity` (no Recents), Nova as Home | Clean |
| `transition_animation_scale` and `window_animation_scale` at 0 | Instant switch, no stacked frame, but an abrupt cut |
| Both at 0.3 to 0.5 | Stacked frame still shows, briefly |
| Both at 0.6 or more | Slow |
| Both at 2 | Very bad |
| `input keyevent KEYCODE_APP_SWITCH` twice | Only opens Recents, no quick switch |
| System launcher as Home, the Home gesture opening Nova | Works through the gesture, but anything that returns Home by itself lands on the system launcher |

Not reachable without root: making the launcher see itself as the default Home, starting the recents animation from another app (it needs the platform's Recents component), or registering a remote transition (signature permissions).

## What AnyGest does about it

The Recents gesture can open:

- **System Recents, quick switch** (ADB mode): the animation scales are lowered, to values the user picks, only while Recents is open, and restored as soon as another app is in front (`service/RecentsExitGuard.kt`).
- **AnyGest's own Recents** (a list of icons, or a carousel of cards drawn from each app's icon), which opens the picked app with `startActivity`, the path that animates cleanly (`picker/`).

A real fix has to come from Xiaomi: using the remote animation in `start_activity_from_recents` for a third-party Home too.
