package Markora.UI.Menu;

import javax.swing.*;
import Markora.Tool.Editor.*;
import Markora.UI.EditArea;

public class EditMenu extends TopMenu {

    private EditArea editArea;

    // 编辑菜单项
    JMenuItem revocation = new JMenuItem("撤销");
    JMenuItem redo = new JMenuItem("重做");
    JMenuItem cut = new JMenuItem("剪切");
    JMenuItem copy = new JMenuItem("复制");
    JMenuItem copyPicture = new JMenuItem("拷贝图片");
    JMenuItem insertImage = new JMenuItem("插入图片");
    JMenuItem paste = new JMenuItem("粘贴");
    JMenuItem copyAsText = new JMenuItem("复制为纯文本");
    JMenuItem copyAsMarkdown = new JMenuItem("复制为Markdown");
    JMenuItem copyAsHTML = new JMenuItem("复制为HTML代码");
    JMenuItem copyAndSimplify = new JMenuItem("复制内容并简化格式");
    JMenuItem pasteAsText = new JMenuItem("粘贴为纯文本");
    JMenuItem select = new JMenuItem("选择");
    JMenuItem deleteEdit = new JMenuItem("删除");
    JMenuItem deleteRegion = new JMenuItem("删除范围");
    JMenuItem mathTool = new JMenuItem("数学工具");
    JMenuItem smartPunctuation = new JMenuItem("智能标点");
    JMenuItem transLine = new JMenuItem("换行符");
    JMenuItem spaceAndTransLine = new JMenuItem("空格与换行");
    JMenuItem spellInspect = new JMenuItem("拼写检查");
    JMenuItem findAndReplace = new JMenuItem("查找与替换");
    JMenuItem emoji = new JMenuItem("表情与符号");

    EditOperations editOperations;

    public EditMenu(String title, EditArea editArea) {
        super(title);
        this.editArea = editArea;
        this.editOperations = editArea.getEditOperations();
        // 添加事件监听
//        selectAll.addActionListener(e -> editOperations.selectAll());
        deleteEdit.addActionListener(e -> editOperations.delete());
        deleteRegion.addActionListener(e -> editOperations.deleteRange());
//        mathTool.addActionListener(e -> editOperations.openMathTool());
//        smartPunctuation.addActionListener(e -> editOperations.smartPunctuation());
//        transLine.addActionListener(e -> editOperations.handleNewLine());
        spaceAndTransLine.addActionListener(e -> editOperations.handleSpaceAndNewLine());
        revocation.addActionListener(e -> editOperations.undo());
        redo.addActionListener(e -> editOperations.redo());
        cut.addActionListener(e -> editOperations.cut());
        copy.addActionListener(e -> editOperations.copy());
        paste.addActionListener(e -> editOperations.paste());
        copyAsText.addActionListener(e -> editOperations.copyAsPlainText());
        copyAsMarkdown.addActionListener(e -> editOperations.copyAsMarkdown());
        copyAsHTML.addActionListener(e -> editOperations.copyAsHTML());
//        copyAndSimplify.addActionListener(e -> editOperations.copySimplified());
        pasteAsText.addActionListener(e -> editOperations.pasteAsPlainText());
        copyPicture.addActionListener(e -> editOperations.copyImage());
        insertImage.addActionListener(e -> editOperations.insertImage());
        findAndReplace.addActionListener(e -> editOperations.findAndReplace());

        this.revocation.setAccelerator(KeyStroke.getKeyStroke("control Z"));
        this.redo.setAccelerator(KeyStroke.getKeyStroke("control Y"));
        this.cut.setAccelerator(KeyStroke.getKeyStroke("control X"));
        this.copy.setAccelerator(KeyStroke.getKeyStroke("control C"));
        this.paste.setAccelerator(KeyStroke.getKeyStroke("control V"));
        this.pasteAsText.setAccelerator(KeyStroke.getKeyStroke("control shift V"));
        this.deleteEdit.setAccelerator(KeyStroke.getKeyStroke("control D"));
        this.deleteRegion.setAccelerator(KeyStroke.getKeyStroke("control shift D"));

        // 禁用菜单项
        mathTool.setEnabled(false);
        smartPunctuation.setEnabled(false);
        transLine.setEnabled(false);
        copyAndSimplify.setEnabled(false);
        select.setEnabled(false);
        spellInspect.setEnabled(false);
        emoji.setEnabled(false);
        spaceAndTransLine.setEnabled(false);

        // 添加菜单栏项
        add(revocation);
        add(redo);
        addSeparator();;
        add(cut);
        add(copy);
        add(copyPicture);
        add(insertImage);
        add(paste);
        add(copyAsText);
        add(copyAsMarkdown);
        add(copyAsHTML);
        add(copyAndSimplify);
        addSeparator();
        add(pasteAsText);
        addSeparator();
        add(select);
        addSeparator();
        add(deleteEdit);
        add(deleteRegion);
        addSeparator();
        add(mathTool);
        addSeparator();
        add(smartPunctuation);
        add(transLine);
        add(spaceAndTransLine);
        add(spellInspect);
        addSeparator();
        add(findAndReplace);
        addSeparator();
        add(emoji);
    }
}
