package kora.ui;

/**
 * Paints background fill and border decoration around a child.
 */
public class DecoratedBox extends UiWidget {
    public int fillColor;
    public int borderColor;
    public UiWidget child;

    public DecoratedBox(int fillColor, int borderColor, UiWidget child) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null) return;
        if (this.fillColor >= 0) {
            canvas.setColor(this.fillColor);
            canvas.fillRect(this.x, this.y, this.width, this.height);
        }
        if (this.borderColor >= 0) {
            canvas.setColor(this.borderColor);
            canvas.strokeRect(this.x, this.y, this.width, this.height);
        }
        if (this.child != null) {
            this.child.setBounds(this.x, this.y, this.width, this.height);
            this.child.render(canvas);
        }
    }
}
