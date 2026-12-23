package kora.ui;

/**
 * Positions a child at explicit offsets relative to a parent box.
 */
public class Positioned extends UiWidget {
    public int left;
    public int top;
    public int boxWidth;
    public int boxHeight;
    public UiWidget child;

    public Positioned(int left, int top, int boxWidth, int boxHeight, UiWidget child) {
        this.left = left;
        this.top = top;
        this.boxWidth = boxWidth < 0 ? 0 : boxWidth;
        this.boxHeight = boxHeight < 0 ? 0 : boxHeight;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child != null) {
            this.child.setBounds(this.x + this.left, this.y + this.top, this.boxWidth, this.boxHeight);
            this.child.render(canvas);
        }
    }
}
