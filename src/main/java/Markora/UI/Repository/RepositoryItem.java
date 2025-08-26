package Markora.UI.Repository;

import Markora.UI.UIMaker.FontLoad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RepositoryItem extends JComponent {

//    private String repoName;
//    private Repository.Color color;
//    private String createTime;
//    private String editTime;
//    private String path;
//    private boolean isHovered;
//
//    public RepositoryItem(Repository repository) {
//        this.repoName = repository.getReponame();
//        this.color = repository.getColor();
//        this.createTime = repository.getCreateTime();
//        this.editTime = repository.getEditTime();
//        this.path = repository.getPath();
//
//        int margin = 20;
//        this.setBorder(BorderFactory.createEmptyBorder(margin, margin, margin, margin));
//
//        addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseEntered(MouseEvent e) {
//                isHovered = true;
//                repaint();
//            }
//
//            @Override
//            public void mouseExited(MouseEvent e) {
//                isHovered = false;
//                repaint();
//            }
//        });
//    }
//
//    @Override
//    protected void paintComponent(Graphics g) {
//        super.paintComponent(g);
//
//        // 圆角矩形边框
//        Graphics2D g2d = (Graphics2D) g;
//        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
//        g2d.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
//
//        // 光晕效果
//        if (isHovered) {
//            g2d.setColor(new Color(135, 206, 250, 100)); // 半透明蓝色光晕
//            for (int i = 1; i <= 10; i++) { // 光晕层数
//                g2d.setStroke(new BasicStroke(i)); // 设置光晕宽度
//                g2d.drawRoundRect(10 - i, 10 - i, getWidth() - 20 + 2 * i, getHeight() - 20 + 2 * i, 15, 15);
//            }
//        }
//
//        g2d.setColor(Color.BLACK);
//        g2d.fillRoundRect(10, 10, getWidth() - 20, getHeight() - 20, 15, 15);
//        // 背景颜色白色
//        g2d.setColor(Color.WHITE);
//        g2d.fillRoundRect(12, 12, getWidth() - 24, getHeight() - 24, 12, 12);
//        // 第一行大字显示仓库名
//        g2d.setColor(Color.BLACK);
//        g2d.setFont(FontLoad.getFont("../../../fonts/SourceHanSansSC-Medium-2.otf", 16, Font.BOLD));
//        FontMetrics fm = g2d.getFontMetrics();
//        g2d.drawString(repoName, 20, 20 + fm.getAscent());
//        // 下面小字显示仓库路径
//        g2d.setColor(Color.GRAY);
//        g2d.setFont(FontLoad.getFont("../../../fonts/SourceHanSansSC-Light-2.otf", 12, Font.PLAIN));
//        fm = g2d.getFontMetrics();
//        g2d.drawString("仓库路径: " + path, 20, 40 + fm.getAscent());
//        // 创建时间
//        g2d.drawString("创建时间: " + createTime, 20, 60 + fm.getAscent());
//        // 编辑时间
//        g2d.drawString("上次修改: " + editTime, 20, 80 + fm.getAscent());
//    }
//
//    @Override
//    public Dimension getPreferredSize() {
//        int width = 400;
//        int lineHeight = 20;
//        int padding = 30;
//        int numLines = 4;
//
//        int height = padding + numLines * lineHeight;
//        return new Dimension(width, height);
//    }
}
