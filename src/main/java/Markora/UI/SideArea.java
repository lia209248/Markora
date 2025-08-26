package Markora.UI;

import Markora.Markora;
import Markora.UI.Outline.Headline;
import Markora.UI.Outline.OutlineUtils;
import Markora.UI.UIMaker.FontLoad;
import Markora.Tool.Files.FileAnalyze;
import Markora.Tool.Files.MyDirectory;
import Markora.Tool.Files.MyFile;
import Markora.Tool.Files.FileOperations;
import Markora.UI.Button.FileButton;
import Markora.UI.Button.OutlineButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class SideArea extends JPanel {
    // 侧边顶部按钮
    private final JPanel sideTopButton = new JPanel();
    private final ButtonGroup buttonGroup = new ButtonGroup();
    private final FileButton fileButton = new FileButton("文件");
    private final OutlineButton outlineButton = new OutlineButton("大纲");

    // 指示条
    private final JPanel indicator = new JPanel();

    // 文件结构显示区域
    private final JScrollPane fileTreeArea;
    private JTree fileTree = new JTree();
    // 大纲显示内容
    private final JScrollPane outlineArea;
    private final JPanel outline = new JPanel();

    // 属性
    private MyFile myFile = new MyFile("Untitled"); // 当前文件
    private MyDirectory myDirectory = null; // 当前目录

    public SideArea() {
        super();
        // 侧边栏布局
        setLayout(new BorderLayout());

        // 设置整体背景为淡淡灰色
        setBackground(new Color(245, 245, 245));

        // 初始化文件和大纲内容
        fileTreeArea = new JScrollPane(fileTree);
        outlineArea = new JScrollPane(outline);

        // 去掉边框线和凹陷效果
        fileTreeArea.setBorder(null);
        outlineArea.setBorder(null);

        initOutline();

        // 添加内边距
        fileTree.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 设置组件背景透明
        fileTree.setOpaque(true);
        outline.setOpaque(true);
        fileTreeArea.getViewport().setOpaque(false);
        outlineArea.getViewport().setOpaque(false);
        sideTopButton.setOpaque(false);

        // 侧边顶部按钮
        initTopButton();

        // 初始化显示内容
        if (fileButton.isSelected()) {
            add(fileTreeArea, BorderLayout.CENTER);
        } else {
            add(outlineArea, BorderLayout.CENTER);
        }

        // 初始化工作区
        initWorkArea();
    }

    public void initWorkArea() {
        // 初始化文件树
        if (myDirectory != null) {
            fileTree = FileAnalyze.createJTree(myDirectory.getDirPath());
            // 添加文件树的监听器
            fileTree.addTreeSelectionListener(new TreeSelectionListener() {
                @Override
                public void valueChanged(TreeSelectionEvent e) {
                    TreePath path = e.getPath();
                    DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) path.getLastPathComponent();
                    if (selectedNode.isLeaf()) {
                        String filepath = FileAnalyze.getFilePath(selectedNode, myDirectory.getDirPath());
                        System.out.println(filepath);
                        try {
                            myFile = new MyFile(Path.of(filepath));
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        FileOperations fileOperations = new FileOperations();
                        fileOperations.openFile(myFile);
                        System.out.printf("打开文件：%s\n", myFile.getFileName());
                    }
                }
            });
            fileTreeArea.setViewportView(fileTree);
        } else {
            fileTree = null;
            fileTreeArea.setViewportView(new JLabel("未打开文件目录"));
        }
    }

    /**
     * 设置myDirectory
     */
    public void setMyDirectory(MyDirectory myDirectory){
        this.myDirectory=myDirectory;
    }

    /**
     * 设置myFile
     */
    public void setMyFile(MyFile myFile){
        this.myFile=myFile;
    }

    /**
     * 初始化顶部按钮
     */
    public void initTopButton() {
        // 设置按钮外观
        customizeButton(fileButton);
        customizeButton(outlineButton);

        // 设置平铺布局
        sideTopButton.setLayout(new GridLayout(1, 2)); // 1行2列

        // 设置默认参数
        fileButton.setSelected(true); // 默认选择文件按钮
        updateButtonBorders();

        // 添加事件监听器
        fileButton.addActionListener(e -> {
            remove(outlineArea);
            add(fileTreeArea, BorderLayout.CENTER);
            updateButtonBorders();
            revalidate();
            repaint();
        });

        outlineButton.addActionListener(e -> {
            remove(fileTreeArea);
            updateOutline();
            add(outlineArea, BorderLayout.CENTER);
            updateButtonBorders();
            revalidate();
            repaint();
        });

        // 添加到按钮组和容器
        buttonGroup.add(fileButton);
        buttonGroup.add(outlineButton);
        sideTopButton.add(fileButton);
        sideTopButton.add(outlineButton);
        add(sideTopButton, BorderLayout.NORTH);
    }

    /**
     * 自定义按钮样式
     */
    private void customizeButton(AbstractButton button) {
        button.setFocusPainted(false); // 去掉焦点边框
        button.setContentAreaFilled(false); // 去掉按钮背景
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // 自定义内边距
        button.setHorizontalAlignment(SwingConstants.CENTER); // 文字居中
        button.setOpaque(true); // 设置背景透明
    }

    /**
     * 更新按钮的边框，根据选中状态添加指示效果
     */
    private void updateButtonBorders() {
        if (fileButton.isSelected()) {
            fileButton.setBorder(new MatteBorder(0, 0, 6, 0, new Color(5, 5, 5))); // 底部黑色边框
            fileButton.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Medium-2.otf", 16, Font.BOLD));
        } else {
            fileButton.setBorder(new MatteBorder(0, 0, 6, 0, new Color(0, 0, 0, 0))); // 无边框
            fileButton.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 16, Font.PLAIN));
        }

        if (outlineButton.isSelected()) {
            outlineButton.setBorder(new MatteBorder(0, 0, 6, 0, new Color(5, 5, 5))); // 底部黑色边框
            outlineButton.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Medium-2.otf", 16, Font.BOLD));
        } else {
            outlineButton.setBorder(new MatteBorder(0, 0, 6, 0, new Color(0, 0, 0, 0))); // 无边框
            outlineButton.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 16, Font.PLAIN));
        }
        revalidate();
        repaint();
    }

    public void updateOutline() {
        Markora markora = Markora.getCurrentInstance();
        String markdown = markora.getEditArea().getTextEditArea().getText();
        ArrayList<Headline> headlines = OutlineUtils.getHeadlines(markdown);
        outline.removeAll();
        if (headlines != null) {
            for (Headline headline : headlines) {
                headline.setAlignmentX(Component.LEFT_ALIGNMENT);
                outline.add(headline);
                outline.add(Box.createVerticalStrut(20));  // 调整 10 为你需要的间隙高度
            }
        }
        outline.revalidate();
        outline.repaint();
    }

    public void initOutline() {
        outline.setBorder(new EmptyBorder(10, 10, 10, 10));
        outline.setLayout(new BoxLayout(outline, BoxLayout.Y_AXIS));
    }
}
