package Markora.UI.Menu;

import Markora.Tool.Para.ParaOperations;
import Markora.UI.EditArea;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.text.BadLocationException;

public class ParagraphMenu extends TopMenu {
    // 段落菜单项
    private JMenuItem level1Head = new JMenuItem("一级标题");
    private JMenuItem level2Head = new JMenuItem("二级标题");
    private JMenuItem level3Head = new JMenuItem("三级标题");
    private JMenuItem level4Head = new JMenuItem("四级标题");
    private JMenuItem level5Head = new JMenuItem("五级标题");
    private JMenuItem level6Head = new JMenuItem("六级标题");

    private JMenuItem paragraph = new JMenuItem("段落");

    private JMenuItem raiseHead = new JMenuItem("提升标题级别");
    private JMenuItem lowerHead = new JMenuItem("降低标题级别");

    private JMenuItem table = new JMenuItem("表格");
    private JMenuItem formulaBlock = new JMenuItem("公式块");
    private JMenuItem codeBlock = new JMenuItem("代码块");
    private JMenuItem codeTool = new JMenuItem("代码工具");
    private JMenuItem warningFrame = new JMenuItem("警告框");

    private JMenuItem quote = new JMenuItem("引用");

    private JMenuItem orderedList = new JMenuItem("有序列表");
    private JMenuItem unorderedList = new JMenuItem("无序列表");
    private JMenuItem taskList = new JMenuItem("任务列表");
    private JMenuItem taskStatus = new JMenuItem("任务状态");
    private JMenuItem listIndent = new JMenuItem("列表缩进");

    private JMenuItem insertParagraphUpper = new JMenuItem("在上方插入段落");
    private JMenuItem insertParagraphLower = new JMenuItem("在下方插入段落");

    private JMenuItem linkQuote = new JMenuItem("链接引用");
    private JMenuItem footNote = new JMenuItem("脚注");

    private JMenuItem horizontalDivider = new JMenuItem("水平分割线");
    private JMenuItem tableOfContents = new JMenuItem("内容目录");

    private ParaOperations paraOperations;
    private EditArea editArea;

    public ParagraphMenu(String text, EditArea editArea) {
        super(text);
        // 初始化成员变量
        this.editArea = editArea;
        this.paraOperations = editArea.getParaOperations();

        // 添加 MenuListener
        this.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                updateMenu();
            }

            @Override
            public void menuDeselected(MenuEvent e) {}

