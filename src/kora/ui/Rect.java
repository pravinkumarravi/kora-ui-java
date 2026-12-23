package kora.ui;

/**
 * Integer rectangle with bounds-safe helpers.
 */
public final class Rect {
    public int x;
    public int y;
    public int width;
    public int height;

    public Rect(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width < 0 ? 0 : width;
        this.height = height < 0 ? 0 : height;
    }

    public int right() {
        return this.x + this.width;
    }

    public int bottom() {
        return this.y + this.height;
    }

    public boolean contains(int px, int py) {
        return px >= this.x && px < this.right() && py >= this.y && py < this.bottom();
    }

    public Rect intersect(Rect other) {
        int nx = this.x > other.x ? this.x : other.x;
        int ny = this.y > other.y ? this.y : other.y;
        int nr = this.right() < other.right() ? this.right() : other.right();
        int nb = this.bottom() < other.bottom() ? this.bottom() : other.bottom();
        int nw = nr > nx ? nr - nx : 0;
        int nh = nb > ny ? nb - ny : 0;
        return new Rect(nx, ny, nw, nh);
    }
}
