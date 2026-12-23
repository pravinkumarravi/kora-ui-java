package kora.ui;

/**
 * Wireframe box placeholder useful during layout prototyping.
 */
public class Placeholder extends UiWidget {
    public int color;

    public Placeholder(int color) {
        this.color = color;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas != null) {
            canvas.setColor(this.color);
            canvas.strokeRect(this.x, this.y, this.width, this.height);
        }
    }
}
