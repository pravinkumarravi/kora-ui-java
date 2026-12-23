package kora.ui;

/**
 * Uniform multi-column grid layout.
 */
public class GridView extends UiWidget {
    public UiWidget[] items;
    public int columns;
    public int cellHeight;
    public int gap;

    public GridView(UiWidget[] items, int columns, int cellHeight, int gap) {
        this.items = items;
        this.columns = columns < 1 ? 1 : columns;
        this.cellHeight = cellHeight < 8 ? 8 : cellHeight;
        this.gap = gap < 0 ? 0 : gap;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || this.items == null) return;
        int totalGap = (this.columns - 1) * this.gap;
        int availW = this.width > totalGap ? this.width - totalGap : 0;
        int cellW = availW / this.columns;
        int i = 0;
        while (i < this.items.length) {
            UiWidget item = this.items[i];
            if (item != null) {
                int col = i % this.columns;
                int row = i / this.columns;
                int cx = this.x + col * (cellW + this.gap);
                int cy = this.y + row * (this.cellHeight + this.gap);
                item.setBounds(cx, cy, cellW, this.cellHeight);
                item.render(canvas);
            }
            i = i + 1;
        }
    }
}
