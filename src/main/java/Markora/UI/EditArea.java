package Markora.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Insets;

import Markora.Markora;
import Markora.Tool.Editor.EditOperations;
import Markora.UI.Button.UncoverSideButton;
import Markora.UI.UIMaker.FontLoad;
import Markora.Tool.Files.MyFile;
import Markora.Tool.Markdown.MarkdownUtils;
import Markora.Tool.Para.ParaOperations;

import com.vladsch.flexmark.util.ast.Node;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.html.HTML;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

public class EditArea extends JPanel {

    // 文本编辑区域
    JTextArea textEditArea = new JTextArea();
    JScrollPane textEditScrollPane = new JScrollPane(textEditArea);
    // 实时预览区域
    JTextPane renderArea = new JTextPane();
    JScrollPane renderScrollPane = new JScrollPane(renderArea);
    // 分屏区域
    JSplitPane splitPane;
    // 底部状态栏
    StatusBar statusBar;

    private Markora markora;
    private MyFile myFile = new MyFile("Untitled.md");
    private EditOperations editOperations = new EditOperations(textEditArea);
    private ParaOperations paraOperations = new ParaOperations(textEditArea);
    private int viewMode = 2; // 0: 编辑模式 1: 预览模式 2: 分屏模式

    public EditArea(Markora markora) {
        super();
        this.markora = markora;
        statusBar = new StatusBar(new BorderLayout(), markora);

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                markora.setActiveWindow();
            }
        });

        // 文本编辑区域
        textEditArea.setBackground(Color.WHITE);
        textEditArea.setForeground(Color.BLACK);
        textEditArea.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 24f));
        textEditArea.setMargin(new Insets(40, 30, 40, 30));
        textEditScrollPane.setBorder(null);

        textEditArea.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                if (isSplitMode()) {
                    updateWordCount();
                    updateOutlineSchedule();
                    updateRenderAreaFromText();
                    myFile.setSaved(false);
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (isSplitMode()) {
                    updateWordCount();
                    updateOutlineSchedule();
                    updateRenderAreaFromText();
                    myFile.setSaved(false);
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                if (isSplitMode()) {
                    updateWordCount();
                    updateOutlineSchedule();
                    updateRenderAreaFromText();
                    myFile.setSaved(false);
                }
            }

            public void updateOutlineSchedule() {
                SwingUtilities.invokeLater(() -> {
                    markora.getSideArea().updateOutline();
                });
            }
        });

        // CSS
