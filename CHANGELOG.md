# Changelog

Changes in AnyGest ([VictorEsidoro/AnyGest](https://github.com/VictorEsidoro/AnyGest)), based on [HyperGesture](https://github.com/h3nc4/HyperGesture) by Henrique Almeida ([h3nc4](https://github.com/h3nc4)). Up to 2.0.0 the project was published as a fork named HyperGesture.

Versões em português logo abaixo de cada versão.

## 5.0.0 (in progress)

AnyGest's own code base: the parts that still came from HyperGesture are rewritten, one area at a time, with the same behavior. Nothing changes for the user unless a line below says so.

### Changed

- The gesture recognizer is rewritten as a single state machine (pressing, armed, pulled back, switching, done) with its distances worked out once per configuration instead of on every touch. The gesture data types are split into their own files, and the gesture action is a plain enum. New tests cover every swipe rule.
- The strips are rewritten: the window side (sizes, touchability), the touch handling of each strip and the hold that keeps the strips inert during a touch are now separate pieces. A change of touchability the system refuses is no longer taken as done: it is retried, noted, and the strips are built again. A strip the system takes off the screen while the service runs is noticed and put back (before, the gestures on that edge stayed dead until the screen went off and on again or the screen size changed). The lock-screen wait now notes when the phone kept saying "locked" until the two-minute limit.
- The log's trace now has a line for every touch on a strip, gesture or not: its length, its moves and what it came to (the action, unused and why, replayed, pulled back, taken by the system). It also notes when the strips go off for the screen or the lock screen and on again, when they are installed, and when a replay is cancelled or refused. The "Strips" line says whether they are inert or detached at that moment.
- The accessibility service is split into parts with one job each: the strips and their upkeep, the lock-screen gate, the pause for listed apps, the system bar and gesture mode, the notes about app installs and default apps, and the replay of touches that were no gesture. The service itself only passes the system's events on. The replay's timing rules (tap, held press, drag) are now covered by tests.
- The back-swipe belly, the landscape confirmation pill and the edge shape are rewritten on one shared base: a window that draws but never takes a touch, and a small helper for one animation at a time. They look and behave as before. The belly's and the pill's rules are rewritten and their tests are new.
- The navigation package is one object now (the mode, whether this is a Xiaomi phone, the HyperOS version and the shortcut to the navigation-mode screen) instead of five classes around one setting. The boot receiver, the failure record, the action runner, the saved settings, the diagnostics collector, the theme and a few small types are rewritten. The saved settings keep their key names, the failure file its name, and the log keeps its lines, so nothing is lost on update.
- The screens are rewritten on a small kit of building blocks (panel, heading, chip, switch line, choice group, folding card) instead of each card laying itself out. The main screen is split: the activity only holds the state, the home screen and one function per section (Gestures, Bar, App, ADB, About) do the rest, and the cards live in files by theme. The three near-identical radio groups became one. The checklist, the status cards, both tile cards and the language, credits, diagnostics, ADB and exception-list cards are rewritten with the same look and text. One visible change: the field of the app picker in the exception list now has rounded corners like the search box.
- Internal names across the gesture results, the strips, the service and the app switcher were changed to the AnyGest's own vocabulary (for example the tracker's answers are now committed, restart hold, perform, cancelled, passed). Nothing changes for the user.
- New card on the home screen, "Gestures on or off": one button that switches the gestures off until you switch them on again. It does what the tile's off switch does (the button bar comes back first) and nothing switches the service back on by itself in between, which "Switch the gestures back on by itself" would otherwise do. Shown only in ADB mode, where the app can write the setting.
- The log now says which Recents hold and swipe settings are in use, notes every tap on the gestures on/off button, and traces each touch the moment it reaches a strip, so a gesture that does nothing can be told from a touch the strips never received.
- In test builds the log keeps listing the windows the system shows for 25 seconds after a gesture, not only the first few, so what appears when the recents screen is left can be seen.
- The bottom strip is never shorter than the system gesture zone (52 dp), even when the bar inset reads zero (it was left at 96 px after the screen was switched off and on).
- The shortcut to the navigation screen now opens the HyperOS screen with the Gestures / Buttons picker. It used to open an older plain "Navigation mode" page where picking another mode did nothing; the old page stays as a fallback.
- New "Recents" card in Gestures: what swipe and hold at the bottom edge opens. **System Recents** (as before); **System Recents, quick switch** (ADB mode, with a third-party launcher such as Nova as Home): picking an app there no longer shows the old app and the new one stacked, because the HyperOS launcher then plays a plain task transition (its log says "third-party default home, use basic ActivityOptions"). While Recents is open the transition and window animation scales are set to the values chosen on the card (0 to 1, 0 by default) and put back as soon as another app is in front; the originals are saved to disk first and restored after 90 seconds at most or when the service starts again, and with the system launcher as Home nothing is touched. **AnyGest app list**: AnyGest's own list of the apps used in the last 12 hours, as icons, from usage access; the picked app opens directly with the normal launch animation, whatever the launcher. **AnyGest cards**: the same apps as cards in a horizontal carousel, the newest on the right as on the iPhone, over the app that was in front (dimmed and, where the system allows, blurred). Each card is drawn from the app's own icon, with no screenshot: an adaptive icon gives its background colour, with the logo drawn large in the middle and the app's name under it; an old single-layer icon sits on its splash-screen colour or its most common colour. The cards are stacked as in the system's Recents: older cards slide in under the one in the middle and peek out on the left, and a newer card slides over the stack from the right. Each card shows the app's logo with no icon shape or outline (the adaptive icon's foreground on its background colour), drawn at its final size from the densest version the app ships, so it is sharp and never stretched. A tap opens the app directly; a card swiped up leaves AnyGest's list until the app is used again.

### Português

O código passa a ser todo do AnyGest: as partes que ainda vinham do HyperGesture são reescritas, uma área de cada vez, com o mesmo comportamento. Nada muda para quem usa, a não ser que uma linha abaixo diga.

#### Alterado

- O reconhecedor de gestos foi reescrito como uma máquina de estados única (pressionando, armado, recuado, trocando de app, concluído), com as distâncias calculadas uma vez por configuração em vez de a cada toque. Os tipos de dados dos gestos ficam em arquivos próprios, e a ação do gesto virou um enum simples. Testes novos cobrem cada regra de deslize.
- As faixas foram reescritas: a parte das janelas (tamanho, se recebem toque), o tratamento do toque em cada faixa e a espera que deixa as faixas inertes durante um toque viraram peças separadas. Uma mudança de "recebe toque" que o sistema recusa não é mais dada como feita: é tentada de novo, anotada, e as faixas são montadas de novo. Uma faixa que o sistema tira da tela com o serviço rodando é percebida e recolocada (antes, os gestos daquela borda ficavam mortos até a tela apagar e acender de novo ou o tamanho da tela mudar). A espera da tela de bloqueio agora anota quando o celular continuou dizendo "bloqueado" até o limite de dois minutos.
- A trilha do log agora tem uma linha para cada toque numa faixa, gesto ou não: a duração, os movimentos e no que deu (a ação, não usado e por quê, repassado ao app, recuado, tomado pelo sistema). Também anota quando as faixas desligam pela tela ou pelo bloqueio e religam, quando são instaladas e quando um repasse é cancelado ou recusado. A linha "Strips" diz se elas estão inertes ou soltas naquele momento.
- O serviço de acessibilidade foi dividido em partes com uma função cada: as faixas e sua manutenção, o bloqueio pela tela de bloqueio, a pausa para os apps da lista, a barra do sistema e o modo de gestos, as anotações de instalação de apps e apps padrão, e o repasse dos toques que não viraram gesto. O serviço em si só repassa os eventos do sistema. As regras de tempo do repasse (toque, toque segurado, arraste) agora têm testes.
- A barriga do deslize de voltar, a pílula de confirmação na horizontal e a forma da borda foram reescritas sobre uma base comum: uma janela que desenha mas nunca recebe toque e um pequeno ajudante para uma animação por vez. A aparência e o comportamento são os mesmos. As regras da barriga e da pílula foram reescritas e os testes delas são novos.
- O pacote de navegação virou um objeto só (o modo, se é um Xiaomi, a versão do HyperOS e o atalho para a tela de modo de navegação) em vez de cinco classes em volta de uma configuração. O receptor de boot, o registro de falha, quem executa as ações, as configurações salvas, o coletor de diagnóstico, o tema e alguns tipos pequenos foram reescritos. As configurações salvas mantêm o nome das chaves, o arquivo de falha o nome, e o log as mesmas linhas, então nada se perde ao atualizar.
- As telas foram reescritas sobre um pequeno kit de peças (painel, título, chip, linha com chave, grupo de escolha, card que dobra) em vez de cada card montar o próprio layout. A tela principal foi dividida: a activity só guarda o estado, e a tela inicial e uma função por seção (Gestos, Barra, App, ADB, Sobre) fazem o resto, com os cards em arquivos por tema. Os três grupos de escolha quase iguais viraram um só. O checklist, os cards de status, os dois cards de atalho e os cards de idioma, créditos, diagnóstico, ADB e lista de exceções foram reescritos com o mesmo visual e os mesmos textos. Uma mudança visível: o campo do seletor de apps da lista de exceções agora tem cantos arredondados, como a busca.
- Nomes internos dos resultados do reconhecedor, das faixas, do serviço e do alternador de apps foram trocados para o vocabulário próprio do AnyGest (por exemplo, as respostas do reconhecedor agora são committed, restart hold, perform, cancelled, passed). Nada muda para quem usa.
- Card novo na tela inicial, "Gestos ligados ou desligados": um botão que desliga os gestos até você ligar de novo. Faz o que o interruptor do atalho faz (a barra de botões volta antes) e nada religa o serviço sozinho nesse meio tempo, o que "Religar os gestos sozinho" faria. Só aparece no modo ADB, onde o app consegue escrever a configuração.
- O log agora informa a espera do Recents e a distância do gesto em uso, anota cada toque no botão de ligar e desligar os gestos e registra cada toque no instante em que chega a uma faixa, para separar um gesto que não faz nada de um toque que as faixas nunca receberam.
- Nas versões de teste, o log continua listando as janelas que o sistema mostra por 25 segundos depois de um gesto, e não só as primeiras, para ver o que aparece quando a tela de Recentes é fechada.
- A faixa de baixo nunca fica menor que a zona de gestos do sistema (52 dp), mesmo quando o inset da barra aparece como zero (ela ficava com 96 px depois de apagar e acender a tela).
- O atalho para a tela de navegação agora abre a tela do HyperOS com a escolha Gestos / Botões. Antes abria uma página simples e antiga, "Modo de navegação", onde escolher outro modo não fazia nada; ela continua como alternativa.
- Novo cartão "Recentes" em Gestos: o que deslizar e segurar na borda inferior abre. **Recentes do sistema** (como antes); **Recentes do sistema, troca rápida** (modo ADB, com um launcher de terceiros como o Nova como Home): escolher um app neles não mostra mais o app antigo e o novo empilhados, que aparecem porque o launcher do HyperOS usa nesse caso uma transição simples de tarefa (o log dele diz "third-party default home, use basic ActivityOptions"). Enquanto os Recentes estão abertos, as escalas de animação de transição e de janela vão para os valores escolhidos no cartão (de 0 a 1, 0 por padrão) e voltam assim que outro app aparece; os originais são salvos em disco antes e restaurados após no máximo 90 segundos ou quando o serviço volta a iniciar, e com o launcher do sistema como Home nada é alterado. **Lista de apps do AnyGest**: lista própria com os apps usados nas últimas 12 horas, em ícones, a partir do acesso de uso; o app escolhido abre direto, com a animação normal de abertura, qualquer que seja o launcher. **Cartões do AnyGest**: os mesmos apps em cartões num carrossel horizontal, o mais novo à direita como no iPhone, por cima do app que estava na frente (escurecido e, onde o sistema permite, desfocado). Cada cartão é feito a partir do ícone do próprio app, sem screenshot: um ícone adaptativo dá a cor de fundo, com o logo grande no centro e o nome do app embaixo; um ícone antigo de uma camada fica sobre a cor da tela de abertura do app ou a cor mais comum do ícone. Os cartões ficam empilhados como nos Recentes do sistema: os mais antigos deslizam por baixo do cartão do meio e aparecem à esquerda, e um mais novo desliza por cima da pilha vindo da direita. Cada cartão mostra o logo do app sem formato nem contorno de ícone (a camada da frente do ícone adaptativo sobre a cor de fundo dele), desenhado no tamanho final a partir da versão de maior densidade do app, nítido e nunca esticado. Um toque abre o app direto; um cartão deslizado para cima sai da lista do AnyGest até o app ser usado de novo.

