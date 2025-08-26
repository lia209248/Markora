package Markora.Tool.Editor;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.Stack;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

import Markora.Markora;
import Markora.Tool.Markdown.MarkdownUtils;

import Markora.UI.EditArea;
import Markora.UI.FindAndReplaceDialog;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import com.vladsch.flexmark.util.ast.Node;


public class EditOperations {

    // 撤销和重做栈
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    private JTextArea textArea;

    public EditOperations(JTextArea textArea) {
        this.textArea = textArea;
        setupUndoListener();   //撤销所需的存储监听器
        setupKeyBindings();   //设置快捷键
        undoStack.push(textArea.getText());  // 初始化撤销栈
    }

    private void setupUndoListener() {
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                scheduleUpdateUndoState();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                scheduleUpdateUndoState();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                scheduleUpdateUndoState();
            }

            public void scheduleUpdateUndoState() {
                SwingUtilities.invokeLater(() -> updateUndoState());
            }
        });
    }

    private void setupKeyBindings(){
        InputMap inputMap = textArea.getInputMap(JComponent.WHEN_FOCUSED);
        ActionMap actionMap = textArea.getActionMap();

        // 设置撤销快捷键
        inputMap.put(KeyStroke.getKeyStroke("ctrl Z"), "undo");
        actionMap.put("undo", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {
                undo();
            }
        });

        // 设置重做快捷键
        inputMap.put(KeyStroke.getKeyStroke("ctrl Y"), "redo");
        actionMap.put("redo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                redo();
            }
        });

        // 设置剪切快捷键
        inputMap.put(KeyStroke.getKeyStroke("ctrl X"), "cut");
        actionMap.put("cut", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cut();
            }
        });

        // 设置复制快捷键
        inputMap.put(KeyStroke.getKeyStroke("ctrl C"), "copy");
        actionMap.put("copy", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                copy();
            }
        });

        // 设置粘贴快捷键
        inputMap.put(KeyStroke.getKeyStroke("ctrl V"), "paste");
        actionMap.put("paste", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paste();
            }
        });

        // 设置全选快捷键
        inputMap.put(KeyStroke.getKeyStroke("ctrl A"), "selectAll");
        actionMap.put("selectAll", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectAll();
            }
        });
    }

    // 更新撤销状态
    private void updateUndoState() {
        String currentText = textArea.getText();

        // 确保只在文本发生改变时才更新撤销栈
        if (undoStack.isEmpty() || !undoStack.peek().equals(currentText)) {
            undoStack.push(currentText);
            redoStack.clear(); // 在新编辑时清空重做栈
        }
    }

    // 选择全部
    public void selectAll() {
        textArea.selectAll();
    }

    // 删除选中的文本
    public void delete() {
        textArea.replaceSelection("");
    }

    // 删除特定范围的文本
    public void deleteRange() {
        int start = Math.min(textArea.getCaret().getDot(), textArea.getCaret().getMark());
        int end = Math.max(textArea.getCaret().getDot(), textArea.getCaret().getMark());
        textArea.replaceRange("", start, end);
    }



    // 处理空格与换行
    public void handleSpaceAndNewLine() {
        // 处理空格和换行的逻辑
        String text = textArea.getText();
        text = text.replaceAll("\\s+", " "); // 将多个空格替换为单个空格
        textArea.setText(text.trim()); // 去除首尾空格
    }

    // 执行撤销操作

    /**
     * 执行撤销操作
     * @Update: 2024/12/26 11:44 Wang Yuzhen 修复逻辑
     */
    public void undo() {
        if (undoStack.size() > 1) {
            redoStack.push(undoStack.pop()); // 将当前状态推送到重做栈
            textArea.setText(undoStack.peek()); // 恢复到上一个状态
        }
    }

    // 执行重做操作

    /**
     * 执行重做操作
     * @Update: 2024/12/26 11:44 Wang Yuzhen 修复逻辑
     */
    public void redo() {
        if (!redoStack.isEmpty()) {
            textArea.setText(redoStack.pop()); // 恢复最后一个重做状态
            undoStack.push(textArea.getText()); // 将当前状态推送到撤销栈
        }
    }

    /**
     * 插入图片 有点bug
     * @author Pan hao
     */
    public void insertImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("选择图片");
        fileChooser.setFileFilter(new FileNameExtensionFilter("图像文件", "jpg", "jpeg", "png", "gif", "bmp"));

        int userSelection = fileChooser.showOpenDialog(null);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String fileName = selectedFile.getName();
            String destinationPath = "images(1)/" + fileName;

            //确保 images 文件夹存在
            File imagesDir = new File(getDestinationPath("images(1)"));
            if (!imagesDir.exists()) {
                imagesDir.mkdir(); // 创建文件夹
            }

            // 复制图片文件到 images 目录
            try {
                Files.copy(selectedFile.toPath(), new File(getDestinationPath(destinationPath)).toPath(), StandardCopyOption.REPLACE_EXISTING);

                // 使用资源路径构建 Markdown 标签
                String markdownImageTag = "![描述](" + getResourcePath(destinationPath) + ")\n";
                textArea.append(markdownImageTag);
                updateRenderAreaFromText(); // 更新预览区域
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "图片插入失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
        updateUndoState();
    }

    // Helper method to get the resource path
    private String getResourcePath(String path) {
        // 从 Markora 类获取资源的 URL
        URL resource = Markora.class.getResource("/" + path);
        // 如果资源存在，返回路径?
        return (resource != null) ? resource.toString() : "";
    }

    private String getDestinationPath(String path) {
        // 从 Markora 类获取资源的 URL
        String baseResourcePath = Markora.class.getResource("/").toString();
        baseResourcePath = baseResourcePath.substring(5); // 去除 "file:" 前缀
        return baseResourcePath + path;
    }

    /**
     * 更新渲染区域 这里解耦合了一下
     * @Update: 2024/12/17 15:35 Wang Yuzhen
     */
    public void updateRenderAreaFromText() {
        Markora markora = Markora.getCurrentInstance();
        EditArea editArea = markora.getEditArea();
        editArea.updateRenderAreaFromText();
    }

    // 剪切操作
    public void cut() {
        copy(); // 先复制被剪切的内容
        textArea.replaceSelection(""); // 删除选择的文本
        updateUndoState();
    }

    // 复制操作
    public void copy() {
        String selectedText = textArea.getSelectedText();
        if (selectedText != null) {
            StringSelection stringSelection = new StringSelection(selectedText);
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection, null);
        }
    }

    // 粘贴操作

    /**
     * 粘贴操作
     * @Update: 2024/12/26 9:21 Wang Yuzhen 对于已选择文本的粘贴进行了处理
     */
    public void paste() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable contents = clipboard.getContents(null);
            if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                String text = (String) contents.getTransferData(DataFlavor.stringFlavor);
                if (textArea.getSelectedText() != null) {
                    textArea.replaceSelection(text);
                } else {
                    textArea.insert(text, textArea.getCaretPosition());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        updateUndoState();
    }

    // 复制为纯文本
    public void copyAsPlainText() {
        String selectedText = textArea.getSelectedText();
        if (selectedText == null || selectedText.isEmpty()) {
            return; // 如果没有选择文本，直接返回
        }

        // 判断是否为 HTML
        if (isHtml(selectedText)) {
            String plainText = htmlToPlainText(selectedText);
            setClipboardContent(plainText);
        }
        // 判断是否为 Markdown
        else if (isMarkdown(selectedText)) {
            String plainText = markdownToPlainText(selectedText);
            setClipboardContent(plainText);
        } else {
            // 否则直接复制
            setClipboardContent(selectedText);
        }
    }

    /**
     * 复制为Markdown
     * @Assert html转为Markdown需要考虑
     * @Update: 2024/12/10 16:58 Wang Yuzhen
     */
    public void copyAsMarkdown() {
        String selectedText = textArea.getSelectedText();
        if (selectedText == null || selectedText.isEmpty()) {
            return; // 如果没有选择文本，直接返回
        }

        if (isHtml(selectedText)) {
            String markdownText = MarkdownUtils.convertHtmlToMarkdown(selectedText);
            setClipboardContent(markdownText);
        } else {
            // 否则直接转为Markdown
            String markdownText = convertPlainTextToMarkdown(selectedText);
            setClipboardContent(markdownText);
        }
    }


    // 复制为HTML
    public void copyAsHTML() {
        String selectedText = textArea.getSelectedText();
        if (selectedText == null || selectedText.isEmpty()) {
            return; // 如果没有选择文本，直接返回
        }

        String htmlText = MarkdownUtils.convertMarkdownToHtml(selectedText); // 这里需要考虑Markdown
        setClipboardContent(htmlText);
    }

    // 复制并简化格式
    private void copyAndSimplify() {
        String selectedText = textArea.getSelectedText();
        if (selectedText == null || selectedText.isEmpty()) {
            return; // 如果没有选择文本，直接返回
        }

        String simplifiedMarkdown = simplifyMarkdown(selectedText);
        setClipboardContent(simplifiedMarkdown);
    }

    // 粘贴为纯文本
    public void pasteAsPlainText() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable contents = clipboard.getContents(null);
            if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                String text = (String) contents.getTransferData(DataFlavor.stringFlavor);
                textArea.insert(text.replaceAll("\\<[^>]*>", "").trim(), textArea.getCaretPosition()); // 去除HTML标签
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setClipboardContent(String text) {
        StringSelection stringSelection = new StringSelection(text);
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(stringSelection, null);
    }

    // 设置剪贴板内容，支持指定类型
    //private void setClipboardContent(String text, String mimeType) {
    // StringSelection stringSelection = new StringSelection(text);
    // Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
    // StringSelection stringSelection = new StringSelection(text);
    // Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
    //clipboard.setContents(stringSelection, null);
    //clipboard.setContents(stringSelection, new Transferable() {
    //    @Override
    //   public DataFlavor[] getTransferDataFlavors() {
    //      return new DataFlavor[] {
    //               DataFlavor.stringFlavor, // 允许使用 stringFlavor
    //             new DataFlavor(mimeType, mimeType)
    //     };
    // }
