package Markora.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class ScaledIcon implements Icon {
    private final BufferedImage image;
    private final int width;
    private final int height;

    public ScaledIcon(BufferedImage image) {
        this.image = image;
        this.width = 32; // 默认宽度
        this.height = (int) ((double) image.getHeight() / image.getWidth() * width); // 计算高度以保持比例
    }

    public ScaledIcon(BufferedImage image, int width, int height) {
        this.image = image;
        this.width = width;
        this.height = height;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        // 计算高度以保持比例
        int scaledHeight = (int) ((double) image.getHeight() / image.getWidth() * width);
        int drawY = y + (height - scaledHeight) / 2; // 居中绘制
        g.drawImage(image, x, drawY, width, scaledHeight, null);
    }

    @Override
    public int getIconWidth() {
        return width;
    }

    @Override
    public int getIconHeight() {
        return (int) ((double) image.getHeight() / image.getWidth() * width);
    }
}
