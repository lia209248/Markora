package Markora.UI;

import Markora.UI.Menu.EditMenu;
import Markora.UI.Menu.FileMenu;
import Markora.UI.Menu.FormatMenu;
import Markora.UI.Menu.ParagraphMenu;

import javax.swing.*;

public class TopMenuBar extends JMenuBar {

    private EditArea editArea;

    // 文件菜单
    private FileMenu fileMenu;
    // 编辑菜单
    private EditMenu editMenu;
    // 段落菜单
    private ParagraphMenu paragraphMenu;
    // 格式菜单
    private FormatMenu formatMenu;

    public TopMenuBar(EditArea editArea) {
        this.editArea = editArea;
        fileMenu = new FileMenu("文件(F)");
        editMenu = new EditMenu("编辑(E)", editArea);
        paragraphMenu = new ParagraphMenu("段落(P)", editArea);
        formatMenu = new FormatMenu("格式(M)", editArea);

        // 设置菜单快捷键
        fileMenu.setMnemonic('F'); // Alt + F 打开文件菜单
        editMenu.setMnemonic('E'); // Alt + E 打开编辑菜单
        paragraphMenu.setMnemonic('P'); // Alt + P 打开段落菜单
        formatMenu.setMnemonic('M'); // Alt + M 打开格式菜单

        setBorderPainted(false);
        // 将菜单添加到顶部菜单栏上
        add(fileMenu);
        add(editMenu);
        add(paragraphMenu);
        add(formatMenu);
    }

    /**
     * 获取文件菜单
     * @return 文件菜单
     * @author Wang Yuzhen
     * @time 2024-12-10 14:09
     */
    public FileMenu getFileMenu() {
        return fileMenu;
    }

    /**
     * 获取编辑菜单
     * @return 编辑菜单
     * @auther Wang Yuzhen
     * @time 2024-12-10 14:09
     */
    public EditMenu getEditMenu() {
        return editMenu;
    }

    public ParagraphMenu getParaMenu() {
        return paragraphMenu;
    }
}
