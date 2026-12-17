# Diário de Desenvolvimento - Randevu

## Registro 01 - Estrutura inicial do jogo

Nesta etapa inicial, o projeto Randevu começou a ganhar sua base técnica. Foi criada a estrutura principal do jogo utilizando Java, com uma janela gráfica e um painel responsável pela renderização.

### O que foi feito

- Criação da janela principal do jogo;
- Criação do `GamePanel`;
- Implementação inicial do game loop;
- Separação das responsabilidades básicas entre janela, painel e execução principal;
- Primeiro desenho temporário em tela para validar a renderização.

### Aprendizados

Nesta fase, o foco foi entender como um jogo 2D simples pode funcionar em Java usando `JFrame`, `JPanel`, `Thread` e `Runnable`.

Também foi importante compreender a diferença entre:

- atualizar a lógica do jogo;
- redesenhar a tela;
- manter o jogo rodando em loop.

---

## Registro 02 - Movimento do jogador

Nesta etapa, o projeto passou a ter um jogador controlável pelo teclado.

### O que foi feito

- Criação da classe `Player`;
- Criação da classe `KeyHandler`;
- Implementação da movimentação do jogador;
- Leitura das teclas direcionais;
- Atualização da posição `x` e `y` do player;
- Limitação do movimento dentro da tela.

### Aprendizados

Foi possível entender melhor como a entrada do teclado se conecta com a lógica do jogo.

O `KeyHandler` ficou responsável por detectar as teclas pressionadas, enquanto o `Player` passou a usar essas informações para atualizar sua posição.

Também foi implementado o controle de limites da tela, impedindo que o personagem ultrapasse as bordas.

---

## Registro 03 - Direção do personagem

Nesta etapa, o player passou a armazenar a direção para onde está olhando.

### O que foi feito

- Adicionada a variável `direction`;
- A direção é atualizada conforme o movimento:
  - `up`;
  - `down`;
  - `left`;
  - `right`;
- Exibição temporária da direção na tela para testes.

### Aprendizados

A direção do personagem será importante para funcionalidades futuras, como:

- escolher o sprite correto;
- interagir com NPCs;
- abrir baús;
- entrar em portas;
- verificar objetos à frente do jogador.

Mesmo sendo uma mudança simples, ela prepara o jogo para sistemas mais complexos.

---

## Registro 04 - Classe base Entity

Nesta etapa, o projeto recebeu uma classe base para representar entidades do jogo.

### O que foi feito

- Criação da classe `Entity`;
- Atributos comuns foram movidos para essa classe:
  - `x`;
  - `y`;
  - `speed`;
  - `width`;
  - `height`;
  - `direction`;
- A classe `Player` passou a herdar de `Entity`.

### Aprendizados

A criação da classe `Entity` ajudou a organizar melhor a estrutura do projeto.

A ideia é que, futuramente, outras classes também possam herdar dela, como:

- NPCs;
- pets;
- inimigos;
- objetos interativos.

Essa mudança não alterou diretamente o comportamento visual do jogo, mas deixou o código mais preparado para crescer.

---

## Registro 05 - Sprite inicial do jogador

Nesta etapa, o player deixou de ser representado apenas por um retângulo e passou a ser renderizado com sprite em pixel art.

### O que foi feito

- Criação dos sprites direcionais do jogador;
- Adição dos arquivos de imagem na pasta de recursos;
- Carregamento das imagens com `ImageIO`;
- Implementação da escolha do sprite com base na direção atual;
- Renderização do sprite no método `draw()`;
- Mantido fallback visual com retângulo branco caso alguma imagem não carregue;
- Ajuste do tamanho do jogador para `64x64`.

### Aprendizados

Foi possível entender como carregar imagens externas em um projeto Java e desenhá-las na tela usando `Graphics2D`.

Também foi identificado um problema comum no Windows: arquivos com extensão duplicada, como `.png.png`, podem fazer o Java não encontrar a imagem corretamente.

O carregamento de imagens atualmente usa `File`, pois o projeto ainda está em uma estrutura Java simples, sem Maven ou Gradle configurado.

### Screenshot

![Player sprite](screenshots/randevu-player-sprite.png)

---

## Registro 06 - Animação, câmera, colisão, NPCs e inventário

Nesta etapa, o protótipo passou a ter cara de jogo.

### O que foi feito