## 4.4.4

### Changed

- When the system resets the navigation mode, the pause note now says which launcher answers Home and which apps were installed, updated or removed in the last 30 minutes (the newest three, then how many more). A change of default apps is noted on its own. HyperOS can send Home to its own launcher while a third-party one is the default, and a launcher such as Nova may warn about it; the note shows what happened just before. App changes are not logged one by one: the Play Store updates dozens of apps in a minute and that would push everything else out of the log.
- Every line of the pause notes now carries the date (`MM-dd HH:mm:ss`), and the notes keep 60 lines instead of 30: a bad incident writes about 15 lines in a second, and the start of one was cut off the copied log.
- When the accessibility list changes with the service off, the note says whether the accessibility switch is on, whether AnyGest is still listed and which other services are, to show what else may have rewritten it.
- That note is no longer written while AnyGest is paused for an exception app, since the service is off on purpose then.
- The copied log names the launcher that answers Home at that moment and the other launchers installed, so a launcher's "default launcher reset" warning can be checked against what the system says.
- With the screen on, the notes say when AnyGest itself did not run for 5 seconds or more, which tells a frozen process from a frozen system.
- A touch that reaches a strip 300 ms or more after it happened is noted (once per 10 seconds), with how late it was.
- After a stop without a callback, the notes also give the reason Android recorded for the last process exit (low memory, a signal, an ANR, the freezer).
- Routine lines are gone from the notes (service connected after a pause, destroyed, unbound for a pause, window events, poll) and the notes keep 100 lines instead of 60, so a day of pauses no longer pushes a stall or a reset out of the copied log.
- The strips are measured again for up to 1.5 seconds after the system changes the navigation mode (and after a rotation), until two reads agree, because the bar inset can land after the signal that announces it. A change is noted with the numbers.
- Strips are no longer rebuilt when neither the settings nor the screen geometry changed, and a rebuild waits for a touch in progress to end instead of cutting it off.
- When no strip can be attached, the install is retried with growing waits and noted once. The copied log gets a `Strips:` line with each strip's size and age.
- Previous/next app no longer reads six hours of usage events on every step: the order is kept and updated with the events since the last step, launcher lookups are remembered until the app changes, apps that were in front for less than a second (share sheet, permission dialogs) are skipped, and the first step from the home screen goes to the newest app. The reason a step did nothing is written to the notes once.
- A press on the gesture handle that creeps upward is no longer taken for a swipe. Moving 10 dp up after a quarter of a second used to arm Home and, after 100 ms still, Recents, in place of Circle to Search. A move that starts within 250 ms, or goes beyond 30 dp at any speed, is still a swipe; a slow creep inside that keeps the long press alive and is not released as Home.
- The notes for a service that stopped (unbound, job, restore) now say what the phone was doing: screen on or off and for how long, charger, doze, battery saver and how long the process had been alive. Waking the screen after 5 minutes or more off is noted on its own line.
- The strips take no touch from screen off until the lock screen is gone. Accessibility overlays draw above the keyguard, where Back, Home and Recents have nothing to act on, and a swipe up to unlock reached a strip first. The lock state is read after the screen comes on and on unlock; if it still says locked after two minutes the strips are armed anyway, so a wrong reading can never leave the gestures dead. The copied log's `Strips:` line says when they are off over the lock screen.
- When Android resets the service's connection without unbinding it, every strip is refused with a null window token however often it is retried. Three installs in a row that fail only for that reason are noted as a lost connection. With ADB mode the service is switched off and back on to get a new connection; without it the stop is reported like any other, with the notification and the tile.
- A change of default apps now says what moved. The note lists the stored defaults that were added or removed (for example Home from one launcher to another), together with the screen state and how long it had been on. The defaults are also compared when the screen wakes and when the phone unlocks, which catches a change that sends no broadcast, such as the launcher warning seen after waking.
- The build no longer depends on anything of another project. The CI used a Docker image, three GitHub actions and a package mirror from the HyperGesture author; it now builds from `docker/build.Dockerfile` (official Debian, a JDK, the Android SDK and Gradle checked by hash) with its layers and Gradle downloads cached. The inherited workflows (Docker Hub, auto-merge, release by tag, end-to-end emulator, dev container) and their scripts were removed. The credit and the GPL notices of the HyperGesture code stay.
- "Copy log" now has a system snapshot (build fingerprint and patch, target SDK, display size, refresh rate modes and the refresh-related settings, window insets, the accessibility service as the system reports it, battery optimization, standby bucket, background restriction, memory, and the settings about gestures and recents, including the launchers the system prioritizes for gestures) and a trace of the last gestures, kept in memory only: time from touch to action, how long the system call took and the refresh rate at that moment. It tells AnyGest's own delay from the system's transition. Test builds also follow the window changes for 3 s after each gesture; the release does not, so the process is still woken only by the pause-list apps.

### Português

#### Alterado

