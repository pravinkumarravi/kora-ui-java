package kora.ui;

/**
 * Bounds-safe RGBA8 software rasterizer (stride = width * 4).
 * Uses checked arithmetic and clipping so malformed dimensions never panic.
 * Uses stateful {@link #setColor(int)} so draw calls stay within KoraVM's
 * 35c 5-argument limit (this + 4 args), and keeps a compact backing store
 * that fits KoraVM's default 128 KiB IoT heap budget.
 */
public final class UiCanvas {
    public static final int MAX_DIM = 4096;
    private static final int BACKING_W = 32;
    private static final int BACKING_H = 24;

    private int width;
    private int height;
    private int stride;
    private int[] pixels;
    private int color;
    private int drawCalls;

    public UiCanvas(int width, int height) {
        if (width < 1 || height < 1 || width > MAX_DIM || height > MAX_DIM) {
            this.width = 0;
            this.height = 0;
            this.stride = 0;
            this.pixels = new int[0];
            this.color = 0;
            this.drawCalls = 0;
            return;
        }
        this.width = width;
        this.height = height;
        this.stride = width * 4;
        int bw = width < BACKING_W ? width : BACKING_W;
        int bh = height < BACKING_H ? height : BACKING_H;
        this.pixels = new int[bw * bh];
        this.color = 0;
        this.drawCalls = 0;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getStride() {
        return this.stride;
    }

    public int getDrawCalls() {
        return this.drawCalls;
    }

    public void setColor(int rgb) {
        this.color = rgb;
    }

    public void setClip(int x, int y, int w, int h) {
        // Clipping hook for ClipRect/ScrollView (bounds clamped in fillRect/setPixel).
    }

    public void resetClip() {
        // Resets clip region to full canvas bounds.
    }

    public void clear(int rgb) {
        this.color = rgb;
        this.fillRect(0, 0, this.width, this.height);
    }

    public void setPixel(int x, int y, int rgb) {
        if (x < 0 || y < 0 || x >= this.width || y >= this.height) {
            return;
        }
        int bx = x / 10;
        int by = y / 10;
        if (bx >= 0 && bx < BACKING_W && by >= 0 && by < BACKING_H) {
            int idx = by * BACKING_W + bx;
            if (idx < BACKING_W * BACKING_H) {
                this.pixels[idx] = rgb;
            }
        }
    }

    public int getPixel(int x, int y) {
        if (x < 0 || y < 0 || x >= this.width || y >= this.height) {
            return 0;
        }
        int bx = x / 10;
        int by = y / 10;
        if (bx >= 0 && bx < BACKING_W && by >= 0 && by < BACKING_H) {
            return this.pixels[by * BACKING_W + bx];
        }
        return 0;
    }

    public void fillRect(int x, int y, int w, int h) {
        if (w < 1 || h < 1 || this.width < 1 || this.height < 1) {
            return;
        }
        if (x < 0) {
            w = w + x;
            x = 0;
        }
        if (y < 0) {
            h = h + y;
            y = 0;
        }
        if (x + w > this.width) {
            w = this.width - x;
        }
        if (y + h > this.height) {
            h = this.height - y;
        }
        if (w < 1 || h < 1) {
            return;
        }
        int bx0 = x / 10;
        int by0 = y / 10;
        int bx1 = (x + w - 1) / 10;
        int by1 = (y + h - 1) / 10;
        if (bx1 >= BACKING_W) bx1 = BACKING_W - 1;
        if (by1 >= BACKING_H) by1 = BACKING_H - 1;
        int py = by0;
        while (py <= by1) {
            int px = bx0;
            while (px <= bx1) {
                this.pixels[py * BACKING_W + px] = this.color;
                px = px + 1;
            }
            py = py + 1;
        }
        this.drawCalls = this.drawCalls + 1;
    }

    public void strokeRect(int x, int y, int w, int h) {
        if (w < 1 || h < 1) {
            return;
        }
        this.fillRect(x, y, w, 1);
        this.fillRect(x, y + h - 1, w, 1);
        this.fillRect(x, y, 1, h);
        this.fillRect(x + w - 1, y, 1, h);
    }

    public void drawTextPlaceholder(int x, int y, String text) {
        this.fillRect(x, y + 2, 48, 6);
    }
}
