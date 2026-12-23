package kora.ui;

/**
 * Vertical divider line.
 */
public class VerticalDivider extends UiWidget {
    public int thickness;
    public int color;

    public VerticalDivider(int thickness, int color) {
        if (thickness < 1) {
            this.thickness = 1;
        } else {
            this.thickness = thickness;
        }
        this.color = color;
    }

    @Override
    public void render(UiCanvas canvas) {
        canvas.setColor(this.color);
        canvas.fillRect(this.x, this.y, this.thickness, this.height);
    }
}
