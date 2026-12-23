package kora.ui;

/**
 * Vertically stacked list of items with fixed item height.
 */
public class ListView extends UiWidget {
    public UiWidget[] items;
    public int itemHeight;
    public int gap;

    public ListView(UiWidget[] items, int itemHeight, int gap) {
        this.items = items;
        this.itemHeight = itemHeight < 8 ? 8 : itemHeight;
        this.gap = gap < 0 ? 0 : gap;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null || this.items == null) return;
        int cy = this.y;
        int i = 0;
        while (i < this.items.length) {
            UiWidget item = this.items[i];
            if (item != null && cy < this.y + this.height) {
                item.setBounds(this.x, cy, this.width, this.itemHeight);
                item.render(canvas);
            }
            cy = cy + this.itemHeight + this.gap;
            i = i + 1;
        }
    }
}
