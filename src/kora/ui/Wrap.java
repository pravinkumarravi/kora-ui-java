package kora.ui;

/**
 * Wrapping layout that flows children horizontally across rows.
 */
public class Wrap extends UiWidget {
    public UiWidget[] children;
    public int spacing;
    public int runSpacing;

    public Wrap(UiWidget[] children, int spacing, int runSpacing) {
        this.children = children;
        this.spacing = spacing < 0 ? 0 : spacing;
        this.runSpacing = runSpacing < 0 ? 0 : runSpacing;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.children == null) {
            return;
        }
        int cx = this.x;
        int cy = this.y;
        int rowHeight = 0;
        for (int i = 0; i < this.children.length; i++) {
            UiWidget child = this.children[i];
            if (child == null) continue;
            int cw = child.width > 0 ? child.width : 48;
            int ch = child.height > 0 ? child.height : 24;
            if (cx + cw > this.x + this.width && cx > this.x) {
                cx = this.x;
                cy = cy + rowHeight + this.runSpacing;
                rowHeight = 0;
            }
            child.setBounds(cx, cy, cw, ch);
            child.render(canvas);
            cx = cx + cw + this.spacing;
            if (ch > rowHeight) rowHeight = ch;
        }
    }
}
