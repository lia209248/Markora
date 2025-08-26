package Markora.UI.Button;

import javax.swing.*;
import java.awt.*;

public class OutlineButton extends JToggleButton {
    // 尺寸参数
    private final int FIXED_HEIGHT = 40;

    public OutlineButton(String text) {
        super(text);
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension size = super.getPreferredSize();
        return new Dimension(size.width, FIXED_HEIGHT); // 宽度动态，高度固定
    }

    @Override
    public Dimension getMinimumSize() {
        Dimension size = super.getMinimumSize();
        return new Dimension(size.width, FIXED_HEIGHT); // 宽度动态，高度固定
    }

    @Override
    public Dimension getMaximumSize() {
        Dimension size = super.getMaximumSize();
        return new Dimension(size.width, FIXED_HEIGHT); // 宽度动态，高度固定
    }
}
