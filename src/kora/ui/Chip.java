package kora.ui;

/**
 * Compact pill/chip tag widget.
 */
public class Chip extends UiWidget {
    public String label;
    public int backgroundColor;
    public int textColor;

    public Chip(String label, int backgroundColor, int textColor) {
        this.label = label;
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
    }

    @Override
    public void render(UiCanvas canvas) {
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        canvas.setColor(this.textColor);
        canvas.drawTextPlaceholder(this.x + 6, this.y + 4, this.label);
    }
}
