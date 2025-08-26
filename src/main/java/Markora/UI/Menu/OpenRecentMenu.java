package Markora.UI.Menu;

import Markora.Tool.Files.FileOperations;
import Markora.Tool.Files.MyFile;
import Markora.Tool.Files.RecentFilesManager;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.util.ArrayList;

/**
 * 打开最近文件菜单
 * 用于显示最近打开的文件
 * @Author: Wang Yuzhen
 * @Description: 打开最近文件菜单
 * @Date: Created in 14:22 2024/12/10
 */
public class OpenRecentMenu extends JMenu {
    JMenuItem openRecentCloseFile = new JMenuItem("打开最近关闭的文件");
    JMenuItem clearRecentFiles = new JMenuItem("清除最近文件");

    public OpenRecentMenu(String title) {
        super(title);
        openRecentCloseFile.addActionListener(e -> {
            ArrayList<MyFile> myfiles = RecentFilesManager.getRecentFiles();
            if (myfiles.isEmpty()) {
                return;
            }
            MyFile latestFile = myfiles.getLast();
            FileOperations fileOperations = new FileOperations();
            if (!latestFile.getFilePath().toFile().exists()) {
                // 提示文件不存在 弹出对话框
                JOptionPane.showMessageDialog(this, "路径对应的文件已不存在", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (latestFile.getFilePath().toFile().isDirectory()) {
                fileOperations.openDir(latestFile);
            } else {
                fileOperations.openFile(latestFile);
            }
        });
        clearRecentFiles.addActionListener(e -> {
            RecentFilesManager.clearRecentFiles();
            updateRecentFiles();
        });
        this.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                updateRecentFiles();
            }

            @Override
            public void menuDeselected(MenuEvent e) {

            }

            @Override
            public void menuCanceled(MenuEvent e) {

            }
        });
    }

    public void addRecentFile() {
        ArrayList<MyFile> recentFiles = RecentFilesManager.getRecentFiles();
        if (recentFiles.isEmpty()) {
            JMenuItem noRecentFile = new JMenuItem("无最近文件");
            noRecentFile.setEnabled(false);
            this.add(noRecentFile);
        } else {
            for (MyFile file : recentFiles) {
                JMenuItem recentFile = new JMenuItem(file.GetFilePathString());
                recentFile.addActionListener(e -> {
                    // 打开最近文件
                    FileOperations fileOperations = new FileOperations();
                    if (!file.getFilePath().toFile().exists()) {
                        // 提示文件不存在 弹出对话框
                        JOptionPane.showMessageDialog(this, "文件不存在", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if(file.getFilePath().toFile().isDirectory()){
                        fileOperations.openDir(file);
                    } else {
                        fileOperations.openFile(file);
                    }
                });
                this.add(recentFile);
            }
            this.addSeparator();
            this.add(clearRecentFiles);
        }
    }

    public void updateRecentFiles() {
        this.removeAll();
        this.add(openRecentCloseFile);
        this.addSeparator();
        addRecentFile();
        this.revalidate();
        this.repaint();
    }
}
