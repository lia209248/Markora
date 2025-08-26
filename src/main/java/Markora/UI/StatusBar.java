package Markora.UI;

import Markora.Markora;
import Markora.UI.Button.UncoverSideButton;
import Markora.UI.Button.ViewModeButton;
import Markora.UI.Button.WordCountButton;
import Markora.UI.UIMaker.FontLoad;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.Objects;

public class StatusBar extends JPanel {

    private Markora markora = null;
    private JLabel wordCountLabel;
    private WordCountButton wordCountButton;
    private String uncoverSideButtonImagePathDefault = "../images/radioButtoninActive.png";
    private String viewModeButtonImagePathDefault = "../images/code.png";

    // 状态栏左侧按钮
    private UncoverSideButton uncoverSideButton;
    private ViewModeButton viewModeButton;
    // 侧边栏
    JToolBar sideToolBar = new JToolBar();

    public StatusBar(BorderLayout borderLayout) {
        super(borderLayout);
    }

    public StatusBar(BorderLayout borderLayout, Markora markora) {
        this(borderLayout);
        this.markora = markora;
        uncoverSideButton = new UncoverSideButton(uncoverSideButtonImagePathDefault, 40, 40);
        viewModeButton = new ViewModeButton(viewModeButtonImagePathDefault, 40, 40, markora);
        // 侧边栏
        setSize(new Dimension(markora.mainWindow.getWidth(), 70));
        setBorder(new MatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY)); // 只添加淡灰色上边框
        setBackground(Color.WHITE);
        sideToolBar.setBackground(Color.WHITE);
        sideToolBar.setFloatable(false);
        sideToolBar.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        // 添加鼠标悬浮事件
        uncoverSideButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(Color.WHITE);
                try {
                    if (markora.getDiscoverStatus()) {
                        uncoverSideButton.setIcon(new ScaledIcon(
                                ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/返回.png"))), 20, 20));
                    } else {
                        uncoverSideButton.setIcon(new ScaledIcon(
                                ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/radioButtonActive.png"))), 20, 20));
                    }
                } catch (IOException ex) {
                    System.out.println("图片路径无效。");
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(Color.WHITE);
                try {
                    if (markora.getDiscoverStatus()) {
                        uncoverSideButton.setIcon(new ScaledIcon(
                                ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/返回.png"))), 20, 20));
                    } else {
                        uncoverSideButton.setIcon(new ScaledIcon(
                                ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/radioButtoninActive.png"))), 20, 20));
                    }
                } catch (IOException ex) {
                    System.out.println("图片路径无效。");
                }
            }
        });

        // 状态栏左侧按钮
        uncoverSideButton.addActionListener(e -> {
            markora.switchSideStatus();
            if (markora.getDiscoverStatus()) {
                try {
                    uncoverSideButton.setIcon(new ScaledIcon(
                            ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/返回.png"))), 20, 20));
                } catch (IOException ex) {
                    System.out.println("图片路径无效。");
                }
            } else {
                try {
                    uncoverSideButton.setIcon(new ScaledIcon(
                            ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/radioButtonActive.png"))), 20, 20));
                } catch (IOException ex) {
                    System.out.println("图片路径无效。");
                }
            }
        });

        sideToolBar.add(uncoverSideButton);
        sideToolBar.add(viewModeButton);
        add(sideToolBar, BorderLayout.WEST);

        wordCountLabel = new JLabel("字数: 0");
        wordCountLabel.setSize(200, 40);
        wordCountLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        wordCountLabel.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 16, Font.BOLD));
        this.add(wordCountLabel, BorderLayout.EAST);  // 将字数标签添加到状态栏
    }

    // 更新字数
    public void updateWordCount(int wordCount) {
        wordCountLabel.setText("字数: " + wordCount);
    }

    public UncoverSideButton getUncoverSideButton() {
        return uncoverSideButton;
    }
}
