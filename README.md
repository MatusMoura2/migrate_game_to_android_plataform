# BROTHERS --- Game Design Document

> **Versão:** 1.1\
> **Plataforma principal:** Android\
> **Engine:** Android Canvas (SurfaceView)\
> **Linguagem:** Kotlin\
> **Gênero:** Ação / Plataforma / Shooter 2D\
> **Estilo visual:** Pixel Art\
> **Estrutura:** 60 fases, divididas em 4 estágios de 15 fases\
> **Chefões:** 12 no total --- 2 intermediários + 1 principal por
> estágio

------------------------------------------------------------------------

# 1. Visão do Projeto

**Brothers** é um jogo 2D de ação, plataforma e combate desenvolvido
inicialmente para Android com **Kotlin + Android Canvas**.

O jogador controla dois irmãos, Don e Luu, que atravessam juntos diferentes mundos,
ruínas, laboratórios, colônias e dimensões corrompidas enquanto enfrentam
criaturas, máquinas, monstros e chefões.

O grande diferencial do jogo é que os protagonistas **não funcionam como
personagens tradicionais**.

Don e Luu podem ser atingidos, sofrer situações absurdas e reagir
diretamente ao jogador. Eles podem olhar para a câmera, reclamar, provocar
o jogador e, conforme a história avança, perceber cada vez mais que
existe alguém controlando suas ações.

A quebra da quarta parede começa como humor e evolui até se tornar parte
da narrativa.

------------------------------------------------------------------------

# 2. Pilares do Jogo

## 2.1 Ação simples

O jogador deve entender rapidamente:

-   andar;
-   pular;
-   atacar;
-   explorar;
-   evitar obstáculos;
-   derrotar inimigos.

## 2.2 Pixel Art simples

Os personagens devem ser construídos para serem fáceis de produzir e
animar.

Priorizar:

-   silhuetas fortes;
-   poucos frames;
-   poucos detalhes;
-   paleta limitada;
-   animações curtas;
-   sprites pequenos;
-   inimigos reconhecíveis pela forma.

## 2.3 Inimigos memoráveis

A maioria dos inimigos será baseada em:

-   insetos;
-   criaturas clássicas de RPG;
-   monstros clássicos;
-   criaturas simples;
-   seres alienígenas;
-   máquinas;
-   versões corrompidas dos próprios inimigos.

## 2.4 Humor e quarta parede

O personagem deve parecer consciente de que está dentro de um jogo.

## 2.5 Progressão

Cada estágio deve introduzir novas combinações de inimigos, obstáculos e
mecânicas.

------------------------------------------------------------------------

# 3. Estrutura Geral

``` text
BROTHERS
│
├── ESTÁGIO 1 — DESCOBERTA
│   ├── Fases 01–15
│   ├── 2 Chefões Intermediários
│   └── 1 Chefão Principal
│
├── ESTÁGIO 2 — INVASÃO
│   ├── Fases 16–30
│   ├── 2 Chefões Intermediários
│   └── 1 Chefão Principal
│
├── ESTÁGIO 3 — COLAPSO
│   ├── Fases 31–45
│   ├── 2 Chefões Intermediários
│   └── 1 Chefão Principal
│
└── ESTÁGIO 4 — RUPTURA
    ├── Fases 46–60
    ├── 2 Chefões Intermediários
    └── 1 Chefão Principal
```

Total:

-   **60 fases**
-   **4 estágios**
-   **12 chefões**
-   **8 chefões intermediários**
-   **4 chefões principais**

------------------------------------------------------------------------

# 4. Os Protagonistas

Brothers possui **dois protagonistas jogáveis: Don e Luu**, dois irmãos que atravessam juntos um mundo de fantasia cheio de criaturas, ruínas, insetos e ameaças sobrenaturais.

A relação entre os dois é uma das principais mecânicas do jogo.

---

## 4.1 Don

Don é o irmão mais velho e o personagem mais voltado para combate.

### Perfil

- Guerreiro;
- corajoso;
- impulsivo;
- protetor da irmã;
- especializado em combate direto;
- utiliza armas de fogo.

### Função no gameplay

Don é o personagem ofensivo.

Ele possui maior capacidade de:

- causar dano;
- enfrentar inimigos resistentes;
- abrir caminho;
- atacar à distância;
- proteger Luu.

### Armas

Don utiliza armas de fogo adaptadas ao universo fantástico.

Exemplos:

- pistola;
- escopeta;
- rifle;
- arma de energia;
- armas especiais encontradas durante a aventura.

