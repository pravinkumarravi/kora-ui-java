package kora.ui;

/**
 * Horizontal range slider (0..100).
 */
public class Slider extends UiWidget {
    public int value;
    public int min;
    public int max;
    public int activeColor;

    public Slider(int value, int min, int max, int activeColor) {
        this.min = min;
        this.max = max > min ? max : min + 1;
        this.value = clamp(value, this.min, this.max);
        this.activeColor = activeColor;
    }

    private static int clamp(int v, int lo, int hi) {
        if (v < lo) return lo;
        if (v > hi) return hi;
        return v;
    }

    public void setValue(int v) {
        this.value = clamp(v, this.min, this.max);
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || this.width <= 0) return;
        int trackY = this.y + this.height / 2 - 2;
        canvas.setColor(Color.MUTED);
        canvas.fillRect(this.x, trackY, this.width, 4);
        int span = this.max - this.min;
        int fillW = ((this.value - this.min) * this.width) / span;
        canvas.setColor(this.activeColor);
        canvas.fillRect(this.x, trackY, fillW, 4);
        canvas.setColor(Color.WHITE);
        canvas.fillRect(this.x + fillW - 4, trackY - 4, 8, 12);
    }
}
