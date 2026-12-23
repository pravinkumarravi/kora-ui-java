package kora.ui;

/**
 * Horizontal tab strip with active indicator bar.
 */
public class TabBar extends UiWidget {
    public int tabCount;
    public int selectedIndex;
    public int backgroundColor;
    public int indicatorColor;

    public TabBar(int tabCount, int selectedIndex, int backgroundColor, int indicatorColor) {
        this.tabCount = tabCount < 1 ? 1 : tabCount;
        this.selectedIndex = selectedIndex < 0 ? 0 : selectedIndex;
        if (this.selectedIndex >= this.tabCount) {
            this.selectedIndex = this.tabCount - 1;
        }
        this.backgroundColor = backgroundColor;
        this.indicatorColor = indicatorColor;
    }

    @Override
    public void render(UiCanvas canvas) {
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        int tabW = this.width / this.tabCount;
        int ix = this.x + this.selectedIndex * tabW;
        canvas.setColor(this.indicatorColor);
        canvas.fillRect(ix, this.y + this.height - 3, tabW, 3);
    }
}
