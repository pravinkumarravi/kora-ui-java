package kora.ui;

/**
 * Top application bar widget.
 */
public class AppBar extends UiWidget {
    public String title;
    public int backgroundColor;
    public int titleColor;
    public int barHeight;

    public AppBar(String title, int backgroundColor, int titleColor) {
        this.title = title;
        this.backgroundColor = backgroundColor;
        this.titleColor = titleColor;
        this.barHeight = 32;
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void render(UiCanvas canvas) {
        int h = this.barHeight;
        if (this.height >= 1) {
            h = this.height;
        }
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.width, h);
        canvas.setColor(this.titleColor);
        canvas.drawTextPlaceholder(this.x + 10, this.y + 10, this.title);
    }
}
