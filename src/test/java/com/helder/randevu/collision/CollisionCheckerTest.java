package com.helder.randevu.collision;

import com.helder.randevu.entity.Player;
import com.helder.randevu.entity.Wall;
import com.helder.randevu.input.KeyHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollisionCheckerTest {

    private static final int WORLD_WIDTH = 1600;
    private static final int WORLD_HEIGHT = 1200;

    private final CollisionChecker checker = new CollisionChecker();
    private Player player;

    @BeforeEach
    void setUp() {
        // O player nasce em (100, 100), com sprite de 64x64 e caixa de colisao
        // nos pes: deslocada (16, 40), com 32x20.
        player = new Player(new KeyHandler());
    }

    @Test
    void allowsMoveInsideWorldWithoutObstacles() {
        assertTrue(checker.canMove(player, 300, 300, WORLD_WIDTH, WORLD_HEIGHT, List.of()));
    }

    @Test
    void blocksMoveOutsideWorld() {
        assertFalse(checker.canMove(player, -1, 100, WORLD_WIDTH, WORLD_HEIGHT, List.of()));
        assertFalse(checker.canMove(player, 100, -1, WORLD_WIDTH, WORLD_HEIGHT, List.of()));
        assertFalse(checker.canMove(player, WORLD_WIDTH - 63, 100, WORLD_WIDTH, WORLD_HEIGHT, List.of()));
        assertFalse(checker.canMove(player, 100, WORLD_HEIGHT - 63, WORLD_WIDTH, WORLD_HEIGHT, List.of()));
    }

    @Test
    void allowsMoveTouchingWorldEdge() {
        assertTrue(checker.canMove(player, 0, 0, WORLD_WIDTH, WORLD_HEIGHT, List.of()));
        assertTrue(checker.canMove(player, WORLD_WIDTH - 64, WORLD_HEIGHT - 64,
                WORLD_WIDTH, WORLD_HEIGHT, List.of()));
    }

    @Test
    void blocksMoveWhenFeetHitWall() {
        // Parede exatamente onde ficam os pes do player em (100, 100): (116..148, 140..160).
        Wall wall = new Wall(120, 150, 64, 64);

        assertFalse(checker.canMove(player, 100, 100, WORLD_WIDTH, WORLD_HEIGHT, List.of(wall)));
    }

    @Test
    void allowsSpriteToOverlapWallWhenFeetAreFree() {
        // Parede so na altura da cabeca (y 100..130): o desenho passa por cima,
        // mas os pes (y 140..160) estao livres. E o efeito de "andar atras" da parede.
        Wall wall = new Wall(100, 100, 64, 30);

        assertTrue(checker.canMove(player, 100, 100, WORLD_WIDTH, WORLD_HEIGHT, List.of(wall)));
    }
}
