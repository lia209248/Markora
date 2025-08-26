package Markora.Tool.Files;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class OpenFileManager {
    // 文件路径作为键，MyFile 作为值
    private Map<String, MyFile> openFiles;
    private MyFile currentActiveFile; // 当前活动文件

    public OpenFileManager() {
        openFiles = new HashMap<>();
    }

    // 打开文件
    public File openFile(String filePath) {

        if (openFiles.containsKey(filePath)) {// 文件已经打开，直接返回
            return openFiles.get(filePath).getFilePath().toFile();
        }

        // 未打开
        MyFile fileNode = null;
        fileNode = new MyFile(new File(filePath));
        setCurrentActiveFile(filePath);
        openFiles.put(filePath, fileNode);
        return fileNode.getFilePath().toFile();
    }

    // 设置当前活动文件
    public void setCurrentActiveFile(String filePath) {
        MyFile file = openFiles.get(filePath);
        if (file != null) {
            currentActiveFile = file;
        }
    }

    // 获取当前活动文件
    public MyFile getCurrentActiveFile() {
        return currentActiveFile;
    }

    // 关闭文件
    public void closeFile(String filePath) {
        // 如果文件存在，移除文件
        if (openFiles.containsKey(filePath)) {
            openFiles.remove(filePath);
        }
    }

    // 获取文件
    public MyFile getFile(String filePath) {
        return openFiles.get(filePath);
    }

    // 判断文件是否已打开
    public boolean isFileOpened(String filePath) {
        return openFiles.containsKey(filePath);
    }

    // 获取所有已打开文件的路径
    public Map<String, MyFile> getAllOpenFiles() {
        return openFiles;
    }

    // 获取已打开文件的数量
    public int getOpenFileCount() {
        return openFiles.size();
    }

    // 清空所有打开的文件
    public void closeAllFiles() {
        openFiles.clear();
    }

}
