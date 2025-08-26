package Markora.Tool.Files;

import javax.swing.tree.DefaultMutableTreeNode;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyDirectory {
    private String dirName;
    private String dirPath;
    private List<MyFile> children;
    private Map<String, Object> dirAttributes;

    public MyDirectory(String dirPath) {
        this.dirPath = dirPath;
        this.dirName = new File(dirPath).getName();
        this.children=new ArrayList<>();
        this.dirAttributes = new HashMap<>();
        try {
            loadDicAttributes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // 加载文件夹的各种属性
    private void loadDicAttributes() throws IOException {
        BasicFileAttributes attrs = Files.readAttributes(Path.of(dirPath), BasicFileAttributes.class);
        dirAttributes.put("isDirectory", attrs.isDirectory());
        dirAttributes.put("isRegularFile", attrs.isRegularFile());
        dirAttributes.put("size", attrs.size());
        dirAttributes.put("creationTime", attrs.creationTime());
        dirAttributes.put("lastModifiedTime", attrs.lastModifiedTime());
        dirAttributes.put("lastAccessTime", attrs.lastAccessTime());
    }

    // 加载文件夹内容
    private void loadDirectoryContent() {
        File folder = new File(dirPath);
        File[] files = folder.listFiles();

        if (files != null) {
            for (File file : files) {
                MyFile childNode = null;
                childNode = new MyFile(file.getPath());
                children.add(childNode);
            }
        }
    }

    // 获取文件夹内容
    public List<MyFile> getChildren() {
        return children;
    }

    //将文件夹内容转化为DefaultMutableTreeNode结构
    public DefaultMutableTreeNode toTreeNode() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode(this);
        File folder = new File(dirPath);
        File[] files = folder.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    MyDirectory dirNode = new MyDirectory(file.getAbsolutePath());
                    root.add(dirNode.toTreeNode());  // 将子目录递归加入树中
                } else if (file.isFile()) {
                    MyFile fileNode = null;
                    fileNode = new MyFile(file.getAbsolutePath());
                    root.add(new DefaultMutableTreeNode(fileNode)); // 将文件添加到树中
                }
            }
        }
        return root;
    }

    public String getDirPath() {
        return dirPath;
    }
}
