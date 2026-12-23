package kora.ui;

/**
 * Forces a fixed width/height box around an optional child.
 */
public class SizedBox extends UiWidget {
    public int fixedWidth;
    public int fixedHeight;
    public UiWidget child;

    public SizedBox(int fixedWidth, int fixedHeight, UiWidget child) {
        this.fixedWidth = fixedWidth < 0 ? 0 : fixedWidth;
        this.fixedHeight = fixedHeight < 0 ? 0 : fixedHeight;
        this.child = child;
        this.width = this.fixedWidth;
        this.height = this.fixedHeight;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child != null) {
            this.child.setBounds(this.x, this.y, this.fixedWidth, this.fixedHeight);
            this.child.render(canvas);
        }
    }
}
