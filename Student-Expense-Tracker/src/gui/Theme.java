
package gui;

import java.awt.Color;
import java.awt.Font;

public class Theme {

    // Background colours
    public static final Color BACKGROUND =
        new Color(245, 245, 240);

    public static final Color DARK_GREEN =
        new Color(31, 59, 47);

    public static final Color SIDEBAR =
        new Color(31, 59, 47);

    public static final Color ACCENT_GREEN =
        new Color(182, 213, 168);

    public static final Color GOLD =
        new Color(216, 182, 106);

    public static final Color WHITE =
        Color.WHITE;

    public static final Color TEXT_GRAY =
        Color.GRAY;

    // Application fonts
    public static final Font TITLE_FONT =
        new Font("Arial", Font.BOLD, 26);

    public static final Font NORMAL_FONT =
        new Font("Arial", Font.PLAIN, 14);

    public static final Font BUTTON_FONT =
        new Font("Arial", Font.BOLD, 15);

    private Theme() {
        // Prevent object creation
    }
}
