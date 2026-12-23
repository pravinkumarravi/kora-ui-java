package kora.ui;

/**
 * Boolean checkbox control.
 */
public class Checkbox extends UiWidget {
    public boolean checked;
    public int activeColor;

    public Checkbox(boolean checked, int activeColor) {
        this.checked = checked;
        this.activeColor = activeColor;
        this.width = 18;
        this.height = 18;
    }

    public void toggle() {
        this.checked = !this.checked;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null) return;
        int sz = this.width < this.height ? this.width : this.height;
        if (sz < 6) sz = 16;
        canvas.setColor(Color.WHITE);
        canvas.strokeRect(this.x, this.y, sz, sz);
        if (this.checked) {
            canvas.setColor(this.activeColor);
            canvas.fillRect(this.x + 3, this.y + 3, sz - 6, sz - 6);
        }
    }
}
