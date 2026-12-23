package kora.ui;

/**
 * Padding/margin insets for all four edges.
 */
public final class EdgeInsets {
    public int left;
    public int top;
    public int right;
    public int bottom;

    public EdgeInsets(int left, int top, int right, int bottom) {
        this.left = left < 0 ? 0 : left;
        this.top = top < 0 ? 0 : top;
        this.right = right < 0 ? 0 : right;
        this.bottom = bottom < 0 ? 0 : bottom;
    }

    public static EdgeInsets all(int value) {
        return new EdgeInsets(value, value, value, value);
    }

    public static EdgeInsets symmetric(int horizontal, int vertical) {
        return new EdgeInsets(horizontal, vertical, horizontal, vertical);
    }

    public int horizontal() {
        return this.left + this.right;
    }

    public int vertical() {
        return this.top + this.bottom;
    }
}
