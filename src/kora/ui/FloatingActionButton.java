package kora.ui;

/**
 * Elevated floating action button (square/badge style for rasterizer parity).
 */
public class FloatingActionButton extends UiWidget {
    public int size;
    public int backgroundColor;
    public int iconColor;
    public ClickListener listener;
    public int widgetId;

    public FloatingActionButton(int widgetId, int size, int backgroundColor, int iconColor) {
        this.widgetId = widgetId;
        this.size = size < 16 ? 16 : size;
        this.backgroundColor = backgroundColor;
        this.iconColor = iconColor;
        this.width = this.size;
        this.height = this.size;
    }

    public void setClickListener(ClickListener listener) {
        this.listener = listener;
    }

    public void click() {
        if (this.listener != null) {
            this.listener.onClick(this.widgetId);
        }
    }

    @Override
    public void render(UiCanvas canvas) {
        canvas.setColor(this.backgroundColor);
        canvas.fillRect(this.x, this.y, this.size, this.size);
        canvas.setColor(this.iconColor);
        int mid = this.size / 2;
        canvas.fillRect(this.x + mid - 2, this.y + 6, 4, this.size - 12);
        canvas.fillRect(this.x + 6, this.y + mid - 2, this.size - 12, 4);
    }
}
