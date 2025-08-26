package Markora.Tool.Markdown;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

public class HtmlUtils {
//    public static Document getDocument(String html) {
//        return Jsoup.parse(html);
//    }
//
//    public static Element getElementAtHtmlPosition(Document document, int position) {
//        int currentPos = 0;
//
//        for (Element element : document.getAllElements()) {
//            int elementLength = element.outerHtml().length();
//            if (currentPos <= position && position < currentPos + elementLength) {
//                return element;
//            }
//            currentPos += elementLength;
//        }
//
//        return null; // Return null if no element is found at the specified position
//    }
//
//    public static int getMarkdownStartPos(Element element) {
//        return Integer.parseInt(element.attr("data-markdown-start"));
//    }
//
//    public static int getMarkdownEndPos(Element element) {
//        return Integer.parseInt(element.attr("data-markdown-end"));
//    }
//
//    public static int getMarkdownPos(int htmlPos, String html, String markdown) {
//        Document document = getDocument(html);
//        Element element = getElementAtHtmlPosition(document, htmlPos);
//        int markdownStartPos = getMarkdownStartPos(element);
//        int htmlStartPos = getHtmlStartPos(htmlPos, html);
//        while (markdown.charAt(markdownStartPos) != html.charAt(htmlStartPos) && markdownStartPos < getMarkdownEndPos(element)) {
//            markdownStartPos++;
//        }
//        while (htmlStartPos <= htmlPos && markdownStartPos < getMarkdownEndPos(element)) {
//            if (markdown.charAt(markdownStartPos) == html.charAt(htmlStartPos)) {
//                markdownStartPos++;
//                htmlStartPos++;
//            } else {
//                if (html.charAt(htmlStartPos) == '<') {
//                    Element nextElement = getElementAtHtmlPosition(document, htmlStartPos);
//                    htmlStartPos += nextElement.outerHtml().length();
//                    markdownStartPos  = getMarkdownEndPos(nextElement) + 1; // ???不确定
//                } else {
//                    System.out.println("Error: HTML and Markdown do not match");
//                }
//            }
//        }
//        if (markdown.charAt(markdownStartPos) == html.charAt(htmlStartPos)) {
//            return markdownStartPos;
//        } else {
//            System.out.println("Error: HTML and Markdown do not match");
//            return -1;
//        }
//    }
//
//    public static int getHtmlStartPos(int htmlPos, String html) {
//        while (htmlPos >= 0) {
//            if (html.charAt(htmlPos) == '>') {
//                return htmlPos + 1;
//            } else {
//                htmlPos--;
//            }
//        }
//        return 0;
//    }
//
//    public static int getHtmlOffset(int htmlPos, int htmlStartPos) {
//        return htmlPos - htmlStartPos;
//    }
}