As armas podem possuir diferentes características:

- dano;
- alcance;
- velocidade;
- quantidade de munição;
- cadência;
- efeitos especiais.

---

## 4.2 Luu

Luu é a irmã mais nova e possui um estilo de jogo mais cuidadoso.

Ela é menos focada em combate e possui habilidades relacionadas a **coleta, suporte e recuperação de vida**.

### Perfil

- cuidadosa;
- observadora;
- inteligente;
- curiosa;
- mais cautelosa que Don;
- possui habilidades de suporte.

### Função no gameplay

Luu é responsável principalmente por:

- coletar itens;
- encontrar recursos;
- recuperar vida;
- acessar locais menores;
- ajudar Don durante a exploração.

Ela pode encontrar itens escondidos que Don não consegue perceber facilmente.

---

# 4.3 Sistema de Dupla

O jogador controla Don e Luu como uma equipe.

A ideia não é simplesmente possuir dois personagens independentes.

Os dois devem **cooperar para superar os desafios**.

```text
                 DON + LUU
                    │
          ┌─────────┴─────────┐
          │                   │
         DON                 LUU
          │                   │
       Combate             Suporte
       Armas               Coleta
       Proteção            Cura
       Força               Exploração
```

---

# 4.4 Troca de Personagem

O jogador poderá alternar entre Don e Luu.

Isso permite resolver situações diferentes.

Exemplo:

```text
DON enfrenta inimigos
        ↓
Luu encontra uma passagem
        ↓
Jogador troca para Luu
        ↓
Luu coleta o item
        ↓
Volta para Don
        ↓
Continua o combate
```

A troca deve ser rápida e fazer parte do gameplay.

---

# 4.5 Comando "Fique Aqui"

Uma das mecânicas principais da dupla será o comando para Don pedir que Luu permaneça em determinado local.

Don poderá dizer algo como:

> "Luu, fique aqui."

Luu permanecerá naquele ponto até receber outro comando.

Isso permite criar puzzles e situações de cooperação.

### Exemplo

```text
DON ────────────────→ PORTA
 │
 │
 LUU
```

Don pode ordenar:

```text
"Fique aqui."
```

Luu permanece no local.

Don então pode:

- atravessar uma área;
- ativar uma alavanca;
- enfrentar inimigos;
- entrar em outra sala.

Quando necessário:

```text
DON:
"Luu, vem!"
```

Luu deixa sua posição e segue Don novamente.

---

# 4.6 Sistema de Chamada

Depois de deixar Luu em determinado ponto, Don poderá chamá-la.

Ao receber o comando:

```text
DON
 ↓
CHAMAR LUU
 ↓
Luu abandona a posição
 ↓
Luu procura o caminho
 ↓
Luu reencontra Don
```

A IA deve tentar encontrar o caminho automaticamente.

Isso evita exigir que o jogador controle manualmente cada movimento da personagem.

---

# 4.7 Comportamento da Luu

Quando estiver seguindo Don, Luu deverá tentar permanecer próxima, mas sem bloquear o caminho.

Ela pode:

- seguir Don;
- parar diante de obstáculos;
- evitar inimigos;
- procurar caminhos alternativos;
- coletar itens próximos;
- recuperar vida;
- esperar Don quando necessário.

A prioridade da IA pode ser:

```text
1. Sobreviver
2. Seguir Don
3. Coletar recursos
4. Ajudar Don
```

---

# 4.8 Cooperação Obrigatória

Algumas fases devem exigir a utilização dos dois irmãos.

Exemplos:

### Exemplo 1 — Alavanca

Luu permanece sobre uma plataforma enquanto Don atravessa uma porta.

### Exemplo 2 — Isca

Don chama a atenção de um monstro enquanto Luu passa por outro caminho.

### Exemplo 3 — Cura

Don enfrenta um grupo de inimigos enquanto Luu procura uma planta ou item de cura.

### Exemplo 4 — Exploração

Luu entra em uma passagem pequena e ativa um mecanismo que abre o caminho para Don.

### Exemplo 5 — Proteção

Don precisa proteger Luu enquanto ela realiza uma ação.

---

# 4.9 Personalidade dos Irmãos

A relação entre Don e Luu deve aparecer durante toda a aventura.

Eles podem conversar durante:

- início das fases;
- descoberta de áreas;
- encontros com chefões;
- momentos de perigo;
- situações engraçadas;
- Game Over;
- quebra da quarta parede.