//
    //  @Override
    //  public boolean isDataFlavorSupported(DataFlavor flavor) {
    //     return DataFlavor.stringFlavor.equals(flavor) || flavor.getMimeType().equals(mimeType);
    //  }

    //  @Override
    //  public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
    //      if (isDataFlavorSupported(flavor)) {
    //         return text;
    //     }
    //     throw new UnsupportedFlavorException(flavor);
    //   }
    // });
    //   }

    // 获取剪贴板内容
    private String getClipboardContent() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable transferable = clipboard.getContents(null);
            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String) transferable.getTransferData(DataFlavor.stringFlavor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void copyImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("选择要拷贝的图片");
        fileChooser.setFileFilter(new FileNameExtensionFilter("图像文件", "jpg", "jpeg", "png", "gif", "bmp"));

        int userSelection = fileChooser.showOpenDialog(null);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File sourceFile = fileChooser.getSelectedFile();
            String fileName = sourceFile.getName();
            String destinationPath = "images(1)/" + fileName; // 目标路径

            //确保 images 文件夹存在
            File imagesDir = new File(getDestinationPath("images(1)"));
            if (!imagesDir.exists()) {
                imagesDir.mkdirs(); // 创建文件夹
            }

            // 拷贝图片
            int attempts = 3;  // 重试次数
            while (attempts > 0) {
                try {
                    // 检查目标文件是否存在且未被占用
                    System.out.println("源文件路径: " + sourceFile.getAbsolutePath());
                    System.out.println("目标文件路径(处理前): " + destinationPath);
                    System.out.println("目标文件路径(处理后): " + getDestinationPath(destinationPath));
                    File destinationFile = new File(getDestinationPath(destinationPath));
                    System.out.println("目标文件路径: " + destinationFile.getAbsolutePath());
                    if (destinationFile.exists()) {
                        System.out.println("目标文件已存在: " + destinationPath);
                        // 可以添加选择是否覆盖的逻辑
                        destinationFile.delete();  // 删除现有文件
                    }

                    Files.copy(sourceFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    JOptionPane.showMessageDialog(null, "图片拷贝成功到 " + destinationPath, "成功", JOptionPane.INFORMATION_MESSAGE);
                    break;  // 如果成功，跳出重试循环
                } catch (IOException e) {
                    e.printStackTrace();
                    if (attempts == 1) {
                        JOptionPane.showMessageDialog(null, "图片拷贝失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                    } else {
                        try {
                            System.out.println("文件复制失败，正在重试... 还有 " + (attempts - 1) + " 次重试");
                            Thread.sleep(500);  // 等待 500 毫秒后重试
                        } catch (InterruptedException ex) {
                            ex.printStackTrace();
                        }
                    }
                }
                attempts--;
            }
        }
    }

    // 用于存储图像的 Transferable 实现
    static class TransferableImage implements Transferable {
        private final Image image;

        public TransferableImage(Image image) {
            this.image = image;
        }

        @Override
        public DataFlavor[] getTransferDataFlavors() {
            return new DataFlavor[]{DataFlavor.imageFlavor};
        }

        @Override
        public boolean isDataFlavorSupported(DataFlavor flavor) {
            return flavor.equals(DataFlavor.imageFlavor);
        }

        @Override
        public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
            if (!isDataFlavorSupported(flavor)) {
                throw new UnsupportedFlavorException(flavor);
            }
            return image;
        }
    }

    // 查找与替换

    /**
     * @author: Wang Yuzhen
     */
    public void findAndReplace() {
        Markora markora = Markora.getCurrentInstance();
        if (markora != null) {
            markora.setFindAndReplaceDialogVisible();
        }
    }

    /**
     * 替换
     */
