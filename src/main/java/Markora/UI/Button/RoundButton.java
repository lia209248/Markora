package Markora.UI.Button;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.Objects;
import Markora.*;
import Markora.UI.ScaledIcon;

public class RoundButton extends JButton {
    private final Color hoverColor = Color.lightGray; // 鼠标悬浮时按钮背景色
    private final Color normalColor = Color.WHITE; // 鼠标未悬浮时按钮背景色

    public RoundButton() {
        super();
        setFocusPainted(false); // 不绘制焦点
        setBorderPainted(false); // 不绘制边框
        setOpaque(false);
        setContentAreaFilled(false);

        // 添加鼠标悬浮事件
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalColor);
            }
        });
    }

    public RoundButton(Icon icon) {
        super(icon);
        setFocusPainted(false); // 不绘制焦点
        setBorderPainted(false); // 不绘制边框
        setOpaque(false);
        setContentAreaFilled(false);

        // 添加鼠标悬浮事件
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalColor);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        // 创建圆角矩形形状
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 5, 5); // 20是圆角半径

        super.paintComponent(g); // 绘制按钮的文本
    }

    public static RoundButton createCenteredImageButton(String imagePath, int width, int height) {
        RoundButton button = null;
        try {
            button = new RoundButton(new ScaledIcon(
                    ImageIO.read(Objects.requireNonNull(Markora.class.getResource(imagePath))),
                    width / 2, height / 2));
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (button != null) {
            button.setPreferredSize(new Dimension(width, height));
            button.setBackground(Color.WHITE);
            button.setHorizontalAlignment(SwingConstants.CENTER); // 设置水平对齐
            button.setVerticalAlignment(SwingConstants.CENTER); // 设置垂直对齐
        }

        return button;
    }
}