- Quando o sistema redefine o modo de navegação, a anotação agora diz qual launcher atende o Início e quais apps foram instalados, atualizados ou removidos nos últimos 30 minutos (os três mais recentes e quantos mais houve). Uma mudança de apps padrão é anotada à parte. O HyperOS pode mandar o Início para o launcher dele mesmo com um de terceiros como padrão, e um launcher como o Nova pode avisar disso; a anotação mostra o que aconteceu um pouco antes. As mudanças de apps não são registradas uma a uma: a Play Store atualiza dezenas de apps em um minuto e isso empurraria o resto para fora do registro.
- Cada linha do registro das pausas agora traz a data (`MM-dd HH:mm:ss`), e o registro guarda 60 linhas em vez de 30: um incidente ruim escreve umas 15 linhas em um segundo, e o começo de um foi cortado do log copiado.
- Quando a lista de acessibilidade muda com o serviço desligado, a anotação diz se a chave de acessibilidade está ligada, se o AnyGest ainda está na lista e quais outros serviços estão, para mostrar o que mais pode ter reescrito a lista.
- Essa anotação deixa de ser escrita enquanto o AnyGest está pausado por um app de exceção, já que o serviço está desligado de propósito nesse caso.
- O log copiado diz qual launcher responde ao Início naquele momento e quais outros estão instalados, para conferir o aviso de "redefinição do launcher padrão" de um launcher com o que o sistema diz.
- Com a tela ligada, as anotações dizem quando o próprio AnyGest ficou 5 segundos ou mais sem rodar, o que distingue um processo congelado de um sistema congelado.
- Um toque que chega a uma faixa 300 ms ou mais depois de acontecer é anotado (uma vez a cada 10 segundos), com o atraso.
- Depois de uma parada sem aviso, as anotações trazem também o motivo que o Android registrou para a última saída do processo (pouca memória, sinal, ANR, congelador).
- As linhas de rotina saíram das anotações (serviço conectado depois de uma pausa, destruído, desligado por uma pausa, eventos de janela, poll) e elas guardam 100 linhas em vez de 60, para que um dia de pausas não empurre uma travada ou um reset para fora do log copiado.
- As faixas são medidas de novo por até 1,5 segundo depois que o sistema muda o modo de navegação (e depois de uma rotação), até duas leituras concordarem, porque a altura da barra pode chegar depois do sinal que a anuncia. A mudança é anotada com os números.
- As faixas não são mais refeitas quando nem as configurações nem a geometria da tela mudaram, e uma reconstrução espera um toque em andamento terminar em vez de cortá-lo.
- Quando nenhuma faixa consegue ser colocada, a instalação é repetida com esperas crescentes e anotada uma vez. O log copiado ganha uma linha `Strips:` com o tamanho e a idade de cada faixa.
- App anterior/seguinte não lê mais seis horas de eventos de uso a cada passo: a ordem é mantida e atualizada com os eventos desde o último passo, a consulta de launcher é lembrada até o app mudar, apps que ficaram menos de um segundo na frente (compartilhar, diálogos de permissão) são pulados, e o primeiro passo a partir da tela inicial vai para o app mais recente. O motivo de um passo não ter feito nada vai para as anotações uma vez.
- Um toque na alça do gesto que escorrega para cima deixa de ser confundido com um deslize. Subir 10 dp depois de um quarto de segundo armava o Início e, após 100 ms parado, o Recentes, no lugar do Circle to Search. Um movimento que começa em até 250 ms, ou passa de 30 dp em qualquer velocidade, continua sendo deslize; um escorregão lento dentro disso mantém o toque longo e não é solto como Início.
- As anotações de um serviço que parou (desvinculado, job, restauração) agora dizem o que o telefone fazia: tela ligada ou apagada e por quanto tempo, carregador, doze, economia de bateria e há quanto tempo o processo estava vivo. Acordar a tela depois de 5 minutos ou mais apagada é anotado em uma linha própria.
- As faixas não recebem toque desde a tela apagar até a tela de bloqueio sair. Os overlays de acessibilidade são desenhados acima do bloqueio, onde Voltar, Início e Recentes não têm o que fazer, e um deslize para cima para desbloquear chegava primeiro a uma faixa. O estado do bloqueio é lido depois que a tela acende e ao desbloquear; se ainda disser bloqueado depois de dois minutos, as faixas são armadas mesmo assim, para que uma leitura errada nunca deixe os gestos mortos. A linha `Strips:` do log copiado diz quando elas estão desligadas sobre o bloqueio.
- Quando o Android reseta a conexão do serviço sem desvinculá-lo, cada faixa é recusada com um token de janela nulo por mais que se tente de novo. Três instalações seguidas que falham só por esse motivo são anotadas como conexão perdida. Com o Modo ADB o serviço é desligado e ligado de novo para obter uma conexão nova; sem ele, a parada é avisada como qualquer outra, com a notificação e o atalho.
- Uma mudança nos apps padrão agora diz o que mudou. A anotação lista os padrões guardados que entraram ou saíram (por exemplo o Início de um launcher para outro), junto com o estado da tela e há quanto tempo estava ligada. Os padrões também são comparados quando a tela acende e quando o telefone é desbloqueado, o que pega uma mudança que não manda aviso nenhum, como o alerta do launcher visto depois de acordar.
- O build não depende mais de nada de outro projeto. O CI usava uma imagem Docker, três actions do GitHub e um espelho de pacotes do autor do HyperGesture; agora compila a partir do `docker/build.Dockerfile` (Debian oficial, um JDK, o Android SDK e o Gradle conferido por hash), com as camadas e os downloads do Gradle em cache. Os workflows herdados (Docker Hub, auto-merge, release por tag, emulador de ponta a ponta, dev container) e seus scripts foram removidos. O crédito e os avisos da GPL do código do HyperGesture continuam.
- "Copiar log" agora traz um retrato do sistema (fingerprint e patch, target SDK, tamanho da tela, modos e configurações de taxa de atualização, insets, o serviço de acessibilidade como o sistema o vê, otimização de bateria, standby bucket, restrição em segundo plano, memória e as configurações de gestos e recentes, incluindo os launchers que o sistema prioriza nos gestos) e uma trilha dos últimos gestos, guardada só na memória: tempo do toque até a ação, quanto durou a chamada ao sistema e a taxa de atualização naquele instante. Separa o atraso do AnyGest da transição do sistema. As builds de teste também acompanham as trocas de janela por 3 s depois de cada gesto; a versão publicada não, então o processo continua sendo acordado só pelos apps da lista de pausa.

## 4.4.3

### Fixed

- The edges stayed without gestures for 2 seconds after a touch on the middle of the bottom edge (the handle) that sent nothing more. The log of a real case showed it: a touch down on the handle, no movement, no release, and Circle to Search never opened. A touch waiting to become a long press now protects the strips only for the long-press time plus half a second; after that it counts as a resting touch and gives the edges back, whether the finger stayed still or its release was lost. A long press that does fire keeps working as before.

### Changed

- The "resting touch" log line says when a long press was being waited for and nothing fired.

### Português

#### Corrigido

- As bordas ficavam sem gestos por 2 segundos depois de um toque no meio da borda de baixo (a alça) que não mandava mais nada. O registro de um caso real mostrou: um toque que desceu na alça, sem movimento, sem soltar, e o Circule para pesquisar não abriu. Um toque que espera virar toque longo agora protege as faixas só pelo tempo do toque longo mais meio segundo; depois disso conta como toque em repouso e devolve as bordas, tenha o dedo ficado parado ou se perdido o evento de soltar. Um toque longo que dispara continua funcionando como antes.

#### Alterado

- A linha "resting touch" do registro diz quando um toque longo estava sendo esperado e nada disparou.

## 4.4.2

### Fixed

- An attempt to fix the intermittent "no edge responds for a few seconds" problem, which could not be reproduced. The suspected cause, not yet confirmed: a finger or palm resting on an edge while holding the phone (watching a video, scrolling with the other hand) left every edge without gestures for up to 2 seconds. A touch that stays still and never becomes a gesture now gives the other edges back after half a second, and no longer takes them again if it twitches. A press released within 2 seconds is still passed on to the app underneath.

### Changed

- The service log tells an app update apart from the system killing the app: "service started after an app update" instead of the "unclean stop" line every time a new version was installed.
- When gesture navigation is put back, the log says whether the button bar was AnyGest's own doing (a pause) or the system's, and for the system's it names the app that was in front.
- When the edge strips are released by the safety check, the log adds the last touch seen, the screen orientation and the app in front.
- The log keeps 30 lines instead of 20.
- README: the edge animation, the landscape double swipe, the side edges, Pause 10 min and Copy log are now described.

### Português

#### Corrigido

- Tentativa de corrigir o problema intermitente de "nenhuma borda responde por alguns segundos", que não foi possível reproduzir. A causa suspeita, ainda não confirmada: um dedo ou a palma apoiados numa borda ao segurar o celular (vendo um vídeo, rolando com a outra mão) deixavam todas as bordas sem gestos por até 2 segundos. Um toque que fica parado e não vira gesto agora devolve as outras bordas depois de meio segundo, e não as toma de novo se tremer. Um toque solto em até 2 segundos continua sendo repassado ao app de baixo.

#### Alterado

- O registro do serviço separa uma atualização do app de o sistema ter encerrado o app: "service started after an app update" no lugar da linha de "unclean stop" a cada versão nova instalada.
- Quando a navegação por gestos é recolocada, o registro diz se a barra de botões tinha sido mostrada pelo próprio AnyGest (uma pausa) ou pelo sistema, e no segundo caso informa o app que estava na frente.
- Quando as faixas das bordas são liberadas pela trava de segurança, o registro traz o último toque visto, a orientação da tela e o app na frente.
- O registro guarda 30 linhas em vez de 20.
- README: a animação nas bordas, o deslize duplo em paisagem, as bordas laterais, o Pausar 10 min e o Copiar log agora estão descritos.

## 4.4.1

### Fixed

- Pausing for an app on the exceptions list (or switching the gestures off) cleared the "hide the bar" setting but left gesture navigation on, so the button bar never came back. It now switches to the button bar too, and the gestures put gesture navigation back when they return.

### Changed

- In Diagnostics the Copy log, Refresh and View source buttons are now at the top, above the details.
- The pause notes say what the bar and the navigation mode were when a pause began.

### Português

#### Corrigido

- Pausar para um app da lista de exceções (ou desligar os gestos) tirava o "esconder a barra", mas deixava a navegação por gestos ligada, e a barra de botões nunca voltava. Agora ela também muda para a barra de botões, e os gestos recolocam a navegação por gestos quando voltam.

#### Alterado

- Em Diagnóstico, os botões Copiar log, Atualizar e Ver código-fonte ficam no topo, acima dos detalhes.
- As anotações de pausa dizem como estavam a barra e o modo de navegação quando a pausa começou.

## 4.4.0

### Fixed

- When a swipe's end never reached the edge strips, the gestures stayed dead for 5 seconds before the safety release. It now takes 2 seconds, and only a touch being passed on to the app keeps the longer wait.

### Added

- **Animation on the edges** (Gesture settings, off by default). When you start a swipe from an edge, a shape rises from it under your finger, follows you along the edge and sinks back when you let go. From the bottom it carries a Home icon, from the sides the Back arrow. Pick the style: **Lens** (a smooth bump in the edge), **Lens with arrow** (the arrow from the logo instead of the icon: up from the bottom, back toward the edge on the sides), or a small **light dot** / **dark dot** that hugs the edge, follows your finger and opens up a little when the gesture is about to fire. With one on, it replaces the plain back indicator on the sides. It is only drawn while a swipe is under way, never takes touches, and leaves the screen before any touch is passed on to the app.

### Português

#### Corrigido

- Quando o fim de um deslize não chegava às faixas das bordas, os gestos ficavam parados por 5 segundos até a liberação de segurança. Agora leva 2 segundos, e só um toque sendo repassado ao app mantém a espera maior.

#### Adicionado