Don pode ser mais impulsivo:

> "Eu cuido disso."

Luu pode responder:

> "Você sempre diz isso."

Essa dinâmica ajuda a transformar os dois em personagens, e não apenas em avatares controláveis.

---

# 4.10 Evolução da Relação

A relação entre os irmãos também deve evoluir.

### Estágio 1 — Descoberta

Os dois ainda estão entendendo o mundo.

### Estágio 2 — Invasão

Eles começam a depender mais um do outro.

### Estágio 3 — Colapso

As situações ficam perigosas e a cooperação se torna essencial.

### Estágio 4 — Ruptura

Os dois começam a perceber que existe algo estranho por trás daquele mundo.

A quarta parede pode envolver **os dois irmãos**, e não apenas um personagem.

# 5. Sistema de Game Over

O Game Over também faz parte da identidade do jogo.

Não utilizar apenas uma tela tradicional.

Possibilidades:

-   Don e Luu sentados no chão;
-   Don olhando para a câmera;
-   Don reclamando;
-   Don apontando para o jogador;
-   tela propositalmente quebrada;
-   menu que parece não funcionar;
-   botão "Tentar novamente" que muda de posição;
-   personagem recusando o Game Over.

Em fases avançadas, o Game Over pode se tornar parte da história.

------------------------------------------------------------------------

# 6. Controles Android

O layout mobile será dividido em duas regiões.

``` text
┌──────────────────────────────────────────┐
│                                          │
│                MUNDO                     │
│                                          │
│                                          │
│                                          │
│                                          │
│   JOYSTICK                  BOTÕES       │
│      ◯                     ○   ○         │
│    ◯ ● ◯                    ○           │
│      ◯                                  │
└──────────────────────────────────────────┘
```

## Joystick

Localizado no canto inferior esquerdo.

Funções:

-   esquerda;
-   direita;
-   cima;
-   baixo;
-   movimentação analógica.

## Botões

Localizados no canto inferior direito.

Sugestão:

-   **A:** pulo;
-   **B:** ataque;
-   **X:** habilidade;
-   **Y:** ação/interação.

O layout deve ser configurável futuramente.

------------------------------------------------------------------------

# 7. Estágios

# ESTÁGIO 1 --- DESCOBERTA

## Tema

O primeiro estágio apresenta o universo do jogo.

Ambientes:

-   floresta;
-   cavernas;
-   ruínas;
-   pequenas colônias;
-   laboratório abandonado.

A dificuldade é baixa e as primeiras fases funcionam como tutorial
orgânico.

## Fases

  Fase   Nome                  Objetivo principal
  ------ --------------------- ------------------------
  01     Primeiro Contato      Aprender movimentação
  02     Caminho Perdido       Primeiro combate
  03     Ruínas                Introduzir obstáculos
  04     A Colônia             Grupos de inimigos
  05     Emboscada             Ataques surpresa
  06     A Caverna             Exploração
  07     Escuridão             Visibilidade limitada
  08     O Laboratório         Elementos tecnológicos
  09     Experimento           Novo inimigo
  10     Fuga                  Fase de velocidade
  11     Zona Hostil           Combates maiores
  12     Sobrevivência         Combinação de inimigos
  13     Preparação            Pré-chefe
  14     O Guardião            Chefão intermediário
  15     O Primeiro Encontro   Chefão principal

## Chefão intermediário 1

### Guardião da Colônia

Um monstro grande parecido com um inseto blindado.

Características:

-   corpo de besouro;
-   duas pinças;
-   carapaça;
-   ataque de investida;
-   ataque subterrâneo;
-   poucos frames de animação.

## Chefão intermediário 2

### Aberração Experimental

Uma criatura criada no laboratório.

Visual:

-   corpo gelatinoso;
-   um olho;
-   pequenos braços;
-   boca grande.

Ataques:

-   salto;
-   projétil;
-   divisão em criaturas menores.

## Chefão principal

### Rainha da Colônia

Uma criatura insetoide enorme.

Ataques:

-   invocar insetos;
-   lançar ovos;
-   ataque de ferrão;
-   investida;
-   chamada de drones.

------------------------------------------------------------------------

# ESTÁGIO 2 --- INVASÃO

## Tema

A ameaça cresce.

O jogador passa por:

-   cidade abandonada;
-   fábricas;
-   bases militares;
-   laboratórios;
-   instalações alienígenas.

