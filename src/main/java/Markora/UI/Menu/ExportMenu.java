package Markora.UI.Menu;

import Markora.Tool.Files.FileOperations;

import javax.swing.*;

public class ExportMenu extends JMenu {
    JMenuItem exportToPDF = new JMenuItem("导出为 PDF");
    JMenuItem exportToHTML = new JMenuItem("导出为 HTML");

    public ExportMenu(String title) {
        super(title);
        //设置监听器
        FileOperations fileOperations = new FileOperations();
        exportToPDF.addActionListener(e -> fileOperations.exportToPDF());
        exportToHTML.addActionListener(e -> fileOperations.exportToHTML());

        add(exportToPDF);
        add(exportToHTML);
    }
}
