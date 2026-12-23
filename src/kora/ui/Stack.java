package kora.ui;

/**
 * Overlapping z-order layout container.
 */
public class Stack extends UiWidget {
    public UiWidget back;
    public UiWidget front;

    public Stack(UiWidget back, UiWidget front) {
        this.back = back;
        this.front = front;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.back != null) {
            this.back.setBounds(this.x, this.y, this.width, this.height);
            this.back.render(canvas);
        }
        if (this.front != null) {
            this.front.setBounds(this.x, this.y, this.width, this.height);
            this.front.render(canvas);
        }
    }
}