## Fases

  Fase   Nome
  ------ ------------------------
  16     Cidade Morta
  17     Ruas Vazias
  18     Zona de Quarentena
  19     Fábrica
  20     Linha de Produção
  21     Base Militar
  22     Ataque Aéreo
  23     Instalação Secreta
  24     Laboratório Alienígena
  25     Experimentos
  26     Contenção
  27     Fuga da Base
  28     Invasão
  29     O General
  30     O Coração da Base

## Chefão intermediário 1

### General Alienígena

Um inimigo humanoide clássico de RPG, porém alienígena.

Visual:

-   armadura;
-   capa;
-   espada ou lança;
-   olhos brilhantes.

## Chefão intermediário 2

### Máquina de Guerra

Uma máquina simples de pixel art.

Formato:

-   corpo quadrado;
-   duas pernas;
-   dois canhões.

Ataques:

-   tiro;
-   míssil;
-   laser;
-   pisão.

## Chefão principal

### Comandante Alienígena

Um alienígena militar gigante.

Possui:

-   armadura;
-   arma de energia;
-   escudo;
-   ataques de área.

------------------------------------------------------------------------

# ESTÁGIO 3 --- COLAPSO

## Tema

A realidade começa a quebrar.

Os cenários ficam cada vez mais estranhos.

Elementos de gameplay podem começar a sofrer alterações.

Ambientes:

-   dimensões alienígenas;
-   mundos invertidos;
-   áreas corrompidas;
-   mapas impossíveis;
-   regiões fora do mapa.

## Fases

  Fase   Nome
  ------ --------------------
  31     Depois da Explosão
  32     Mundo Partido
  33     Gravidade
  34     Dimensão Vermelha
  35     Dimensão Azul
  36     Labirinto
  37     Mundo Invertido
  38     A Falha
  39     Glitch
  40     Fora do Mapa
  41     O Lugar Errado
  42     Sem Saída
  43     Aquele que Observa
  44     O Observador
  45     O Colapso

## Chefão intermediário 1

### O Observador

Uma criatura simples com:

-   um olho gigante;
-   pequenos tentáculos;
-   corpo flutuante.

Ele não precisa atacar diretamente o tempo todo.

Pode alterar:

-   câmera;
-   posição de plataformas;
-   gravidade;
-   inimigos.

## Chefão intermediário 2

### O Deformado

Uma versão corrompida de um inimigo conhecido.

A ideia é que o jogador reconheça o inimigo original.

Porém:

-   tamanho exagerado;
-   sprites distorcidos;
-   animação quebrada;
-   ataques inesperados.

## Chefão principal

### Entidade do Colapso

Uma massa de criaturas e partes de inimigos.

Durante a batalha, ela pode mudar de forma.

------------------------------------------------------------------------

# ESTÁGIO 4 --- RUPTURA

## Tema

A quarta parede começa a desaparecer completamente.

Ambientes:

-   menus;
-   arquivos;
-   telas;
-   áreas corrompidas;
-   versões quebradas das fases anteriores;
-   espaço fora do mapa.

## Fases

  Fase   Nome
  ------ -----------------------------
  46     Sistema Corrompido
  47     Arquivos
  48     Memória
  49     Fase Perdida
  50     O Menu
  51     Tela Quebrada
  52     Sem Texturas
  53     O Desenvolvedor
  54     O Jogador
  55     Não Olhe Para Trás
  56     A Última Fase
  57     Reiniciando...
  58     Você Não Deveria Estar Aqui
  59     Última Tentativa
  60     Fim?

## Chefão intermediário 1

### O Desenvolvedor

Uma entidade que aparentemente controla o jogo.

Pode:

-   apagar plataformas;
-   criar inimigos;
-   alterar a velocidade;
-   pausar o cenário;
-   trocar elementos da fase.

## Chefão intermediário 2

### O Jogador

Uma representação abstrata de quem controla o personagem.

Pode repetir ações que o jogador executou anteriormente.

## Chefão principal

### O Sistema

O confronto final.

O cenário, os inimigos, os menus e as regras do jogo começam a se
misturar.

------------------------------------------------------------------------

# 8. Biblioteca de Inimigos

Os inimigos devem ser fáceis de desenhar em pixel art.

A regra visual é:

> **Uma boa silhueta deve permitir reconhecer o inimigo mesmo quando o
> sprite estiver pequeno.**

A maior parte dos inimigos pode utilizar entre **8×8 e 32×32 pixels**,
dependendo da importância.

------------------------------------------------------------------------

# 9. Inimigos --- Insetos

## 9.1 Formiga

Inimigo básico.