            @Override
            public void menuCanceled(MenuEvent e) {}
        });

        initMenuItemAction(); // 为菜单栏项添加监听器
        initMenuItem(); // 初始化菜单项
        initKeyStroke(); // 初始化快捷键提示
        updateMenu();
    }

    public void initMenuItemAction() {
        level1Head.addActionListener(e -> {
            paraOperations.Head1Level();
            updateMenu();
        });
        level2Head.addActionListener(e -> {
            paraOperations.Head2Level();
            updateMenu();
        });
        level3Head.addActionListener(e -> {
            paraOperations.Head3Level();
            updateMenu();
        });
        level4Head.addActionListener(e -> {
            paraOperations.Head4Level();
            updateMenu();
        });
        level5Head.addActionListener(e -> {
            paraOperations.Head5Level();
            updateMenu();
        });
        level6Head.addActionListener(e -> {
            paraOperations.Head6Level();
            updateMenu();
        });

        paragraph.addActionListener(e -> {
            paraOperations.Head0Level();
            updateMenu();
        });

        raiseHead.addActionListener(e -> {
            paraOperations.upHeadLevel();
            updateMenu();
        });
        lowerHead.addActionListener(e -> {
            paraOperations.reduceHeadLevel();
            updateMenu();
        });

        codeBlock.addActionListener(e -> {
            paraOperations.insertCodeBlock();
            updateMenu();
        });

        quote.addActionListener(e -> {
            paraOperations.insertQuote();
            updateMenu();
        });

        orderedList.addActionListener(e -> {
            try {
                paraOperations.insertOrderedList();
            } catch (BadLocationException ex) {
                throw new RuntimeException(ex);
            }
            updateMenu();
        });
        unorderedList.addActionListener(e -> {
            try {
                paraOperations.insertUnorderedList();
            } catch (BadLocationException ex) {
                throw new RuntimeException(ex);
            }
            updateMenu();
        });

        insertParagraphUpper.addActionListener(e -> {
            paraOperations.insertParaAboveCursor();
            updateMenu();
        });
        insertParagraphLower.addActionListener(e -> {
            paraOperations.insertParaUnderCursor();
            updateMenu();
        });
    }

    public void initMenuItem() {
        add(level1Head);
        add(level2Head);
        add(level3Head);
        add(level4Head);
        add(level5Head);
        add(level6Head);
        addSeparator();
        add(paragraph);
        addSeparator();
        add(raiseHead);
        add(lowerHead);
        addSeparator();
        add(table);
        add(formulaBlock);
        add(codeBlock);
        add(codeTool);
        add(warningFrame);
        addSeparator();
        add(quote);
        addSeparator();
        add(orderedList);
        add(unorderedList);
        add(taskList);
        add(taskStatus);
        add(listIndent);
        addSeparator();
        add(insertParagraphUpper);
        add(insertParagraphLower);
        addSeparator();
        add(linkQuote);
        add(footNote);
        addSeparator();
        add(horizontalDivider);
        add(tableOfContents);

        // 警用菜单项
        table.setEnabled(false);
        formulaBlock.setEnabled(false);
        codeTool.setEnabled(false);
        warningFrame.setEnabled(false);
        taskList.setEnabled(false);
        taskStatus.setEnabled(false);
        listIndent.setEnabled(false);
        linkQuote.setEnabled(false);
        footNote.setEnabled(false);
        horizontalDivider.setEnabled(false);
        tableOfContents.setEnabled(false);
    }

    public void initKeyStroke() {
        level1Head.setAccelerator(KeyStroke.getKeyStroke("control 1"));
        level2Head.setAccelerator(KeyStroke.getKeyStroke("control 2"));
        level3Head.setAccelerator(KeyStroke.getKeyStroke("control 3"));
        level4Head.setAccelerator(KeyStroke.getKeyStroke("control 4"));
        level5Head.setAccelerator(KeyStroke.getKeyStroke("control 5"));
        level6Head.setAccelerator(KeyStroke.getKeyStroke("control 6"));
        paragraph.setAccelerator(KeyStroke.getKeyStroke("control 0"));
        raiseHead.setAccelerator(KeyStroke.getKeyStroke("control UP"));
        lowerHead.setAccelerator(KeyStroke.getKeyStroke("control DOWN"));
        codeBlock.setAccelerator(KeyStroke.getKeyStroke("control shift K"));
        quote.setAccelerator(KeyStroke.getKeyStroke("control shift Q"));
        orderedList.setAccelerator(KeyStroke.getKeyStroke("control shift O"));
        unorderedList.setAccelerator(KeyStroke.getKeyStroke("control shift U"));
    }

    public void updateMenu() {
        // 更新菜单项
        ParaOperations paraOperations = editArea.getParaOperations();
        ParaOperations.TextLineType textType = paraOperations.classifyCurrentLine();
        if (textType != ParaOperations.TextLineType.PARA
                && textType != ParaOperations.TextLineType.HEAD1
                && textType != ParaOperations.TextLineType.HEAD2
                && textType != ParaOperations.TextLineType.HEAD3
                && textType != ParaOperations.TextLineType.HEAD4
                && textType != ParaOperations.TextLineType.HEAD5
                && textType != ParaOperations.TextLineType.HEAD6) {
            raiseHead.setEnabled(false);
            lowerHead.setEnabled(false);
        } else {
            raiseHead.setEnabled(true);
            lowerHead.setEnabled(true);
        }
    }

    public JMenuItem getRaiseHead() {
        return raiseHead;
    }
}
