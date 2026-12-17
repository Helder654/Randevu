# Roadmap - Randevu

## Concluído

- [x] Janela principal e game loop
- [x] Player com movimentação, direção e sprites
- [x] Classe base `Entity`
- [x] Animação de caminhada
- [x] Câmera e mundo maior que a tela
- [x] Colisão com o cenário (caixa de colisão separada do sprite)
- [x] NPCs com diálogo simples
- [x] Inventário

## Fase 1 - Base do projeto ✅

- [x] Renomear `.gitignore` e `LICENSE`
- [x] Organizar os arquivos da Juru e documentar a personagem
- [x] Maven + Maven Wrapper
- [x] Carregar sprites pelo classpath
- [x] Game loop sem uso de 100% da CPU
- [x] `enum Direction`
- [x] Testes de colisão e interação (JUnit)
- [x] CI com GitHub Actions
- [x] Documentação e README atualizados

## ▶️ Próximo passo

Fase 2 - Arquitetura. Os commits estão detalhados no fim do [diário](diario.md#próximo-passo-fase-2---arquitetura).

## Próximas fases

- [ ] **Fase 2 - Arquitetura:** classe `Rect` própria, renderers separados da lógica, `SceneManager` e input por ações
- [ ] **Fase 3 - Mapa por tiles** lido de arquivo, com colisão por tile
- [ ] **Fase 4 - Protótipo no PS2:** mapa + player rodando no PCSX2
- [ ] **Fase 5 - Diálogos e história:** várias falas, retratos e flags de progresso
- [ ] **Fase 6 - Transição entre mapas**
- [ ] **Fase 7 - Primeiro minigame**
- [ ] **Fase 8 - Primeiro pet**
- [ ] **Fase 9 - Polimento e release da v0.5** (capítulo da Juru)
- [ ] **Fase 10 - v1.0:** capítulo do Huru, cidade do encontro e final
- [ ] **Fase 11 - Porte completo para o PS2 (OPL)**
