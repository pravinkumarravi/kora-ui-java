package kora.ui;

/**
 * Single-line editable text input field.
 */
public class TextField extends UiWidget {
    public String text;
    public String placeholder;
    public boolean focused;

    public TextField(String text, String placeholder) {
        this.text = text;
        this.placeholder = placeholder;
        this.focused = false;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null) return;
        canvas.setColor(Color.SURFACE);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        int border = this.focused ? Color.ACCENT : Color.MUTED;
        canvas.setColor(border);
        canvas.strokeRect(this.x, this.y, this.width, this.height);
        String shown = (this.text != null && !this.text.isEmpty()) ? this.text : this.placeholder;
        int color = (this.text != null && !this.text.isEmpty()) ? Color.WHITE : Color.MUTED;
        canvas.setColor(color);
        canvas.drawTextPlaceholder(this.x + 6, this.y + 6, shown);
    }
}
