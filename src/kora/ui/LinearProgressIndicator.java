package kora.ui;

/**
 * Horizontal linear progress bar (0..100).
 */
public class LinearProgressIndicator extends UiWidget {
    public int percent;
    public int trackColor;
    public int fillColor;

    public LinearProgressIndicator(int percent, int trackColor, int fillColor) {
        if (percent < 0) this.percent = 0;
        else if (percent > 100) this.percent = 100;
        else this.percent = percent;
        this.trackColor = trackColor;
        this.fillColor = fillColor;
    }

    @Override
    public void render(UiCanvas canvas) {
        int h = this.height >= 1 ? this.height : 6;
        canvas.setColor(this.trackColor);
        canvas.fillRect(this.x, this.y, this.width, h);
        int fillW = (this.width * this.percent) / 100;
        canvas.setColor(this.fillColor);
        canvas.fillRect(this.x, this.y, fillW, h);
    }
}