Comportamento:

-   anda em linha;
-   persegue o jogador;
-   aparece em grupos.

Variações:

-   formiga vermelha;
-   formiga blindada;
-   formiga gigante.

------------------------------------------------------------------------

## 9.2 Besouro

Inimigo resistente.

Comportamento:

-   anda lentamente;
-   possui carapaça;
-   pode ficar invulnerável enquanto enrolado.

Ataque:

-   investida.

------------------------------------------------------------------------

## 9.3 Aranha

Pode ficar no teto.

Ataques:

-   descer por uma teia;
-   saltar;
-   lançar pequenas aranhas.

Visual extremamente simples:

``` text
  \ | /
 -- ● --
  / | \
```

------------------------------------------------------------------------

## 9.4 Mosquito

Inimigo voador.

Comportamento:

-   aproxima-se rapidamente;
-   recua;
-   volta para atacar.

Pode ser fraco individualmente, mas perigoso em grupos.

------------------------------------------------------------------------

## 9.5 Vespa

Inimigo aéreo agressivo.

Ataque:

-   investida diagonal.

Pode criar pequenos padrões de movimento.

------------------------------------------------------------------------

## 9.6 Barata

Inimigo rápido.

Quando atingida:

-   pode continuar correndo;
-   pode mudar de direção;
-   pode fingir estar morta.

Excelente para humor.

------------------------------------------------------------------------

## 9.7 Escorpião

Inimigo terrestre.

Ataques:

-   golpe com a cauda;
-   pequena rajada de veneno.

------------------------------------------------------------------------

## 9.8 Louva-a-deus

Inimigo melee.

Ataque:

-   golpe rápido com as patas.

Pode possuir uma animação de preparação fácil de identificar.

------------------------------------------------------------------------

## 9.9 Centopeia

A centopeia pode funcionar como um inimigo segmentado.

Cada segmento possui pouca vida.

O jogador precisa atacar a cabeça ou destruir os segmentos.

------------------------------------------------------------------------

## 9.10 Minhoca

Sai do chão.

Comportamento:

``` text
SUBTERRÂNEO
    ↓
APARECE
    ↓
ATAQUE
    ↓
DESAPARECE
```

------------------------------------------------------------------------

# 10. Inimigos --- RPG Clássico

## 10.1 Slime

Um dos inimigos mais simples.

Formato:

-   corpo redondo;
-   olhos;
-   pequena boca.

Variações:

-   verde;
-   vermelho;
-   azul;
-   venenoso;
-   elétrico.

------------------------------------------------------------------------

## 10.2 Goblin

Humanoide pequeno.

Ataque:

-   espada;
-   lança;
-   arco.

Pode fugir quando estiver com pouca vida.

------------------------------------------------------------------------

## 10.3 Esqueleto

Clássico inimigo de RPG.

Ataques:

-   espada;
-   osso;
-   arremesso de crânio.

Mecânica interessante:

> Quando derrotado, seus ossos permanecem no cenário por alguns
> segundos.

------------------------------------------------------------------------

## 10.4 Morcego

Inimigo voador clássico.

Comportamento:

-   fica parado;
-   detecta o jogador;
-   mergulha.

------------------------------------------------------------------------

## 10.5 Zumbi

Lento, mas resistente.

Pode surgir em grupos.

------------------------------------------------------------------------

## 10.6 Fantasma

Flutua e atravessa algumas paredes.

Pode alternar entre:

-   visível;
-   invisível.

------------------------------------------------------------------------

## 10.7 Mimic

Baú que parece um objeto do cenário.

Quando o jogador se aproxima:

``` text
BAÚ
 ↓
ABRE
 ↓
DENTES
 ↓
ATAQUE
```

Excelente inimigo surpresa.

------------------------------------------------------------------------

## 10.8 Cavaleiro

Inimigo mais resistente.

Ataques:

-   espada;
-   escudo;
-   investida.

------------------------------------------------------------------------

# 11. Monstros Clássicos

## 11.1 Golem

Corpo formado por pedras.

Características:

-   lento;
-   resistente;
-   ataque corpo a corpo.

------------------------------------------------------------------------

## 11.2 Troll

Criatura grande e simples.

Ataques:

-   pancada;
-   salto;
-   arremesso de pedra.

------------------------------------------------------------------------

## 11.3 Ogro

Parecido com o Troll, mas mais agressivo.

Pode utilizar um grande porrete.

------------------------------------------------------------------------

## 11.4 Ciclope

Um olho gigante.

