package kora.ui;

/**
 * Slide-out side navigation drawer overlay.
 */
public class Drawer extends UiWidget {
    public boolean open;
    public int panelWidth;
    public int backgroundColor;
    public UiWidget child;

    public Drawer(boolean open, int panelWidth, int backgroundColor, UiWidget child) {
        this.open = open;
        this.panelWidth = panelWidth < 32 ? 32 : panelWidth;
        this.backgroundColor = backgroundColor;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (!this.open) return;
        int w = this.panelWidth > this.width ? this.width : this.panelWidth;
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, w, this.height);
        canvas.setColor(Color.ACCENT);
        canvas.strokeRect(this.x, this.y, w, this.height);
        if (this.child != null) {
            this.child.setBounds(this.x + 8, this.y + 8, w - 16, this.height - 16);
            this.child.render(canvas);
        }
    }
}
