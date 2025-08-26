package Markora.Tool.Para;

import Markora.Markora;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import java.awt.event.ActionEvent;

public class ParaOperations {
    private JTextArea textArea;

    // 快捷键定义
    private final KeyStroke head1KeyStroke = KeyStroke.getKeyStroke("control 1");
    private final KeyStroke head2KeyStroke = KeyStroke.getKeyStroke("control 2");
    private final KeyStroke head3KeyStroke = KeyStroke.getKeyStroke("control 3");
    private final KeyStroke head4KeyStroke = KeyStroke.getKeyStroke("control 4");
    private final KeyStroke head5KeyStroke = KeyStroke.getKeyStroke("control 5");
    private final KeyStroke head6KeyStroke = KeyStroke.getKeyStroke("control 6");
    private final KeyStroke head0KeyStroke = KeyStroke.getKeyStroke("control 0");
    private final KeyStroke upHeadLevelKeyStroke = KeyStroke.getKeyStroke("control UP");
    private final KeyStroke reduceHeadLevelKeyStroke = KeyStroke.getKeyStroke("control DOWN");
    private final KeyStroke insertCodeBlockKeyStroke = KeyStroke.getKeyStroke("control shift K");
    private final KeyStroke insertQuoteKeyStroke = KeyStroke.getKeyStroke("control shift Q");
    private final KeyStroke insertOrderedListKeyStroke = KeyStroke.getKeyStroke("control shift O");
    private final KeyStroke insertUnorderedListKeyStroke = KeyStroke.getKeyStroke("control shift U");

    // 文行类型
    public enum TextLineType {
        PARA, // paragraph
        HEAD1,
        HEAD2,
        HEAD3,
        HEAD4,
        HEAD5,
        HEAD6,
        QUOTE, // 引用
        OL,
        UL,
        TL,
        DIV,
        TOC
    }

    // 文段类型
    public enum TextType {
        PARA, // 段落
        MULPARA, // 多段落
        QUOTE_BLOCK,
        MATH_BLOCK,
        CODE_BLOCK,
        INFO,
        SUGGEST,
        IMPORTANT,
        WARNING,
        NOTICE,
    }

    private final String head1String = "# ";
    private final String head2String = "## ";
    private final String head3String = "### ";
    private final String head4String = "#### ";
    private final String head5String = "##### ";
    private final String head6String = "###### ";
    private final String paraString = "";
    private final String quoteString = "> ";
    private final String codeString = "`";
    private final String boldString = "*";
    private final String italicString = "**";
    private final String emphasisString = "***";
    private final String highlightString = "==";
    private final String orderedListString = "1. ";
    private final String unorderedListString = "- ";
    private final String taskListString = "- [ ] ";

    public ParaOperations(JTextArea textArea) {
        this.textArea = textArea;
        initKeyBindings(); // 初始化快捷键
    }

    public void initKeyBindings() {
        initInputMap(); // 初始化输入映射 input变量 -> 快捷键名
        initActionMap(); // 初始化动作映射 快捷键名 -> 函数
    }

    public void initInputMap() {
        textArea.getInputMap().put(head1KeyStroke, "Head1Level");
        textArea.getInputMap().put(head2KeyStroke, "Head2Level");
        textArea.getInputMap().put(head3KeyStroke, "Head3Level");
        textArea.getInputMap().put(head4KeyStroke, "Head4Level");
        textArea.getInputMap().put(head5KeyStroke, "Head5Level");
        textArea.getInputMap().put(head6KeyStroke, "Head6Level");
        textArea.getInputMap().put(head0KeyStroke, "Head0Level");
        textArea.getInputMap().put(reduceHeadLevelKeyStroke, "ReduceHeadLevel");
        textArea.getInputMap().put(upHeadLevelKeyStroke, "UpHeadLevel");
        textArea.getInputMap().put(insertCodeBlockKeyStroke, "InsertCodeBlock");
        textArea.getInputMap().put(insertQuoteKeyStroke, "InsertQuote");
        textArea.getInputMap().put(insertOrderedListKeyStroke, "InsertOrderedList");
        textArea.getInputMap().put(insertUnorderedListKeyStroke, "InsertUnorderedList");
    }

