package kora.ui;

/**
 * Software raster image widget backed by packed RGB pixels.
 */
public class ImageView extends UiWidget {
    public int[] pixels;
    public int imgWidth;
    public int imgHeight;

    public ImageView(int[] pixels, int imgWidth, int imgHeight) {
        this.pixels = pixels;
        this.imgWidth = imgWidth < 0 ? 0 : imgWidth;
        this.imgHeight = imgHeight < 0 ? 0 : imgHeight;
        this.width = this.imgWidth;
        this.height = this.imgHeight;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || this.pixels == null || this.imgWidth <= 0 || this.imgHeight <= 0) {
            return;
        }
        int py = 0;
        while (py < this.imgHeight && py < this.height) {
            int rowBase = py * this.imgWidth;
            int px = 0;
            while (px < this.imgWidth && px < this.width) {
                int idx = rowBase + px;
                if (idx >= 0 && idx < this.pixels.length) {
                    canvas.setPixel(this.x + px, this.y + py, this.pixels[idx]);
                }
                px = px + 1;
            }
            py = py + 1;
        }
    }
}
