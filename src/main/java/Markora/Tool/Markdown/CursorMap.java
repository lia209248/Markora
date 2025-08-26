package Markora.Tool.Markdown;

import javax.swing.*;
import java.util.Stack;

public class CursorMap {
//    private JTextArea textArea;
//    private JTextPane textPane;
//
//    public CursorMap(JTextArea textArea, JTextPane textPane) {
//        this.textArea = textArea;
//        this.textPane = textPane;
//    }
//
//    enum CursorType {
//        HTML,
//        MARKDOWN
//    }
//
//    public void moveCursorTo(int caretPosition, CursorType cursorType) {
//        switch (cursorType) {
//            case HTML:
//                textPane.setCaretPosition(caretPosition);
//                break;
//            case MARKDOWN:
//                textArea.setCaretPosition(caretPosition);
//                break;
//        }
//    }
//
//    public int getCursorPos(CursorType cursorType) {
//        switch (cursorType) {
//            case HTML:
//                return textPane.getCaretPosition();
//            case MARKDOWN:
//                return textArea.getCaretPosition();
//        }
//        return -1;
//    }
//
//    public void updateCursorPos(CursorType cursorType) {
//        switch (cursorType) {
//            case HTML:
//                textPane.setCaretPosition(textArea.getCaretPosition());
//                break;
//            case MARKDOWN:
//                textArea.setCaretPosition(textPane.getCaretPosition());
//                break;
//        }
//    }
//
//    /**
//     * 判断光标位置是否在空行上
//     * @param caretPosition 光标位置
//     * @return 是否在空行上
//     */
//    public boolean isBlankLine(int caretPosition) {
//        String text = textArea.getText();
//        int start = caretPosition;
//        int end = caretPosition;
//
//        // Move start to the beginning of the line
//        while (start > 0 && text.charAt(start - 1) != '\n') {
//            start--;
//        }
//
//        // Move end to the end of the line
//        while (end < text.length() && text.charAt(end) != '\n') {
//            end++;
//        }
//
//        // Check if the line is blank
//        return text.substring(start, end).trim().isEmpty();
//    }
}
