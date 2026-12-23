package kora.ui;

/**
 * Empty flexible space widget for Row/Column layouts.
 */
public class Spacer extends UiWidget {
    public int flex;

    public Spacer(int flex) {
        if (flex < 1) {
            this.flex = 1;
        } else {
            this.flex = flex;
        }
    }

    @Override
    public void render(UiCanvas canvas) {
        // Intentionally renders nothing.
    }
}
