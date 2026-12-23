package kora.ui;

/**
 * Centers a child widget within the available bounds.
 */
public class Center extends UiWidget {
    public UiWidget child;

    public Center(UiWidget child) {
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child == null) {
            return;
        }
        int cw = this.child.width > 0 ? this.child.width : this.width;
        int ch = this.child.height > 0 ? this.child.height : this.height;
        int ox = this.x + (this.width - cw) / 2;
        int oy = this.y + (this.height - ch) / 2;
        this.child.setBounds(ox, oy, cw, ch);
        this.child.render(canvas);
    }
}
