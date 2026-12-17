package com.helder.randevu.entity;

import com.helder.randevu.asset.ImageLoader;
import com.helder.randevu.collision.CollisionChecker;
import com.helder.randevu.input.KeyHandler;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;

public class Player extends Entity {

    private static final String SPRITE_FOLDER = "/sprites/player/";

    private KeyHandler keyHandler;

    private BufferedImage[] downImages = new BufferedImage[7];
    private BufferedImage[] upImages = new BufferedImage[7];
    private BufferedImage[] leftImages = new BufferedImage[7];
    private BufferedImage[] rightImages = new BufferedImage[7];

    private int spriteCounter = 0;
    private int spriteNum = 0;

    public Player(KeyHandler keyHandler) {
        this.keyHandler = keyHandler;

        this.x = 100;
        this.y = 100;
        this.width = 64;
        this.height = 64;
        this.speed = 2;
        this.collisionOffsetX = 16;
        this.collisionOffsetY = 40;
        this.collisionWidth = 32;
        this.collisionHeight = 20;
        this.direction = Direction.DOWN;

        loadImages();
    }

    private void loadImages() {
        for (int i = 0; i < 7; i++) {
            downImages[i] = ImageLoader.load(SPRITE_FOLDER + "South/South" + (i + 1) + ".png");
            upImages[i] = ImageLoader.load(SPRITE_FOLDER + "North/North" + (i + 1) + ".png");
            leftImages[i] = ImageLoader.load(SPRITE_FOLDER + "West/West" + (i + 1) + ".png");
            rightImages[i] = ImageLoader.load(SPRITE_FOLDER + "East/East" + (i + 1) + ".png");
        }
    }

    public void update(int worldWidth, int worldHeight, CollisionChecker collisionChecker,
                       List<? extends Entity> obstacles) {
        boolean moving = false;

        if (keyHandler.upPressed) {
            direction = Direction.UP;
            if (collisionChecker.canMove(this, x, y - speed, worldWidth, worldHeight, obstacles)) {
                y -= speed;
            }
            moving = true;
        }

        if (keyHandler.downPressed) {
            direction = Direction.DOWN;
            if (collisionChecker.canMove(this, x, y + speed, worldWidth, worldHeight, obstacles)) {
                y += speed;
            }
            moving = true;
        }

        if (keyHandler.leftPressed) {
            direction = Direction.LEFT;
            if (collisionChecker.canMove(this, x - speed, y, worldWidth, worldHeight, obstacles)) {
                x -= speed;
            }
            moving = true;
        }

        if (keyHandler.rightPressed) {
            direction = Direction.RIGHT;
            if (collisionChecker.canMove(this, x + speed, y, worldWidth, worldHeight, obstacles)) {
                x += speed;
            }
            moving = true;
        }

        if (moving) {
            spriteCounter++;

            if (spriteCounter > 8) {
                spriteNum++;

                if (spriteNum > 6) {
                    spriteNum = 0;
                }

                spriteCounter = 0;
            }
        } else {
            spriteNum = 0;
            spriteCounter = 0;
        }
    }

    public void draw(Graphics2D g2) {
        BufferedImage imageToDraw = switch (direction) {
            case UP -> upImages[spriteNum];
            case DOWN -> downImages[spriteNum];
            case LEFT -> leftImages[spriteNum];
            case RIGHT -> rightImages[spriteNum];
        };

        if (imageToDraw != null) {
            g2.drawImage(imageToDraw, x, y, width, height, null);
        } else {
            g2.setColor(Color.WHITE);
            g2.fillRect(x, y, width, height);
            g2.drawString(direction.name(), x, y - 5);
        }
    }

    public Direction getDirection() {
        return direction;
    }
}
