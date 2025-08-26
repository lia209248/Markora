package Markora.UI.Outline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static javax.swing.plaf.synth.SynthGraphicsUtils.getIconHeight;
import static javax.swing.plaf.synth.SynthGraphicsUtils.getIconWidth;

public class Headline extends JToggleButton {
    private int level; // 标题级别
    private String text; // 标题文本
    private int position; // 标题在文本中的位置 (行号)

    public Headline(int level, String text, int position) {
        this.level = level;
        this.text = text;
        this.position = position;
        this.setText(text);

        // 设置标题的缩进
        int indentation = level * 20; // 每个级别缩进 20 像素
        this.setMargin(new Insets(0, indentation, 0, 0)); // 左侧缩进

        // 设置按钮样式
        customizeButton();

        // 设置按钮固定高度
        this.setPreferredSize(new Dimension(Short.MAX_VALUE, 80)); // 设置固定高度

        // 添加鼠标事件监听器来处理背景颜色
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setOpaque(true); // 设置背景不透明
                setBackground(new Color(169, 169, 169)); // 鼠标悬停时背景为灰色
                revalidate();
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setOpaque(false); // 设置背景透明
                revalidate();
                repaint();
            }
        });
    }

    private void customizeButton() {
        // 去掉默认样式
        this.setFocusPainted(false); // 去掉焦点框
        this.setBorderPainted(false); // 去掉边框
        this.setHorizontalAlignment(SwingConstants.LEFT); // 文本左对齐
        this.setOpaque(true); // 设置背景透明
    }
}