//        HTMLEditorKit htmlEditorKit = new HTMLEditorKit();
//        StyleSheet styleSheet = htmlEditorKit.getStyleSheet();
//        styleSheet.addRule("p { margin: 0; padding: 0; font-size: 24px; }");
//        styleSheet.addRule("pre { font-family: 'Source Code Pro', monospace; }");
//        styleSheet.addRule("code { font-family: 'Source Code Pro', monospace; }");
//        styleSheet.addRule("blockquote { margin: 0; padding: 0 1em; border-left: 4px solid #ddd; }");
//        styleSheet.addRule("table { border-collapse: collapse; }");
//        styleSheet.addRule("table th, table td { border: 1px solid #ddd; padding: 0.5em 1em; }");
//        styleSheet.addRule("table th { background-color: #f5f5f5; }");
//        styleSheet.addRule("table tr:nth-child(2n) { background-color: #f9f9f9; }");
//        styleSheet.addRule("table tr:nth-child(2n+1) { background-color: #fff; }");
//        styleSheet.addRule("img { max-width: 100%; height: auto; }");
//        styleSheet.addRule("a { color: #0366d6; text-decoration: none; }");
//        styleSheet.addRule("a:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:visited { color: #6e5494; }");
//        styleSheet.addRule("a:visited:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:active { color: #0366d6; }");
//        styleSheet.addRule("a:active:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:link { color: #0366d6; }");
//        styleSheet.addRule("a:link:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:focus { color: #0366d6; }");
//        styleSheet.addRule("a:focus:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:focus:active { color: #0366d6; }");
//        styleSheet.addRule("a:focus:active:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:focus:visited { color: #6e5494; }");
//        styleSheet.addRule("a:focus:visited:hover { text-decoration: underline; }");
//        styleSheet.addRule("a:focus:link { color: #0366d6; }");
//        styleSheet.addRule("a:focus:link:hover { text-decoration: underline; }");
//        styleSheet.addRule("html {\n" +
//                "    font-size: 16px;\n" +
//                "    -webkit-font-smoothing: antialiased;\n" +
//                "}\n" +
//                "\n" +
//                "body {\n" +
//                "    font-family: \"Source Han Sans SC\", sans-serif;\n" +
//                "    color: rgb(51, 51, 51);\n" +
//                "    line-height: 1.6;\n" +
//                "}\n" +
//                "\n" +
//                "a {\n" +
//                "    color: #4183C4;\n" +
//                "}\n" +
//                "h1,\n" +
//                "h2,\n" +
//                "h3,\n" +
//                "h4,\n" +
//                "h5,\n" +
//                "h6 {\n" +
//                "    position: relative;\n" +
//                "    margin-top: 1rem;\n" +
//                "    margin-bottom: 1rem;\n" +
//                "    font-weight: bold;\n" +
//                "    line-height: 1.4;\n" +
//                "    cursor: text;\n" +
//                "}\n" +
//                "h1:hover a.anchor,\n" +
//                "h2:hover a.anchor,\n" +
//                "h3:hover a.anchor,\n" +
//                "h4:hover a.anchor,\n" +
//                "h5:hover a.anchor,\n" +
//                "h6:hover a.anchor {\n" +
//                "    text-decoration: none;\n" +
//                "}\n" +
//                "h1 tt,\n" +
//                "h1 code {\n" +
//                "    font-size: inherit;\n" +
//                "}\n" +
//                "h2 tt,\n" +
//                "h2 code {\n" +
//                "    font-size: inherit;\n" +
//                "}\n" +
//                "h3 tt,\n" +
//                "h3 code {\n" +
//                "    font-size: inherit;\n" +
//                "}\n" +
//                "h4 tt,\n" +
//                "h4 code {\n" +
//                "    font-size: inherit;\n" +
//                "}\n" +
//                "h5 tt,\n" +
//                "h5 code {\n" +
//                "    font-size: inherit;\n" +
//                "}\n" +
//                "h6 tt,\n" +
//                "h6 code {\n" +
//                "    font-size: inherit;\n" +
//                "}\n" +
//                "h1 {\n" +
//                "    font-size: 2.25em;\n" +
//                "    line-height: 1.2;\n" +
//                "    border-bottom: 1px solid #eee;\n" +
//                "}\n" +
//                "h2 {\n" +
//                "    font-size: 1.75em;\n" +
//                "    line-height: 1.225;\n" +
//                "    border-bottom: 1px solid #eee;\n" +
//                "}\n" +
//                "\n" +
//                "h3 {\n" +
//                "    font-size: 1.5em;\n" +
//                "    line-height: 1.43;\n" +
//                "}\n" +
//                "h4 {\n" +
//                "    font-size: 1.25em;\n" +
//                "}\n" +
//                "h5 {\n" +
//                "    font-size: 1em;\n" +
//                "}\n" +
//                "h6 {\n" +
//                "    font-size: 1em;\n" +
//                "    color: #777;\n" +
//                "}\n" +
//                "p,\n" +
//                "blockquote,\n" +
//                "ul,\n" +
//                "ol,\n" +
//                "dl,\n" +
//                "table{\n" +
//                "    margin: 0.8em 0;\n" +
//                "}\n" +
//                "li>ol,\n" +
//                "li>ul {\n" +
//                "    margin: 0 0;\n" +
//                "}\n" +
//                "hr {\n" +
//                "    height: 2px;\n" +
//                "    padding: 0;\n" +
//                "    margin: 16px 0;\n" +
//                "    background-color: #e7e7e7;\n" +
//                "    border: 0 none;\n" +
//                "    overflow: hidden;\n" +
//                "    box-sizing: content-box;\n" +
//                "}\n" +
//                "\n" +
//                "li p.first {\n" +
//                "    display: inline-block;\n" +
//                "}\n" +
//                "ul,\n" +
//                "ol {\n" +
//                "    padding-left: 30px;\n" +
//                "}\n" +
//                "ul:first-child,\n" +
//                "ol:first-child {\n" +
//                "    margin-top: 0;\n" +
//                "}\n" +
//                "ul:last-child,\n" +
//                "ol:last-child {\n" +
//                "    margin-bottom: 0;\n" +
//                "}\n" +
//                "blockquote {\n" +
//                "    border-left: 4px solid #dfe2e5;\n" +
//                "    padding: 0 15px;\n" +
//                "    color: #777777;\n" +
//                "}\n" +
//                "blockquote blockquote {\n" +
//                "    padding-right: 0;\n" +
//                "}\n" +
//                "table {\n" +
//                "    padding: 0;\n" +
//                "    word-break: initial;\n" +
//                "}\n" +
//                "table tr {\n" +
//                "    border: 1px solid #dfe2e5;\n" +
//                "    margin: 0;\n" +
//                "    padding: 0;\n" +
//                "}\n" +
//                "table tr:nth-child(2n),\n" +
//                "thead {\n" +
//                "    background-color: #f8f8f8;\n" +
//                "}\n" +
//                "table th {\n" +
//                "    font-weight: bold;\n" +
//                "    border: 1px solid #dfe2e5;\n" +
//                "    border-bottom: 0;\n" +
//                "    margin: 0;\n" +
//                "    padding: 6px 13px;\n" +
//                "}\n" +
//                "table td {\n" +
//                "    border: 1px solid #dfe2e5;\n" +
//                "    margin: 0;\n" +
//                "    padding: 6px 13px;\n" +
//                "}\n" +
//                "table th:first-child,\n" +
//                "table td:first-child {\n" +
//                "    margin-top: 0;\n" +
//                "}\n" +
//                "table th:last-child,\n" +
//                "table td:last-child {\n" +
//                "    margin-bottom: 0;\n" +
//                "}\n" +
//                "\n" +
//                "code,\n" +
//                "tt {\n" +
//                "    border: 1px solid #e7eaed;\n" +
//                "    background-color: #f8f8f8;\n" +
//                "    border-radius: 3px;\n" +
//                "    padding: 2px 4px 0 4px;\n" +
//                "    font-size: 0.9em;\n" +
//                "}\n" +
//                "\n" +
//                "code {\n" +
//                "    background-color: #f3f4f4;\n" +
//                "    padding: 0 2px 0 2px;\n" +
//                "}");

        HTMLEditorKit htmlEditorKit = new HTMLEditorKit();
        renderArea.setEditorKit(htmlEditorKit);

        StyleSheet styleSheet = htmlEditorKit.getStyleSheet();
        try {
            File cssFile = new File(Markora.class.getResource("/CSS/FinalCSS.css").getFile());
            styleSheet.loadRules(new FileReader(cssFile), cssFile.toURI().toURL());
        } catch (IOException e) {
            e.printStackTrace();
        }

        // 实时预览区域
        renderArea.setContentType("text/html");
        renderArea.setEditorKit(htmlEditorKit);
        renderArea.setEditable(false); // 设置编辑模式
        renderArea.setBackground(Color.WHITE);
        renderArea.setForeground(Color.BLACK);
        renderArea.setFont(FontLoad.getFont("../fonts/SourceHanSansSC-Normal-2.otf", 24f));
        renderArea.setMargin(new Insets(40, 30, 40, 30));
        renderScrollPane.setBorder(null);

