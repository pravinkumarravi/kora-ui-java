package kora.ui;

/**
 * Applies top/bottom system bar safe-area insets around a child.
 */
public class SafeArea extends UiWidget {
    public EdgeInsets insets;
    public UiWidget child;

    public SafeArea(EdgeInsets insets, UiWidget child) {
        this.insets = insets;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child == null) {
            return;
        }
        Padding p = new Padding(this.insets, this.child);
        p.setBounds(this.x, this.y, this.width, this.height);
        p.render(canvas);
    }
}
