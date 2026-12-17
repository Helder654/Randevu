# Game Design - Randevu

> Documento vivo: começou no [Primeiro_GDD.txt](Primeiro_GDD.txt) e evolui junto com o jogo.

## Ideia

Juru e Huru se conheceram e foram separados. Cada um atravessa cidades e rotas, supera desafios em forma de minigames e conta com a ajuda de pets, até os dois se reencontrarem na cidade final.

É um jogo 2D de visão de cima, curto e focado na história, feito para estudo.

## Escopo

O GDD original previa 7 cidades e 6 pets. Para o jogo ficar pronto e jogável, o escopo foi reduzido:

### v0.5 (fatia vertical)

- Capítulo da Juru completo: 1 cidade, 1 rota, 1 minigame e 1 pet.

### v1.0

- Capítulo do Huru: 1 cidade e 1 rota.
- Cidade do encontro e final.
- 3 a 4 minigames no total.
- No máximo 2 pets jogáveis.

As outras cidades e pets ficam para uma possível v2.

## Personagens

### Juru

Protagonista 1. Menina de pele clara, cabelo escuro e cacheado, olhos verdes grandes e roupas rosa.

Sprite: pixel art com visão de cima (top-down), 4 direções e 7 quadros de caminhada por direção (`src/main/resources/sprites/player/`).

### Huru

Protagonista 2. Ainda sem visual e história definidos.

## Pets

| Pet | Quem é | Habilidade |
|---|---|---|
| Hewie | Cão | Nada e ajuda a atravessar rios |
| Kinus | Gato preto | Escala montanhas |
| Kikizinha | Hamster valente | Vasculha tocas e encontra itens |
| Pipo | Pássaro | Voa para cidades já visitadas |
| Horus | Espírito de cachorro (acompanha o Huru) | Ilumina cavernas escuras |
| Shaggy | Salsicha (acompanha a Juru) | Ilumina cavernas escuras |

Candidatos para a v1.0: Shaggy (capítulo da Juru) e Hewie.

## Estrutura de uma cidade

Inspirada em jogos de exploração clássicos: cidade → rota → próxima cidade. Para liberar a saída de uma cidade, o jogador cumpre um objetivo (conversar com alguém, vencer um minigame ou usar um pet).

## Minigames (ideias)

- Quebra-cabeça de empurrar blocos.
- Jogo da memória.
- Travessia do rio com o Hewie.
- Labirinto escuro iluminado pelo Shaggy ou pelo Horus.

## Plataforma

- PC: Java 21 + Swing.
- Futuro: porte para PlayStation 2, rodando pelo OPL. O PS2 não roda Java, então o jogo será portado. Para facilitar, a lógica fica separada da renderização, os mapas e diálogos ficam em arquivos de dados e o save é pequeno.
