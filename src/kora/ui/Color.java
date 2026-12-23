package kora.ui;

/**
 * Packed 32-bit RGBA/RGB color constants.
 * Format: 0x00RRGGBB (alpha handled separately when needed).
 */
public final class Color {
    public static final int BLACK = 0x000000;
    public static final int WHITE = 0xFFFFFF;
    public static final int NAVY = 0x0A1628;
    public static final int SURFACE = 0x16243D;
    public static final int PRIMARY = 0x1E88E5;
    public static final int ACCENT = 0x26C6DA;
    public static final int SUCCESS = 0x43A047;
    public static final int WARNING = 0xFB8C00;
    public static final int DANGER = 0xE53935;
    public static final int MUTED = 0x90A4AE;

    public int rgb;
    public int alpha;

    public Color(int rgb) {
        this.rgb = rgb;
        this.alpha = 255;
    }

    public Color(int rgb, int alpha) {
        this.rgb = rgb;
        if (alpha < 0) {
            this.alpha = 0;
        } else if (alpha > 255) {
            this.alpha = 255;
        } else {
            this.alpha = alpha;
        }
    }

    public static int rgb(int r, int g, int b) {
        int cr = clampChannel(r);
        int cg = clampChannel(g);
        int cb = clampChannel(b);
        return (cr * 65536) + (cg * 256) + cb;
    }

    private static int clampChannel(int v) {
        if (v < 0) return 0;
        if (v > 255) return 255;
        return v;
    }
}