//        renderArea.addKeyListener(new KeyAdapter() {
//            @Override
//            public void keyPressed(KeyEvent e) {
//                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
//                    // Update text area from render area
//                    try {
//                        renderArea.getDocument().insertString(renderArea.getCaretPosition(), "\n", null);
//                        updateRenderArea();
//                    } catch (BadLocationException ex) {
//                        throw new RuntimeException(ex);
//                    }
//                }
//            }
//        });

        // 主体编辑模块布局
        setLayout(new BorderLayout());

        // 默认显示编辑区域
        updateView(); // 更新视图
        add(statusBar, BorderLayout.SOUTH);
    }

    // 计算字数并更新状态栏
    private void updateWordCount() {
        String text = textEditArea.getText();
        int wordCount = countWords(text);
        statusBar.updateWordCount(wordCount);  // 更新状态栏显示
    }

    // 统计字数的辅助方法
    private int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        int wordCount = 0;
        // 统计中文字符数量
        wordCount += countChineseCharacters(text);
        // 统计英文字符数量
        wordCount += countEnglishCharacters(text);
        return wordCount;
    }
    // 统计中文字符数量
    private int countChineseCharacters(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.toString(ch).matches("[\\u4e00-\\u9fa5]")) {
                count++;  // 中文字符计为一个字
            }
        }
        return count;
    }

    // 统计英文字符数量
    private int countEnglishCharacters(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isLetter(ch) && Character.toString(ch).matches("[a-zA-Z]")) {
                count++;  // 英文字符（字母）计为一个字符
            }
        }
        return count;
    }

    public void updateRenderAreaFromText() {
        String markdownContent = textEditArea.getText();
        Node root = MarkdownUtils.parseMarkdown(markdownContent);
        String htmlContent = MarkdownUtils.renderHtml(root);
        htmlContent += "<p></p>"; // 修复最后一行无法换行的问题
        System.out.println(htmlContent); // debug
        renderArea.setText(htmlContent);
    }

    private void updateTextAreaFromRenderArea() {
        String markdownContent = MarkdownUtils.convertHtmlToMarkdown(renderArea.getText());
        textEditArea.setText(markdownContent);
    }

