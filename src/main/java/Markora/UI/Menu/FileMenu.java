package Markora.UI.Menu;

import javax.swing.*;
import Markora.Tool.Files.*;
import Markora.UI.Menu.ExportMenu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FileMenu extends TopMenu {

    // 文件菜单项
    JMenuItem newFile = new JMenuItem("新建");
    JMenuItem newWindow = new JMenuItem("新建窗口");
    JMenuItem openFile = new JMenuItem("打开...");
    JMenuItem openDir = new JMenuItem("打开文件夹...");
    JMenuItem quickOpenFile = new JMenuItem("快速打开");
//    JMenuItem openRecentFile = new JMenuItem("打开最近文件");
    OpenRecentMenu openRecentFile = new OpenRecentMenu("打开最近文件");
    JMenuItem saveFile = new JMenuItem("保存");
    JMenuItem saveAsFile = new JMenuItem("另存为...");
    JMenuItem moveToFile = new JMenuItem("移动到");
    JMenuItem saveAllFile = new JMenuItem("保存全部打开的文件");
    JMenuItem propertiesFile = new JMenuItem("属性");
    JMenuItem openLocationFile = new JMenuItem("打开文件位置");
    JMenuItem displaySideFile = new JMenuItem("在侧边栏中显示");
    JMenuItem deleteFile = new JMenuItem("删除");
    JMenuItem importFile = new JMenuItem("导入");
    ExportMenu exportFile = new ExportMenu("导出");
    JMenuItem printFile = new JMenuItem("打印");
    JMenuItem preferenceSet = new JMenuItem("偏好设置");
    JMenuItem closeFile = new JMenuItem("关闭");
    
    public FileMenu(String title) {
        super(title);

        // 设置快捷键
        newFile.setAccelerator(KeyStroke.getKeyStroke("ctrl N"));
        newWindow.setAccelerator(KeyStroke.getKeyStroke("ctrl shift N"));
        openFile.setAccelerator(KeyStroke.getKeyStroke("ctrl O"));
        quickOpenFile.setAccelerator(KeyStroke.getKeyStroke("ctrl P"));
        saveFile.setAccelerator(KeyStroke.getKeyStroke("ctrl S"));
        saveAsFile.setAccelerator(KeyStroke.getKeyStroke("ctrl shift S"));
        printFile.setAccelerator(KeyStroke.getKeyStroke("alt shift P"));
        preferenceSet.setAccelerator(KeyStroke.getKeyStroke("ctrl ,"));
        closeFile.setAccelerator(KeyStroke.getKeyStroke("ctrl W"));

        //设置监听器
        FileOperations fileOperations = new FileOperations();
        newFile.addActionListener(e -> fileOperations.newFile());
        newWindow.addActionListener(e -> fileOperations.newWindow());
        openFile.addActionListener(e -> fileOperations.openFile());
        openDir.addActionListener(e -> fileOperations.openDir());
        quickOpenFile.addActionListener(e -> fileOperations.quickOpenFile());

        saveFile.addActionListener(e -> fileOperations.saveFile());
        saveAsFile.addActionListener(e -> fileOperations.saveAsFile());
        moveToFile.addActionListener(e -> fileOperations.moveToFile());
        saveAllFile.addActionListener(e -> fileOperations.saveAllFile());
        propertiesFile.addActionListener(e -> fileOperations.propertiesFile());
        openLocationFile.addActionListener(e -> fileOperations.openLocationFile());
        displaySideFile.addActionListener(e -> fileOperations.displaySideFile());
        deleteFile.addActionListener(e -> fileOperations.deleteFile());
        importFile.addActionListener(e -> fileOperations.importFile());
        printFile.addActionListener(e -> fileOperations.printFile());
        preferenceSet.addActionListener(e -> fileOperations.preferenceSet());
        closeFile.addActionListener(e -> fileOperations.closeFile());

        // 禁用菜单项
        quickOpenFile.setEnabled(false);
        propertiesFile.setEnabled(false);
        importFile.setEnabled(false);
        printFile.setEnabled(false);
        preferenceSet.setEnabled(false);

        // 添加文件菜单项
        add(newFile);
        add(newWindow);
        addSeparator();
        add(openFile);
        add(openDir);
        addSeparator();
        add(quickOpenFile);
        add(openRecentFile);
        addSeparator();
        add(saveFile);
        add(saveAsFile);
        add(moveToFile);
        add(saveAllFile);
        addSeparator();
        add(propertiesFile);
        add(openLocationFile);
        add(displaySideFile);
        add(deleteFile);
        addSeparator();
        add(importFile);
        add(exportFile);
        add(printFile);
        addSeparator();
        add(preferenceSet);
        add(closeFile);
    }
}
