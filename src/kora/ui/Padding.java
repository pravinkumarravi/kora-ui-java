package kora.ui;

/**
 * Insets a child widget by {@link EdgeInsets}.
 */
public class Padding extends UiWidget {
    public EdgeInsets insets;
    public UiWidget child;

    public Padding(EdgeInsets insets, UiWidget child) {
        this.insets = insets;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child == null) {
            return;
        }
        int l = this.insets != null ? this.insets.left : 0;
        int t = this.insets != null ? this.insets.top : 0;
        int r = this.insets != null ? this.insets.right : 0;
        int b = this.insets != null ? this.insets.bottom : 0;
        int nw = this.width - l - r;
        int nh = this.height - t - b;
        if (nw < 0) nw = 0;
        if (nh < 0) nh = 0;
        this.child.setBounds(this.x + l, this.y + t, nw, nh);
        this.child.render(canvas);
    }
}