- **Animação nas bordas** (ajustes dos gestos, desligada por padrão). Ao começar um deslize por uma borda, uma forma sobe dela por baixo do seu dedo, acompanha você ao longo da borda e volta para dentro quando você solta. Embaixo ela leva o ícone de Início, nas laterais a seta de Voltar. Escolha o estilo: **Lente** (uma curva suave na borda), **Lente com seta** (a seta do logo no lugar do ícone: para cima embaixo, de volta para a borda nas laterais) ou um pequeno **ponto claro** / **ponto escuro** que fica colado na borda, acompanha o dedo e se abre um pouco quando o gesto está para disparar. Ligada, ela substitui o indicador simples de voltar das laterais. Só é desenhada enquanto o deslize acontece, não recebe toques e sai da tela antes de qualquer toque ser repassado ao app.

## 4.3.0

### Added

- **Swipe up twice to leave a landscape app** (Gesture settings, on by default). With the phone on its side, the first bottom swipe (Home, Recents, previous or next app) only shows a small pill, and a second swipe within 2 seconds goes ahead, as HyperOS does in games. It stops an accidental swipe from throwing you out of a game or a video. Turn it off in Gesture settings to go back to the old behaviour. Based on HyperGesture by Henrique Almeida (h3nc4).

### Fixed

- **Restore defaults** in Gesture settings also wiped things that live on other screens: the exception app list, app switching and Circle to Search. It now restores only the values that screen shows. Based on HyperGesture by Henrique Almeida (h3nc4).
- The settings file no longer breaks the app if it gets damaged (a power cut halfway through a write, say): it reads as empty and the defaults apply. Based on work by Rohith-E-S on HyperGesture.
- The accessibility service rebuilds its settings reader when it is connected again on the same instance, instead of keeping one that was already cancelled.
- A touch replayed to the app underneath is no longer cut short after 400 samples (under 2 seconds on a 240 Hz screen); it now keeps up to 4000.

### Changed

- **Copy log** now copies a short report with the version, device, Android and HyperOS, navigation mode, service state and ADB mode, followed by the recorded failures and pause notes, so one paste says what the phone is. Layout inspired by Rohith-E-S's HyperGesture fork.

### Português

#### Adicionado

- **Deslizar duas vezes para sair de um app deitado** (ajustes dos gestos, ligado por padrão). Com o celular deitado, o primeiro deslize da borda de baixo (Início, Recentes, app anterior ou seguinte) só mostra uma pílula pequena, e um segundo deslize em até 2 segundos executa, como a HyperOS faz em jogos. Evita que um deslize sem querer tire você de um jogo ou vídeo. Desligue nos ajustes dos gestos para voltar ao comportamento antigo. Baseado no HyperGesture, de Henrique Almeida (h3nc4).

#### Corrigido

- **Restaurar padrões** nos ajustes dos gestos também apagava coisas de outras telas: a lista de apps de exceção, a troca de apps e o Circle to Search. Agora restaura só os valores daquela tela. Baseado no HyperGesture, de Henrique Almeida (h3nc4).
- O arquivo de ajustes não derruba mais o app se for danificado (uma queda de energia no meio da gravação, por exemplo): ele é lido como vazio e valem os padrões. Baseado em trabalho de Rohith-E-S no HyperGesture.
- O serviço de acessibilidade recria o leitor de ajustes quando é conectado de novo na mesma instância, em vez de manter um que já estava cancelado.
- Um toque repassado ao app por baixo não é mais cortado depois de 400 amostras (menos de 2 segundos numa tela de 240 Hz); agora guarda até 4000.

#### Alterado

- **Copiar log** agora copia um relatório curto com versão, aparelho, Android e HyperOS, modo de navegação, estado do serviço e Modo ADB, seguido das falhas registradas e das anotações da pausa, e uma colagem já diz como é o aparelho. Formato inspirado no fork do HyperGesture de Rohith-E-S.

## 4.2.0

### Added

- **Side edges length and position** (Gestures section). The two side strips can now be shortened (30 to 100% of the screen height) and sit at the top, middle or bottom of the edge, so back swipes stop clashing with side menus or buttons near the top of apps.
- **Extra click when the gesture fires** (off by default, under Vibrate). Arming keeps its light tick and firing adds a firmer click, so the two read as two steps. It follows the vibration strength you chose.
- **Pause 10 min** button on the keep-alive notification (ADB mode). The gestures go off and come back by themselves ten minutes later, handy for a game or a video. Switching on by hand cancels the countdown.

### Português

#### Adicionado

- **Comprimento e posição das bordas laterais** (seção Gestos). As duas bordas laterais agora podem ser encurtadas (de 30 a 100% da altura da tela) e ficar no topo, no meio ou embaixo, para o voltar não brigar com menus laterais ou botões perto do topo dos apps.
- **Clique extra quando o gesto é executado** (desligado por padrão, em Vibrar). Armar mantém o toque leve e disparar acrescenta um clique mais firme, e os dois se distinguem. Segue a força de vibração escolhida.
- Botão **Pausar 10 min** na notificação de manter vivo (modo ADB). Os gestos desligam e voltam sozinhos dez minutos depois, bom para jogo ou vídeo. Ligar na mão cancela a contagem.

## 4.1.1

### Changed

- Less battery while apps are on the exception list: AnyGest used to re-read the last 30 seconds of app-switch events every 1.5 seconds, and, during a pause, everything since the pause began every second. It now remembers where it stopped and reads only what is new. Same result, far less work.
- While gestures are paused for an app, the watcher no longer wakes up with the screen off. It sleeps, and checks once as soon as the screen turns on.

### Português

#### Alterado

- Menos bateria com apps na lista de exceções: o AnyGest relia os últimos 30 segundos de trocas de app a cada 1,5 s e, durante uma pausa, tudo desde o início da pausa a cada segundo. Agora ele lembra onde parou e lê só o que é novo. Mesmo resultado, bem menos trabalho.
- Com os gestos pausados para um app, o vigia não acorda mais com a tela apagada. Ele dorme e confere uma vez assim que a tela acende.

## 4.1.0

### Added

- **Shortcut without gestures** for apps on the exception list (ADB mode and usage access). From the list, an app opens with the gestures on and the pause comes a moment later; some apps, such as banking apps, check for accessibility services the moment they open and can notice AnyGest in that moment. The shortcut places an icon on the home screen, the app's own with a small AnyGest badge, that switches the gestures off **before** opening the app, so it never sees AnyGest. Not needed for apps that already work fine with the list alone. They come back when you leave the app, as with any pause. Your launcher must accept shortcuts from apps (Nova does).

### Português

#### Adicionado

- **Atalho sem gestos** para os apps da lista de exceções (Modo ADB e acesso de uso). Pela lista, o app abre com os gestos ligados e a pausa vem um instante depois; alguns apps, como os de banco, conferem os serviços de acessibilidade logo ao abrir e podem perceber o AnyGest nesse instante. O atalho coloca um ícone na tela inicial, o do próprio app com um pequeno selo do AnyGest, que desliga os gestos **antes** de abrir o app, então ele nunca vê o AnyGest. Não é necessário para apps que já funcionam bem só com a lista. Eles voltam quando você sai do app, como em qualquer pausa. O launcher precisa aceitar atalhos de apps (o Nova aceita).

## 4.0.0

### Changed

- New home screen. The app had grown into one long list of cards; it now opens on a search box, the **First steps** checklist and five sections: **Gestures**, **Bar and shortcuts**, **Alerts and app**, **ADB mode** and **Diagnostics and credits**. Each section opens its own screen with a back arrow, and Android's back gesture returns home. Every card is still there and works as before; only where it lives changed.
- Diagnostics and Credits open already expanded in their own section.
- Livelier look: white cards on a blue-grey ground (dark cards on a darker ground in the dark theme), card icons in the accent colour, section icons on tinted tiles and a bolder title.
- The **AnyGest in Recents** and **Keep gestures alive** cards now explain the same thing the same way: swiping AnyGest away in Recents stops the gestures until the app is opened or the shortcut panel is pulled down, and either hiding it from Recents or Keep gestures alive (which protects it even while it shows there) avoids that.
- Each GitHub release now also carries the APK with its version in the name (`AnyGest-4.0.0.apk`, for example). The plain `anygest.apk` stays, so the README's download link keeps working.

### Added

- **Search box** on the home screen. It finds any feature by its name, by related words (for example "nubank" leads to Exception apps) or by its section, ignoring accents and case and taking several words. Tapping a result opens the right section, scrolls to the card and makes it glow for a moment; back returns to the results.

### Português

#### Alterado

- Nova tela inicial. O app tinha virado uma lista comprida de cards; agora ele abre numa caixa de busca, nos **Primeiros passos** e em cinco seções: **Gestos**, **Barra e atalhos**, **Avisos e app**, **Modo ADB** e **Diagnóstico e créditos**. Cada seção abre a própria tela com uma seta de voltar, e o gesto de voltar do Android retorna ao início. Todos os cards continuam lá e funcionam como antes; só mudou onde cada um mora.
- Diagnóstico e Créditos já abrem expandidos na seção deles.
- Visual mais vivo: cards brancos sobre um fundo cinza-azulado (cards escuros sobre um fundo mais escuro no tema escuro), ícones dos cards na cor de destaque, ícones das seções sobre quadrinhos coloridos e um título mais forte.
- Os cards **AnyGest nos Recentes** e **Manter os gestos vivos** agora explicam a mesma coisa do mesmo jeito: deslizar o AnyGest nos Recentes para os gestos até o app ser aberto ou o painel do atalho ser puxado, e esconder dos Recentes ou ligar Manter os gestos vivos (que protege o app mesmo aparecendo lá) evita isso.
- Cada release no GitHub agora traz também o APK com a versão no nome (`AnyGest-4.0.0.apk`, por exemplo). O `anygest.apk` de sempre continua, então o link de download do README segue funcionando.

#### Adicionado

- **Caixa de busca** na tela inicial. Ela encontra qualquer função pelo nome, por palavras relacionadas (por exemplo, "nubank" leva a Apps em exceção) ou pela seção, ignorando acentos e maiúsculas e aceitando várias palavras. Ao tocar num resultado, o app abre a seção certa, rola até o card e o destaca por um instante; voltar retorna aos resultados.