Ataques:

-   golpe;
-   laser;
-   arremesso.

Visual fácil de reconhecer.

------------------------------------------------------------------------

## 11.5 Dragão pequeno

Pode aparecer inicialmente como inimigo comum.

Ataques:

-   fogo;
-   voo;
-   investida.

Versões maiores podem virar chefões.

------------------------------------------------------------------------

## 11.6 Hidra

Criatura com várias cabeças.

Cada cabeça pode possuir comportamento diferente.

------------------------------------------------------------------------

## 11.7 Vampiro

Humanoide com:

-   capa;
-   olhos;
-   presas.

Pode se transformar em morcegos.

------------------------------------------------------------------------

## 11.8 Lobisomem

Inimigo rápido.

Pode possuir duas fases:

-   humano;
-   transformação.

------------------------------------------------------------------------

# 12. Inimigos Alienígenas

Para não transformar todos os inimigos em criaturas terrestres, alguns
inimigos terão aparência alienígena.

## Drone

Pequeno inimigo voador.

## Larva Alienígena

Mistura de inseto e criatura alienígena.

## Soldado Alienígena

Humanoide simples com arma.

## Parasita

Pode entrar em outros inimigos e alterar seu comportamento.

## Mutante

Combinação de duas criaturas.

Exemplo:

``` text
ARANHA + ALIEN
```

ou

``` text
SLIME + INSETO
```

------------------------------------------------------------------------

# 13. Sistema de Variações

Uma grande quantidade de inimigos pode ser criada reutilizando a mesma
base.

Exemplo:

``` text
SLIME
├── Slime Verde
├── Slime Vermelho
├── Slime Azul
├── Slime Venenoso
└── Slime Corrompido
```

O mesmo princípio vale para:

``` text
Goblin
├── Goblin Guerreiro
├── Goblin Arqueiro
├── Goblin Lanceiro
└── Goblin Corrompido
```

Isso reduz o custo de produção de pixel art.

------------------------------------------------------------------------

# 14. Classes de Inimigos

Para facilitar o desenvolvimento, os inimigos podem ser classificados
em:

  Classe     Função
  ---------- ----------------------
  Basic      Inimigo simples
  Fast       Inimigo rápido
  Tank       Inimigo resistente
  Flying     Inimigo voador
  Ranged     Ataque à distância
  Melee      Combate próximo
  Swarm      Ataque em grupo
  Ambush     Ataque surpresa
  Support    Dá suporte a outros
  Elite      Versão poderosa
  MiniBoss   Chefão intermediário
  Boss       Chefão

------------------------------------------------------------------------

# 15. Combinação de Inimigos

A dificuldade deve vir principalmente da combinação.

Exemplo:

``` text
FASE FÁCIL

2 Slimes
```

Depois:

``` text
2 Slimes
+
1 Goblin
```

Depois:

``` text
2 Slimes
+
1 Goblin
+
1 Mosquito
```

Depois:

``` text
1 Cavaleiro
+
2 Morcegos
+
3 Mosquitos
```

O jogador precisa aprender a priorizar ameaças.

------------------------------------------------------------------------

# 16. Pixel Art

## Diretrizes

Priorizar sprites simples.

### Inimigo básico

-   8×8;
-   16×16;
-   24×24.

### Inimigo médio

-   24×24;
-   32×32.

### Chefão

-   48×48;
-   64×64;
-   96×96 ou maior.

Não é necessário desenhar personagens extremamente detalhados.

------------------------------------------------------------------------

# 17. Animações

Os inimigos básicos podem utilizar poucas animações.

Exemplo:

``` text
IDLE
  ↓
MOVE 1
MOVE 2
  ↓
ATTACK
  ↓
HIT
  ↓
DEATH
```

Quantidade sugerida:

-   Idle: 1--2 frames;
-   Walk: 2--4 frames;
-   Attack: 2--5 frames;
-   Hit: 1--2 frames;
-   Death: 2--5 frames.

Isso mantém o projeto viável para uma única pessoa ou uma equipe
pequena.

------------------------------------------------------------------------

# 18. Sistema de Fases

Cada fase deve ser composta por blocos reutilizáveis.

``` text
FASE
│
├── Entrada
├── Exploração
├── Combate
├── Obstáculo
├── Combate
├── Checkpoint
├── Desafio
├── Mini-evento
└── Saída
```

Algumas fases podem quebrar essa estrutura para criar surpresa.

------------------------------------------------------------------------

# 19. Obstáculos

