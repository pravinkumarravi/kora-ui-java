package kora.ui;

/**
 * Bottom navigation bar with up to 3 tabs.
 */
public class BottomNavBar extends UiWidget {
    public int backgroundColor;
    public int activeColor;
    public int selectedIndex;
    public int tabCount;

    public BottomNavBar(int backgroundColor, int activeColor, int selectedIndex, int tabCount) {
        this.backgroundColor = backgroundColor;
        this.activeColor = activeColor;
        this.selectedIndex = selectedIndex;
        this.tabCount = tabCount < 1 ? 1 : tabCount;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (canvas == null) return;
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.width, this.height);
        int tabW = this.width / this.tabCount;
        int i = 0;
        while (i < this.tabCount) {
            int color = (i == this.selectedIndex) ? this.activeColor : Color.MUTED;
            int tx = this.x + i * tabW + tabW / 4;
            int ty = this.y + this.height / 3;
            canvas.setColor(color);
            canvas.fillRect(tx, ty, tabW / 2, this.height / 3);
            i = i + 1;
        }
    }
}
