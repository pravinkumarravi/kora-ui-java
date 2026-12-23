package kora.ui;

/**
 * Generalized horizontal (axis=0) or vertical (axis=1) flex container.
 */
public class Flex extends UiWidget {
    public static final int AXIS_HORIZONTAL = 0;
    public static final int AXIS_VERTICAL = 1;

    public int axis;
    public UiWidget first;
    public UiWidget second;
    public int gap;

    public Flex(int axis, UiWidget first, UiWidget second, int gap) {
        this.axis = axis;
        this.first = first;
        this.second = second;
        this.gap = gap < 0 ? 0 : gap;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.axis == AXIS_HORIZONTAL) {
            Row r = new Row(this.first, this.second, this.gap);
            r.setBounds(this.x, this.y, this.width, this.height);
            r.render(canvas);
        } else {
            Column c = new Column(this.first, this.second, this.gap);
            c.setBounds(this.x, this.y, this.width, this.height);
            c.render(canvas);
        }
    }
}
