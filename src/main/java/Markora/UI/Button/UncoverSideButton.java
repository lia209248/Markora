package Markora.UI.Button;

import Markora.Markora;
import Markora.UI.ScaledIcon;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.Objects;

public class UncoverSideButton extends RoundButton {
    // 按钮颜色参数
    private final Color hoverColor = Color.WHITE; // 鼠标悬浮时按钮背景色
    private final Color normalColor = Color.WHITE; // 鼠标未悬浮时按钮背景色
    // 按钮图标
    private String activeImagePath = "../images/radioButtonActive.png";
    private String inactiveImagePath = "../images/radioButtoninActive.png";

    public UncoverSideButton(Icon icon) {
        super(icon);
    }

    public UncoverSideButton(String imagePath, int width, int height) {
        super();
        try {
            this.setIcon(new ScaledIcon(
                    ImageIO.read(Objects.requireNonNull(Markora.class.getResource(imagePath))),
                    width / 2, height / 2));
        } catch (IOException e) {
            e.printStackTrace();
        }
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);
        setHorizontalAlignment(SwingConstants.CENTER); // 设置水平对齐
        setVerticalAlignment(SwingConstants.CENTER); // 设置垂直对齐
    }

    public void setActiveImagePath(String path) {
        activeImagePath = path;
    }

    public void setInactiveImagePath(String path) {
        inactiveImagePath = path;
    }
}
