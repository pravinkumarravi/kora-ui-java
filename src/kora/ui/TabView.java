package kora.ui;

/**
 * Container showing the currently selected tab page widget.
 */
public class TabView extends UiWidget {
    public UiWidget[] pages;
    public int selectedIndex;

    public TabView(UiWidget[] pages, int selectedIndex) {
        this.pages = pages;
        this.selectedIndex = selectedIndex;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.pages == null || this.pages.length == 0) return;
        int idx = this.selectedIndex;
        if (idx < 0) idx = 0;
        if (idx >= this.pages.length) idx = this.pages.length - 1;
        UiWidget page = this.pages[idx];
        if (page != null) {
            page.setBounds(this.x, this.y, this.width, this.height);
            page.render(canvas);
        }
    }
}
