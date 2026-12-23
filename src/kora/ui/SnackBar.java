package kora.ui;

/**
 * Transient bottom notification bar.
 */
public class SnackBar extends UiWidget {
    public String message;
    public int backgroundColor;
    public int textColor;
    public boolean visible;

    public SnackBar(String message, int backgroundColor, int textColor, boolean visible) {
        this.message = message;
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.visible = visible;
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
        if (!this.visible) return;
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        canvas.setColor(this.textColor);
        canvas.drawTextPlaceholder(this.x + 8, this.y + 8, this.message);
    }
}
