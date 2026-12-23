package kora.ui;

/**
 * Toggle switch widget with track and thumb.
 */
public class Switch extends UiWidget {
    public boolean value;
    public int onColor;
    public int offColor;

    public Switch(boolean value, int onColor, int offColor) {
        this.value = value;
        this.onColor = onColor;
        this.offColor = offColor;
        this.width = 44;
        this.height = 22;
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void toggle() {
        this.value = !this.value;
    }

    @Override
    public void render(UiCanvas canvas) {
        int trackW = 44;
        int trackH = 22;
        if (this.width >= 1 && this.width < trackW) trackW = this.width;
        if (this.height >= 1 && this.height < trackH) trackH = this.height;
        int trackColor = this.offColor;
        if (this.value) {
            trackColor = this.onColor;
        }
        canvas.setColor(trackColor);
        canvas.fillRect(this.x, this.y, trackW, trackH);
        int thumbSz = trackH - 4;
        int thumbX = this.x + 2;
        if (this.value) {
            thumbX = this.x + trackW - thumbSz - 2;
        }
        canvas.setColor(Color.WHITE);
        canvas.fillRect(thumbX, this.y + 2, thumbSz, thumbSz);
    }
}
