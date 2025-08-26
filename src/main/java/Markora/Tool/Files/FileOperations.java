package Markora.Tool.Files;

import Markora.Markora;
import Markora.Tool.Markdown.MarkdownUtils;
import Markora.UI.Button.UncoverSideButton;
import Markora.UI.EditArea;
import Markora.UI.ScaledIcon;
import Markora.UI.SideArea;
import Markora.UI.StatusBar;
import com.vladsch.flexmark.util.ast.Node;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicSplitPaneDivider;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.io.*;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Objects;

import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.html2pdf.resolver.font.DefaultFontProvider;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.font.FontProvider;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

public class FileOperations {

    /**
     * 新建文件
     * 生成一个新的窗口 并在新窗口中新建一个文件 并设置文件名为Untitled.md 并在编辑区域中显示
     */
    public void newFile() {
        Markora markora = newWindow();
        markora.setVisible(true);
    }

    /**
     * 新建窗口
     * @return
     */
    public Markora newWindow() {
        Markora markora = new Markora();
        String fileName = "Untitled.md";
        MyFile file = new MyFile(fileName);
        EditArea editArea = markora.getEditArea();
        JTextArea textArea = editArea.getTextEditArea();
        textArea.setText("");
        editArea.setFile(file);
        editArea.updateRenderAreaFromText();
        return markora;
    }

    /**
     * 打开文件 选择文件并加载
     */
    public void openFile() {
        Markora nowWindow = Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }
        // 创建JFileChooser实例
        JFileChooser fileChooser = new JFileChooser();

        // 只显示md文件
        FileNameExtensionFilter mdFilter = new FileNameExtensionFilter("Markdown Files", "md");
        fileChooser.setFileFilter(mdFilter);

        // 显示文件选择对话框，并获取用户选择的文件
        int returnValue = fileChooser.showOpenDialog(nowWindow);

        // 处理用户选择的文件
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();

