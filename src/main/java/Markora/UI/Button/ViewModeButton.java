package Markora.UI.Button;

import Markora.Markora;
import Markora.UI.EditArea;
import Markora.UI.ScaledIcon;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.Objects;

public class ViewModeButton extends RoundButton {

    // 绑定的 Markora 对象
    private Markora markora = null;

    // 按钮颜色参数
    private final Color hoverColor = new Color(240, 240, 240); // 鼠标悬浮时按钮背景色
    private final Color normalColor = Color.WHITE; // 鼠标未悬浮时按钮背景色
    // 按钮图标
    private final String activeImagePath = "../images/code.png";
    private final String inactiveImagePath = "../images/code.png";

    public ViewModeButton(Icon icon) {
        super(icon);
    }

    public ViewModeButton(String imagePath, int width, int height, Markora markora) {
        super();
        this.markora = markora;
        try {
            this.setIcon(new ScaledIcon(
                    ImageIO.read(Objects.requireNonNull(Markora.class.getResource(imagePath))),
                    width / 2, height / 2));
        } catch (IOException e) {
            e.printStackTrace();
        }
        // UI
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);
        setHorizontalAlignment(SwingConstants.CENTER); // 设置水平对齐
        setVerticalAlignment(SwingConstants.CENTER); // 设置垂直对齐

        // 添加鼠标悬浮事件
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
                try {
                    setIcon(new ScaledIcon(
                            ImageIO.read(Objects.requireNonNull(Markora.class.getResource(activeImagePath))), width / 2, height / 2));
                } catch (IOException ex) {
                    System.out.println("图片路径无效。");
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalColor);
                try {
                    setIcon(new ScaledIcon(
                            ImageIO.read(Objects.requireNonNull(Markora.class.getResource(inactiveImagePath))), width / 2, height / 2));
                } catch (IOException ex) {
                    System.out.println("图片路径无效。");
                }
            }
        });

        // 添加点击事件
        addActionListener(e -> {
            switchViewMode();
        });
    }

    public void switchViewMode() {
        EditArea editArea = markora.getEditArea();
        if (editArea.isCodeMode()) {
            editArea.switchToPreviewMode();
        } else if (editArea.isPreviewMode()) {
            editArea.switchToSplitMode();
        } else if (editArea.isSplitMode()) {
            editArea.switchToCodeMode();
        }
    }
}