Obstáculos simples de pixel art:

-   espinhos;
-   buracos;
-   plataformas móveis;
-   plataformas que desaparecem;
-   lava;
-   água;
-   fogo;
-   serras;
-   lasers;
-   paredes destrutíveis;
-   plataformas falsas;
-   inimigos escondidos.

------------------------------------------------------------------------

# 20. Sistema de Progressão dos Estágios

## Estágio 1

Introduzir:

-   movimento;
-   ataque;
-   pulo;
-   inimigos básicos;
-   obstáculos básicos.

## Estágio 2

Introduzir:

-   inimigos combinados;
-   inimigos à distância;
-   máquinas;
-   áreas verticais;
-   fases de fuga.

## Estágio 3

Introduzir:

-   gravidade;
-   alterações de câmera;
-   mapas distorcidos;
-   inimigos corrompidos;
-   mecânicas inesperadas.

## Estágio 4

Introduzir:

-   quebra da quarta parede;
-   alterações de interface;
-   falsas telas;
-   mudanças de regras;
-   inimigos que parecem conhecer o jogador.

------------------------------------------------------------------------

# 21. Sistema de Chefões

Cada chefão deve possuir:

1.  Introdução;
2.  Arena;
3.  Padrão de ataque;
4.  Fase 2;
5.  Enrage ou ataque final;
6.  Derrota;
7.  Cena pós-batalha.

Estrutura:

``` text
CHEFÃO
│
├── Fase 1
│   └── Ataques básicos
│
├── Fase 2
│   └── Novos ataques
│
└── Fase 3
    └── Ataque especial
```

------------------------------------------------------------------------

# 22. Quarta Parede --- Progressão

## Estágio 1

Os irmãos apenas reagem.

## Estágio 2

Don começa a olhar para a câmera.

## Estágio 3

Os irmãos percebem que algo está errado.

## Estágio 4

Os irmãos entendem:

> **"Existe alguém do outro lado."**

A partir daí, algumas ações podem ser direcionadas ao próprio jogador.

------------------------------------------------------------------------

# 22.1 Estrutura de Gameplay da Dupla

As fases devem explorar a diferença entre os irmãos.

| Situação | Don | Luu |
|---|---|---|
| Combate | Forte | Fraca |
| Ataque à distância | Excelente | Limitado |
| Proteção | Excelente | Limitada |
| Cura | Limitada | Excelente |
| Coleta | Normal | Excelente |
| Exploração | Normal | Excelente |
| Resistência | Alta | Menor |
| Controle de área | Excelente | Suporte |

O objetivo não é criar um personagem simplesmente melhor que o outro.

Cada um deve resolver problemas diferentes.

A fase ideal cria situações como:

```text
DON abre caminho
       ↓
Luu encontra recurso
       ↓
Don protege Luu
       ↓
Luu ativa mecanismo
       ↓
Don atravessa a área
       ↓
Don chama Luu
       ↓
Os dois continuam juntos
```

Isso transforma a relação entre os irmãos em uma mecânica central do jogo.

---

# 23. Tecnologia

## Core

``` text
Kotlin
Android Canvas (SurfaceView)
SurfaceView / View (UI nativa)
Canvas.drawBitmap
Bitmap / BitmapFactory
Camera (classe própria, Camera.kt)
SurfaceHolder / escala 260x140
Bitmap por pixel / mapa por pixel (phase*.png)
```

## Android

``` text
Android Studio
Android SDK
Gradle
```

## Estrutura sugerida

``` text
brothers/
│
└── app/
    ├── src/main/kotlin/com/furiosnerd/game/
    │   ├── MainActivity.kt
    │   ├── GameView.kt
    │   ├── Donn.kt
    │   ├── Lunn.kt
    │   ├── Enemy.kt
    │   ├── Entity.kt
    │   ├── Map.kt
    │   ├── Tile.kt
    │   ├── Camera.kt
    │   ├── Menu.kt
    │   ├── Spritesheet.kt
    │   ├── BulletShoot.kt
    │   ├── Collectible.kt
    │   └── AudioPlayer.kt
    │
    └── src/main/assets/
        ├── spritesheet.png
        ├── phase1.png
        ├── phase2.png
        └── songs/
```

------------------------------------------------------------------------

# 24. Arquitetura das Entidades

Uma estrutura inicial:

``` text
Entity
│
├── Player
│
├── Enemy
│   ├── InsectEnemy
│   ├── MonsterEnemy
│   ├── RPGEnemy
│   ├── AlienEnemy
│   └── MachineEnemy
│
└── Boss
    ├── MiniBoss
    └── FinalBoss
```

