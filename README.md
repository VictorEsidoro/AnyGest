# AnyGest

🇧🇷 Português · 🇺🇸 [English](README.en.md)

App de **gestos de navegação para o HyperOS (Xiaomi, Redmi e POCO)** que deixa você usar
**o launcher que quiser** (Nova, Niagara, Lawnchair...) sem perder os gestos — e ainda abre o
**Circule para pesquisar** com toque longo na alça de navegação, igual ao sistema. Funciona
**sem root, sem Shizuku, sem ADB e sem computador**: é um app só.

**[⬇️ Baixar o APK mais recente](https://github.com/VictorEsidoro/AnyGest/releases/latest/download/anygest.apk)**
· [todas as versões](https://github.com/VictorEsidoro/AnyGest/releases) ·
[novidades](CHANGELOG.md)

> **AnyGest**, por **Victor Eduardo ([@victoresidoro](https://github.com/VictorEsidoro))** —
> baseado no [HyperGesture](https://github.com/h3nc4/HyperGesture), de **Henrique Almeida
> ([h3nc4](https://github.com/h3nc4))**. Veja em [Créditos](#créditos) quem fez o quê.
>
> **Já usava o HyperGesture?** O AnyGest é um app novo para o Android (pacote diferente), então
> **não atualiza por cima**: desinstale o HyperGesture uma vez antes de instalar o AnyGest, para
> os gestos não ficarem em dobro. As configurações não são levadas, mas refazer leva poucos
> minutos.

## O problema que ele resolve

O HyperOS amarra a navegação por gestos ao launcher da própria Xiaomi. Se você troca para o
Nova, o Niagara ou o Lawnchair, os gestos de tela cheia param de funcionar e o celular volta
para a **barra de três botões**, sem jeito de religar. O AnyGest devolve os gestos.

## O que o app faz

| Gesto | O que faz |
|---|---|
| Deslizar a partir da **borda esquerda ou direita** | Voltar |
| Deslizar **de baixo para cima** | Tela inicial |
| Deslizar de baixo para cima **e segurar** | Apps recentes |
| Deslizar **para os lados na borda inferior** *(opcional)* | Trocar para o app anterior / próximo |
| **Tocar e segurar no meio da borda inferior** *(opcional)* | **Circule para pesquisar** |

E também:

- **Tudo ajustável**: largura da borda, distância do gesto, tempo de espera e vibração (leve, normal ou forte), com backup das configurações.
- **Em português e inglês**, com seletor de idioma dentro do app.
- **Leve**: cerca de 2,5 MB, sem internet, sem anúncios, sem coletar nada.

## O que o AnyGest adiciona ao HyperGesture

- **Circule para pesquisar com toque longo na alça de navegação**, sem root e sem nenhum
  outro app (antes era preciso combinar o MiCTS com um app de gestos).
- **Comportamento idêntico ao do sistema**: o toque longo usa os mesmos valores que o Android
  usa na alça original — o **Atraso ao tocar e pressionar** que você escolheu em
  Acessibilidade, a mesma tolerância de movimento e a mesma área (só sobre a alça, no centro).
  Toques longos no resto da borda continuam chegando normalmente ao app que está embaixo.
- **Tradução completa para português do Brasil**, com os nomes de telas **exatamente** como
  aparecem no HyperOS 3, para você achar cada opção sem adivinhar.
- **Seletor de idioma**: Automático (português se o telefone estiver em português, inglês nos
  outros casos), Português (Brasil) ou English.
- **Primeiros passos dentro do app**: uma lista em ordem, com cores (vermelho pendente, verde
  feito, amarelo para conferir), que leva a cada tela do sistema e só libera o próximo passo
  quando o anterior está feito.
- **Atalho no Centro de controle**: mostra se os gestos estão funcionando e, se o HyperOS parar
  o serviço com a barra de botões escondida, leva direto à Acessibilidade — sem reiniciar.
- **Segundo atalho no Centro de controle, pra navegação**: se a barra de botões voltar sozinha,
  abre a tela de modo de navegação do HyperOS num toque. Não troca o modo sozinho — isso é
  restrito ao sistema — só poupa a procura.
- **Animação nas bordas** *(opcional, desligada por padrão)*: uma forma que acompanha o dedo e
  mostra que o gesto vai disparar — **Lente**, **Lente com seta** ou um **ponto** discreto,
  claro ou escuro, colado na borda.
- **Deslizar duas vezes para sair de um app deitado**: com a tela em paisagem, o primeiro
  deslize só mostra um aviso e o segundo executa, para um jogo ou vídeo não fechar sem querer.
- **Bordas laterais sob medida**: comprimento e posição (em cima, no centro ou embaixo), para
  o gesto de voltar não brigar com o que o app tem na lateral.
- **Clique extra quando o gesto for executado**, além da vibração de quando ele arma.
- **Pausar 10 min** direto da notificação, com os gestos voltando sozinhos.
- **Copiar log** no Diagnóstico: um toque copia o estado do serviço para colar num relato de
  problema.
- **Créditos** dentro do app e versões publicadas aqui com o `.apk` direto, sem zip.

A lista completa, versão por versão, está no [CHANGELOG.md](CHANGELOG.md).

---

## Como colocar para funcionar (passo a passo para não programadores)

O app não está na Play Store, então você instala o arquivo `.apk` manualmente. São poucos
passos e você só faz uma vez.

### Passo 1 — Baixar e instalar

1. No celular, toque em **[Baixar o APK mais recente](https://github.com/VictorEsidoro/AnyGest/releases/latest/download/anygest.apk)**.
2. Abra o arquivo `anygest.apk` baixado e toque em instalar.

> ✅ **Apareceu uma tela do Play Protect dizendo "Este app parece seguro", com um botão
> Instalar?** Então está tudo certo, é só tocar em **Instalar**: o Play Protect já escaneou o
> APK e liberou. Esse é o caso mais comum.
>
> <img src="docs/images/play-protect-verify.jpg" alt="Google Play Protect: 'Este app parece seguro', com o AnyGest e um botão Instalar" width="280">
>
> ⚠️ **Apareceu só "O app não foi instalado", sem dizer o porquê? Quase certo que é o Play
> Protect.** Na **primeira vez** que um app novo é instalado fora da loja, o Play Protect pode
> barrá-lo e o Android mostra só essa mensagem, sem o aviso de "parece seguro" acima. Não é erro
> do arquivo nem da assinatura, e acontece mesmo com o APK baixado direto do GitHub. O jeito de
> resolver:
>
> 1. Abra a **Play Store**, toque na sua **foto de perfil** → **Play Protect** → engrenagem ⚙️.
> 2. Desligue **Analisar apps com o Play Protect** *(os nomes podem variar um pouco conforme a
>    versão)*.
> 3. Instale o AnyGest.
> 4. **Volte a ligar** o Play Protect.
>
> Depois de instalado, as atualizações do AnyGest não dão esse problema.
>
> **Estava com o HyperGesture instalado?** Desinstale-o antes (Configurações → Apps →
> HyperGesture → Desinstalar). Os dois ligados ao mesmo tempo podem fazer cada gesto disparar duas vezes.
>
> **Mandou o arquivo pelo WhatsApp?** Às vezes o arquivo chega alterado e a instalação falha
> com "O app não foi instalado". Baixe direto pelo link acima ou passe pelo Google Drive.

### Passo 2 — Seguir os Primeiros passos do app

Abra o AnyGest. O card **Primeiros passos**, no topo, mostra o que falta, em ordem, e cada
passo tem um botão que abre a tela certa do sistema:

| Cor | Significa |
|---|---|
| 🔴 Vermelho | Obrigatório e ainda não feito |
| 🟢 Verde | Feito |
| 🟡 Amarelo | O app não consegue conferir sozinho: confira e toque em **Já fiz** |
| ⚪ Cinza | Bloqueado até o passo anterior |

Os passos essenciais, na ordem:

1. **Permitir configurações restritas** — Configurações → Apps → AnyGest →
   **Informações do app** → seção **Configurações avançadas** → ative **Permitir configurações
   restritas**. Sem isso o Android não deixa ligar a Acessibilidade. **Pular este passo é o
   motivo mais comum de o app parecer não fazer nada.** A opção só aparece enquanto ainda não
   foi liberada.
2. **Ligar o AnyGest** — **Acessibilidade** → **AnyGest** → ative **Usar
   AnyGest**.
3. **Economia de bateria: Nenhuma restrição** — em **Informações do app** → **Energia**, na
   seção **Economia de bateria**, escolha **Nenhuma restrição**.
4. **Início automático em segundo plano** — ative para o AnyGest, para os gestos voltarem
   sozinhos depois de reiniciar.

O HyperOS costuma encerrar apps em segundo plano para economizar bateria — e quando isso
acontece com um app de Acessibilidade, a permissão é desligada junto. Os passos 3 e 4 evitam
isso. *(Opcional)* Na tela de apps recentes, segure o card do AnyGest e toque no
**cadeado**, para o "Limpar tudo" não fechá-lo.

Quando tudo estiver verde, o card encolhe para **Tudo pronto**. Se o HyperOS parar o serviço
depois, ele abre de novo sozinho, mostrando o que refazer. Passos concluídos continuam com o
botão para a tela do sistema, e um passo marcado com **Já fiz** pode ser desmarcado.

### Passo 3 — Adicionar o atalho no Centro de controle *(recomendado)*

No card **Atalho no Centro de controle**, toque em **Adicionar ao Centro de controle**.

Por que ele importa: se o HyperOS parar o serviço de gestos com a barra de botões escondida,
você fica sem Voltar e sem Início, e a única saída seria reiniciar o celular. O Centro de
controle continua abrindo ao deslizar do topo da tela, e o atalho mostra se os gestos estão
funcionando. Se estiverem parados, um toque nele abre direto a página do AnyGest em
Acessibilidade para religar.

Se o botão não aparecer ou não fizer nada, edite o Centro de controle e adicione o atalho do
AnyGest manualmente.

Há um segundo atalho opcional, no card **Atalho no Centro de controle (navegação)**: se a
barra de botões voltar sozinha (ver [Problemas comuns](#problemas-comuns)), ele abre a tela de
modo de navegação do HyperOS num toque. Só aparece em aparelhos HyperOS.

### Passo 4 — Ativar o Circule para pesquisar *(opcional)*

1. No app, no card **Circule para pesquisar**, ative **Toque longo na borda inferior =
   Circule para pesquisar**.
2. O Google precisa ser o **App assistente digital**. O botão **Assistivo e voz** do próprio
   card abre a tela certa.
3. Pronto: toque e segure no meio da borda inferior. O celular vibra e o Circule para
   pesquisar abre.

### Passo 5 — Esconder a barra de botões *(opcional)*

O card **Barra de botões** mostra se a barra está escondida e leva até a tela do sistema onde
você pode escolher **Navegação por gestos** e esconder a barra de três botões para ganhar
espaço. Ele só libera depois que o AnyGest estiver ligado: barra escondida sem gestos deixa
você sem como navegar. Com launcher de terceiros, os gestos que funcionam continuam sendo os do
AnyGest — é só uma questão de espaço na tela.

### Passo 6 — Modo ADB *(totalmente opcional — leia antes de mexer)*

**Isto não é necessário para usar o AnyGest.** Os passos de 1 a 5 já dão o app completo: gestos
funcionando, atalho no Centro de controle, tudo. O Modo ADB é um extra avançado para quem
também quer que o app:

- mantenha a barra de botões escondida sozinho, caso o sistema a traga de volta;
- religue os próprios gestos sozinho depois de reiniciar o celular;
- dê um tempo em apps específicos que você escolher, se algum reclamar de ter um serviço de
  acessibilidade ligado — ver o card **Apps em exceção**, que vem **vazio por padrão** e traz
  um aviso próprio sobre os riscos.

Se você não sabe o que é `adb`, `pm grant` ou "depuração USB", pode pular este passo sem perder
nada do uso normal. Só avance se entender o que o comando abaixo faz.

**Como foi testado:** no celular do mantenedor, um Poco F8 Ultra com HyperOS, usando o
[Shizuku](https://shizuku.rikka.app/) (depuração por Wi-Fi) e o aShell como terminal. Deve
funcionar do mesmo jeito pelo `adb shell` de um computador. Não foi testado em outro
fabricante.

1. Nas **Opções do desenvolvedor**, ligue a depuração (Wi-Fi, via Shizuku, ou USB). **Na
   Xiaomi**, ligue também **Depuração USB (Configurações de segurança)**: sem ela o comando
   abaixo é recusado.
2. Rode **uma vez**, no computador (`adb shell`) ou num app como o aShell com o Shizuku:

   ```
   pm grant io.github.victoresidoro.anygest android.permission.WRITE_SECURE_SETTINGS
   ```

   O card **Modo ADB**, no app, mostra e copia esse comando. É a única permissão que o Modo ADB
   concede; o AnyGest não pede, e o comando não dá, nada além disso.
3. Abra o AnyGest: o card passa a **Ativo**. Agora pode desligar a depuração e as Opções do
   desenvolvedor (alguns apps exigem isso). A permissão deve ficar guardada; se o card voltar a
   "Não configurado" depois de reiniciar, rode o comando de novo.
4. Para os apps em exceção funcionarem, conceda também o **Acesso de uso** (o card avisa).

**Comandos extras, também opcionais.** O card **Atalhos por adb** mostra, para copiar, comandos
que fazem pelo adb o que você faria pelas telas do Android: tirar o AnyGest e o seu launcher da
economia de bateria, liberar o acesso de uso e permitir as configurações restritas. **Nenhum é
obrigatório**: cada item mostra o caminho normal pelas telas. O app **não executa** esses
comandos (ele não tem permissão para isso); só os mostra e, ao voltar para ele, confere o que já
foi feito e mostra ✓ ou "Pendente". Ao terminar tudo, aparece a confirmação "Tudo conferido".
As configurações restritas são a única que o app não consegue conferir.

Com o Modo ADB ativo o atalho do Centro de controle vira um **liga/desliga dos gestos**:
desligando, a barra de botões volta na hora; ligando, os gestos e a barra escondida voltam.

Com *Religar os gestos sozinho* ligado, se o serviço for desligado sem ser pelo atalho nem por
uma pausa, o Android avisa o AnyGest na hora (mesmo com o app fechado, sem gastar bateria) e
ele religa os gestos. Por isso, para desligar os gestos de propósito, use o **atalho do Centro
de controle**: desligar na tela de Acessibilidade faz o AnyGest religar sozinho. Se preferir
desligar por lá, desligue antes a chave *Religar os gestos sozinho*.

Para desfazer tudo isso, basta revogar a permissão: `adb shell pm revoke io.github.victoresidoro.anygest android.permission.WRITE_SECURE_SETTINGS`. O app volta a se comportar como nos passos 1–5.

---

## Conhecendo o app

A tela inicial cabe numa tela só: no topo, uma **caixa de busca**; logo abaixo, os **Primeiros passos** (que encolhem para "Tudo pronto" quando acaba); e cinco seções que abrem os cards abaixo.

| Seção | O que tem dentro |
|---|---|
| **Gestos** | Seus gestos, Troca de apps, Circule para pesquisar, Apps em exceção e os ajustes finos |
| **Barra e atalhos** | Barra de botões e os atalhos do Centro de controle |
| **Avisos e app** | Alertas, idioma, AnyGest nos Recentes e Manter os gestos vivos |
| **Modo ADB** | O comando de permissão, as chaves e os atalhos por adb |
| **Diagnóstico e créditos** | O registro do serviço, a versão e quem ajudou |

> 🔎 **Não sabe onde fica uma função?** Digite na busca: ela ignora acentos, aceita várias palavras e entende sinônimos (por exemplo, "nubank" leva a Apps em exceção). Ao tocar num resultado, o app abre a seção certa e destaca o card.

| Card | O que você encontra |
|---|---|
| **Primeiros passos** | O que falta para os gestos funcionarem, em ordem e com cores, e um botão para cada tela do sistema. Encolhe para "Tudo pronto" quando acaba. |
| **Atalho no Centro de controle** | Por que o atalho importa, se ele já foi adicionado e o botão para adicionar. |
| **Barra de botões** | Se a barra está escondida, e o atalho para o Modo de navegação. Só libera com o AnyGest ligado. |
| **Modo ADB** | Mostra o comando de uma vez só que dá ao AnyGest a permissão de se cuidar sozinho, e as chaves para manter a barra escondida e religar os gestos sozinho. |
| **Atalhos por adb** | Comandos opcionais para copiar (bateria, acesso de uso, configurações restritas), cada um com o caminho normal pelas telas, e a conferência do que já foi feito. |
| **Apps em exceção** | A lista de apps, vazia por padrão, em que os gestos pausam enquanto estão abertos. Precisa do Modo ADB e do acesso de uso. Veja o aviso no card antes de adicionar algum app. Cada app da lista tem o botão **Atalho sem gestos**, que põe na tela inicial um ícone que desliga os gestos *antes* de abrir o app (para apps que conferem logo ao abrir). |
| **Troca de apps** | Liga o deslize lateral na borda inferior. Pede o acesso aos **Dados de uso do app**. |
| **Circule para pesquisar** | Liga o toque longo na alça e permite usar um tempo manual em vez do do sistema. |
| **Seus gestos** | Um lembrete do que cada gesto faz. |
| **AnyGest nos Recentes** | Mostra ou esconde o card do AnyGest na tela de Recentes, para ele não ser encerrado sem querer ao limpar os Recentes. Com **Manter os gestos vivos** ligado, o app fica protegido mesmo aparecendo lá. |
| **Manter os gestos vivos** | Opcional, desligado por padrão. Faz o AnyGest rodar como serviço em primeiro plano, que a HyperOS não encerra quando você desliza o card nos Recentes. O Android exige uma notificação para isso: ela é silenciosa e sem ícone na barra de status, e no modo ADB tem os botões Pausar, Pausar 10 min (religa sozinho) e Ligar. Para escondê-la use **Esconder notificação** no card: só ela some e o app continua rodando; desligar *todas* as notificações do AnyGest também funciona, mas apaga junto os avisos de gestos parados. |
| **Idioma do app** | Automático, Português (Brasil) ou English (Android 13 ou mais novo). |
| **Configurações dos gestos** | Larguras, distâncias, tempos e vibração (leve, normal ou forte, com clique extra opcional ao executar), o comprimento e a posição das bordas laterais, a **Animação nas bordas** e o **Deslizar duas vezes para sair de um app deitado**. **Restaurar padrões** volta só estes ajustes, sem mexer no resto do app. Também exporta e importa as configurações num arquivo, para guardar ou levar a outro celular. Fica recolhido para um toque sem querer não mexer em nada. |
| **Diagnóstico** | Detalhes do aparelho, o último erro e o registro do que o serviço fez (pausas, religadas, travas). O botão **Copiar log**, no topo, copia tudo para você colar num relato de problema — nada sai do celular sem você colar. |
| **Créditos** | Quem fez o app e de onde vem cada parte. |
| **O atalho em si** (no Centro de controle) | Fora do app: mostra se os gestos estão ativos e leva à Acessibilidade se não estiverem. Com o Modo ADB, liga e desliga os gestos. |

---

## Privacidade

- **Sem internet**: o app não tem permissão de acesso à rede. Nada sai do seu celular.
- **Acessibilidade usada só para navegar**: o serviço observa toques em faixas finas nas bordas
  da tela. **Não lê** o conteúdo da tela, textos ou o que você digita.
- **Apps em exceção**: só se você configurar o Modo ADB, o serviço passa a receber o aviso de que
  uma janela dos apps da lista abriu — apenas o **nome do app**, nunca o conteúdo. Nenhum outro
  app acorda o serviço.
- **Dados de uso do app** só são pedidos se você ligar a troca de apps ou usar a lista de exceções,
  para saber qual app está na frente.
- **Circule para pesquisar**: ao abrir, quem lê a tela é o **app Google** — exatamente como
  acontece quando você usa o gesto da alça no launcher da Xiaomi. O AnyGest só pede para
  ele abrir.

---

## O que ele não consegue fazer

- **Não liga os gestos nativos do HyperOS.** Isso depende de permissões que só o sistema tem.
  O AnyGest faz os gestos por conta própria.
- **A animação de abrir e fechar apps** (o app "encolhendo" de volta para o ícone) é do sistema
  e só funciona completa com o launcher da Xiaomi. Com outro launcher, a transição é a padrão
  do Android.
- **O Circule para pesquisar depende do Google**: precisa do app Google como assistente digital
  e de o recurso estar liberado para o seu aparelho.

---

## Problemas comuns

| Sintoma | O que fazer |
|---|---|
| "O app não foi instalado" | Primeiro, **desligue o Play Protect só para instalar** (veja o aviso no Passo 1): na primeira instalação ele costuma barrar e a mensagem não diz o motivo. Se veio pelo WhatsApp, baixe de novo pelo link ou pelo Drive. Se já tinha uma versão de **teste (debug)** instalada, desinstale antes — a assinatura é diferente. |
| Cada gesto parece disparar duas vezes | Provavelmente o HyperGesture antigo ainda está instalado e ligado. Desinstale-o: o AnyGest é outro app e não o substitui sozinho. |
| A chave de Acessibilidade não liga | Faltou **Permitir configurações restritas** (primeiro item dos Primeiros passos). |
| Os gestos param sozinhos / a Acessibilidade desliga | Confira os itens de Economia de bateria, Início automático e Travar nos Recentes nos Primeiros passos. Se aparecer "serviço com mau funcionamento", desligue e ligue de novo o AnyGest em Acessibilidade. |
| Os gestos param por um instante e, no modo ADB, a barra de botões continua escondida | Provavelmente você **deslizou o card do AnyGest para cima nos Recentes**, o que encerra o app. Depois disso nada do app consegue rodar, e o Android pode não religar o serviço por conta própria. Evite deslizar esse card, esconda o AnyGest dos Recentes pelo card **AnyGest nos Recentes**, ou ligue o card **Manter os gestos vivos**, que impede o encerramento. Se os gestos não voltarem, abra o app ou puxe o painel do tile: com o modo ADB, a barra volta e os gestos são religados. O Diagnóstico mostra no registro o que aconteceu. |
| Por alguns segundos, nenhuma borda responde ao deslize (às vezes vendo vídeo ou rolando uma página) | Intermitente e difícil de reproduzir. A **4.4.2** e a **4.4.3** tentam resolver: o suspeito é um dedo ou a palma apoiados numa borda (a 4.4.3 cobre também o meio da borda de baixo, onde fica a alça), e agora esse toque devolve as outras bordas em meio segundo. É uma hipótese ainda sem confirmação. Se acontecer de novo, abra o **Diagnóstico**, toque em **Copiar log** e mande o texto no relato: as linhas `resting touch` e `stuck:` dizem se a hipótese estava certa. |
| Quero ser avisado quando os gestos pararem ou a barra voltar | Ative o card **Alertas** no app (vem desligado). O Android 13+ pede a permissão de notificações na hora. O aviso só leva você à tela que resolve; religar de verdade continua sendo um toque seu. |
| Um app fecha dizendo que há um serviço de acessibilidade | Configure o **Modo ADB** (Passo 6) e adicione o app na lista de **Apps em exceção**: o AnyGest se desliga enquanto ele está aberto, a barra de botões aparece para você navegar, e tudo volta quando você sai. É experimental e contorna de propósito a checagem desse app; leia o aviso no card e os termos de uso do app antes de usar. |
| Os gestos pararam e a barra de botões está escondida | Deslize do topo para abrir o Centro de controle e toque no atalho do AnyGest: ele abre a Acessibilidade para religar. Com o **Modo ADB** e os **avisos** ligados, a notificação de gestos parados traz o botão **Ligar de novo**, que religa direto. |
| A barra de botões voltou sozinha, mas os gestos continuam ligados | O HyperOS mudou o modo de navegação por conta própria (normal com launchers de terceiros). Com o **Modo ADB** e *Manter a barra de botões escondida* ligados, o AnyGest põe os gestos de volta sozinho (para trocar o modo à mão, desligue essa chave antes). Sem o Modo ADB, toque no segundo atalho do Centro de controle (navegação) pra ir direto à tela e escolher Navegação por gestos de novo. |
| O Circule para pesquisar não abre | Confira se o Google é o **App assistente digital** (em **Assistivo e voz**). O motivo do erro aparece em **Diagnóstico → Última falha**. |
| Toque longo na borda abre o Circule para pesquisar sem querer | Ele só vale no centro, sobre a alça. Se ainda atrapalhar, desligue **Usar o Atraso ao tocar e pressionar do sistema** e aumente o tempo manual. |
| Toques perto da borda de baixo parecem um pouco lentos | É esperado: o app precisa "segurar" cada toque na borda para ver se vira gesto. Diminuir a **Largura da área de ativação** reduz a área afetada. |
| Um app deitado (jogo, vídeo) fecha com um deslize sem querer | Ligue **Deslizar duas vezes para sair de um app deitado** em **Configurações dos gestos**: em paisagem, o primeiro deslize só avisa. |
| Um gesto dispara sem querer ou não dispara | Ajuste a distância do deslize daquela borda em **Configurações dos gestos**. |

---

## Créditos

- **Victor Eduardo ([@victoresidoro](https://github.com/VictorEsidoro))** — idealizou e conduziu
  o AnyGest, baseado no HyperGesture, e reformulou o app:
  - o Circule para pesquisar com toque longo na alça de navegação, sem root e sem outro app;
  - o ajuste aos valores do próprio sistema (Atraso ao tocar e pressionar, tolerância de
    movimento e área da alça) para uma navegação tão fluida quanto a original;
  - uma vibração só por gesto;
  - um serviço mais leve na bateria, que só acorda quando você toca na borda;
  - a lista de Primeiros passos, em ordem e com cores, que guia toda a configuração;
  - o atalho no Centro de controle, para religar os gestos sem reiniciar o celular;
  - a proteção que só deixa esconder a barra de botões com os gestos ligados;
  - a tradução para português do Brasil com os nomes reais das telas do HyperOS, e o seletor
    de idioma;
  - o nome, o pacote e o ícone próprios do AnyGest;
  - as versões publicadas com o APK direto, o changelog e a documentação.
- **[HyperGesture](https://github.com/h3nc4/HyperGesture)**, de **Henrique Almeida
  ([h3nc4](https://github.com/h3nc4))** — criou o app em que o AnyGest se baseia: os gestos, a
  captura de toques nas bordas, a troca de apps, as telas e toda a base sobre a qual ele foi
  construído. Depois do fork, contribuiu direto para o AnyGest:
  - o cancelamento do Voltar revertido — trazer o dedo de volta para a borda antes de soltar
    cancela o gesto, em vez de voltar, e empurrar de novo o rearma;
  - a correção do atalho do Centro de controle que, com os gestos desligados, podia não fazer
    nada ao ser tocado em vez de abrir a Acessibilidade.

  Duas funções do AnyGest partem de ideias do HyperGesture, adaptadas aqui:
  - liberação das faixas presas: baseada no commit
    [`209e504`](https://github.com/h3nc4/HyperGesture/commit/209e504) (#124);
  - manter a navegação por gestos no modo ADB: baseada no commit
    [`81c1ad1`](https://github.com/h3nc4/HyperGesture/commit/81c1ad1) (#127).
- **[MiCTS](https://github.com/parallelcc/MiCTS)**, de **parallelcc**, e
  **[CTSLauncher](https://github.com/chenxiaolong/CTSLauncher)**, de **chenxiaolong** — mostraram
  como abrir o Circule para pesquisar **sem root**, conversando direto com o serviço de
  assistente do Android. A técnica usada aqui é a deles.
- **[Material Symbols](https://fonts.google.com/icons)**, do Google (licença Apache 2.0) — os ícones
  de traço fino dos cards do app.

Os três projetos são software livre sob a licença **GPL-3.0**, e o AnyGest também.

---

## Para desenvolvedores

Projeto Android em **Kotlin + Jetpack Compose**, com o reconhecimento de gestos isolado em
código puro (sem tipos do Android) para ser testado na JVM. O passo a passo de build, testes e
depuração no aparelho está em [`docs/development.md`](docs/development.md), e o que o HyperOS
permite ou não sobre a barra de navegação está em
[`docs/hyperos-navigation.md`](docs/hyperos-navigation.md), e a causa da animação errada dos Recentes
com launcher de terceiros, encontrada por Victor Eduardo (@victoresidoro), está em
[`docs/hyperos-recents.md`](docs/hyperos-recents.md).

No AnyGest, o workflow [`fork-apk.yaml`](.github/workflows/fork-apk.yaml) roda os testes e o
lint, gera o APK release assinado e publica um Release com o `.apk` sempre que o `versionName`
muda. Branches `dev/...` passam pelos mesmos testes e geram o APK para baixar em Actions, sem publicar release. A assinatura usa os segredos `ANDROID_KEYSTORE_B64` e `KEYSTORE_PASSWORD`, os mesmos
nomes do projeto original.

---

## Licença

O AnyGest é software livre, baseado no HyperGesture: você pode redistribuí-lo e/ou
modificá-lo sob os termos da
**GNU General Public License**, versão 3 ou (a seu critério) qualquer versão posterior, como
publicada pela Free Software Foundation. É distribuído **sem nenhuma garantia**. Veja o texto
completo em [LICENSE](LICENSE).

Copyright (C) 2026 Victor Eduardo (@victoresidoro) — AnyGest.
Copyright (C) 2026 Henrique Almeida &lt;me@h3nc4.com&gt; — HyperGesture, o código original.
