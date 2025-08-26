package Markora.Tool.Format;

import javax.swing.text.JTextComponent;
import Markora.UI.EditArea;

public class FormatOperations {
    /**
     * 为选中的文本两端加上指定的标记符。
     * @param text 原始文本。
     * @param start 光标选区起始位置。
     * @param end 光标选区结束位置。
     * @param marker 标记符。
     * @return 格式化后的文本。
     */
    public static String applyFormat(String text, int start, int end, String marker) {
        if (start < 0 || end > text.length() || start > end) {
            throw new IllegalArgumentException("Invalid selection range");
        }
        String selectedText = text.substring(start, end);
        return text.substring(0, start) + marker + selectedText + marker + text.substring(end);
    }

    /**
     * 为选中的文本两端加上 HTML 标签。
     * @param text 原始文本。
     * @param start 光标选区起始位置。
     * @param end 光标选区结束位置。
     * @param openTag 开始标签。
     * @param closeTag 结束标签。
     * @return 格式化后的文本。
     */
    public static String applyTag(String text, int start, int end, String openTag, String closeTag) {
        if (start < 0 || end > text.length() || start > end) {
            throw new IllegalArgumentException("Invalid selection range");
        }
        String selectedText = text.substring(start, end);
        return text.substring(0, start) + openTag + selectedText + closeTag + text.substring(end);
    }

    /**
     * 动态选择使用 Markdown 或 HTML 格式化文本。
     * @param text 原始文本。
     * @param start 光标选区起始位置。
     * @param end 光标选区结束位置。
     * @param markdownMarker Markdown 标记符。
     * @param htmlOpenTag HTML 开始标签。
     * @param htmlCloseTag HTML 结束标签。
     * @param useMarkdown 是否使用 Markdown 格式。
     * @return 格式化后的文本。
     */
    public static String applyFormatDynamic(String text, int start, int end, String markdownMarker, String htmlOpenTag, String htmlCloseTag, boolean useMarkdown) {
        if (useMarkdown) {
            return applyFormat(text, start, end, markdownMarker);
        } else {
            return applyTag(text, start, end, htmlOpenTag, htmlCloseTag);
        }
    }

    /**
     * 为 EditArea 中的选中文本应用加粗格式。
     *
     * @param editArea EditArea
     */
    public static void applyBold(EditArea editArea) {
        applyDynamicToComponent(editArea, "**", "<b>", "</b>", true);
    }

    /**
     * 为 EditArea 中的选中文本应用斜体格式。
     *
     * @param editArea EditArea
     */
    public static void applyItalic(EditArea editArea) {
        applyDynamicToComponent(editArea, "*", "<i>", "</i>", true);
    }

    /**
     * 为 EditArea 中的选中文本应用下划线格式。
     *
     * @param editArea EditArea
     */
    public static void applyUnderline(EditArea editArea) {
        applyDynamicToComponent(editArea, "__", "<u>", "</u>", false);
    }

    /**
     * 为 EditArea 中的选中文本应用高亮格式。
     *
     * @param editArea EditArea
     */
    public static void applyHighlight(EditArea editArea) {
        applyDynamicToComponent(editArea, "==", "<mark>", "</mark>", false);
    }

    /**
     * 为 EditArea 中的选中文本应用代码格式。
     *
     * @param editArea EditArea
     */
    public static void applyCode(EditArea editArea) {
        applyDynamicToComponent(editArea, "`", "<code>", "</code>", true);
    }

    /**
     * 为 EditArea 中的选中文本应用删除线格式。
     *
     * @param editArea EditArea
     */
    public static void applyStrikethrough(EditArea editArea) {
        applyDynamicToComponent(editArea, "~~", "<del>", "</del>", true);
    }

    /**
     * 为 EditArea 中的选中文本应用注释格式。
     *
     * @param editArea EditArea
     */
    public static void applyComment(EditArea editArea) {
        applyDynamicToComponent(editArea, "<!--", "<!--", "-->", false);
    }

    /**
     * 为 EditArea 中的选中文本应用超链接格式。
     *
     * @param editArea EditArea
     */
    public static void applyHyperlink(EditArea editArea) {
        applyDynamicToComponent(editArea, "", "<a href=\"http://example.com\">", "</a>", false);
    }


