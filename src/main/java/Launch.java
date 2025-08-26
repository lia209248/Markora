import Markora.Markora;

import javax.swing.*;
import java.util.ArrayList;

public final class Launch {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch(Exception e) {
            System.out.println(e);
        }
        UIManager.put("TextComponent.disableSwingGraphicsAntialiasing", true);

        Markora markora = new Markora();
    }
}
