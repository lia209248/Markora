package Markora.Tool.Files;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
import java.io.File;

public class FileAnalyze {
    /**
     * 创建文件树
     * @param path 文件路径
     * @return 文件树的根节点
     */
    public static DefaultMutableTreeNode createTree(String path) {
        File file = new File(path);
        DefaultMutableTreeNode root = new DefaultMutableTreeNode(file.getName());
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    root.add(createTree(f.getAbsolutePath()));
                }
            }
        }
        return root;
    }

    /**
     * 递归获取树节点的文件路径
     * @param node 当前节点
     * @param rootPath 文件树的根目录路径
     * @return 节点对应的文件路径
     */
    public static String getFilePath(DefaultMutableTreeNode node, String rootPath) {
        // 获取当前节点的文件或目录
        Object userObject = node.getUserObject();
        // 获取文件的相对路径
        String relativePath = ((String) userObject).toString();

        // 如果节点不是根节点，则继续递归拼接父目录的路径
        DefaultMutableTreeNode parentNode = (DefaultMutableTreeNode) node.getParent();
        if (parentNode == null) {
            return rootPath;
        } else {
            return getFilePath(parentNode, rootPath) + File.separator + relativePath;
        }
    }

    /**
     * 创建初始文件树
     * @return 初始文件树的根节点
     */
    public DefaultMutableTreeNode createInitialTree() {
        return new DefaultMutableTreeNode("未命名目录");
    }

    /**
     * 创建文件树的JTree
     * @param path 文件路径
     * @return 文件树的JTree
     */
    public static JTree createJTree(String path) {
        JTree tree = new JTree(createTree(path));
        tree.setRootVisible(false);
        tree.setShowsRootHandles(true);
        tree.setBackground(new Color(200, 200, 200));
        return tree;
    }

    /**
     * 创建初始文件树的JTree
     * @return 初始文件树的JTree
     */
    public JTree createInitialJTree() {
        JTree tree = new JTree(createInitialTree());
        tree.setRootVisible(false);
        tree.setShowsRootHandles(true);
        tree.setBackground(new Color(200, 200, 200));
        return tree;
    }

    /**
     * 添加文件到目录
     * @param root 目录根节点
     * @param file 文件
     */
    public void addFileToDirectory(DefaultMutableTreeNode root, File file) {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode(file.getName());
        root.add(node);
    }
}
