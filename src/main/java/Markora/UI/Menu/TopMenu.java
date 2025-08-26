package Markora.UI.Menu;

import javax.swing.*;
import java.awt.*;

public class TopMenu extends JMenu {
    public TopMenu(String title) {
        super(title);
        JPopupMenu popupMenu = this.getPopupMenu();
        popupMenu.setBorderPainted(false); // 去掉弹出的菜单边框
        popupMenu.setBackground(Color.WHITE); // 设置弹出菜单背景色
        popupMenu.setForeground(Color.BLACK); // 设置弹出菜单字体颜色
    }

    @Override
    protected void paintComponent(Graphics g) {
        // 创建圆角矩形形状
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE); // 设置背景色
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10); // 圆角半径为10
        super.paintComponent(g); // 绘制按钮的文本
    }
}

class RoundedPopupMenu extends JPopupMenu {
    public RoundedPopupMenu() {
        setOpaque(false); // 使其透明，以便使用自定义绘制
    }

    @Override
    protected void paintComponent(Graphics g) {
        // 使用 Graphics2D 进行绘制
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE); // 设置背景色
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10); // 圆角半径为10
        super.paintComponent(g); // 绘制内容
    }
}