package Markora.Tool.Files;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.*;

public class RecentFilesManager {
    private static final int MAX_RECENT_FILES = 10; // 最多存储 10 个最近文件
    public static final String jsonFilePath = "recent_files.json";
    public static ArrayList<MyFile> recentFiles = new ArrayList<>();

    public static void saveMyFileAsJson(MyFile myFile) throws IOException {
        loadRecentFilesFromJson();
        if (!recentFiles.contains(myFile)) {
            if (recentFiles.size() >= MAX_RECENT_FILES) {
                recentFiles.remove(0);
            }
            recentFiles.add(myFile);
        }
        saveRecentFilesToJson();
    }

    public static void saveRecentFilesToJson() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.writeValue(new File(jsonFilePath), recentFiles);
    }

    public static void loadRecentFilesFromJson() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File jsonFile = new File(jsonFilePath);
        if (jsonFile.exists()) {
            MyFile[] files = objectMapper.readValue(jsonFile, MyFile[].class);
            recentFiles.clear();
            Collections.addAll(recentFiles, files);
        }
    }

    public static MyFile loadMyFileFromJson(String jsonFilePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(new File(jsonFilePath), MyFile.class);
    }

    /**
     * 获取最近打开的文件
     * @return 最近打开的文件列表
     */
    public static ArrayList<MyFile> getRecentFiles() {
        try {
            loadRecentFilesFromJson();
        } catch (IOException e) {
            // 处理加载文件时的异常
            e.printStackTrace();
        }
        return recentFiles;
    }

    /**
     * 清除最近文件
     * @Author: Wang Yuzhen
     * @Description: 清除最近文件
     * @Date: Created in 14:23 2024/12/10
     */
    public static void clearRecentFiles() {
        File jsonFile = new File(jsonFilePath);
        if (jsonFile.exists()) {
            jsonFile.delete();
        }
    }
}
