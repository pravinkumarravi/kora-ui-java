package kora.ui;

/**
 * Marks a child to expand along a Flex/Row/Column main axis with a weight.
 */
public class Expanded extends UiWidget {
    public int flex;
    public UiWidget child;

    public Expanded(int flex, UiWidget child) {
        this.flex = flex < 1 ? 1 : flex;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child != null) {
            this.child.setBounds(this.x, this.y, this.width, this.height);
            this.child.render(canvas);
        }
    }
}
