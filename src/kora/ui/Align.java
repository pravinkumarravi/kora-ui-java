package kora.ui;

/**
 * Aligns a child inside its parent bounds using simple enum-like constants.
 */
public class Align extends UiWidget {
    public static final int START = 0;
    public static final int CENTER = 1;
    public static final int END = 2;

    public int horizontal;
    public int vertical;
    public UiWidget child;

    public Align(int horizontal, int vertical, UiWidget child) {
        this.horizontal = horizontal;
        this.vertical = vertical;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child == null) {
            return;
        }
        int cw = this.child.width > 0 ? this.child.width : this.width;
        int ch = this.child.height > 0 ? this.child.height : this.height;
        int ox = this.x;
        int oy = this.y;
        if (this.horizontal == CENTER) {
            ox = this.x + (this.width - cw) / 2;
        } else if (this.horizontal == END) {
            ox = this.x + (this.width - cw);
        }
        if (this.vertical == CENTER) {
            oy = this.y + (this.height - ch) / 2;
        } else if (this.vertical == END) {
            oy = this.y + (this.height - ch);
        }
        this.child.setBounds(ox, oy, cw, ch);
        this.child.render(canvas);
    }
}