            try {
                String content = FileMethods.readFileToString(selectedFile);
                if (textArea != null) {
                    textArea.setText(content);
                }
                if (editArea != null) {
                    editArea.updateRenderAreaFromText();
                }
                if (editArea != null) {
                    editArea.setFile(new MyFile(selectedFile));
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(nowWindow, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            MyFile myFile = editArea.getFile();
            try {
                RecentFilesManager.saveMyFileAsJson(myFile);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void openFile(MyFile file) {
        saveFileBeforeOpenOther();

        Markora markora = Markora.getCurrentInstance();
        File selectedFile = file.getFilePath().toFile();
        EditArea editArea = null;
        if (markora != null) {
            editArea = markora.getEditArea();
        }
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }
        try {
            String content = FileMethods.readFileToString(selectedFile);
            if (textArea != null) {
                textArea.setText(content);
            }
            if (editArea != null) {
                editArea.updateRenderAreaFromText();
            }
            if (editArea != null) {
                editArea.setFile(new MyFile(selectedFile));
                editArea.getFile().setSaved(true);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(markora, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        MyFile myFile = null;
        if (editArea != null) {
            myFile = editArea.getFile();
        }
        try {
            RecentFilesManager.saveMyFileAsJson(myFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveFileBeforeOpenOther(){
        Markora nowWindow =Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        MyFile myFile=editArea.getFile();
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }

        if(myFile.getFilePath()!=null){
            try {
                FileMethods.saveTextToFile(textArea.getText(), myFile.getFilePath().toFile());
                myFile.setSaved(true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void openDir() {
        Markora nowWindow = Markora.getCurrentInstance();
        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int returnValue = fileChooser.showOpenDialog(nowWindow);
        // 处理用户选择的文件夹
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedDirectory = fileChooser.getSelectedFile();
            String filePath = selectedDirectory.getPath();
            try {
                RecentFilesManager.saveMyFileAsJson(new MyFile(selectedDirectory));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            MyDirectory dir = new MyDirectory(filePath);
            SideArea sideArea = (SideArea) nowWindow.getSideArea();
            sideArea.setMyDirectory(dir);
            MyFile myFile = new MyFile("Untiled.md");
            sideArea.setMyFile(myFile);
            sideArea.initWorkArea();
            if (nowWindow != null) {
                EditArea editArea = nowWindow.getEditArea();
                editArea.setFile(myFile);
            }

        }
    }

    public void openDir(MyFile myFile) {
        Markora nowWindow = Markora.getCurrentInstance();
        try {
            RecentFilesManager.saveMyFileAsJson(myFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        MyDirectory dir = new MyDirectory(myFile.GetFilePathString());
        SideArea sideArea = (SideArea) nowWindow.getSideArea();
        sideArea.setMyDirectory(dir);
        MyFile myFile1 = new MyFile("Untiled.md");
        sideArea.setMyFile(myFile1);
        sideArea.initWorkArea();
        if (nowWindow != null) {
            EditArea editArea = nowWindow.getEditArea();
            editArea.setFile(myFile1);
        }
    }

    public void quickOpenFile(){

    }

    /**
     * 需要重写 可以写在文件类里 这里调用文件类的方法
     * @return 保存的文件
     */
    public MyFile saveFile() {
        Markora nowWindow = Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        MyFile myFile = editArea.getFile();
        JTextArea textArea = editArea.getTextEditArea();

        if (myFile.getFilePath() != null){ // 如果文件路径不为空 则重写文件
            try {
                FileMethods.saveTextToFile(textArea.getText(), myFile.getFilePath().toFile());
                myFile.setSaved(true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else { // 如果文件路径为空 则新建文件
            File file = FileMethods.saveUnsavedFile(nowWindow, textArea, myFile,"Untitled.md");
            MyFile myFile1 = new MyFile(file);
            try {
                RecentFilesManager.saveMyFileAsJson(myFile1);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            nowWindow.getSideArea().initWorkArea();
        }
        return myFile;
    }

    public void saveAsFile() {
        Markora nowWindow =Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        // 获取当前文件
        MyFile myFile= null;
        if (editArea != null) {
            myFile = editArea.getFile();
        }
        // 获取当前文件的文本区域
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }
        File file = FileMethods.saveUnsavedFile(nowWindow,textArea,myFile,myFile.getFileName());
        MyFile myFile1 = new MyFile(file);
        try {
            RecentFilesManager.saveMyFileAsJson(myFile1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void moveToFile(){
        Markora nowWindow =Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        MyFile myFile=editArea.getFile();
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }
        if(myFile.getisSaved()){
            File file=FileMethods.saveUnsavedFile(nowWindow,textArea,myFile,myFile.getFileName());
            MyFile myFile1=new MyFile(file);
            File file1=myFile.getFilePath().toFile();//原文件
            file1.delete();
            String folderPath = file.getParent();
            MyDirectory myDirectory=new MyDirectory(folderPath);
            SideArea sideArea=(SideArea) nowWindow.getSideArea();
            sideArea.setMyDirectory(myDirectory);
            MyFile myFile3=new MyFile("Untiled.md");
            sideArea.setMyFile(myFile3);
            sideArea.initWorkArea();
            if (nowWindow != null) {
                EditArea editArea2 = nowWindow.getEditArea();
                editArea2.setFile(myFile);
            }
            try {
                RecentFilesManager.saveMyFileAsJson(myFile1);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }else{
            FileMethods.saveUnsavedFile(nowWindow,textArea,myFile,"Untitled.md");
        }
    }

    public void saveAllFile(){
        ArrayList<Markora> markoras = Markora.getInstances();
        for(Markora markora:markoras){
            EditArea editArea = null;
            if (markora != null) {
                editArea = markora.getEditArea();
            }
            MyFile myFile=editArea.getFile();
            JTextArea textArea = null;
            if (editArea != null) {
                textArea = editArea.getTextEditArea();
            }
            if(myFile.getisSaved()){
                try {
                    FileMethods.saveTextToFile(textArea.getText(), myFile.getFilePath().toFile());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }else{
                File file=FileMethods.saveUnsavedFile(markora,textArea,myFile,"Untitled.md");
                MyFile myFile1=new MyFile(file);
                try {
                    RecentFilesManager.saveMyFileAsJson(myFile1);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public void propertiesFile(){

    }

    public void openLocationFile(){
        Markora nowWindow =Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        // 获取当前文件
        MyFile myFile= null;
        if (editArea != null) {
            myFile = editArea.getFile();
        }
        File file=myFile.getFilePath().toFile();
        // 获取文件的父目录
        if (file == null) {
            JOptionPane.showMessageDialog(null, "文件路径无效，无法打开文件夹", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 获取文件的父目录
        File parentDir = file.getParentFile();

        if (parentDir == null || !parentDir.exists()) {
            JOptionPane.showMessageDialog(null, "文件夹不存在，无法打开", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (Desktop.isDesktopSupported()) {
            try {
                // 打开文件所在的文件夹
                Desktop.getDesktop().open(parentDir);
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "无法打开文件夹: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "桌面操作不支持，无法打开文件夹。", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void displaySideFile() {
        Markora markora = Markora.getCurrentInstance();
        SideArea sideArea = markora.getSideArea();
        StatusBar statusBar = markora.getStatusBar();
        JSplitPane splitPane = markora.getSplitPane();
        JPanel mainArea = markora.getMainArea();
        boolean discoverSideArea = true;
        sideArea.setVisible(discoverSideArea);

        splitPane.setDividerSize(2); // 设置分割线的厚度为2像素
        splitPane.setDividerLocation(180); // 默认分隔位置
        splitPane.setResizeWeight(0.2); // 分隔权重
        splitPane.setUI(new BasicSplitPaneUI() {
            @Override
            public BasicSplitPaneDivider createDefaultDivider() {
                return new BasicSplitPaneDivider(this) {
                    @Override
                    public void paint(Graphics g) {
                        g.setColor(new Color(200, 200, 200)); // 设置分割线颜色
                        g.fillRect(0, 0, getSize().width, getSize().height);
                        super.paint(g);
                    }
                };
            }
        });
        mainArea.revalidate();
        mainArea.repaint();

        try {
            UncoverSideButton uncoverSideButton = statusBar.getUncoverSideButton();
            uncoverSideButton.setIcon(new ScaledIcon(
                    ImageIO.read(Objects.requireNonNull(Markora.class.getResource("../images/返回.png"))), 20, 20));
        } catch (IOException ex) {
            System.out.println("图片路径无效。");
        }
    }

    public void deleteFile() {
        Markora nowWindow = Markora.getCurrentInstance();
        if (nowWindow != null) {
            EditArea editArea = nowWindow.getEditArea();
            MyFile myFile = editArea.getFile();
            if (myFile != null && myFile.getFilePath() != null) { // 如果文件路径不为空
                int response = JOptionPane.showConfirmDialog(
                        nowWindow.getMainWindow(),
                        "你确定要删除文件吗？",
                        "删除文件",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );
                if (response == JOptionPane.YES_OPTION) {
                    File file = myFile.getFilePath().toFile();
                    if (file.delete()) {
                        nowWindow.getEditArea().setFile(new MyFile("Untitled.md"));
                        nowWindow.getEditArea().getTextEditArea().setText("");
                        nowWindow.getEditArea().updateRenderAreaFromText();
                        nowWindow.getSideArea().initWorkArea();
                        nowWindow.getSideArea().initOutline();
                        nowWindow.getEditArea().getFile().setSaved(true);
                        JOptionPane.showMessageDialog(nowWindow.getMainWindow(), "成功删除文件", "成功", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(nowWindow.getMainWindow(), "未能成功删除文件", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(nowWindow.getMainWindow(), "没有待删除的文件", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void importFile(){

    }

    public void exportToPDF(){
        Markora nowWindow =Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        MyFile myFile=editArea.getFile();
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }
        String markdownContent = textArea.getText();
        Node root = MarkdownUtils.parseMarkdown(markdownContent);
        String htmlContent = MarkdownUtils.renderHtml(root);
        htmlContent += "<p></p>";
        String pdfFilePath = myFile.getFilePath().toFile().getAbsolutePath().replaceFirst("\\.md$", ".pdf");
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File(pdfFilePath));
        int returnValue = fileChooser.showSaveDialog(nowWindow);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            // 获取选择的文件路径
            File pdfFile = fileChooser.getSelectedFile();
            try(OutputStream outputStream = new FileOutputStream(pdfFile)) {
                // 转换 HTML to PDF
                PdfWriter writer = new PdfWriter(outputStream);
                PdfDocument pdfDocument = new PdfDocument(writer);
                // 设置PDF大小
                pdfDocument.setDefaultPageSize(PageSize.A4);
                // 设置中文
                ConverterProperties converterProperties = new ConverterProperties();
                FontProvider fontProvider = new DefaultFontProvider(true, true, true);
                converterProperties.setFontProvider(fontProvider);
                // html转换PDF
                HtmlConverter.convertToPdf(htmlContent, pdfDocument, converterProperties);
                // 关闭
                pdfDocument.close();
            } catch (Exception e){
                e.fillInStackTrace();
            }
        }
    }

    public void exportToHTML(){
        Markora nowWindow =Markora.getCurrentInstance(); // 在当前活动窗口加载文件
        EditArea editArea = null;
        if (nowWindow != null) {
            editArea = nowWindow.getEditArea();
        }
        MyFile myFile=editArea.getFile();
        JTextArea textArea = null;
        if (editArea != null) {
            textArea = editArea.getTextEditArea();
        }
        String markdownContent = textArea.getText();
        Node root = MarkdownUtils.parseMarkdown(markdownContent);
        String htmlContent = MarkdownUtils.renderHtml(root);
        htmlContent += "<p></p>";
        String htmlFilePath = myFile.getFilePath().toFile().getAbsolutePath().replaceFirst("\\.md$", ".html");
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File(htmlFilePath));
        int returnValue = fileChooser.showSaveDialog(nowWindow);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            // 获取选择的文件路径
            File selectedFile = fileChooser.getSelectedFile();
            // 将文本内容写入文件
            try {
                FileMethods.saveTextToFile(htmlContent, selectedFile);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public void printFile() {

    }

    public void preferenceSet() {

    }

    public void closeFile() {
        Markora nowWindow = Markora.getCurrentInstance();
        if (nowWindow != null) {
            nowWindow.getMainWindow().dispatchEvent(new WindowEvent(nowWindow.getMainWindow(), WindowEvent.WINDOW_CLOSING));
        }
    }
}