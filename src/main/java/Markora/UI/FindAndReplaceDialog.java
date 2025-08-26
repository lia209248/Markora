package Markora.UI;

import Markora.Markora;
import Markora.Tool.Editor.EditOperations;
import Markora.UI.UIMaker.FontLoad;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class FindAndReplaceDialog extends JPanel {

    // 显示查找和替换对话框切换按钮
    private JButton switchButton = new JButton("查找");
    private JTextField findTextField = new JTextField("查找内容");
    private JTextField replaceTextField = new JTextField("替换为");
    private JButton findNextButton = new JButton(); // 查找下一个按钮
    private JButton findPreviousButton = new JButton(); // 查找上一个按钮
    private JButton replaceButton = new JButton("替换"); // 替换按钮
    private JButton replaceAllButton = new JButton("全部"); // 替换全部按钮
    private JButton exitButton = new JButton(); // 退出按钮
    // 查找栏 UI
    private JPanel findPanel = new JPanel();
    // 替换栏 UI
    private JPanel replacePanel = new JPanel();
    // 中间功能区域
    private JPanel centerPanel = new JPanel();

    private String findNextIconPath = "../images/下.png";
    private String findPreviousIconPath = "../images/上.png";
    private String exitIconPath = "../images/错误.png";

    public FindAndReplaceDialog() {
        super();
        this.setLayout(new BorderLayout());

        // 展开查找和替换对话框
        switchButton.addActionListener(e -> {
            switchMode();
        });

        // 初始化布局
        initLayOut();
        // 初始化样式
        this.setBackground(Color.WHITE);
        try {
            initUI();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // 监听焦点事件
        findTextField.addFocusListener(new java.awt.event.FocusListener() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (findTextField.getForeground().equals(Color.GRAY)) {
                    findTextField.setText(""); // 清空提示文字
                    findTextField.setForeground(Color.BLACK); // 设置文本颜色为黑色
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (findTextField.getText().isEmpty()) {
                    findTextField.setText("查找内容"); // 如果用户没有输入内容，恢复提示文字
                    findTextField.setForeground(Color.GRAY); // 恢复灰色文字
                }
            }
        });
        replaceTextField.addFocusListener(new java.awt.event.FocusListener() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (replaceTextField.getForeground().equals(Color.GRAY)) {
                    replaceTextField.setText(""); // 清空提示文字
                    replaceTextField.setForeground(Color.BLACK); // 设置文本颜色为黑色
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (replaceTextField.getText().isEmpty()) {
                    replaceTextField.setText("替换为"); // 如果用户没有输入内容，恢复提示文字
                    replaceTextField.setForeground(Color.GRAY); // 恢复灰色文字
                }
            }
        });

        replacePanel.setVisible(false);

        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(findPanel, BorderLayout.NORTH);
        centerPanel.add(replacePanel, BorderLayout.SOUTH);

        // 退出按钮
        exitButton.addActionListener(e -> {
            this.setVisible(false);
        });

        this.add(switchButton, BorderLayout.WEST);
        this.add(centerPanel, BorderLayout.CENTER);
        this.add(exitButton, BorderLayout.EAST);
    }

    private void switchMode() {
        if (switchButton.getText().equals("查找")) {
            switchButton.setText("替换");
            initButtonFunction();
            replacePanel.setVisible(true);
        } else {
            switchButton.setText("查找");
            replacePanel.setVisible(false);
        }
    }

    private void initLayOut() {
        // 查找栏
        findPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // 查找栏 输入区域
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 8.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        findPanel.add(findTextField, gbc);

        // 查找栏 按钮区域
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        findPanel.add(findNextButton, gbc);

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        findPanel.add(findPreviousButton, gbc);

        // 替换栏
        replacePanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();

        // 查找栏 输入区域
        gbc2.gridx = 0;
        gbc2.gridy = 0;
        gbc2.weightx = 8.0;
        gbc2.fill = GridBagConstraints.HORIZONTAL;
        replacePanel.add(replaceTextField, gbc2);
        // 查找栏 按钮区域
        gbc2.gridx = 1;
        gbc2.weightx = 1.0;
        replacePanel.add(replaceButton, gbc2);

        gbc2.gridx = 2;
        gbc2.weightx = 1.0;
        replacePanel.add(replaceAllButton, gbc2);
    }

    private void initUI() throws IOException {
        findPanel.setBackground(Color.WHITE);
        replacePanel.setBackground(Color.WHITE);
        initTextFieldUI();
        initButtonUI();
    }

    private void initButtonUI() throws IOException {
        setButtonUI(findNextButton);
        setButtonUI(switchButton);
        setButtonUI(findPreviousButton);
        setButtonUI(replaceButton);
        setButtonUI(replaceAllButton);
        setButtonUI(exitButton);
        findNextButton.setSize(150, 40);
        findPreviousButton.setSize(150, 40);
        replaceButton.setSize(150, 40);
        replaceAllButton.setSize(150, 40);

        findNextButton.setIcon(new ScaledIcon(ImageIO.read(Objects.requireNonNull(Markora.class.getResource(findNextIconPath))),
                15, 15));
        findPreviousButton.setIcon(new ScaledIcon(ImageIO.read(Objects.requireNonNull(Markora.class.getResource(findPreviousIconPath))),
                15, 15));
        exitButton.setIcon(new ScaledIcon(ImageIO.read(Objects.requireNonNull(Markora.class.getResource(exitIconPath))), 16, 16));
    }

    private void initTextFieldUI() {
        setTextFieldUI(findTextField);
        setTextFieldUI(replaceTextField);
    }

    private void setTextFieldUI(JTextField textField) {
        textField.setSize(800, 40);
        Font SourceHanSansSC = FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 16, Font.BOLD);
        textField.setFont(SourceHanSansSC);
        textField.setForeground(Color.GRAY);
    }

    private void setButtonUI(JButton button) {
        Font SourceHanSansSC = FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 16, Font.BOLD);
        button.setFont(SourceHanSansSC);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        addHoverEffect(button);
    }

    // 为按钮添加鼠标悬停效果，改变按钮背景颜色为灰色
    private void addHoverEffect(JButton button) {
        button.setContentAreaFilled(true); // 启用按钮背景填充
        button.setBackground(Color.WHITE); // 设置默认背景颜色（没有悬停时的颜色）

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(230, 230, 230)); // 鼠标悬停时，背景变为灰色
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(Color.WHITE); // 鼠标离开时，恢复背景颜色
            }
        });
    }

    public String getFindText() {
        return findTextField.getText();
    }

    public String getReplaceText() {
        return replaceTextField.getText();
    }

    public Color getFindTextColor() {
        return findTextField.getForeground();
    }

    public Color getReplaceTextColor() {
        return replaceTextField.getForeground();
    }

    public void initButtonFunction() {
        EditOperations editOperations = new EditOperations(Markora.getCurrentInstance().getEditArea().getTextEditArea());

        findNextButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                editOperations.findNext();
            }
        });

        findPreviousButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                editOperations.findPrevious();
            }
        });

        replaceButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                // 替换当前
                editOperations.replace();
            }
        });

        replaceAllButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                // 替换全部
                editOperations.replaceAll();
            }
        });
    }
}
