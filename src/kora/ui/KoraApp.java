package kora.ui;

/**
 * Root application container holding theme, viewport size, and root widget.
 */
public class KoraApp {
    public String title;
    public ThemeData theme;
    public UiWidget home;
    public int width;
    public int height;

    public KoraApp(String title, UiWidget home, int width, int height) {
        this.title = title;
        this.theme = new ThemeData();
        this.home = home;
        this.width = width;
        this.height = height;
    }

    public void renderFrame(UiCanvas canvas) {
        BoxConstraints c = new BoxConstraints(0, 0, this.width, this.height);
        this.home.setBounds(0, 0, this.width, this.height);
        this.home.layout(c);
        this.home.render(canvas);
    }
}
