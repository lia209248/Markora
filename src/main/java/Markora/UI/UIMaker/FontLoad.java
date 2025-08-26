package Markora.UI.UIMaker;

import Markora.Markora;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class FontLoad {
    /**
     * 获取字体对象
     * @param fontPath 字体文件地址
     * @param fontSize 字体大小
     * @return 字体对象
     */
    public static Font getFont(String fontPath, float fontSize) {
        try {
            Font font = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(Markora.class.getResourceAsStream(fontPath))).deriveFont(fontSize);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
            return font;
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            return new Font("Serif", Font.PLAIN, (int) fontSize); // 使用默认字体
        }
    }

    /**
     * 获取字体对象
     * @param fontPath 字体文件地址
     * @param fontSize 字体大小
     * @return 字体对象
     */
    public static Font getFont(String fontPath, float fontSize, int fontType) {
        try {
            Font font = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(Markora.class.getResourceAsStream(fontPath))).deriveFont(fontSize);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);
            return font;
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            return new Font("Serif", fontType, (int) fontSize); // 使用默认字体
        }
    }

    /** 加载并注册字体文件 */
    public static void registerFont(Path fontPath) {
        if (Files.exists(fontPath)) {
            String fontName = fontPath.getFileName().toString();
            if (fontName.endsWith(".ttf") || fontName.endsWith(".otf")) {
                try {
                    Font font = Font.createFont(Font.TRUETYPE_FONT, fontPath.toFile());
                    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                    ge.registerFont(font);
                    System.out.println("Loaded font: " + font.getFontName());
                } catch (Exception e) {
                    System.err.println("Error loading font: " + fontPath + " - " + e.getMessage());
                }
            } else {
                System.err.println("Unsupported font format: " + fontPath);
            }
        } else {
            System.err.println("Font file not found: " + fontPath);
        }
    }
}
