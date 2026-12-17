package com.helder.randevu.asset;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * Carrega imagens do classpath (src/main/resources), para funcionarem tanto
 * na IDE quanto dentro do jar, independente da pasta de onde o jogo e aberto.
 */
public final class ImageLoader {

    private ImageLoader() {
    }

    /**
     * @param path caminho a partir de resources, comecando com "/"
     *             (ex.: "/sprites/player/South/South1.png")
     * @return a imagem, ou null se ela nao existir ou nao puder ser lida
     */
    public static BufferedImage load(String path) {
        try (InputStream input = ImageLoader.class.getResourceAsStream(path)) {
            if (input == null) {
                System.err.println("Imagem nao encontrada: " + path);
                return null;
            }
            return ImageIO.read(input);
        } catch (IOException e) {
            System.err.println("Erro ao ler imagem: " + path);
            e.printStackTrace();
            return null;
        }
    }
}
