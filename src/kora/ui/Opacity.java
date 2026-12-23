package kora.ui;

/**
 * Controls visibility/opacity metadata (0..255). Skips rendering at 0.
 */
public class Opacity extends UiWidget {
    public int alpha;
    public UiWidget child;

    public Opacity(int alpha, UiWidget child) {
        if (alpha < 0) {
            this.alpha = 0;
        } else if (alpha > 255) {
            this.alpha = 255;
        } else {
            this.alpha = alpha;
        }
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.alpha == 0 || this.child == null) {
            return;
        }
        this.child.setBounds(this.x, this.y, this.width, this.height);
        this.child.render(canvas);
    }
}
