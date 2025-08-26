package Markora.UI.UIMaker;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class CSSLoad {

    public static String loadCss(String path) throws IOException {
        Path cssFilePath = Paths.get(path);
        Path basePath = cssFilePath.getParent();

        String css = new String (Files.readAllBytes(cssFilePath));

        String importPattern = "@import\\s+url\\(['\"]?(.*?)['\"]?\\);";
        Pattern pattern = Pattern.compile(importPattern);
        Matcher matcher = pattern.matcher(css);

        StringBuilder processedCss = new StringBuilder();
        int lastEnd = 0;

        while (matcher.find()) {
            // 添加前面的内容
            processedCss.append(css, lastEnd, matcher.start());

            // 处理 import
            String importPath = matcher.group(1);
            Path importFile = basePath.resolve(importPath);

            // 递归加载 import 的 css 文件
            if (Files.exists(importFile)) {
                String importCss = loadCss(importFile.toString());
            } else {
                System.err.println("CSS 文件不存在: " + importFile);
            }
            lastEnd = matcher.end();
        }
        processedCss.append(css.substring(lastEnd));

        String urlPattern = "url\\(['\"]?(.*?)['\"]?\\)";
        Pattern urlRegex = Pattern.compile(urlPattern);
        Matcher urlMatcher = urlRegex.matcher(processedCss.toString());

        StringBuilder finalCss = new StringBuilder();
        lastEnd = 0;

        while (urlMatcher.find()) {
            finalCss.append(processedCss, lastEnd, urlMatcher.start());
            String resourcePath = urlMatcher.group(1);
            if (resourcePath.startsWith("http")) {
                finalCss.append("url(").append(resourcePath).append(")");
                lastEnd = urlMatcher.end();
                continue;
            } else if (resourcePath.startsWith("data:")) {
                finalCss.append("url(").append(resourcePath).append(")");
                lastEnd = urlMatcher.end();
                continue;
            } else if (resourcePath.startsWith("file://")) {
                resourcePath = resourcePath.substring(7);
            } else {
                resourcePath = resourcePath.replaceFirst("^/+", "");
            }
            Path resourceFile = basePath.resolve(resourcePath);
            Path relativePath = cssFilePath.relativize(resourceFile);

            // 替换 url
            finalCss.append("url(").append(relativePath).append(")");
            lastEnd = urlMatcher.end();

            if (resourcePath.endsWith(".ttf") || resourcePath.endsWith(".woff") || resourcePath.endsWith(".woff2")) {
                // 加载字体文件
                FontLoad.registerFont(resourceFile);
            }
        }
        finalCss.append(processedCss.substring(lastEnd));
        return finalCss.toString();
    }
}
