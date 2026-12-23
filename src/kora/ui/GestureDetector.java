package kora.ui;

/**
 * Wraps a child widget to receive pointer tap hit-tests.
 */
public class GestureDetector extends UiWidget {
    public UiWidget child;
    public int tapCount;

    public GestureDetector(UiWidget child) {
        this.child = child;
        this.tapCount = 0;
    }

    public boolean hitTest(int px, int py) {
        return px >= this.x && px < this.x + this.width && py >= this.y && py < this.y + this.height;
    }

    public boolean dispatchTap(int px, int py) {
        if (this.hitTest(px, py)) {
            this.tapCount = this.tapCount + 1;
            return true;
        }
        return false;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child != null) {
            this.child.setBounds(this.x, this.y, this.width, this.height);
            this.child.render(canvas);
        }
    }
}
