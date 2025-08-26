package Markora.Tool.Repository;

import java.io.File;

public class RepositoryOperations {

    public void createRepository(String reponame) {
        // 检查仓库名称是否为空
        if (reponame == null || reponame.isEmpty()) {
            throw new IllegalArgumentException("Repository name cannot be null or empty");
        }

        // 获取用户目录和操作系统类型
        String userHome = System.getProperty("user.home");
        String basePath;

        // 根据操作系统选择不同的路径
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            // Windows 系统路径
            basePath = System.getenv("APPDATA") + File.separator + "MarkoraDocument";
        } else if (System.getProperty("os.name").toLowerCase().contains("mac")) {
            // macOS 系统路径
            basePath = userHome + File.separator + ".config" + File.separator + "MarkoraDocument";
        } else {
            // Linux 系统路径
            basePath = userHome + File.separator + ".config" + File.separator + "MarkoraDocument";
        }

        // 创建基础目录
        File baseDir = new File(basePath);
        if (!baseDir.exists()) {
            try {
                if (baseDir.mkdirs()) {
                    System.out.println("Base directory created at: " + basePath);
                } else {
                    System.err.println("Failed to create base directory: " + basePath);
                    return;
                }
            } catch (SecurityException e) {
                System.err.println("Permission denied to create base directory: " + basePath);
                e.printStackTrace();
                return;
            }
        }

        // 创建仓库目录
        File repoDir = new File(baseDir, reponame);
        if (repoDir.exists()) {
            System.out.println("Repository already exists: " + repoDir.getAbsolutePath());
        } else {
            try {
                if (repoDir.mkdirs()) {
                    System.out.println("Repository directory created at: " + repoDir.getAbsolutePath());
                } else {
                    System.err.println("Failed to create repository directory: " + repoDir.getAbsolutePath());
                }
            } catch (SecurityException e) {
                System.err.println("Permission denied to create repository directory: " + repoDir.getAbsolutePath());
                e.printStackTrace();
            }
        }
    }
}