//    public void updateRenderArea() throws BadLocationException {
//        int caretPosition = renderArea.getCaretPosition();
//        String specialCharacter = "⏳";
//
//        // 插入特殊字符标记光标位置
//        renderArea.getDocument().insertString(caretPosition, specialCharacter, null);
//
//        // 获取插入后的 HTML 内容
//        String htmlContentMarked = renderArea.getText();
//
//        // 将 HTML 转为 Markdown 并移除特殊字符
//        String markdownContentMarked = MarkdownUtils.convertHtmlToMarkdown(htmlContentMarked);
//        String markdownContent = markdownContentMarked.replace(specialCharacter, "");
//
//        // 将 Markdown 重新渲染为 HTML
//        String htmlContent = MarkdownUtils.renderHtml(MarkdownUtils.parseMarkdown(markdownContent));
//
//        // 将 Markdown 内容设置回文本编辑区域
//        textEditArea.setText(markdownContent);
//
//        // 更新渲染区域
//        renderArea.setText(htmlContent);
//
//        // 查找特殊字符在 HTML 中的位置
//        int specialCharHtmlPosition = htmlContentMarked.indexOf(specialCharacter);
//
//        // 将 HTML 坐标转换为纯文本坐标
//        int specialCharTextPosition = mapHtmlToTextPosition(htmlContentMarked, specialCharHtmlPosition);
//
//        // 设置光标位置
//        if (specialCharTextPosition != -1) {
//            try {
//                renderArea.setCaretPosition(specialCharTextPosition);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }

    /**
     * 将 HTML 坐标转换为纯文本坐标
     */
    private int mapHtmlToTextPosition(String htmlContent, int htmlPosition) {
        int textPosition = 0;
        boolean insideTag = false;

        for (int i = 0; i < htmlPosition; i++) {
            char c = htmlContent.charAt(i);

            if (c == '<') {
                insideTag = true;
            } else if (c == '>') {
                insideTag = false;
            } else if (!insideTag) {
                textPosition++;
            }
        }

        return textPosition;
    }

    public JTextArea getTextEditArea() {
        return textEditArea;
    }

    public EditOperations getEditOperations() {
        return editOperations;
    }

    public ParaOperations getParaOperations() {
        return paraOperations;
    }

    public void updateView() {
        if (isCodeMode()) {
            remove(splitPane);
            add(textEditScrollPane, BorderLayout.CENTER);
        } else if (isPreviewMode()) {
            remove(textEditScrollPane);
            updateRenderAreaFromText();
            add(renderScrollPane, BorderLayout.CENTER);
        } else if (isSplitMode()) {
            remove(renderScrollPane);
            splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, textEditScrollPane, renderScrollPane);
            splitPane.setResizeWeight(0.5);
            splitPane.setDividerSize(5);
            splitPane.setContinuousLayout(true);
            updateRenderAreaFromText();
            add(splitPane, BorderLayout.CENTER);
        }
        revalidate();
        repaint();
    }

    public boolean isCodeMode() {
        return viewMode == 0;
    }

    public boolean isPreviewMode() {
        return viewMode == 1;
    }

    public boolean isSplitMode() {
        return viewMode == 2;
    }

    public void switchToCodeMode() {
        viewMode = 0;
        updateView();
    }

    public void switchToPreviewMode() {
        viewMode = 1;
        updateRenderAreaFromText();
        updateView();
    }

    public void switchToSplitMode() {
        viewMode = 2;
        updateView();
    }

    public void setFile(MyFile file) {
        this.myFile = file;
    }

    public MyFile getFile() {
        return myFile;
    }

    public StatusBar getStatusBar() {
        return statusBar;
    }
}