## 3.6.0

### Added

- ADB mode: Android now wakes AnyGest whenever the list of enabled accessibility services changes, even with the app's process dead and without any polling. With *Switch the gestures back on by itself* on, AnyGest then does what opening the app would do: switches the gestures back on (shows the button bar first if it was left hidden), except after the tile's off switch or a pause for an exception app. Before, this only happened when the app was opened, the tile panel pulled down or the phone rebooted. To switch the gestures off on purpose, use the Control Center tile, or turn that switch off first.
- ADB mode: the "gestures stopped" notification (opt-in alerts) has a **Switch back on** button that switches the gestures on directly, with no settings screen.
- Diagnostics: a **Copy log** button copies the app version and the log to the clipboard, ready to paste.
- **Keep gestures alive** card (off by default): swiping AnyGest away in Recents ends the app and the gestures, and nothing can bring them back by itself. With this on, AnyGest runs as a foreground service, which HyperOS leaves running. Android requires a notification for that; it is silent, at the lowest importance, and its icon is empty so nothing shows in the status bar. In ADB mode it has a **Pause** / **Switch on** button, like the tile, and the card has a **Hide notification** shortcut to the system page of that one notification, so the others (such as the stopped-gestures alert) stay on.

### Fixed

- After the app was closed from Recents, the Control Center tile could not switch the gestures back on: Android kept AnyGest in the list of enabled services but marked it as stopped, and writing the same list again changed nothing. Switching on now takes AnyGest out of the list and puts it back half a second later, which makes Android bind the service again. While it starts (a few seconds), the tile shows it as on and a tap on it does nothing, so a tap right after pulling the panel down no longer switches it off again.

### Português

#### Adicionado

- Modo ADB: o Android agora acorda o AnyGest sempre que a lista de serviços de acessibilidade ligados muda, mesmo com o processo do app morto e sem nenhuma verificação periódica. Com *Religar os gestos sozinho* ligado, o AnyGest faz o mesmo que ao abrir o app: religa os gestos (mostrando antes a barra de botões, se ela tiver ficado escondida), exceto depois do desligamento pelo atalho ou de uma pausa por app em exceção. Antes isso só acontecia ao abrir o app, puxar o painel do atalho ou reiniciar o celular. Para desligar os gestos de propósito, use o atalho do Centro de controle, ou desligue antes essa chave.
- Modo ADB: a notificação "gestos pararam" (avisos opcionais) ganhou o botão **Ligar de novo**, que religa os gestos direto, sem abrir tela de configurações.
- Diagnóstico: o botão **Copiar log** copia a versão do app e o registro para a área de transferência, pronto para colar.
- Card **Manter os gestos vivos** (desligado por padrão): deslizar o AnyGest nos Recentes encerra o app e os gestos, e nada consegue trazê-los de volta sozinho. Com isso ligado, o AnyGest roda como serviço em primeiro plano, que a HyperOS deixa rodando. O Android exige uma notificação para isso; ela é silenciosa, de prioridade mínima, e o ícone é vazio, então nada aparece na barra de status. No modo ADB ela tem o botão **Pausar** / **Ligar**, como o atalho, e o card tem o atalho **Esconder notificação** para a página do sistema só dessa notificação, para que as outras (como o aviso de gestos parados) continuem ligadas.

#### Corrigido

- Depois de fechar o app nos Recentes, o atalho do Centro de controle não conseguia religar os gestos: o Android mantinha o AnyGest na lista de serviços ligados, mas marcado como parado, e gravar a mesma lista de novo não mudava nada. Ao ligar, o AnyGest agora sai da lista e volta meio segundo depois, o que faz o Android acionar o serviço de novo. Enquanto ele sobe (alguns segundos), o atalho aparece como ligado e um toque nele não faz nada, então um toque logo depois de puxar o painel não desliga mais de novo.

## 3.5.1

### Added

- **AnyGest in Recents** card: shows or hides the AnyGest card in Recents. Swiping that card away ends the app and stops the gestures until Android brings it back; hiding it avoids that. Shown by default, so nothing changes unless you choose.

### Fixed

