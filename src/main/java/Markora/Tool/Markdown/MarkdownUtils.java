package Markora.Tool.Markdown;

import com.vladsch.flexmark.ext.gfm.tasklist.TaskListExtension;
import com.vladsch.flexmark.html.renderer.NodeRenderer;
import com.vladsch.flexmark.html.renderer.NodeRenderingHandler;
import com.vladsch.flexmark.html2md.converter.NodeRendererFactory;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.html2md.converter.FlexmarkHtmlConverter;
import com.vladsch.flexmark.util.data.DataHolder;
import com.vladsch.flexmark.util.data.MutableDataSet;
import org.commonmark.renderer.text.TextContentNodeRendererContext;
import org.commonmark.renderer.text.TextContentRenderer;

import java.util.List;

public class MarkdownUtils {

    /**
     * 将Markdown解析为AST
     * @param markdown Markdown文本
     * @return AST
     */
    public static Node parseMarkdown(String markdown) {
        MutableDataSet options = new MutableDataSet();
        options.set(Parser.BLANK_LINES_IN_AST, true);                           // 保留空行
//        options.set(Parser.EXTENSIONS, List.of(TaskListExtension.create()));    // 任务列表扩展
        Parser parser = Parser.builder(options).build();
        return parser.parse(markdown);
    }

    /**
     * 将AST渲染为HTML
     * @param document AST
     * @return HTML
     */
    public static String renderHtml(Node document) {
        MutableDataSet options = new MutableDataSet();
        options.set(HtmlRenderer.FORMAT_FLAGS, 1); // 用于FormattingAppendable用于呈现HTML的标志
        options.set(HtmlRenderer.MAX_TRAILING_BLANK_LINES, 1000); // 最大尾随空行
        options.set(HtmlRenderer.SOURCE_POSITION_ATTRIBUTE, "data-markdown-pos"); // 源位置属性

        HtmlRenderer renderer = HtmlRenderer.builder().nodeRendererFactory(CustomNodeRender::new).build();
        return renderer.render(document);
    }

    /**
     * 将HTML转换为Markdown
     * @param htmlContent HTML内容
     * @return Markdown内容
     */
    public static String convertHtmlToMarkdown(String htmlContent) {
        MutableDataSet options = new MutableDataSet();
        options.set(FlexmarkHtmlConverter.SETEXT_HEADINGS, false); // 是否使用Setext标题
        options.set(FlexmarkHtmlConverter.UNORDERED_LIST_DELIMITER, '-'); // 无序列表分隔符 默认为'*'
        options.set(FlexmarkHtmlConverter.SKIP_CHAR_ESCAPE, true); // 是否跳过字符转义 为实时渲染做准备
        FlexmarkHtmlConverter converter = FlexmarkHtmlConverter.builder(options).build();
        return converter.convert(htmlContent);
    }

    /**
     * 将Markdown转换为纯文本
     * @param markdown Markdown内容
     * @return 纯文本内容
     * @author: Wang Yuzhen
     * @date: Created in 16:52 2024/12/10
     */
    public static String convertMarkdownToPlainText(String markdown) {
        org.commonmark.parser.Parser parser = org.commonmark.parser.Parser.builder().build();
        org.commonmark.node.Node document = parser.parse(markdown);

        TextContentRenderer renderer = TextContentRenderer.builder().build();
        return renderer.render(document);
    }

    /**
     * 将Markdown转换为HTML
     * @param markdown Markdown内容
     * @return HTML内容
     * @Author: Wang Yuzhen
     * @Date: Created in 17:13 2024/12/10
     */
    public static String convertMarkdownToHtml(String markdown) {
        Node document = parseMarkdown(markdown);
        return renderHtml(document);
    }
}