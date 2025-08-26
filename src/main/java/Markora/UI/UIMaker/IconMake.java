package Markora.UI.UIMaker;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public final class IconMake {

    // 将原始图片压缩为高质量所需大小的图片并返回 Icon
    public static Icon resizeImageToIcon(Object inputImage, int scaledWidth, int scaledHeight) {
        BufferedImage originalImage;
        try {
            // 检查输入对象类型并读取图片
            originalImage = switch (inputImage) {
                case String s -> ImageIO.read(new File(s));
                case File file -> ImageIO.read(file);
                case URL url -> ImageIO.read(url);
                case null, default ->
                        throw new IllegalArgumentException("Input must be a String, File, or URL representing an image.");
            };

            BufferedImage resizedImage = new BufferedImage(scaledWidth, scaledHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = resizedImage.createGraphics();

            // 设置高质量渲染
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // 绘制缩放后的图片
            g.drawImage(originalImage, 0, 0, scaledWidth, scaledHeight, null);
            g.dispose();

            // 返回 Icon
            return new ImageIcon(resizedImage);
        } catch (IOException e) {
            System.err.println("Error resizing image: " + e.getMessage());
            return null; // 发生错误时返回 null
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            return null; // 发生错误时返回 null
        }
    }
}
