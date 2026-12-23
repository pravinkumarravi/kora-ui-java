package kora.ui;

/**
 * Vertical scrollable viewport clipping a child widget.
 */
public class ScrollView extends UiWidget {
    public int scrollY;
    public UiWidget child;

    public ScrollView(UiWidget child) {
        this.child = child;
        this.scrollY = 0;
    }

    public void scrollBy(int dy) {
        this.scrollY = this.scrollY + dy;
        if (this.scrollY < 0) this.scrollY = 0;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || this.child == null) return;
        canvas.setClip(this.x, this.y, this.width, this.height);
        this.child.setBounds(this.x, this.y - this.scrollY, this.width, this.height + this.scrollY);
        this.child.render(canvas);
        canvas.resetClip();
    }
}