Os comportamentos devem ser separados sempre que possível.

Exemplo:

``` text
Enemy
├── MovementBehavior
├── AttackBehavior
├── HealthComponent
├── AnimationController
└── AIController
```

------------------------------------------------------------------------

# 25. Dados das Fases

As fases devem evitar lógica hardcoded sempre que possível.

Uma fase pode ser representada por dados:

``` text
Level
├── id
├── name
├── stage
├── map
├── music
├── enemies
├── obstacles
├── checkpoints
├── boss
└── events
```

Isso facilitará criar as 60 fases.

------------------------------------------------------------------------

# 26. Primeiro Protótipo

Antes de produzir as 60 fases, criar uma pequena vertical slice:

``` text
1 personagem
+
1 mapa
+
1 inimigo
+
1 inseto
+
1 arma
+
joystick
+
botões
+
colisão
+
câmera
+
Game Over
+
primeira quebra da quarta parede
```

Depois:

``` text
Protótipo
   ↓
Vertical Slice
   ↓
Estágio 1
   ↓
Estágio 2
   ↓
Estágio 3
   ↓
Estágio 4
   ↓
Polimento
   ↓
Android
```

------------------------------------------------------------------------

# 27. Ordem de Desenvolvimento

-   [ ] Criar projeto Android Canvas com Kotlin.
-   [ ] Configurar Android Studio.
-   [ ] Configurar módulo app Android (único módulo, sem Core separado).
-   [ ] Criar GameView (SurfaceView).
-   [ ] Criar sistema de câmera.
-   [ ] Migrar o mapa original.
-   [ ] Migrar o personagem.
-   [ ] Implementar colisão.
-   [ ] Implementar movimentação.
-   [ ] Implementar ataque.
-   [ ] Implementar inimigo básico.
-   [ ] Implementar primeiro inseto.
-   [ ] Implementar joystick.
-   [ ] Implementar botões.
-   [ ] Implementar sistema de vida/dano.
-   [ ] Implementar Game Over.
-   [ ] Implementar primeira quebra da quarta parede.
-   [ ] Criar primeira fase completa.
-   [ ] Criar primeiro mini-chefe.
-   [ ] Criar primeiro chefe.
-   [ ] Produzir Estágio 1.
-   [ ] Produzir Estágio 2.
-   [ ] Produzir Estágio 3.
-   [ ] Produzir Estágio 4.
-   [ ] Implementar progressão e salvamento.
-   [ ] Testar diferentes resoluções Android.
-   [ ] Otimizar performance.
-   [ ] Preparar publicação.

------------------------------------------------------------------------

# 28. Filosofia de Produção

O projeto deve evitar complexidade desnecessária.

Sempre que possível:

> **Uma mecânica simples + uma boa ideia = melhor resultado do que uma
> mecânica complicada.**

O mesmo vale para os inimigos.

Um slime bem animado e com um comportamento engraçado pode ser mais
memorável do que um inimigo extremamente detalhado.

A combinação de **pixel art simples + inimigos clássicos + insetos +
humor + quarta parede** será a identidade visual e mecânica de Brothers.

------------------------------------------------------------------------

# 29. Identidade do Jogo

A identidade de Brothers pode ser resumida em:

``` text
PIXEL ART
    +
AÇÃO
    +
PLATAFORMA
    +
INSETOS
    +
MONSTROS CLÁSSICOS
    +
ALIENS
    +
HUMOR
    +
QUARTA PAREDE
```

O jogador deve começar pensando:

> "É um jogo 2D simples."

E terminar pensando:

> **"Espera... esse jogo sabe que eu estou aqui?"**

------------------------------------------------------------------------

# 30. Próxima Etapa do Desenvolvimento

O próximo documento de design deve detalhar o **Estágio 1 ---
Descoberta**, contendo para cada uma das 15 fases:

-   layout do mapa;
-   duração aproximada;
-   inimigos;
-   quantidade de inimigos;
-   obstáculos;
-   checkpoints;
-   itens;
-   introdução de mecânicas;
-   mini-eventos;
-   diálogos;
-   música;
-   ambientação;
-   objetivo;
-   dificuldade;
-   posição dos chefões.

Depois disso, o mesmo processo será aplicado aos Estágios 2, 3 e 4.

**Objetivo final: 60 fases completamente especificadas antes da produção
definitiva dos mapas.**
