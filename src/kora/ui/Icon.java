package kora.ui;

/**
 * Simple vector-free icon placeholder widget identified by an integer code.
 */
public class Icon extends UiWidget {
    public int iconCode;
    public int color;
    public int size;

    public Icon(int iconCode, int color, int size) {
        this.iconCode = iconCode;
        this.color = color;
        this.size = size < 4 ? 4 : size;
        this.width = this.size;
        this.height = this.size;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null) return;
        int inset = this.size / 4;
        canvas.setColor(this.color);
        canvas.strokeRect(this.x, this.y, this.size, this.size);
        canvas.fillRect(this.x + inset, this.y + inset, this.size - inset * 2, this.size - inset * 2);
    }
}
