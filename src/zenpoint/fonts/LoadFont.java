package zenpoint.fonts;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;

public class LoadFont {
    public static Font loadExo2(int size, String style) {
        try {
            InputStream is = LoadFont.class.getResourceAsStream("/zenpoint/fonts/Exo2-Regular.ttf");
            if (is == null) {
                System.err.println("Font file not found.");
                return new Font("SansSerif", Font.PLAIN, size);
            }
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);

            int fontStyle = Font.PLAIN; // default

            switch (style.toLowerCase()) {
                case "bold":
                    fontStyle = Font.BOLD;
                    break;
                case "italic":
                    fontStyle = Font.ITALIC;
                    break;
                case "bolditalic":
                case "bold_italic":
                case "bold italic":
                    fontStyle = Font.BOLD | Font.ITALIC;
                    break;
                case "plain":
                default:
                    fontStyle = Font.PLAIN;
                    break;
            }

            return font.deriveFont(fontStyle, (float) size);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, size);
        }
    }
}