//    public void replace() {
//        Markora markora = Markora.getCurrentInstance();
//        FindAndReplaceDialog findAndReplaceDialog = markora.getFindAndReplaceDialog();
//        String findText = findAndReplaceDialog.getFindText();
//        if (findAndReplaceDialog.getFindTextColor() == Color.GRAY) {
//            findText = "";
//        }
//        String replaceText = findAndReplaceDialog.getReplaceText();
//        if (findAndReplaceDialog.getReplaceTextColor() == Color.GRAY) {
//            replaceText = "";
//        }
//        String text = markora.getEditArea().getTextEditArea().getText();
//        if (textArea.getSelectedText() == null) {
//            int startPosition = textArea.getCaretPosition();
//            int index = text.indexOf(findText, startPosition); // 从当前光标位置开始查找
//        }
//        textArea.replaceSelection(replaceText);
//        find();
//        updateUndoState();
//    }

    /**
     * 替换
     */
    public void replace() {
        Markora markora = Markora.getCurrentInstance();
        FindAndReplaceDialog findAndReplaceDialog = markora.getFindAndReplaceDialog();
        String findText = findAndReplaceDialog.getFindText();
        if (findAndReplaceDialog.getFindTextColor() == Color.GRAY) {
            findText = "";
        }
        String replaceText = findAndReplaceDialog.getReplaceText();
        if (findAndReplaceDialog.getReplaceTextColor() == Color.GRAY) {
            replaceText = "";
        }
        String text = markora.getEditArea().getTextEditArea().getText();
        if (textArea.getSelectedText() == null) {
            int startPosition = textArea.getCaretPosition();
            int index = text.indexOf(findText, startPosition); // 从当前光标位置开始查找
        }
        textArea.setText(text.replaceFirst(findText, replaceText));
        textArea.setCaretPosition(textArea.getCaretPosition() + replaceText.length());
        find();
        updateUndoState();
    }

    public void find() {
        // 获取当前的 Markora 实例
        Markora markora = Markora.getCurrentInstance();
        // 获取查找和替换对话框
        FindAndReplaceDialog findAndReplaceDialog = markora.getFindAndReplaceDialog();

        // 获取查找文本
        String findText = findAndReplaceDialog.getFindText();
        // 如果查找文本颜色为灰色，则视为未输入
        if (findAndReplaceDialog.getFindTextColor() == Color.GRAY) {
            findText = "";
        }

        // 获取文本区域中的文本
        String text = markora.getEditArea().getTextEditArea().getText();
        int startPosition = textArea.getSelectionEnd(); // 默认从选中区域的结束位置开始查找

        // 如果没有选中任何文本，则从光标位置开始查找
        if (textArea.getSelectedText() == null) {
            startPosition = textArea.getCaretPosition();
            // 如果光标位置超过文本长度，则重置为0
            if (startPosition >= text.length()) {
                startPosition = 0;
            }
        } else if (!textArea.getSelectedText().equals(findText)) {
            startPosition = 0; // 如果选中的文本不是查找文本，重置为0
        }

        // 从当前光标位置开始查找
        int index = text.indexOf(findText, startPosition);

        // 如果找到匹配的文本
        if (index != -1) {
            // 选中找到的文本
            textArea.select(index, index + findText.length());
            // 确保 JTextArea 突出显示
            textArea.requestFocus();
        } else {
            // 如果未找到匹配文本，弹出提示框
            JOptionPane.showMessageDialog(null, "文档搜索完毕，未发现待查找/被替换文本", "查找", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void findNext() {
        find();
    }

    public void findPrevious() {
        Markora markora = Markora.getCurrentInstance();
        FindAndReplaceDialog findAndReplaceDialog = markora.getFindAndReplaceDialog();
        String findText = findAndReplaceDialog.getFindText();
        if (findAndReplaceDialog.getFindTextColor() == Color.GRAY) {
            findText = "";
        }
        String text = markora.getEditArea().getTextEditArea().getText();

        if (textArea.getSelectedText() == null) {
            int startPosition = textArea.getCaretPosition();
            if (startPosition >= text.length()) {
                startPosition = 0;
            }
            text = text.substring(0, startPosition);
            int index = text.lastIndexOf(findText); // 从当前光标位置开始查找
            if (index != -1) {
                textArea.select(index, index + findText.length());
                textArea.requestFocus(); // 确保 JTextArea 突出显示
            } else {
                JOptionPane.showMessageDialog(null, "文档搜索完毕，未发现待查找/被替换文本", "查找", JOptionPane.INFORMATION_MESSAGE);
            }
        } else if (!Objects.equals(textArea.getSelectedText(), findText)) {
            int startPosition = textArea.getSelectionStart();
            if (startPosition >= text.length()) {
                startPosition = 0;
            }
            text = text.substring(0, startPosition);
            int index = text.lastIndexOf(findText); // 从当前光标位置开始查找
            if (index != -1) {
                textArea.select(index, index + findText.length());
                textArea.requestFocus(); // 确保 JTextArea 突出显示
            } else {
                JOptionPane.showMessageDialog(null, "文档搜索完毕，未发现待查找/被替换文本", "查找", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            int startPosition = textArea.getSelectionStart();
            if (startPosition >= text.length()) {
                startPosition = 0;
            }
            text = text.substring(0, startPosition);
            int index = text.lastIndexOf(findText); // 从当前光标位置开始查找
            if (index != -1) {
                textArea.select(index, index + findText.length());
                textArea.requestFocus(); // 确保 JTextArea 突出显示
            } else {
                JOptionPane.showMessageDialog(null, "文档搜索完毕，未发现待查找/被替换文本", "查找", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    public void replaceAll() {
        Markora markora = Markora.getCurrentInstance();
        FindAndReplaceDialog findAndReplaceDialog = markora.getFindAndReplaceDialog();
        String findText = findAndReplaceDialog.getFindText();
        String replaceText = findAndReplaceDialog.getReplaceText();
        String text = markora.getEditArea().getTextEditArea().getText();
        textArea.setText(text.replaceAll(findText, replaceText));
        updateUndoState();
    }

    // 辅助方法：检查文本颜色并返回有效文本
    private String getValidText(String text, Color color) {
        return (color == Color.GRAY) ? "" : text;
    }

    // 判断文本是否为 HTML

    /**
     * 判断文本是否为HTML
     * 这里需要更复杂一点，这里判断太简单了
     * @param text 文本
     * @return 是否为HTML
     * @Update: 2024/12/10 16:58 Wang Yuzhen
     */
    private boolean isHtml(String text) {
        String htmlPattern = "<(\"[^\"]*\"|'[^']*'|[^'\">])*>"; // 简单的 HTML 正则表达式
        return text.matches("(?s).*" + htmlPattern + ".*");
    }

    // HTML 转为纯文本
    private String htmlToPlainText(String html) {
        Document doc = Jsoup.parse(html);
        return doc.text(); // 返回清理后的纯文本
    }

    // HTML 转回 Markdown（需要自己实现或使用库来转换）

    /**
     * 这个可以使用flexMark自定义实现，已经实现完了
     * @param html
     * @return
     */
    private String htmlToMarkdown(String html) {
        Document doc = Jsoup.parse(html);
        StringBuilder markdownBuilder = new StringBuilder();

        // 遍历文档的子节点
        doc.body().childNodes().forEach(node -> {
            if (node instanceof Element) {
                Element element = (Element) node;
                switch (element.tagName()) {
                    case "p":
                        markdownBuilder.append(element.text()).append("\n\n");
                        break;
                    case "h1":
                        markdownBuilder.append("# ").append(element.text()).append("\n");
                        break;
                    case "h2":
                        markdownBuilder.append("## ").append(element.text()).append("\n");
                        break;
                    case "h3":
                        markdownBuilder.append("### ").append(element.text()).append("\n");
                        break;
                    case "ul":
                        element.children().forEach(li -> markdownBuilder.append("- ").append(li.text()).append("\n"));
                        break;
                    case "ol":
                        int count = 1;
                        for (Element li : element.children()) {
                            markdownBuilder.append(count++).append(". ").append(li.text()).append("\n");
                        }
                        break;
                    case "strong":
                        markdownBuilder.append("**").append(element.text()).append("**");
                        break;
                    case "em":
                        markdownBuilder.append("_").append(element.text()).append("_");
                        break;
                    // 添加更多的处理逻辑如 img, a, blockquote 等等
                    default:
                        // 可选：处理未特别处理的标签
                        break;
                }
            } else if (node instanceof org.jsoup.nodes.TextNode) {
                // 处理文本节点
                markdownBuilder.append(((org.jsoup.nodes.TextNode) node).text());
            }
        });

        return markdownBuilder.toString().trim();
    }

    // 判断文本是否为 Markdown（简单示例）
    // 其实纯文本就可以认为是一种Markdown格式，这里可以根据需求调整判断条件
    private boolean isMarkdown(String text) {
        return !isHtml(text); // 这里可以根据需求调整判断条件
    }

    // Markdown 转为纯文本

    /**
     * Markdown转化为纯文本
     * @param markdown Markdown文本
     * @return 纯文本
     */
    private String markdownToPlainText(String markdown) {
        return MarkdownUtils.convertMarkdownToPlainText(markdown);
    }

    // 文本转为 HTML

    /**
     * 文本转为HTML
     * @param plainText 纯文本
     * @return HTML
     */
    private String convertPlainTextToHtml(String plainText) {
        StringBuilder sb = new StringBuilder();
        sb.append("<p>").append(plainText).append("</p>");
        return sb.toString(); // 返回简单的 HTML 格式
    }

    // 文本转为 Markdown

    /**
     * 文本不用转为Markdown 直接返回
     * @param plainText
     * @return Markdown
     */
    private String convertPlainTextToMarkdown(String plainText) {
        // 使用一些类型的 Markdown 语法简单的格式化
//        return "* " + plainText.replace("\n", "\n* "); // 将每行格式化为 Markdown 项
        return plainText;
    }

    /**
     * 简化 Markdown
     * @param markdown
     * @return 简化后的 Markdown
     * @Update: 2024/12/10 16:31 Wang Yuzhen
     */
    private String simplifyMarkdown(String markdown) {
        // 使用 FlexMark 将 Markdown 转换为 HTML，然后再解析回 Markdown
        Node document = MarkdownUtils.parseMarkdown(markdown); // 解析 Markdown 为 AST
        String html = MarkdownUtils.renderHtml(document); // 渲染为 HTML

        // 从 HTML 返回 Markdown
        return MarkdownUtils.convertHtmlToMarkdown(html);
    }
}
