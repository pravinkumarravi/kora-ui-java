package kora.ui;

/**
 * Interactive rectangular button widget.
 */
public class Button extends UiWidget {
    public String label;
    public int backgroundColor;
    public int textColor;
    public boolean pressed;

    public Button(String label, int backgroundColor, int textColor) {
        this.label = label;
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.pressed = false;
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void setPressed(boolean pressed) {
        this.pressed = pressed;
    }

    @Override
    public void render(UiCanvas canvas) {
        int fill = this.backgroundColor;
        if (this.pressed) {
            fill = Color.ACCENT;
        }
        canvas.setColor(fill);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        canvas.setColor(Color.WHITE);
        canvas.strokeRect(this.x, this.y, this.width, this.height);
        canvas.setColor(this.textColor);
        canvas.drawTextPlaceholder(this.x + 8, this.y + 8, this.label);
    }
}
