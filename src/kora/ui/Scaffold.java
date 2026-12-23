package kora.ui;

/**
 * Page-level layout scaffold combining AppBar, body, and SnackBar.
 */
public class Scaffold extends UiWidget {
    public int backgroundColor;
    public AppBar appBar;
    public UiWidget body;
    public SnackBar snackBar;

    public Scaffold(int backgroundColor, AppBar appBar, UiWidget body, SnackBar snackBar) {
        this.backgroundColor = backgroundColor;
        this.appBar = appBar;
        this.body = body;
        this.snackBar = snackBar;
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
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.width, this.height);

        int barH = this.appBar.barHeight;
        this.appBar.setBounds(this.x, this.y, this.width, barH);
        this.appBar.render(canvas);

        int bottomOffset = 0;
        if (this.snackBar.visible) {
            int sbH = 28;
            this.snackBar.setBounds(this.x + 8, this.y + this.height - sbH - 4, this.width - 16, sbH);
            this.snackBar.render(canvas);
            bottomOffset = sbH + 8;
        }

        int bodyH = this.height - barH - bottomOffset - 16;
        if (bodyH < 0) bodyH = 0;
        this.body.setBounds(this.x + 8, this.y + barH + 8, this.width - 16, bodyH);
        this.body.render(canvas);
    }
}
