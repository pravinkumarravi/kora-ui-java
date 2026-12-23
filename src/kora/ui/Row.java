package kora.ui;

/**
 * Horizontal linear layout container.
 */
public class Row extends UiWidget {
    public UiWidget first;
    public UiWidget second;
    public int gap;

    public Row(UiWidget first, UiWidget second, int gap) {
        this.first = first;
        this.second = second;
        if (gap < 0) {
            this.gap = 0;
        } else {
            this.gap = gap;
        }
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
        int availW = 0;
        if (this.width > this.gap) {
            availW = this.width - this.gap;
        }
        int slotW = availW / 2;
        this.first.setBounds(this.x, this.y, slotW, this.height);
        this.first.render(canvas);
        this.second.setBounds(this.x + slotW + this.gap, this.y, slotW, this.height);
        this.second.render(canvas);
    }
}
