package kora.ui;

/**
 * Layout constraints passed down the widget tree.
 */
public final class BoxConstraints {
    public int minWidth;
    public int minHeight;
    public int maxWidth;
    public int maxHeight;

    public BoxConstraints(int minWidth, int minHeight, int maxWidth, int maxHeight) {
        if (minWidth < 0) {
            this.minWidth = 0;
        } else {
            this.minWidth = minWidth;
        }
        if (minHeight < 0) {
            this.minHeight = 0;
        } else {
            this.minHeight = minHeight;
        }
        if (maxWidth < this.minWidth) {
            this.maxWidth = this.minWidth;
        } else {
            this.maxWidth = maxWidth;
        }
        if (maxHeight < this.minHeight) {
            this.maxHeight = this.minHeight;
        } else {
            this.maxHeight = maxHeight;
        }
    }

    public int clampWidth(int w) {
        if (w < this.minWidth) return this.minWidth;
        if (w > this.maxWidth) return this.maxWidth;
        return w;
    }

    public int clampHeight(int h) {
        if (h < this.minHeight) return this.minHeight;
        if (h > this.maxHeight) return this.maxHeight;
        return h;
    }

    public static BoxConstraints tight(int width, int height) {
        return new BoxConstraints(width, height, width, height);
    }

    public static BoxConstraints loose(int maxWidth, int maxHeight) {
        return new BoxConstraints(0, 0, maxWidth, maxHeight);
    }
}
