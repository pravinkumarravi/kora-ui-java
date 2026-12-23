package kora.ui;

/**
 * Displays a text label with color.
 */
public class Text extends UiWidget {
    public String value;
    public int color;

    public Text(String value, int color) {
        this.value = value;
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
        canvas.drawTextPlaceholder(this.x, this.y, this.value);
    }
}
