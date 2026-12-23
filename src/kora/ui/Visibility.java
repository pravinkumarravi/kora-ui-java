package kora.ui;

/**
 * Conditionally renders its child widget based on a boolean flag.
 */
public class Visibility extends UiWidget {
    public boolean visible;
    public UiWidget child;

    public Visibility(boolean visible, UiWidget child) {
        this.visible = visible;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (!this.visible || this.child == null) {
            return;
        }
        this.child.setBounds(this.x, this.y, this.width, this.height);
        this.child.render(canvas);
    }
}
