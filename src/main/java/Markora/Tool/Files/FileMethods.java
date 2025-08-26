package Markora.Tool.Files;

import Markora.Markora;

import javax.swing.*;
import java.io.*;

public class FileMethods {
    public static File newfile(String path) throws IOException {
        File f = new File(path);
        if (f.exists()) // 判断文件是否存在
        {
            f.delete(); // 存在则先删除
        }
        f.createNewFile(); // 再创建
        return f;
    }

    public static String readFileToString(File file) throws IOException {
        StringBuilder sb = new StringBuilder();
        if(!file.isDirectory()){
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line).append("\n");
                }
            }
            return sb.toString();
        }
        return null;
    }

    // 将文本内容写入指定的文件
    public static void saveTextToFile(String text, File file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(text);
        }
    }

    // 保存未存过的文件
    public static File saveUnsavedFile(Markora nowWindow, JTextArea textArea, MyFile myFile, String filename){
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File(filename));
        while (true) {
            int returnValue = fileChooser.showSaveDialog(nowWindow);
            if (returnValue == JFileChooser.APPROVE_OPTION) {
                // 获取选择的文件路径
                File selectedFile = fileChooser.getSelectedFile();

                // 检查文件是否存在
                if (selectedFile.exists()) {
                    int response = JOptionPane.showConfirmDialog(
                            nowWindow,
                            "文件已存在，是否覆盖？",
                            "确认覆盖",
                            JOptionPane.YES_NO_CANCEL_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );

                    if (response == JOptionPane.YES_OPTION) {
                        // 覆盖文件，继续保存
                        // 将文本内容写入文件
                        try {
                            FileMethods.saveTextToFile(textArea.getText(), selectedFile);
                            myFile.setSaved(true);
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }
                        return selectedFile;
                    } else if (response == JOptionPane.NO_OPTION) {
                        // 用户选择不覆盖，继续循环
                        continue;
                    } else {
                        // 用户选择取消操作
                        return null;
                    }
                } else {
                    // 文件不存在，直接保存
                    // 将文本内容写入文件
                    try {
                        FileMethods.saveTextToFile(textArea.getText(), selectedFile);
                        myFile.setSaved(true);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                    return selectedFile;
                }
            } else {
                // 用户取消保存操作
                return null;
            }
        }
    }
}