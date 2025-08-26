package Markora;

import Markora.Tool.Files.*;
import Markora.UI.*;
import Markora.UI.Button.UncoverSideButton;
import Markora.UI.Menu.EditMenu;
import Markora.UI.Menu.FileMenu;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.plaf.basic.BasicSplitPaneDivider;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class Markora extends Component {

    // 可用变量
    private static final int WINDOW_OFFSET = 30; // 新建窗口偏移量
    private static ArrayList<Markora> instances = new ArrayList<>(); // 管理所有打开的 Markora 实例
    private static final String APPTitle = "Markora";
    private boolean discoverSideArea = true;

    // 主窗口
    public MainWindow mainWindow;
    // 编辑区域
    EditArea editArea;
    // 顶层菜单栏
    TopMenuBar topMenuBar;
    // 顶层菜单区域
    JPanel menuPanel;
    // 查找和对话栏
    FindAndReplaceDialog findAndReplaceDialog;
    // 侧边区域
    SideArea sideArea = new SideArea();
    // 主体区域
    JPanel mainArea = new JPanel();
    // 分栏
    JSplitPane splitPane;
    // 每个窗口独立的文件管理器
    private OpenFileManager openFileManager;

    public Markora() {
        // 初始化文件管理器
        mainWindow = new MainWindow(APPTitle, this);
        mainWindow.setIconImage(new ImageIcon(Objects.requireNonNull(getClass().getResource("../images/Markora-logo.jpg"))).getImage());
        mainWindow.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        // 设置窗口关闭监听
        mainWindow.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                // 检查是否需要保存文件
                if (!editArea.getFile().getisSaved()) {
                    // 如果文件未保存，弹出提示框
                    int response = JOptionPane.showConfirmDialog(
                            mainWindow,  // 父组件为当前窗口
                            "文件未保存，是否保存文件？",  // 提示内容
                            "保存文件",  // 提示框标题
                            JOptionPane.YES_NO_CANCEL_OPTION,  // 提供三个选项：保存、放弃、取消
                            JOptionPane.WARNING_MESSAGE  // 提示框类型
                    );

                    if (response == JOptionPane.YES_OPTION) {
                        // 用户选择保存文件
                        FileOperations fileOperations = new FileOperations();
                        fileOperations.saveFile();
                        mainWindow.dispose();  // 关闭窗口
                    } else if (response == JOptionPane.NO_OPTION) {
                        // 用户选择不保存，直接关闭窗口
                        mainWindow.dispose();
                    } else{
                        return;
                    }
                    // 如果用户选择取消，什么都不做，保持窗口打开
                } else {
                    // 如果文件已保存，直接关闭窗口
                    mainWindow.dispose();
                }
                instances.remove(Markora.this); // 移除当前实例
                checkAndExit(); // 检查是否需要退出程序
            }
        });

        editArea = new EditArea(this);
        topMenuBar = new TopMenuBar(editArea);
        menuPanel = new JPanel();
        findAndReplaceDialog = new FindAndReplaceDialog();
        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sideArea, editArea);

        // 顶层区域
        menuPanel.setLayout(new BorderLayout());
        menuPanel.add(topMenuBar, BorderLayout.NORTH);
        menuPanel.add(findAndReplaceDialog, BorderLayout.SOUTH);
        findAndReplaceDialog.setVisible(false);

        switchSideStatus(); // 默认隐藏侧边栏

        mainArea.setLayout(new BorderLayout());
        mainArea.add(splitPane, BorderLayout.CENTER);

        // 显示窗口 配置
        mainWindow.add(menuPanel, BorderLayout.NORTH);
        mainWindow.add(mainArea, BorderLayout.CENTER);
        // 设置窗口位置
        setInitialPosition(mainWindow);
        mainWindow.setVisible(true);
        // 将当前实例加入列表
        instances.add(this);
        setActiveWindow();

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setActiveWindow();
            }
        });
    }

    public void setActiveWindow() {
        instances.remove(this);
        instances.add(this);
    }

    /**
     * 切换侧边区域的显示状态
     */
    public void switchSideStatus() {
        discoverSideArea = !discoverSideArea;
        sideArea.setVisible(discoverSideArea);
        if (discoverSideArea) {
            splitPane.setDividerSize(2); // 设置分割线的厚度为2像素
            splitPane.setDividerLocation(180); // 默认分隔位置
            splitPane.setResizeWeight(0.2); // 分隔权重
            splitPane.setUI(new BasicSplitPaneUI() {
                @Override
                public BasicSplitPaneDivider createDefaultDivider() {
                    return new BasicSplitPaneDivider(this) {
                        @Override
                        public void paint(Graphics g) {
                            g.setColor(new Color(200, 200, 200)); // 设置分割线颜色
                            g.fillRect(0, 0, getSize().width, getSize().height);
                            super.paint(g);
                        }
                    };
                }
            });
        } else {
            splitPane.setDividerSize(0); // 设置分割线为透明
            splitPane.setUI(new BasicSplitPaneUI() {
                @Override
                public BasicSplitPaneDivider createDefaultDivider() {
                    return new BasicSplitPaneDivider(this) {
                        @Override
                        public void paint(Graphics g) {
                            g.setColor(new Color(0, 0, 0, 0)); // 设置分割线颜色为透明
                            g.fillRect(0, 0, getSize().width, getSize().height);
                            super.paint(g);
                        }
                    };
                }
            });
        }
        mainArea.revalidate();
        mainArea.repaint();
    }

    /**
     * 设置窗口的初始位置
     *
     * @param window 需要设置位置的窗口
     */
    private void setInitialPosition(MainWindow window) {
        if (instances.isEmpty()) {
            // 如果是第一个窗口，则居中显示
            window.setLocationRelativeTo(null);
        } else {
            // 获取最后一个窗口的位置
            MainWindow lastWindow = instances.get(instances.size() - 1).mainWindow;
            Point lastLocation = lastWindow.getLocation();

            // 计算新窗口的位置
            int newX = lastLocation.x + WINDOW_OFFSET;
            int newY = lastLocation.y + WINDOW_OFFSET;

            // 检查屏幕边界
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            if (newX + window.getWidth() > screenSize.width) {
                newX = 0; // 回到左边
            }
            if (newY + window.getHeight() > screenSize.height) {
                newY = 0; // 回到顶部
            }

            window.setLocation(newX, newY);
        }
    }

    /**
     * 检查是否需要退出程序
     */
    private void checkAndExit() {
        if (instances.isEmpty()) {
            System.exit(0);
        }
    }


    public EditArea getEditArea() {
        return editArea;
    }

    /**
     * 获取当前窗口的文件管理器
     */
    public OpenFileManager getOpenFileManager() {
        return openFileManager;
    }

    /**
     *获取当前活动的窗口实例
     */
    public static Markora getCurrentInstance() {
        KeyboardFocusManager manager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
        Window activeWindow = manager.getFocusedWindow();

        if (activeWindow instanceof MainWindow) {
            return ((MainWindow) activeWindow).getMarkora();
        } else {
            return instances.getLast();
        }
    }

    public MainWindow getMainWindow() {
        return mainWindow;
    }

    /**
     * 获得sideArea
     */
    public SideArea getSideArea() {
        return this.sideArea;
    }

    /**
     * 获得所有应用程序实例
     */
    public static ArrayList<Markora> getInstances(){
        return instances;
    }

    /**
     * 获得文件菜单
     * @return 文件菜单
     * @author Wang Yuzhen
     * @time 2024-12-10 14:08
     */
    public FileMenu getFileMenu() {
        return topMenuBar.getFileMenu();
    }

    /**
     * 获得编辑菜单
     * @return 编辑菜单
     * @author Wang Yuzhen
     * @time 2024-12-10 14:10
     */
    public EditMenu getEditMenu() {
        return topMenuBar.getEditMenu();
    }

    public void setFindAndReplaceDialogVisible() {
        findAndReplaceDialog.initButtonFunction();
        findAndReplaceDialog.setVisible(true);
    }

    public boolean getDiscoverStatus() {
        return discoverSideArea;
    }

    public FindAndReplaceDialog getFindAndReplaceDialog() {
        return findAndReplaceDialog;
    }

    public JPanel getMainArea() {
        return mainArea;
    }

    public JSplitPane getSplitPane() {
        return splitPane;
    }

    public StatusBar getStatusBar() {
        return editArea.getStatusBar();
    }

    public TopMenuBar getTopMenuBar() {
        return topMenuBar;
    }
}
