package kora.ui;

/**
 * Sizes its child to integer percentages (0..100) of parent width and height.
 */
public class FractionallySizedBox extends UiWidget {
    public int widthPercent;
    public int heightPercent;
    public UiWidget child;

    public FractionallySizedBox(int widthPercent, int heightPercent, UiWidget child) {
        this.widthPercent = clampPct(widthPercent);
        this.heightPercent = clampPct(heightPercent);
        this.child = child;
    }

    private static int clampPct(int v) {
        if (v < 0) return 0;
        if (v > 100) return 100;
        return v;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child == null) return;
        int cw = (this.width * this.widthPercent) / 100;
        int ch = (this.height * this.heightPercent) / 100;
        this.child.setBounds(this.x, this.y, cw, ch);
        this.child.render(canvas);
    }
}
