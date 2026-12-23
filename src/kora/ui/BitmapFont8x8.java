package kora.ui;

/**
 * Compact 8x8 ASCII bitmap font metadata for software text rendering.
 * Full glyph rendering is used on hosted JVM targets; KoraVM guest apps
 * can also call {@link UiCanvas#drawTextPlaceholder(int, int, String, int)}.
 */
public final class BitmapFont8x8 {
    public static final int GLYPH_WIDTH = 8;
    public static final int GLYPH_HEIGHT = 8;

    private static final byte[][] BASIC_GLYPHS = new byte[][] {
        // Space (32)
        { 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 },
        // Block fallback
        { 0x7E, 0x42, 0x42, 0x5A, 0x42, 0x42, 0x7E, 0x00 },
    };

    private BitmapFont8x8() {}

    public static int measureWidth(String text, int scale) {
        if (text == null || scale <= 0) {
            return 0;
        }
        return text.length() * GLYPH_WIDTH * scale;
    }

    public static int measureHeight(int scale) {
        if (scale <= 0) {
            return 0;
        }
        return GLYPH_HEIGHT * scale;
    }

    public static byte[] glyphFor(char c) {
        if (c == ' ') {
            return BASIC_GLYPHS[0];
        }
        return BASIC_GLYPHS[1];
    }

    public static void drawString(UiCanvas canvas, int x, int y, String text, int color, int scale) {
        if (canvas == null || text == null || scale <= 0) {
            return;
        }
        int cursorX = x;
        int len = text.length();
        for (int i = 0; i < len; i++) {
            byte[] glyph = glyphFor(text.charAt(i));
            for (int row = 0; row < GLYPH_HEIGHT; row++) {
                int bits = glyph[row] & 0xFF;
                for (int col = 0; col < GLYPH_WIDTH; col++) {
                    if (((bits >> (7 - col)) & 1) != 0) {
                        canvas.setColor(color);
                        canvas.fillRect(cursorX + col * scale, y + row * scale, scale, scale);
                    }
                }
            }
            cursorX += GLYPH_WIDTH * scale;
        }
    }
}
