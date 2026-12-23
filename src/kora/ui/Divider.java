package kora.ui;

/**
 * Horizontal divider line.
 */
public class Divider extends UiWidget {
    public int thickness;
    public int color;

    public Divider(int thickness, int color) {
        if (thickness < 1) {
            this.thickness = 1;
        } else {
            this.thickness = thickness;
        }
        this.color = color;
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void render(UiCanvas canvas) {
        canvas.setColor(this.color);
        canvas.fillRect(this.x, this.y, this.width, this.thickness);
    }
}
