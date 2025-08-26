package Markora.UI.Outline;

import java.util.ArrayList;

public final class OutlineUtils {
    public static Headline makeHeadline(int level, String text, int position) {
        return new Headline(level, text, position);
    }

    public static ArrayList<Headline> getHeadlines(String markdown) {
        ArrayList<Headline> headlines = new ArrayList<>();
        String[] lines = markdown.split("\n");
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            if (line.startsWith("#")) {
                int level = 0;
                while (line.length() > level && line.charAt(level) == '#') {
                    level++;
                }
                String text = line.substring(level).trim();
                headlines.add(makeHeadline(level, text, i));
            }
        }
        if (headlines.isEmpty()) {
            return null;
        } else {
            return headlines;
        }
    }
}