    /**
     * 清除 EditArea 中的所有格式。
     *
     * @param editArea EditArea
     */
    public static void removeFormat(EditArea editArea) {
        JTextComponent textEditArea = editArea.getTextEditArea();
        int start = textEditArea.getSelectionStart();
        int end = textEditArea.getSelectionEnd();
        String text = textEditArea.getText();

        if (start < end) {
            // 有选中文本时，清除格式
            String selectedText = text.substring(start, end);

            // 移除所有可能的 Markdown 和 HTML 标记符
            selectedText = selectedText.replaceAll("[*_`~><=/]{1,2}", "")
                    .replaceAll("<[^>]+>", "")
                    .replaceAll("\\[.*?\\]\\(.*?\\)", "");

            text = text.substring(0, start) + selectedText + text.substring(end);
            textEditArea.setText(text);

            // 恢复选区
            textEditArea.setSelectionStart(start);
            textEditArea.setSelectionEnd(start + selectedText.length());
        } else {
            // 没有选中文本时，清除光标所在文本段两端的格式
            int wordStart = getWordStart(text, start);
            int wordEnd = getWordEnd(text, start);

            String wordText = text.substring(wordStart, wordEnd);

            // 移除所有可能的 Markdown 和 HTML 标记符
            wordText = wordText.replaceAll("[*_`~><=/]{1,2}", "")
                    .replaceAll("<[^>]+>", "")
                    .replaceAll("\\[.*?\\]\\(.*?\\)", "");

            // 更新文本并恢复光标位置
            text = text.substring(0, wordStart) + wordText + text.substring(wordEnd);
            textEditArea.setText(text);

            // 将光标重新定位到文本段中央
            textEditArea.setCaretPosition(wordStart + wordText.length());
        }
    }

    /**
     * 获取给定位置所在词的起始位置。
     *
     * @param text 原始文本
     * @param position 光标位置
     * @return 词的起始位置
     */
    private static int getWordStart(String text, int position) {
        int wordStart = position;
        while (wordStart > 0 && !Character.isWhitespace(text.charAt(wordStart - 1)) && !isPunctuation(text.charAt(wordStart - 1))) {
            wordStart--;
        }
        return wordStart;
    }

    /**
     * 获取给定位置所在词的结束位置。
     *
     * @param text 原始文本
     * @param position 光标位置
     * @return 词的结束位置
     */
    private static int getWordEnd(String text, int position) {
        int wordEnd = position;
        while (wordEnd < text.length() && !Character.isWhitespace(text.charAt(wordEnd)) && !isPunctuation(text.charAt(wordEnd))) {
            wordEnd++;
        }
        return wordEnd;
    }

    /**
     * 判断字符是否为标点符号。
     *
     * @param c 字符
     * @return 如果是标点符号，返回 true；否则返回 false
     */
    private static boolean isPunctuation(char c) {
        return c == '.' || c == ',' || c == ';' || c == ':' || c == '!' || c == '?' || c == '"' || c == '\'' || c == '(' || c == ')';
    }

    /**
     * 通用方法：对 EditArea 中的选中内容应用动态格式化。
     *
     * @param editArea EditArea
     * @param markdownMarker Markdown 标记符
     * @param htmlOpenTag HTML 开始标签
     * @param htmlCloseTag HTML 结束标签
     * @param useMarkdown 是否使用 Markdown 格式
     */
    private static void applyDynamicToComponent(EditArea editArea, String markdownMarker, String htmlOpenTag, String htmlCloseTag, boolean useMarkdown) {
        try {
            // 获取选区起始和结束位置
            JTextComponent textEditArea = editArea.getTextEditArea();
            int start = textEditArea.getSelectionStart();  // 获取选区起始位置
            int end = textEditArea.getSelectionEnd();      // 获取选区结束位置
            String text = textEditArea.getText();  // 获取文本内容

            if (start < end) {
                // 有选中文本的情况
                String selectedText = text.substring(start, end); // 获取选中文本

                // 根据格式类型计算标记符长度
                int openMarkerLength = useMarkdown ? markdownMarker.length() : htmlOpenTag.length();
                int closeMarkerLength = useMarkdown ? markdownMarker.length() : htmlCloseTag.length();

                // 检查是否已经有指定的标记符
                boolean hasMarkers =
                        start >= openMarkerLength && end + closeMarkerLength <= text.length() &&
                                text.substring(start - openMarkerLength, start).equals(useMarkdown ? markdownMarker : htmlOpenTag) &&
                                text.substring(end, end + closeMarkerLength).equals(useMarkdown ? markdownMarker : htmlCloseTag);

                if (hasMarkers) {
                    // 如果已有标记符，移除标记符
                    String unformattedText = text.substring(0, start - openMarkerLength)
                            + selectedText
                            + text.substring(end + closeMarkerLength);
                    textEditArea.setText(unformattedText);

                    // 恢复选区位置
                    textEditArea.setSelectionStart(start - openMarkerLength);
                    textEditArea.setSelectionEnd(end - openMarkerLength);
                } else {
                    // 如果没有标记符，添加标记符
                    String formattedText = applyFormatDynamic(text, start, end, markdownMarker, htmlOpenTag, htmlCloseTag, useMarkdown);
                    textEditArea.setText(formattedText);

                    // 调整选区范围，确保仍然选中原始文本
                    textEditArea.setSelectionStart(start + openMarkerLength);
                    textEditArea.setSelectionEnd(end + openMarkerLength);
                }
            } else {
                // 无选中文本，在光标两侧插入标记符
                String formattedText = text.substring(0, start)
                        + (useMarkdown ? markdownMarker : htmlOpenTag)
                        + (useMarkdown ? markdownMarker : htmlCloseTag)
                        + text.substring(end);
                textEditArea.setText(formattedText);

                // 将光标定位到标记符之间
                textEditArea.setCaretPosition(start + (useMarkdown ? markdownMarker.length() : htmlOpenTag.length()));
                return;
            }
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}