package kora.ui;

/**
 * Base class for all Flutter/Compose-style widgets in KoraUI.
 * Uses pure Java instance methods compatible with kbc register lowering.
 */
public abstract class UiWidget {
    public int x;
    public int y;
    public int width;
    public int height;

    public void layout(BoxConstraints constraints) {
        this.width = constraints.maxWidth;
        this.height = constraints.maxHeight;
    }

    public void render(UiCanvas canvas) {
        // Subclasses draw into canvas.
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}
