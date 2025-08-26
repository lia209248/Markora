package Markora.UI.Menu;

import javax.swing.*;

import com.vladsch.flexmark.ext.gfm.strikethrough.Strikethrough;

import Markora.UI.EditArea;
import Markora.UI.Menu.TopMenu;
import Markora.Tool.Format.FormatOperations;

public class FormatMenu extends TopMenu {

    // 格式菜单项
    private JMenuItem boldItem = new JMenuItem("加粗");
    private JMenuItem italicItem = new JMenuItem("斜体");
    private JMenuItem underlineItem = new JMenuItem("下划线");
    private JMenuItem highlightItem = new JMenuItem("高亮");
    private JMenuItem codeItem = new JMenuItem("代码");
    private JMenuItem removeFormatItem = new JMenuItem("清除格式");
    private JMenuItem strikethroughItem = new JMenuItem("删除线");
    private JMenuItem commentItem = new JMenuItem("注释");
    private JMenuItem hyperlinkItem = new JMenuItem("超链接");

    private EditArea editArea; // EditArea引用

    /**
     * 构造方法，初始化菜单。
     *
     * @param title 菜单标题
     * @param editArea 编辑区域，用于操作选中的文本
     */

    public FormatMenu(String title, EditArea editArea) {
        super(title);
        this.editArea = editArea;

        // 设置快捷键
        boldItem.setAccelerator(KeyStroke.getKeyStroke("ctrl B"));
        italicItem.setAccelerator(KeyStroke.getKeyStroke("ctrl I"));
        underlineItem.setAccelerator(KeyStroke.getKeyStroke("ctrl U"));
        highlightItem.setAccelerator(KeyStroke.getKeyStroke("ctrl H"));
        codeItem.setAccelerator(KeyStroke.getKeyStroke("ctrl E"));
        strikethroughItem.setAccelerator(KeyStroke.getKeyStroke("alt shift 5"));
        hyperlinkItem.setAccelerator(KeyStroke.getKeyStroke("ctrl K"));
        removeFormatItem.setAccelerator(KeyStroke.getKeyStroke("ctrl \\"));

        // 设置监听器
        boldItem.addActionListener(e -> FormatOperations.applyBold(editArea));
        italicItem.addActionListener(e -> FormatOperations.applyItalic(editArea));
        underlineItem.addActionListener(e -> FormatOperations.applyUnderline(editArea));
        highlightItem.addActionListener(e -> FormatOperations.applyHighlight(editArea));
        codeItem.addActionListener(e -> FormatOperations.applyCode(editArea));
        removeFormatItem.addActionListener(e -> FormatOperations.removeFormat(editArea));
        strikethroughItem.addActionListener(e -> FormatOperations.applyStrikethrough(editArea));
        commentItem.addActionListener(e -> FormatOperations.applyComment(editArea));
        hyperlinkItem.addActionListener(e -> FormatOperations.applyHyperlink(editArea));

        // 禁用菜单项


        // 添加菜单项到格式菜单
        add(boldItem);
        add(italicItem);
        add(underlineItem);
        add(codeItem);
        addSeparator();
        add(highlightItem);
        add(strikethroughItem);
        add(commentItem);
        addSeparator();
        add(hyperlinkItem);
        addSeparator();
        add(removeFormatItem);
    }


}
