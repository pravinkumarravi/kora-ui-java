package kora.ui;

/**
 * Compact circular-style step progress indicator.
 */
public class CircularProgressIndicator extends UiWidget {
    public int percent;
    public int color;

    public CircularProgressIndicator(int percent, int color) {
        if (percent < 0) this.percent = 0;
        else if (percent > 100) this.percent = 100;
        else this.percent = percent;
        this.color = color;
        this.width = 24;
        this.height = 24;
    }

    @Override
    public void render(UiCanvas canvas) {
        int sz = this.width < this.height ? this.width : this.height;
        if (sz < 8) sz = 16;
        canvas.setColor(Color.MUTED);
        canvas.strokeRect(this.x, this.y, sz, sz);
        canvas.setColor(this.color);
        int barW = (sz * this.percent) / 100;
        canvas.fillRect(this.x, this.y + sz - 4, barW, 4);
    }
}
