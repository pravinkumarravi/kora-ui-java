package kora.ui;

/**
 * Box widget with optional background fill, border, padding, and child.
 */
public class Container extends UiWidget {
    public int backgroundColor;
    public int borderColor;
    public int padding;
    public UiWidget child;

    public Container(int backgroundColor, int padding, UiWidget child) {
        this.backgroundColor = backgroundColor;
        this.borderColor = -1;
        this.padding = padding < 0 ? 0 : padding;
        this.child = child;
    }

    public Container(int backgroundColor, int borderColor, int padding, UiWidget child) {
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
        this.padding = padding < 0 ? 0 : padding;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null) return;
        if (this.backgroundColor >= 0) {
            canvas.setColor(this.backgroundColor);
            canvas.fillRect(this.x, this.y, this.width, this.height);
        }
        if (this.borderColor >= 0) {
            canvas.setColor(this.borderColor);
            canvas.strokeRect(this.x, this.y, this.width, this.height);
        }
        if (this.child != null) {
            int cw = this.width - this.padding * 2;
            int ch = this.height - this.padding * 2;
            if (cw < 0) cw = 0;
            if (ch < 0) ch = 0;
            this.child.setBounds(this.x + this.padding, this.y + this.padding, cw, ch);
            this.child.render(canvas);
        }
    }
}
