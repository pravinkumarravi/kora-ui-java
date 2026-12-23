package kora.ui;

/**
 * Modal dialog overlay box with title and body.
 */
public class Dialog extends UiWidget {
    public String title;
    public UiWidget content;
    public boolean visible;

    public Dialog(String title, UiWidget content, boolean visible) {
        this.title = title;
        this.content = content;
        this.visible = visible;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || !this.visible) return;
        canvas.setColor(Color.SURFACE);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        canvas.setColor(Color.ACCENT);
        canvas.strokeRect(this.x, this.y, this.width, this.height);
        canvas.setColor(Color.WHITE);
        canvas.drawTextPlaceholder(this.x + 10, this.y + 8, this.title);
        if (this.content != null) {
            int ch = this.height - 32;
            if (ch < 0) ch = 0;
            this.content.setBounds(this.x + 10, this.y + 26, this.width - 20, ch);
            this.content.render(canvas);
        }
    }
}
