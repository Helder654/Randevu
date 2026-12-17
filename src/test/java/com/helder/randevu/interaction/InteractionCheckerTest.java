package com.helder.randevu.interaction;

import com.helder.randevu.collision.CollisionChecker;
import com.helder.randevu.entity.Direction;
import com.helder.randevu.entity.Npc;
import com.helder.randevu.entity.Player;
import com.helder.randevu.input.KeyHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.awt.Color;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InteractionCheckerTest {

    // Caixas de colisao: player deslocado (16, 40) com 32x20; NPC deslocado (12, 40) com 24x20.
    private static final int PLAYER_OFFSET_X = 16;
    private static final int PLAYER_OFFSET_Y = 40;
    private static final int NPC_OFFSET_X = 12;
    private static final int NPC_OFFSET_Y = 40;

    private final InteractionChecker checker = new InteractionChecker();
    private KeyHandler keyHandler;
    private Player player;

    @BeforeEach
    void setUp() {
        keyHandler = new KeyHandler();
        player = new Player(keyHandler);
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void findsNpcInFrontOfPlayer(Direction direction) {
        face(direction);
        Npc npc = npcInFrontOf(direction);

        Optional<Npc> found = checker.findNpc(player, List.of(npc));

        assertEquals(Optional.of(npc), found);
    }

    @Test
    void ignoresNpcBehindPlayer() {
        face(Direction.UP);
        Npc npcBelow = npcInFrontOf(Direction.DOWN);

        assertTrue(checker.findNpc(player, List.of(npcBelow)).isEmpty());
    }

    @Test
    void ignoresNpcFarAway() {
        Npc farNpc = new Npc("Longe", "...", 900, 900, Color.RED);

        assertTrue(checker.findNpc(player, List.of(farNpc)).isEmpty());
    }

    /** Vira o player para a direcao, simulando um frame com a tecla apertada. */
    private void face(Direction direction) {
        setKey(direction, true);
        player.update(1600, 1200, new CollisionChecker(), List.of());
        setKey(direction, false);
    }

    private void setKey(Direction direction, boolean pressed) {
        switch (direction) {
            case UP -> keyHandler.upPressed = pressed;
            case DOWN -> keyHandler.downPressed = pressed;
            case LEFT -> keyHandler.leftPressed = pressed;
            case RIGHT -> keyHandler.rightPressed = pressed;
        }
    }

    /** Cria um NPC cuja caixa de colisao fica colada na frente dos pes do player. */
    private Npc npcInFrontOf(Direction direction) {
        int feetX = player.getX() + PLAYER_OFFSET_X;
        int feetY = player.getY() + PLAYER_OFFSET_Y;

        int npcBoxX = switch (direction) {
            case UP, DOWN -> feetX;
            case LEFT -> feetX - 10;
            case RIGHT -> feetX + player.getCollisionWidth() + 2;
        };
        int npcBoxY = switch (direction) {
            case UP -> feetY - 10;
            case DOWN -> feetY + player.getCollisionHeight() + 2;
            case LEFT, RIGHT -> feetY;
        };

        return new Npc("Teste", "Ola", npcBoxX - NPC_OFFSET_X, npcBoxY - NPC_OFFSET_Y, Color.RED);
    }
}