    public void initActionMap() {
        textArea.getActionMap().put("Head1Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head1Level();
            }
        });
        textArea.getActionMap().put("Head2Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head2Level();
            }
        });
        textArea.getActionMap().put("Head3Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head3Level();
            }
        });
        textArea.getActionMap().put("Head4Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head4Level();
            }
        });
        textArea.getActionMap().put("Head5Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head5Level();
            }
        });
        textArea.getActionMap().put("Head6Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head6Level();
            }
        });
        textArea.getActionMap().put("Head0Level", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Head0Level();
            }
        });
        textArea.getActionMap().put("ReduceHeadLevel", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reduceHeadLevel();
            }
        });
        textArea.getActionMap().put("UpHeadLevel", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                upHeadLevel();
            }
        });
        textArea.getActionMap().put("InsertCodeBlock", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                insertCodeBlock();
            }
        });
        textArea.getActionMap().put("InsertQuote", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                insertQuote();
            }
        });
        textArea.getActionMap().put("InsertOrderedList", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    insertOrderedList();
                } catch (BadLocationException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        textArea.getActionMap().put("InsertUnorderedList", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    insertUnorderedList();
                } catch (BadLocationException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        textArea.getActionMap().put("InsertUnorderedList", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    insertUnorderedList();
                } catch (BadLocationException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    public void insertUnorderedList() throws BadLocationException {
        if (classifyCurrentLine() == TextLineType.UL) {
            return;
        } else if (classifyCurrentLine() == TextLineType.OL) {
            int pos = textArea.getLineStartOffset(textArea.getLineOfOffset(textArea.getCaretPosition()));
            while (textArea.getText().charAt(pos) == ' ' || textArea.getText().charAt(pos) == '\t') {
                pos++;
            }
            if (textArea.getText().charAt(pos) == '1') {
                textArea.replaceRange(unorderedListString, pos, pos + 3);
            } else {
                insertTextAtLineTop(unorderedListString);
            }
        } else {
            insertTextAtLineTop(unorderedListString);
        }
    }

    public void insertOrderedList() throws BadLocationException {
        if (classifyCurrentLine() == TextLineType.OL) {
            return;
        } else if (classifyCurrentLine() == TextLineType.UL) {
            int pos = textArea.getLineStartOffset(textArea.getLineOfOffset(textArea.getCaretPosition()));
            while (textArea.getText().charAt(pos) == ' ' || textArea.getText().charAt(pos) == '\t') {
                pos++;
            }
            if (textArea.getText().charAt(pos) == '-') {
                textArea.replaceRange(orderedListString, pos, pos + 2);
            } else {
                insertTextAtLineTop(orderedListString);
            }
        } else {
            insertTextAtLineTop(orderedListString);
        }
    }

    public ParaOperations() {}

    /**
     * 标题等级转化为H1
     */
    public void Head1Level() {
        convertHeadingType(TextLineType.HEAD1);
    }

    /**
     * 标题等级转化为H2
     */
    public void Head2Level() {
        convertHeadingType(TextLineType.HEAD2);
    }

    /**
     * 标题等级转化为H3
     */
    public void Head3Level() {
        convertHeadingType(TextLineType.HEAD3);
    }

    /**
     * 标题等级转化为H4
     */
    public void Head4Level() {
        convertHeadingType(TextLineType.HEAD4);
    }

    /**
     * 标题等级转化为H5
     */
    public void Head5Level() {
        convertHeadingType(TextLineType.HEAD5);
    }

    /**
     * 标题等级转化为H6
     */
    public void Head6Level() {
        convertHeadingType(TextLineType.HEAD6);
    }

    /**
     * 标题等级转化为段落
     */
    public void Head0Level() {
        convertHeadingType(TextLineType.PARA);
    }

    /**
     * 降低标题等级
     */
    public void reduceHeadLevel() {
        Markora markora = Markora.getCurrentInstance();
        if (!markora.getTopMenuBar().getParaMenu().getRaiseHead().isEnabled()) {
            return;
        }
        TextLineType pastType = classifyCurrentLine();
        if (pastType == TextLineType.PARA) {
            return;
        } else {
            if (pastType != null) {
                convertHeadingType(levelReduce(pastType));
            } else {
                System.out.println("非段落类型");
            }
        }
    }

    /**
     * 提升标题等级
     */
    public void upHeadLevel() {
        Markora markora = Markora.getCurrentInstance();
        if (!markora.getTopMenuBar().getParaMenu().getRaiseHead().isEnabled()) {
            return;
        }
        TextLineType pastType = classifyCurrentLine();
        if (pastType == TextLineType.PARA) {
            return;
        } else {
            if (pastType != null) {
                convertHeadingType(levelUp(pastType));
            } else {
                System.out.println("非段落类型");
            }
        }
    }

    public void insertCodeBlock() {
        insertTextAtCursor("```\n\n```");
        textArea.setCaretPosition(textArea.getCaretPosition() - 4);
    }

    public void insertQuote() {
        insertTextAtCursor(quoteString);
    }

    /**
     * 在文本区域的光标位置前方插入指定的字符或文本
     */
    private void insertTextAtCursor(String textToInsert) {
        // 获取当前光标的位置
        int cursorPos = textArea.getCaretPosition();

        // 插入文本
        textArea.insert(textToInsert, cursorPos);

        // 设置光标重新定位到插入文本后的位置
        textArea.setCaretPosition(cursorPos + textToInsert.length());
    }

    /**
     * 在文本区域的光标位置当前行最前方插入指定的字符或文本
     */
    private void insertTextAtLineTop(String textToInsert) throws BadLocationException {
        if (textArea.getText().isEmpty()) {
            textArea.setText(textToInsert);
            return;
        } else {
            int pos = textArea.getLineStartOffset(textArea.getLineOfOffset(textArea.getCaretPosition()));
            while (textArea.getText().length() > pos && textArea.getText().charAt(pos) == ' ' || textArea.getText().charAt(pos) == '\t') {
                pos++;
            }
            textArea.insert(textToInsert, pos);
        }
    }

    /**
     * 分类当前行的文本类型
     */
    public TextLineType classifyCurrentLine() {
        try {
            String currentLine = getCaretLineText();
            return identifyTextLineType(currentLine);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public TextType classifyCurrentText() {
        String text = textArea.getSelectedText();
        if (text == null) {
            return TextType.PARA;
        }
        if (text.startsWith("```") && text.endsWith("```")) {
            return TextType.CODE_BLOCK;
        }
        String[] lines = text.split("\n");
        for (String line : lines) {
            if (!line.startsWith("> ")) {
                return TextType.PARA;
            }
        }
        if (text.startsWith("$$") && text.endsWith("$$")) {
            return TextType.MATH_BLOCK;
        }
        return TextType.QUOTE_BLOCK;
    }

    /**
     * 获取光标所在当前行文字内容
     * @return 光标所在行文字内容
     * @throws BadLocationException 错误的光标位置
     */
    private String getCaretLineText() throws BadLocationException {
        // 获取当前光标所在的行号
        int caretPosition = textArea.getCaretPosition();
        int lineNumber = textArea.getLineOfOffset(caretPosition);

        // 获取当前行的文本
        int startOfLine = textArea.getLineStartOffset(lineNumber);
        int endOfLine = textArea.getLineEndOffset(lineNumber);
        return textArea.getText(startOfLine, endOfLine - startOfLine);
    }

    /**
     * 识别文本行类型（根据 Markdown 规则）
     * @param text 待分类文字（默认为一行文字）
     */
    private TextLineType identifyTextLineType(String text) {
        // 识别标题类型（一级、二级）
        if (text.startsWith("# ")) {
            return TextLineType.HEAD1;
        } else if (text.startsWith("## ")) {
            return TextLineType.HEAD2;
        } else if (text.startsWith("### ")) {
            return TextLineType.HEAD3;
        } else if (text.startsWith("#### ")) {
            return TextLineType.HEAD4;
        } else if (text.startsWith("##### ")) {
            return TextLineType.HEAD5;
        } else if (text.startsWith("###### ")) {
            return TextLineType.HEAD6;
        }
        // 识别无序列表
        else if (text.startsWith("- ") || text.startsWith("* ")) {
            return TextLineType.UL;
        }
        // 识别有序列表
        else if (text.matches("^[0-9]+\\.\\s.*")) {
            return TextLineType.OL;
        }
        // 识别引用
        else if (text.startsWith("> ")) {
            return TextLineType.QUOTE;
        }
        // 识别段落
        else {
            return TextLineType.PARA;
        }
    }

    /**
     * 转换文字行类型
     */
    private void convertHeadingType(TextLineType headType) {
        try {
            // 获取当前光标所在的行号
            int caretPosition = textArea.getCaretPosition();                // 获取光标位置
            int lineNumber = textArea.getLineOfOffset(caretPosition);       // 获取光标所在行号

            // 获取当前行光标前的文本
            int startOfLine = textArea.getLineStartOffset(lineNumber);                              // 行开始位置
            String currentLine = textArea.getText(startOfLine, caretPosition - startOfLine); // 获取行文字内容

            TextLineType pastType = classifyCurrentLine();                                                              // 获取原始文字行类型
            String newLine = getHeadTypeString(headType) + currentLine.substring(getHeadTypeString(pastType).length()); // 重构新行
            textArea.replaceRange(newLine, startOfLine, caretPosition);                                                     // 将原始行文字替换为新行
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private String getHeadTypeString(TextLineType headType) {
        switch (headType) {
            case HEAD1 -> {
                return head1String;
            }
            case HEAD2 -> {
                return head2String;
            }
            case HEAD3 -> {
                return head3String;
            }
            case HEAD4 -> {
                return head4String;
            }
            case HEAD5 -> {
                return head5String;
            }
            case HEAD6 -> {
                return head6String;
            }
            default -> {
                return paraString;
            }
        }
    }

    public TextLineType levelReduce(TextLineType textLineType) {
        switch (textLineType) {
            case HEAD1 -> {
                return TextLineType.HEAD2;
            }
            case HEAD2 -> {
                return TextLineType.HEAD3;
            }
            case HEAD3 -> {
                return TextLineType.HEAD4;
            }
            case HEAD4 -> {
                return TextLineType.HEAD5;
            }
            case HEAD5, HEAD6 -> {
                return TextLineType.HEAD6;
            }
            default -> {
                return TextLineType.PARA;
            }
        }
    }

    public TextLineType levelUp(TextLineType textLineType) {
        switch (textLineType) {
            case HEAD1, HEAD2 -> {
                return TextLineType.HEAD1;
            }
            case HEAD3 -> {
                return TextLineType.HEAD2;
            }
            case HEAD4 -> {
                return TextLineType.HEAD3;
            }
            case HEAD5 -> {
                return TextLineType.HEAD4;
            }
            case HEAD6 -> {
                return TextLineType.HEAD5;
            }
            default -> { // 普通段落
                return TextLineType.HEAD6;
            }
        }
    }

    public void insertParaUnderCursor() {
        try {
            int caretPosition = textArea.getCaretPosition();
            int lineNumber = textArea.getLineOfOffset(caretPosition);
            int endOfLine = textArea.getLineEndOffset(lineNumber);

            textArea.insert("\n\n", endOfLine);

            textArea.setCaretPosition(endOfLine + 2);
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    public void insertParaAboveCursor() {
        try {
            int caretPosition = textArea.getCaretPosition();
            int lineNumber = textArea.getLineOfOffset(caretPosition);
            int startOfLine = textArea.getLineStartOffset(lineNumber);

            textArea.insert("\n\n", startOfLine);

            textArea.setCaretPosition(startOfLine);
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }
}
