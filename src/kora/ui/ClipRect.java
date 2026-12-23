package kora.ui;

/**
 * Clips rendering of its child to its own bounding rectangle.
 */
public class ClipRect extends UiWidget {
    public UiWidget child;

    public ClipRect(UiWidget child) {
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || this.child == null) return;
        canvas.setClip(this.x, this.y, this.width, this.height);
        this.child.setBounds(this.x, this.y, this.width, this.height);
        this.child.render(canvas);
        canvas.resetClip();
    }
}
