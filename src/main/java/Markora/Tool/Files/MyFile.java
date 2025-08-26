package Markora.Tool.Files;

import Markora.Markora;

import javax.swing.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.io.*;
import java.util.*;

public class MyFile {
    private String fileName; // 文件名
    private String fileContent; // 文件内容 字符串形式
    private Map<String, Object> fileAttributes; // 文件属性
    private Path filePath; // 文件路径
    private boolean isSaved = true; // 文件是否已保存 默认尚未保存

    public MyFile() {}

    // 初始化文件信息 新建空文件
    public MyFile(String fileName) {
        this.fileName = fileName;
        if (!fileName.endsWith(".md")) { // 如果文件名不是以 .md 结尾，则添加 .md 后缀
            fileName += ".md";
        }
        this.fileContent = ""; // 新建文件内容为空
        this.filePath =null; // 文件路径
    }

    // 初始化文件信息 从文件路径中读取
    public MyFile(Path filePath) throws IOException {
        this.filePath = Paths.get(filePath.toUri());
        this.fileName = this.filePath.getFileName().toString();
        this.fileContent = Files.readString(this.filePath);
        this.fileAttributes = new HashMap<>();
        loadFileAttributes();
    }

    // 初始化文件信息 从文件对象中读取
    public MyFile(File file) {
        this.filePath = file.toPath();
        this.fileName = file.getName();
        this.fileAttributes = new HashMap<>();
        try {
            this.fileContent = FileMethods.readFileToString(file);
            loadFileAttributes();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 加载文件的各种属性
    private void loadFileAttributes() throws IOException {
        BasicFileAttributes attrs = Files.readAttributes(filePath, BasicFileAttributes.class);
        fileAttributes.put("isDirectory", attrs.isDirectory());
        fileAttributes.put("isRegularFile", attrs.isRegularFile());
        fileAttributes.put("size", attrs.size());
        fileAttributes.put("creationTime", attrs.creationTime());
        fileAttributes.put("lastModifiedTime", attrs.lastModifiedTime());
        fileAttributes.put("lastAccessTime", attrs.lastAccessTime());
    }

    public void reload(String newContent) throws IOException {
        Files.write(filePath, newContent.getBytes());
        loadFileAttributes();
        printFileInfo();
    }

    // 打印文件信息
    public void printFileInfo() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + fileAttributes.get("size") + " bytes");
        System.out.println("Is Directory: " + fileAttributes.get("isDirectory"));
        System.out.println("Is Regular File: " + fileAttributes.get("isRegularFile"));
        System.out.println("Creation Time: " + fileAttributes.get("creationTime"));
        System.out.println("Last Modified Time: " + fileAttributes.get("lastModifiedTime"));
    }


    // 监视文件变化
    public void watchFileChanges() throws IOException, InterruptedException {
        WatchService watchService = FileSystems.getDefault().newWatchService();
        Path parentDir = filePath.getParent();
        parentDir.register(watchService, StandardWatchEventKinds.ENTRY_MODIFY);

        while (true) {
            WatchKey key = watchService.take();
            for (WatchEvent<?> event : key.pollEvents()) {
                if (event.kind() == StandardWatchEventKinds.ENTRY_MODIFY) {
                    Path modifiedPath = (Path) event.context();
                    if (modifiedPath.equals(filePath.getFileName())) {
                        // 可以添加重新加载逻辑或回调处理文件变化
                        reload(Files.readString(filePath)); // 重新加载文件内容
                    }
                }
            }
            if (!key.reset()) {
                break;
            }
        }
    }

    public void setSaved(boolean saved){
        this.isSaved = saved;
    }

    public String getFileName() {
        return this.fileName;
    }

    public Path getFilePath(){
        return this.filePath;
    }

    public boolean getisSaved(){
        return this.isSaved;
    }

    public String GetFileContent(){
        return this.fileContent;
    }

    // 重写 equals 和 hashCode 方法，根据 filePath 去重
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MyFile myFile = (MyFile) o;
        return Objects.equals(filePath, myFile.filePath); // 基于 filePath 判断是否相同
    }

    @Override
    public int hashCode() {
        return Objects.hash(filePath); // 基于 filePath 生成 hashCode
    }

    @Override
    public String toString() {
        return fileName + " (" + filePath + ")";
    }

    /**
     * 获取文件路径的字符串形式
     * @return 文件路径的字符串形式
     * @author Wang Yuzhen
     * @time 2024-12-10 14:05
     */
    public String GetFilePathString() {
        return filePath.toString();
    }
}