- Stuck edge strips are now released by how long the touch has been quiet rather than by a fixed 8 s from its start, each touch carries its own token so a late release of an old touch cannot affect a new one, and a strip taken off the screen mid-touch stops its timers. Based on HyperGesture commit 209e504 (#124) by Henrique Almeida (h3nc4).
- When the screen comes on, AnyGest checks that the edge strips are in place and touchable, and reinstalls them if not, so dead gestures are put right before the first swipe.
- The Control Center shortcut cards could say "Added" for shortcuts that were gone, for example after reinstalling: Android backup restored the old state, and with it the card hid its button, leaving no way to add the shortcut from the app. The device state is no longer backed up (the gesture settings still are), and **Add again** is always offered, since Android cannot tell an app whether its shortcut is still there.
- With ADB mode and *Keep the button bar hidden* on, if HyperOS switches the navigation mode back to buttons by itself, gesture navigation is put back at once, only while the gestures are running. Based on HyperGesture commit 81c1ad1 (#127) by Henrique Almeida (h3nc4). To change the mode by hand, turn that switch off first.

### Português

#### Adicionado

- Card **AnyGest nos Recentes**: mostra ou esconde o card do AnyGest nos Recentes. Deslizar esse card para fora encerra o app e para os gestos até o Android religá-lo; escondê-lo evita isso. Aparece por padrão, então nada muda se você não escolher.

#### Corrigido

- As faixas das bordas presas agora são liberadas pelo tempo que o toque ficou parado, e não por 8 s fixos desde o início; cada toque leva uma marca própria, para a liberação atrasada de um toque antigo não afetar um novo; e uma faixa removida da tela no meio de um toque para os próprios timers. Baseado no commit 209e504 (#124) do HyperGesture, de Henrique Almeida (h3nc4).
- Ao acender a tela, o AnyGest confere se as faixas das bordas estão no lugar e tocáveis, e as recria se não estiverem, para gestos mortos se resolverem antes do primeiro deslize.
- Os cards dos atalhos do Centro de controle podiam dizer "Adicionado" para atalhos que tinham sumido, por exemplo depois de reinstalar: o backup do Android restaurava o estado antigo, e o card escondia o botão, sem jeito de adicionar o atalho pelo app. O estado do aparelho não entra mais no backup (as configurações dos gestos continuam entrando), e o **Adicionar de novo** aparece sempre, porque o Android não informa a um app se o atalho dele ainda está lá.
- Com o Modo ADB e *Manter a barra de botões escondida* ligados, se o HyperOS voltar sozinho para a navegação por botões, os gestos são postos de volta na hora, só enquanto o AnyGest está funcionando. Baseado no commit 81c1ad1 (#127) do HyperGesture, de Henrique Almeida (h3nc4). Para trocar o modo à mão, desligue essa chave antes.

## 3.5.0

### Added

- New **Shortcuts through adb** card, always optional: ready-to-copy commands for battery optimisation (AnyGest and your default launcher, named automatically), usage access and restricted settings. Each shows its normal route through the Android screens, so adb is never required. The app only shows the commands and cannot run them.
- The card checks what is already done (ADB mode permission, battery optimisation for AnyGest and the launcher, usage access) every time you come back to the app, shows ✓ or Pending for each, and confirms when everything is done. Restricted settings cannot be checked from the app.

### Includes

- The 3.4.3 fix: the edge strips are released by a watchdog if a touch never ends, with a line in the Diagnostics log when it happens.

### Português

#### Adicionado

- Novo card **Atalhos por adb**, sempre opcional: comandos prontos para copiar para a economia de bateria (AnyGest e o seu launcher padrão, com o nome descoberto sozinho), o acesso de uso e as configurações restritas. Cada um mostra o caminho normal pelas telas do Android, então o adb nunca é obrigatório. O app só mostra os comandos e não consegue executá-los.
- O card confere o que já foi feito (permissão do Modo ADB, economia de bateria do AnyGest e do launcher, acesso de uso) toda vez que você volta ao app, mostra ✓ ou Pendente em cada item e confirma quando tudo está pronto. As configurações restritas o app não consegue conferir.

#### Inclui

- A correção da 3.4.3: o vigia que libera as faixas das bordas se um toque nunca terminar, com uma linha no registro do Diagnóstico quando acontece.

## 3.4.3

### Fixed

- Gestures that stopped working while the service still looked healthy (the button bar stayed hidden and only switching the service off and on from the tile brought them back). While a touch is being handled the edge strips are made inert; if the end of that touch never reached them, they stayed inert. A watchdog now releases them after 8 s and writes a line to the Diagnostics log ("strips were stuck inert") whenever it has to, so a repeat is visible.

### Português

#### Corrigido

- Gestos que paravam de funcionar com o serviço aparentemente saudável (a barra de botões continuava escondida e só desligar e ligar o serviço pelo tile os trazia de volta). Enquanto um toque é tratado, as faixas das bordas ficam inertes; se o fim desse toque não chegasse a elas, continuavam inertes. Agora um vigia as libera após 8 s e escreve uma linha no registro do Diagnóstico ("strips were stuck inert") sempre que precisar, para uma repetição ficar visível.

## 3.4.2

### Added

- The Diagnostics log now records when the service connects, is unbound or destroyed, and whether the previous stop was unclean (the process was killed without a callback). The log keeps the last 20 entries instead of 8.

### Fixed

- With ADB mode on, if the service went down without being paused on purpose and the button bar was left hidden, the bar is now shown again as soon as the app, the tile panel or a reboot gets a chance to run, so the phone is never left without navigation.

### Português

#### Adicionado

- O registro do Diagnóstico agora anota quando o serviço conecta, é desvinculado ou destruído, e se a parada anterior foi abrupta (o processo foi morto sem aviso). O registro guarda as últimas 20 linhas, em vez de 8.

#### Corrigido

- Com o modo ADB ligado, se o serviço caísse sem ter sido pausado de propósito e a barra de botões ficasse escondida, ela agora volta assim que o app, o painel do tile ou uma reinicialização tiverem chance de rodar, para o celular nunca ficar sem navegação.

## 3.4.1

### Fixed

- Lower battery and CPU use: with an empty exception list (the default), AnyGest no longer checks the foreground app every 1.5 s nor subscribes to window events. The check now runs only when at least one app is in the list.

### Português

#### Corrigido

- Menos bateria e processamento: com a lista de exceções vazia (o padrão), o AnyGest não consulta mais o app em primeiro plano a cada 1,5 s nem assina eventos de janela. A verificação só roda quando há pelo menos um app na lista.

## 3.4.0

### Added

- **ADB mode**, fully optional and not needed for normal use. A one-time `pm grant io.github.victoresidoro.anygest android.permission.WRITE_SECURE_SETTINGS` (over adb, or from an app such as aShell with Shizuku — how it was tested, on a Poco F8 Ultra / HyperOS) gives AnyGest the one permission that was out of reach, and nothing more. It is expected to stay after the debugging is turned off (to be confirmed per device: the card shows whether it did). The new **ADB mode** card shows and copies the command and reports whether it took. Without the grant nothing changes: every feature below is a no-op.
- With ADB mode, AnyGest **keeps the HyperOS button bar hidden** by itself (`force_fsg_nav_bar`, found on a Poco F8 Ultra, where `navigation_mode` stays at buttons while this key hides the bar) and puts it back when the service stops on purpose or by itself, so the phone is never left with no navigation. It writes the key on HyperOS only, and only if the switch in the card is on.
- With ADB mode, AnyGest **switches its own accessibility service back on** at boot, when the app opens and when the Control Center panel is pulled down (the moments a killed app still gets to run). Not after you turned it off with the tile, and a switch in the card turns it off.
- **Exception apps**: a list, empty by default, editable in the app (with a search box when adding) and kept in the settings backup, of apps that refuse to run while an accessibility service is on. When one comes to the front AnyGest shows the button bar, takes itself out of the enabled services and starts a small foreground watcher (a quiet notification); when you leave the app the service is switched back on and the bar hidden again. It needs ADB mode and usage access, and it is experimental: an app that checks the instant it opens may still see the service. The card carries a warning that this works around a check some apps make on purpose, that the app may still refuse to run or may treat it as a security bypass, and that it is used at your own risk.
- A second way to notice a listed app, for apps that hide their windows from services so no window event ever arrives: while the screen is on and the list is in use, the foreground app is also read every 1.5 s from the usage events (a little late, but nothing the app can block). It stops with the screen.
- With ADB mode the **Control Center tile is a switch for the gestures**: off shows the button bar and turns the service off, on brings both back. Without ADB mode the tile behaves as before.
- The service asks for window events at runtime, and only for the listed apps and only with ADB mode set up, so no other app wakes it, and only the package name is ever read. ADB mode is also shown in Diagnostics, together with a short log of the last pause decisions (what the service saw and did), since the service is off for most of a pause.

### Português

#### Adicionado

- **Modo ADB**, totalmente opcional, dispensável no uso normal. Um `pm grant io.github.victoresidoro.anygest android.permission.WRITE_SECURE_SETTINGS` rodado uma vez (por adb, ou num app como o aShell com Shizuku — como foi testado, num Poco F8 Ultra / HyperOS) dá ao AnyGest a única permissão que estava fora de alcance, e nada além disso. Ela deve continuar depois de desligar a depuração (a confirmar em cada aparelho: o card mostra se continuou). O novo card **Modo ADB** mostra e copia o comando e informa se pegou. Sem a permissão nada muda: tudo abaixo não faz nada.
- Com o Modo ADB, o AnyGest **mantém a barra de botões do HyperOS escondida** sozinho (`force_fsg_nav_bar`, descoberta num Poco F8 Ultra, onde o `navigation_mode` continua em botões e essa chave é que esconde a barra) e a devolve quando o serviço para, de propósito ou não, para o celular nunca ficar sem navegação. Só escreve a chave no HyperOS, e só se a chave no card estiver ligada.
- Com o Modo ADB, o AnyGest **religa o próprio serviço de acessibilidade** ao ligar o celular, ao abrir o app e ao puxar o painel do Centro de controle (os momentos em que um app morto ainda consegue rodar). Não religa se você desligou pelo atalho, e uma chave no card desliga isso.
- **Apps em exceção**: uma lista, vazia por padrão, editável no app (com caixa de busca ao adicionar) e incluída no backup das configurações, de apps que se recusam a funcionar com um serviço de acessibilidade ligado. Quando um deles vai para a frente, o AnyGest mostra a barra de botões, se tira da lista de serviços ativos e inicia um pequeno vigia em primeiro plano (notificação discreta); quando você sai do app o serviço é religado e a barra escondida de novo. Precisa do Modo ADB e do acesso de uso, e é experimental: um app que confere no instante em que abre ainda pode ver o serviço. O card traz um aviso de que isso contorna de propósito uma checagem que alguns apps fazem, que o app pode continuar recusando ou tratar isso como um contorno de segurança, e que o uso é por sua conta e risco.
- Uma segunda forma de notar um app da lista, para apps que escondem as janelas dos serviços e por isso nenhum aviso de janela chega: com a tela ligada e a lista em uso, o app em primeiro plano também é lido a cada 1,5 s nos eventos de uso (um pouco atrasado, mas algo que o app não consegue bloquear). Para junto com a tela.
- Com o Modo ADB o **atalho do Centro de controle vira um liga/desliga dos gestos**: desligar mostra a barra de botões e desliga o serviço, ligar traz os dois de volta. Sem o Modo ADB o atalho se comporta como antes.
- O serviço pede eventos de janela em tempo de execução, só para os apps da lista e só com o Modo ADB configurado, então nenhum outro app o acorda, e só o nome do pacote é lido. O Modo ADB também aparece no Diagnóstico, junto com um pequeno registro das últimas decisões de pausa (o que o serviço viu e fez), já que o serviço fica desligado durante quase toda a pausa.

## 3.3.0

### Added

- Optional **Alerts** (off by default, turned on from the new Alerts card): a quiet notification when the gesture service stops, and another when the system brings the button bar back on its own, each with a tap that opens the screen that fixes it. Android does not let an app switch either one back on (`WRITE_SECURE_SETTINGS` is signature-level), so this only shortens the trip. Turning the service off yourself also shows the alert, and it clears by itself once the service is back. Turning it on asks for the Android 13+ notification permission, only then.
- A new optional step in the setup checklist, HyperOS only: **Lock AnyGest in Recents**. The lock on the Recents card is what keeps "clear all" from ending the service. HyperOS does not let apps check it, so it is confirmed by hand like Autostart, and the step has an **Open Recents** button.

### Português

#### Adicionado

- **Alertas** opcionais (desligados por padrão, ativados no novo card Alertas): uma notificação discreta quando o serviço de gestos para, e outra quando o sistema traz a barra de botões de volta sozinho, cada uma com um toque que abre a tela que resolve. O Android não deixa um app religar nenhum dos dois (`WRITE_SECURE_SETTINGS` é de assinatura), então isso só encurta o caminho. Desligar o serviço você mesmo também mostra o alerta, e ele some sozinho quando o serviço volta. Ao ativar, o app pede a permissão de notificações do Android 13+, só nesse momento.
- Um novo passo opcional no checklist de primeiros passos, só no HyperOS: **Travar o AnyGest nos Recentes**. O cadeado no card dos Recentes é o que impede o "limpar tudo" de encerrar o serviço. O HyperOS não deixa o app conferir isso, então é confirmado na mão, igual ao Início automático, e o passo tem um botão **Abrir Recentes**.

## 3.2.0

### Added

- A second, independent Control Center tile: when HyperOS reverts to the button bar on its own, it opens the HyperOS navigation-mode screen in one tap instead of hunting through Settings. It shows the current mode (gestures or buttons) and cannot switch it itself — `WRITE_SECURE_SETTINGS` is signature-level, so only the user can — it just gets you to the right screen. HyperOS-only, same as the existing "Button bar" card. Add it from the app the same way as the first shortcut, or edit Control Center by hand.

### Português

#### Adicionado

- Um segundo atalho no Centro de Controle, independente do primeiro: se o HyperOS voltar sozinho para a barra de botões, ele abre a tela de modo de navegação do HyperOS num toque, sem precisar procurar nas Configurações. Mostra o modo atual (gestos ou botões) e não troca sozinho — `WRITE_SECURE_SETTINGS` é de assinatura, só o usuário pode — só poupa a ida até a tela certa. Só aparece em aparelhos HyperOS, igual o card "Barra de botões" já existente. Adicione pelo app, do mesmo jeito que o primeiro atalho, ou edite o Centro de Controle manualmente.

## 3.1.1

### Fixed

- The Control Center tile could silently do nothing when tapped with the gesture service off, instead of opening Accessibility. AOSP guards the details page it tries first with a signature permission this app does not hold, and a denied start from a tile fails without even an exception, so the previous check (whether something could resolve the intent) was not enough to know the tap would actually work. The tile now checks the target's required permission before using it, falling back to the general Accessibility list otherwise, the same way the in-app "Open Accessibility" button already did. Taken from HyperGesture ([h3nc4/HyperGesture](https://github.com/h3nc4/HyperGesture)), which ported this file from AnyGest and added the permission check independently.

### Changed

- The Credits screen and the README now name what Henrique Almeida (h3nc4) contributed directly to AnyGest after the fork (the cancelled back swipe and this release's tile fix), the same way HyperGesture's own Credits name what was ported from AnyGest.
- The README's Play Protect note now covers the common case too: a "This app looks safe" screen with an Install button, which just needs a tap, not the Play Protect toggle. Screenshot included.

### Português

#### Corrigido

- O atalho do Centro de Controle podia não fazer nada ao ser tocado com o serviço de gestos desligado, em vez de abrir a Acessibilidade. A tela de detalhes que ele tentava primeiro é protegida pelo Android por uma permissão de assinatura que este app não tem, e uma abertura negada a partir de um atalho falha sem nem lançar uma exceção, então a verificação anterior (se algo resolvia a intenção) não garantia que o toque funcionaria de fato. O atalho agora confere a permissão exigida pelo alvo antes de usá-lo, caindo para a lista geral de Acessibilidade quando falta, do mesmo jeito que o botão "Abrir Acessibilidade" de dentro do app já fazia. Trazido do HyperGesture ([h3nc4/HyperGesture](https://github.com/h3nc4/HyperGesture)), que portou este arquivo do AnyGest e adicionou essa verificação de permissão por conta própria.

#### Alterado

- A tela de Créditos e o README agora nomeiam o que o Henrique Almeida (h3nc4) contribuiu direto para o AnyGest depois do fork (o Voltar revertido cancelável e a correção do atalho desta versão), do mesmo jeito que os Créditos do HyperGesture nomeiam o que foi portado do AnyGest.
- O aviso do Play Protect no README agora cobre também o caso comum: uma tela "Este app parece seguro" com botão Instalar, que só precisa de um toque, sem mexer na chave do Play Protect. Com print.

## 3.1.0

### Added

- Vibration strength: light, normal or strong, chosen under "Gesture settings" next to the on/off switch. Normal is the system vibration AnyGest always used, so nothing changes unless you pick another. Light and strong drive the vibrator directly with their own length and power (the system's haptic presets feel the same on HyperOS), which adds the VIBRATE permission; Android grants it at install and never asks.
- Back up and restore the settings: "Export" saves them to a small text file you choose, "Import" reads one back, on this phone or another. Values out of range or unknown in the file are skipped, never applied.

### Changed

- A back swipe brought back to the edge before lifting the finger is now cancelled instead of going back, and pushing out again re-arms it, like the system's own Back. The belly follows the finger and recedes when it is cancelled. Taken from HyperGesture ([h3nc4/HyperGesture](https://github.com/h3nc4/HyperGesture), commit `c8b2e6f`, "cancel reverted back swipe"), adapted to AnyGest.

### Removed

- The SonarQube scan and everything that fed it: the CI job, `sonar-project.properties`, the Renovate rules, the SonarLint setup in the Dev Container and the `sonar` call in the pre-push hook. It pointed at the original author's private SonarQube server, which this project has no token for, so it failed every day. Lint, unit tests, coverage report and the debug build still run. Nothing in the app changes.

### Português

#### Adicionado

- Força da vibração: leve, normal ou forte, escolhida em "Configurações dos gestos", ao lado do liga/desliga. Normal é a vibração do sistema que o AnyGest sempre usou, então nada muda se você não escolher outra. Leve e forte acionam o vibrador direto, com duração e potência próprias (as vibrações prontas do sistema ficam iguais no HyperOS), o que acrescenta a permissão VIBRATE; o Android concede na instalação e não pergunta nada.
- Backup e restauração das configurações: "Exportar" salva num arquivo de texto pequeno que você escolhe, "Importar" lê de volta, neste ou em outro celular. Valores fora do limite ou desconhecidos no arquivo são ignorados, nunca aplicados.

#### Alterado

- O Voltar pela borda que é trazido de volta para a borda antes de soltar o dedo agora é cancelado, em vez de voltar, e empurrar de novo o rearma, como o Voltar do próprio sistema. A "barriga" acompanha o dedo e recolhe quando cancelado. Trazido do HyperGesture ([h3nc4/HyperGesture](https://github.com/h3nc4/HyperGesture), commit `c8b2e6f`, "cancel reverted back swipe"), adaptado ao AnyGest.

#### Removido

- A análise SonarQube e tudo que dependia dela: o job de CI, o `sonar-project.properties`, as regras do Renovate, a configuração do SonarLint no Dev Container e a chamada `sonar` no hook de pre-push. Ela apontava para o servidor SonarQube privado do autor original, para o qual este projeto não tem token, e por isso falhava todo dia. Lint, testes unitários, relatório de cobertura e a build de debug continuam rodando. O app não muda.

## 3.0.1

### Changed

- The Control Center tile icon is larger and sharper: the A is about 20% bigger and the arrow has a thinner stroke with a shorter head, so it matches the weight of the system tiles and no longer looks lost inside the circle. Nothing else changes.

### Português

#### Alterado

- O ícone do tile da Central de Controle ficou maior e mais nítido: o A está cerca de 20% maior e a seta tem traço mais fino e ponta mais curta, para combinar com o peso dos tiles do sistema e não parecer perdido dentro do círculo. Mais nada muda.

## 3.0.0

A major version: the app gets its own identity. It is now **AnyGest**, with its own package name, credits and (see Changed) its own look. The gesture engine and its settings are unchanged.

**Breaking: 3.0.0 does not install over 2.0.0.** The package name changed, so Android treats AnyGest as a different app. Uninstall HyperGesture once before installing it (with both on, each gesture can fire twice). Settings are not carried over. From 3.0.0 on, every AnyGest update installs over the previous one, as long as the same signing key is kept.

### Changed

- **Name and package.** The app is called AnyGest and its package is now `io.github.victoresidoro.anygest` (it was `com.h3nc4.hypergesture`). This also renames the Accessibility service entry, the Control Center tile, the log tag and the debug override keys used by the e2e suite (`anygest_recents_hold_ms`, `anygest_app_switch`).
- **Credits and README.** Victor Eduardo (@victoresidoro) now comes first, as the author of AnyGest, followed by Henrique Almeida (h3nc4) as the creator of HyperGesture, the project AnyGest is based on, and the Circle to Search technique. The original copyright and the GPL-3.0 stay as they were; the README states both copyrights and warns people coming from HyperGesture to uninstall it first.
- **New icon.** Clean, thin-line Material style: the A of AnyGest, whose crossbar is an arrow coming from the right edge towards the left, Android's classic Back gesture. It has a themed version that follows the wallpaper colours on Android 13+, and the Control Center tile uses the same mark.
- **Card icons.** Each card in the app now has a thin-line [Material Symbols](https://fonts.google.com/icons) icon (Outlined, weight 200) in front of its title.
- **Play Protect warning.** The README now says up front, in Step 1 and in Common problems, that the first install of a new app can be blocked by Play Protect with only "App not installed" and no reason, and how to turn it off just for the install. Found while testing this version: the APK and its signature were fine.
- **Release file.** The APK is now `anygest.apk`, and the permanent download link is `https://github.com/VictorEsidoro/AnyGest/releases/latest/download/anygest.apk`. The repository was renamed to AnyGest; GitHub keeps redirecting the old HyperGesture links.

### Português

Versão major: o app ganha identidade própria. Agora ele é o **AnyGest**, com pacote, créditos e (veja Alterado) visual próprios. O motor de gestos e as configurações dele não mudaram.

**Quebra de compatibilidade: a 3.0.0 não instala por cima da 2.0.0.** O nome do pacote mudou, então o Android trata o AnyGest como outro app. Desinstale o HyperGesture uma vez antes de instalar (com os dois ligados, cada gesto pode disparar duas vezes). As configurações não são levadas. Da 3.0.0 em diante, toda atualização do AnyGest instala por cima da anterior, desde que a mesma chave de assinatura seja mantida.

#### Alterado

- **Nome e pacote.** O app se chama AnyGest e o pacote agora é `io.github.victoresidoro.anygest` (era `com.h3nc4.hypergesture`). Isso também renomeia o serviço de Acessibilidade, o atalho do Centro de controle, a tag dos logs e as chaves de ajuste usadas pelo teste e2e (`anygest_recents_hold_ms`, `anygest_app_switch`).
- **Créditos e README.** Victor Eduardo (@victoresidoro) agora vem primeiro, como autor do AnyGest, seguido de Henrique Almeida (h3nc4), criador do HyperGesture, projeto em que o AnyGest se baseia, e da técnica do Circule para pesquisar. O copyright original e a GPL-3.0 continuam como estavam; o README traz os dois copyrights e avisa quem vem do HyperGesture para desinstalá-lo antes.
- **Ícone novo.** Visual limpo e de traço fino, no estilo Material: o A do AnyGest, cuja travessa é uma seta vindo da borda direita em direção à esquerda, o gesto clássico de Voltar do Android. Tem versão temática, que acompanha as cores do papel de parede no Android 13+, e o atalho do Centro de controle usa a mesma marca.
- **Ícones nos cards.** Cada card do app ganhou um ícone [Material Symbols](https://fonts.google.com/icons) de traço fino (Outlined, peso 200) antes do título.
- **Aviso sobre o Play Protect.** O README agora diz logo de cara, no Passo 1 e em Problemas comuns, que a primeira instalação de um app novo pode ser barrada pelo Play Protect mostrando só "O app não foi instalado", sem o motivo, e como desligá-lo só durante a instalação. Descoberto testando esta versão: o APK e a assinatura estavam certos.
- **Arquivo da versão.** O APK agora é `anygest.apk`, e o link permanente de download é `https://github.com/VictorEsidoro/AnyGest/releases/latest/download/anygest.apk`. O repositório foi renomeado para AnyGest; o GitHub continua redirecionando os links antigos do HyperGesture.

## 2.0.0

A major version: the app's main screen and the whole setup flow were rebuilt around a guided checklist, so the app a new user meets is a different one. The gesture engine and its settings are unchanged, and 2.0.0 installs over 1.1.1.

### Added

- **First steps checklist** at the top of the app, replacing the Gesture service and Keep me running cards. Each step has a button to the right system screen and a colour: red to do, green done, amber for what the app cannot check on its own (with an "I did it" button), grey locked.
  - The essential steps unlock in order: allow restricted settings, turn HyperGesture on, battery with no restrictions, then autostart (HyperOS only). Nobody tries to switch the service on before Android allows it.
  - Restricted settings turn green on their own once the service has switched on, and stay green afterwards. The battery step reads HyperOS's "No restrictions" directly.
  - Finished steps keep their button, and a step marked done by hand can be unmarked, in case it turns out not to be.
  - Usage access and the Google assistant appear only when app switching or Circle to Search is on.
  - Folds to one line once everything is done, and opens again by itself if HyperOS stops the service.
- **Control Center tile.** Shows whether gestures are running; when they are not, tapping it opens HyperGesture's Accessibility page, so a stopped service with the button bar hidden no longer means restarting the phone. Its own card explains why it matters and offers to add it in one tap (Android 13+).
- **Button bar card**, replacing Navigation mode: shows whether the bar is hidden and opens the system screen. Hiding it stays locked until the gesture service runs, since a hidden bar with no gestures leaves no way to navigate.

### Changed

- **Lighter on battery.** The gesture service no longer subscribes to window-change events it never used, which woke it on every app or dialog switch all day long. Release builds also drop the debug logs written on every edge touch.
- **Credits** list everything this fork added, under Victor Eduardo (@victoresidoro), alongside the original author and the Circle to Search technique.
- The fork's CI also builds `dev/**` branches into a downloadable APK, without publishing a release, and repeats compiler, test and lint errors on the run's summary page. It runs on Brasília time, so files inside downloaded artifacts carry the local clock.

### Fixed

- The status bar is readable inside the app again: its icons were white on the light background, so the clock and battery disappeared.

### Português

Versão major: a tela principal e todo o fluxo de configuração foram refeitos em torno de uma lista guiada, então o app que um usuário novo encontra é outro. O motor de gestos e as configurações dele não mudaram, e a 2.0.0 instala por cima da 1.1.1.

#### Novidades

- **Lista de primeiros passos** no topo do app, no lugar dos cards Serviço de gestos e Mantenha o app ativo. Cada passo tem um botão para a tela certa do sistema e uma cor: vermelho pendente, verde feito, amarelo para o que o app não consegue conferir sozinho (com o botão "Já fiz"), cinza bloqueado.
  - Os passos essenciais liberam em ordem: permitir configurações restritas, ligar o HyperGesture, Economia de bateria em Nenhuma restrição e Início automático em segundo plano (só no HyperOS). Ninguém tenta ligar o serviço antes de o Android permitir.
  - As configurações restritas ficam verdes sozinhas quando o serviço liga, e continuam verdes depois. O passo da bateria lê o "Nenhuma restrição" do HyperOS diretamente.
  - Passos concluídos continuam com o botão, e um passo marcado à mão pode ser desmarcado, caso não esteja de fato feito.
  - Dados de uso do app e o assistente Google só aparecem quando a troca de apps ou o Circule para pesquisar estão ligados.
  - Encolhe para uma linha quando tudo está pronto, e abre de novo sozinha se o HyperOS parar o serviço.
- **Atalho no Centro de controle.** Mostra se os gestos estão funcionando; quando não estão, um toque abre a página do HyperGesture em Acessibilidade. Serviço parado com a barra de botões escondida não obriga mais a reiniciar o celular. Tem card próprio, que explica por que ele importa e oferece adicioná-lo com um toque (Android 13 ou mais novo).
- **Card Barra de botões**, no lugar de Modo de navegação: mostra se a barra está escondida e abre a tela do sistema. Esconder fica bloqueado até o serviço de gestos estar rodando, porque barra escondida sem gestos deixa você sem como navegar.

#### Alterações

- **Mais leve na bateria.** O serviço de gestos deixou de assinar eventos de troca de janela que nunca usou e que o acordavam a cada troca de app ou diálogo, o dia inteiro. As versões release também descartam os logs de depuração gravados a cada toque na borda.
- **Créditos** listam tudo o que este fork adicionou, com Victor Eduardo (@victoresidoro), ao lado do autor original e da técnica do Circule para pesquisar.
- O CI do fork também gera APK para download das branches `dev/**`, sem publicar release, e repete os erros de compilação, testes e lint na página de resumo da execução. Ele roda no horário de Brasília, então os arquivos dentro dos artefatos baixados trazem o horário local.

#### Correções

- A barra de status voltou a aparecer dentro do app: os ícones ficavam brancos sobre o fundo claro, e o relógio e a bateria sumiam.

## 1.1.1

### Fixed

- Each gesture vibrates once. Back (and the sideways app switch) used to buzz when the swipe armed and again when it fired on release, two quick buzzes in a row; it now buzzes only when the swipe arms, like the system Back gesture. Home and Recents, which buzz only when they fire, are unchanged.

### Português

#### Correções

- Cada gesto vibra uma vez só. O Voltar (e a troca de apps pela borda inferior) vibrava quando o gesto começava e de novo ao soltar o dedo, duas vibrações rápidas seguidas; agora vibra só no começo, como o gesto Voltar do sistema. Tela inicial e Apps recentes, que já vibravam uma vez só ao disparar, continuam iguais.

## 1.1.0

From this release on, versions follow [Semantic Versioning](https://semver.org/): patch for fixes, minor for new features, major for a full revamp. 1.1.0 is the first under that rule; it counts from the original HyperGesture 1.0.0 and replaces the `1.0.0-victor.1` name, whose hyphen marks a pre-release and would rank it below 1.0.0. The app installs over 1.0.0-victor.1.

### Fixed

- Credits name the fork's author as **Victor Eduardo (@victoresidoro)**, in the app (both languages), the READMEs and the copyright headers.

### Português

A partir desta versão, a numeração segue o [Versionamento Semântico](https://semver.org/lang/pt-BR/): patch para correções, minor para funções novas, major para uma reformulação total. A 1.1.0 é a primeira nessa regra; ela conta a partir do HyperGesture 1.0.0 original e substitui o nome `1.0.0-victor.1`, cujo hífen marca pré-lançamento e o colocaria abaixo da 1.0.0. O app instala por cima da 1.0.0-victor.1.

#### Correções

- Os créditos passam a citar o autor do fork como **Victor Eduardo (@victoresidoro)**: no app (nos dois idiomas), nos READMEs e nos cabeçalhos de copyright.

## 1.0.0-victor.1

Based on HyperGesture 1.0.0 (upstream commit `0922bda`).

### Added

- **Circle to Search on the gesture handle.** Touch and hold the middle of the bottom edge to start Circle to Search, the way a long press on the system navigation handle does. Off by default; turn it on in the new Circle to Search card.
  - Starts it without root or extra permissions, by asking `VoiceInteractionManagerService` to show the assistant session with the `omni.entry_point` argument. This is the technique of [MiCTS](https://github.com/parallelcc/MiCTS) by parallelcc and [CTSLauncher](https://github.com/chenxiaolong/CTSLauncher) by chenxiaolong.
  - Behaves like the system's own handle long press (as Launcher3 implements it): it waits for the platform long-press timeout, so it follows **Accessibility → Touch and hold delay**; it is cancelled past the platform touch slop; and it only counts over the 108dp handle, so long presses elsewhere along the edge still reach the app underneath. A manual hold time is available behind a switch.
  - Needs the Google app as the default digital assistant. A failure is shown on screen and in Diagnostics.
- **Brazilian Portuguese translation.** Every HyperOS screen and option mentioned in the app uses the exact pt-BR name HyperOS 3 shows. Serves Portuguese from any region.
- **Language picker** (Android 13+): Automatic (Portuguese when the phone is in Portuguese, English otherwise), Português (Brasil) or English. Also available in the system's per-app language setting.
- **Credits** section in the app, linking to every project this build relies on.

### Changed

- Long labels wrap instead of squeezing switches and buttons (translated names are much longer).
- "View source" points to this fork; the original project is linked under Credits.
- Fork-only CI workflow that runs the unit tests and lint, builds a signed release APK and publishes it as a GitHub Release with the `.apk` attached directly (no zip).

### Português

Baseado no HyperGesture 1.0.0 (commit `0922bda` do original).

#### Novidades

- **Circule para pesquisar na alça de navegação.** Toque e segure no meio da borda inferior para abrir o Circule para pesquisar, como ao tocar e pressionar a alça de navegação do sistema. Vem desligado; ative no card Circule para pesquisar.
  - Funciona sem root e sem permissão extra, pedindo ao `VoiceInteractionManagerService` que mostre a sessão do assistente com o argumento `omni.entry_point`. A técnica é a do [MiCTS](https://github.com/parallelcc/MiCTS), de parallelcc, e do [CTSLauncher](https://github.com/chenxiaolong/CTSLauncher), de chenxiaolong.
  - Comporta-se como o toque longo na alça do próprio sistema (como o Launcher3 implementa): usa o tempo de toque longo do sistema, acompanhando **Acessibilidade → Atraso ao tocar e pressionar**; é cancelado quando o dedo passa da tolerância de movimento do sistema; e só vale sobre a alça de 108 dp, então toques longos no resto da borda continuam chegando ao app que está embaixo. Há também a opção de tempo manual.
  - Precisa do Google como App assistente digital. Se falhar, o aviso aparece na tela e no Diagnóstico.
- **Tradução para português do Brasil.** Toda tela e opção do HyperOS citada no app usa o nome exato que o HyperOS 3 mostra em pt-BR. Vale para português de qualquer região.
- **Seletor de idioma** (Android 13+): Automático (português quando o telefone está em português, inglês nos demais casos), Português (Brasil) ou English. Também aparece na opção de idioma por app do sistema.
- Seção de **Créditos** no app, com links para todos os projetos em que esta versão se apoia.

#### Alterações

- Textos longos quebram a linha em vez de espremer chaves e botões.
- "Ver código-fonte" aponta para este fork; o projeto original está nos Créditos.
- Workflow de CI exclusivo do fork, que roda os testes e o lint, gera um APK release assinado e publica um Release no GitHub com o `.apk` direto para download, sem zip.