- Animação de caminhada com 7 quadros por direção;
- Mundo de 1600x1200, maior que a tela, com uma `Camera` que segue o jogador sem passar das bordas;
- Caixa de colisão separada do sprite (só nos pés), o que permite "andar atrás" de objetos;
- Paredes (`Wall`) e NPCs como obstáculos sólidos (`CollisionChecker`);
- NPCs com diálogo, abertos com a tecla E quando o jogador está de frente para eles (`InteractionChecker`);
- Inventário aberto com a tecla I.

---

## Registro 07 - Fase 1: base do projeto

Nesta etapa, nenhuma funcionalidade nova entrou no jogo. O foco foi deixar o projeto profissional e seguro para crescer. Cada item virou um commit pequeno, para o histórico ficar fácil de ler e de desfazer.

### O que foi feito

- `.gitignore` e `LICENSE` (MIT) com os nomes corretos, porque antes terminavam em `.txt` e o GitHub os ignorava;
- Pasta de rascunhos da Juru retirada do repositório e personagem documentada no `game-design.md`;
- **Maven** com **Maven Wrapper**: `./mvnw package` gera um jar executável sem instalar o Maven;
- Sprites carregados pelo **classpath** (`ImageLoader`), funcionando em qualquer pasta e no Linux;
- **Game loop** dormindo entre os quadros: o uso de CPU caiu de ~108% para ~32% de um núcleo. A janela passou a usar `pack()` e mostra os 800x600 inteiros;
- Direção como `enum Direction`, com `switch` que não compila se faltar um caso;
- **11 testes** com JUnit 6 para a colisão e a interação;
- **CI** no GitHub Actions rodando build e testes a cada push e pull request;
- README, roadmap e `game-design.md` atualizados.

### Aprendizados

- `new File("src/main/resources/...")` só funciona se o jogo for aberto da pasta do projeto. Dentro de um jar, o certo é `getResourceAsStream`.
- O Windows não diferencia maiúsculas de minúsculas em nomes de arquivo, mas o Linux e o jar diferenciam: `south1.png` e `South1.png` são arquivos diferentes.
- Um loop sem `sleep` consome um núcleo inteiro mesmo sem fazer nada.
- `setSize` no `JFrame` conta a barra de título. `pack()` ajusta a janela ao tamanho do painel.
- Um teste só vale se falha quando o código está errado. Trocar `LEFT` por `RIGHT` de propósito fez 2 testes falharem.

---

## Próximo passo: Fase 2 - Arquitetura

Objetivo: separar a **lógica** do jogo da **parte visual (Swing)**. Isso deixa o código mais fácil de testar e é o que vai permitir portar o jogo para o PS2, onde não existe `java.awt`.

Antes de começar:

- Conferir se o CI passou no pull request da fase 1 e fazer o merge na `main`.
- Criar a branch `refactor/fase-2-arquitetura` a partir da `main` atualizada.

Commits planejados, nesta ordem:

1. `refactor(collision): add own Rect class`: um `record Rect(x, y, width, height)` com `intersects`, no lugar do `java.awt.Rectangle` no `CollisionChecker` e no `InteractionChecker`. Os testes atuais precisam continuar passando sem mudança de lógica.
2. `refactor(entity): add collision bounds to Entity`: um método `getCollisionBounds()` para não repetir a conta `x + collisionOffsetX...` em três lugares. Remover também os campos sem uso `downImage`, `upImage`, `leftImage` e `rightImage` do `Entity`.
3. `refactor(render): move drawing out of entities`: `PlayerRenderer`, `NpcRenderer` e `WallRenderer`. As entidades deixam de importar `Graphics2D` e `Color`, e os sprites passam a ser carregados no renderer.
4. `refactor(input): map keys to game actions`: um `enum Action` (`UP`, `DOWN`, `LEFT`, `RIGHT`, `CONFIRM`, `MENU`). O jogo passa a perguntar "a ação CONFIRM foi apertada?", e não "a tecla E foi apertada?". No PS2, o `CONFIRM` vira o botão X. Os campos públicos do `KeyHandler` viram privados.
5. `feat(core): add SceneManager with title and world scenes`: uma interface `Scene` (`update`, `draw`), com uma `WorldScene` (o que o `GamePanel` faz hoje) e uma `TitleScene` simples ("Aperte Enter").

Ao final da fase 2, nada muda visualmente além da tela de título, mas nenhuma classe de lógica deve importar `java.awt` ou `javax.swing`.