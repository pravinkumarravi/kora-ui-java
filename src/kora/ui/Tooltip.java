package kora.ui;

/**
 * Hover/focus tooltip wrapper rendering a small hint bar when active.
 */
public class Tooltip extends UiWidget {
    public String message;
    public boolean active;
    public UiWidget child;

    public Tooltip(String message, boolean active, UiWidget child) {
        this.message = message;
        this.active = active;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child != null) {
            this.child.setBounds(this.x, this.y, this.width, this.height);
            this.child.render(canvas);
        }
        if (this.active) {
            canvas.setColor(Color.SURFACE);
            canvas.fillRect(this.x, this.y + this.height + 2, this.width, 14);
            canvas.setColor(Color.WHITE);
            canvas.drawTextPlaceholder(this.x + 4, this.y + this.height + 4, this.message);
        }
    }
}
