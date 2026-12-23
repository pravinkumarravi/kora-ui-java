package kora.ui;

/**
 * Small numeric notification badge overlaid on a corner.
 */
public class Badge extends UiWidget {
    public int count;
    public int backgroundColor;
    public UiWidget child;

    public Badge(int count, int backgroundColor, UiWidget child) {
        this.count = count < 0 ? 0 : count;
        this.backgroundColor = backgroundColor;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child != null) {
            this.child.setBounds(this.x, this.y, this.width, this.height);
            this.child.render(canvas);
        }
        if (this.count >= 1) {
            canvas.setColor(this.backgroundColor);
            canvas.fillRect(this.x + this.width - 10, this.y, 10, 10);
        }
    }
}
