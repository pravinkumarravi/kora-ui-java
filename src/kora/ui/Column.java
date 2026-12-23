package kora.ui;

/**
 * Vertical linear layout container.
 */
public class Column extends UiWidget {
    public UiWidget first;
    public UiWidget second;
    public UiWidget third;
    public int gap;
    public int childCount;

    public Column(UiWidget first, UiWidget second, int gap) {
        this.first = first;
        this.second = second;
        if (gap < 0) {
            this.gap = 0;
        } else {
            this.gap = gap;
        }
        this.childCount = 2;
    }

    public Column(UiWidget first, UiWidget second, UiWidget third, int gap) {
        this.first = first;
        this.second = second;
        this.third = third;
        if (gap < 0) {
            this.gap = 0;
        } else {
            this.gap = gap;
        }
        this.childCount = 3;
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
        int totalGap = (this.childCount - 1) * this.gap;
        int availH = 0;
        if (this.height > totalGap) {
            availH = this.height - totalGap;
        }
        int slotH = availH / this.childCount;
        this.first.setBounds(this.x, this.y, this.width, slotH);
        this.first.render(canvas);
        this.second.setBounds(this.x, this.y + slotH + this.gap, this.width, slotH);
        this.second.render(canvas);
        if (this.childCount == 3) {
            this.third.setBounds(this.x, this.y + (slotH + this.gap) * 2, this.width, slotH);
            this.third.render(canvas);
        }
    }
}
