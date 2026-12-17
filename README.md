# 🎮 Randevu — Jogo 2D em Java

[![Build](https://github.com/Helder654/Randevu/actions/workflows/build.yml/badge.svg)](https://github.com/Helder654/Randevu/actions/workflows/build.yml)

Randevu é um jogo 2D de visão de cima, feito em Java com Swing. Juru e Huru foram separados e precisam se reencontrar, atravessando cidades, minigames e desafios com a ajuda de pets.

O projeto é construído com foco em aprendizado: Programação Orientada a Objetos, arquitetura de software, desenvolvimento de jogos e boas práticas, sempre de forma incremental e documentada.

![Randevu rodando](docs/screenshots/randevu-gameplay.png)

---

# Como rodar

Requisito: **Java 21**. Não é preciso instalar o Maven: o projeto usa o Maven Wrapper.

```bash
# Linux / macOS / Git Bash
./mvnw package
java -jar target/randevu-0.1.0-SNAPSHOT.jar
```

```powershell
# Windows (PowerShell)
.\mvnw.cmd package
java -jar target\randevu-0.1.0-SNAPSHOT.jar
```

Para rodar só os testes: `./mvnw test`.

## Controles

| Tecla | Ação |
|---|---|
| W A S D | Andar |
| E | Conversar com NPC / fechar diálogo |
| I | Abrir / fechar inventário |

---

# Tecnologias

- Java 21
- Java Swing
- Maven (com Maven Wrapper)
- JUnit 6
- GitHub Actions

---

# Estrutura do projeto

```
Randevu
├── .github/workflows/   # CI: build e testes a cada push e pull request
├── docs/
│   ├── game-design.md   # história, escopo, personagens e pets
│   ├── diario.md        # diário de desenvolvimento
│   ├── roadmap.md
│   └── screenshots/
├── src/
│   ├── main/
│   │   ├── java/com/helder/randevu/
│   │   │   ├── asset/        # carregamento de imagens
│   │   │   ├── camera/       # câmera que segue o jogador
│   │   │   ├── collision/    # colisão com o cenário
│   │   │   ├── core/         # janela, painel e game loop
│   │   │   ├── entity/       # Entity, Player, Npc, Wall, Direction
│   │   │   ├── input/        # teclado
│   │   │   ├── interaction/  # interação com NPCs
│   │   │   ├── inventory/    # inventário e itens
│   │   │   └── ui/           # diálogo e inventário na tela
│   │   └── resources/sprites/
│   └── test/java/            # testes de colisão e interação
├── pom.xml
└── LICENSE
```

---

# Arquitetura

```
Main
└── GameWindow (JFrame)
    └── GamePanel (JPanel + game loop a 60 FPS)
        ├── update(): input → Player → colisão → interação → câmera
        └── paintComponent(): mundo (com câmera) → HUD → diálogo / inventário
```

---

# Status

## ✅ Pronto

- Janela, game loop a 60 FPS e renderização
- Player com animação de caminhada em 4 direções
- Mundo maior que a tela, com câmera seguindo o jogador
- Colisão com paredes e NPCs (caixa de colisão nos pés)
- NPCs com diálogo
- Inventário
- Build com Maven, testes automatizados e CI

## 🚧 Próximos passos

- Arquitetura: lógica separada da renderização e cenas (título, mundo, minigame)
- Mapa por tiles, lido de arquivo
- v0.5: capítulo da Juru completo, com 1 cidade, 1 rota, 1 minigame e 1 pet

Detalhes em [docs/roadmap.md](docs/roadmap.md) e [docs/game-design.md](docs/game-design.md).

---

# Filosofia do projeto

O objetivo não é só produzir um jogo funcional. Cada etapa é desenvolvida depois de estudar os conceitos necessários, para entender como as coisas funcionam por dentro antes de implementá-las.

Além do código, o projeto mantém a documentação das decisões técnicas e da evolução do desenvolvimento no [diário](docs/diario.md).

---

# Autor

**Hélder Augusto Gonçalves Ferreira**

GitHub: https://github.com/Helder654

# Licença

[MIT](LICENSE)
