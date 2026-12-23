package kora.ui;

/**
 * Application color and spacing theme tokens.
 */
public final class ThemeData {
    public int backgroundColor;
    public int surfaceColor;
    public int primaryColor;
    public int accentColor;
    public int textColor;
    public int mutedTextColor;

    public ThemeData() {
        this.backgroundColor = Color.NAVY;
        this.surfaceColor = Color.SURFACE;
        this.primaryColor = Color.PRIMARY;
        this.accentColor = Color.ACCENT;
        this.textColor = Color.WHITE;
        this.mutedTextColor = Color.MUTED;
    }

    public static ThemeData darkDefault() {
        return new ThemeData();
    }
}
