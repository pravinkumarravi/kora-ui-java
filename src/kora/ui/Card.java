package kora.ui;

/**
 * Elevated surface card container.
 */
public class Card extends UiWidget {
    public int backgroundColor;
    public int borderColor;
    public int padding;
    public UiWidget child;

    public Card(int backgroundColor, int borderColor, int padding, UiWidget child) {
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
        this.padding = padding < 0 ? 0 : padding;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        Container c = new Container(this.backgroundColor, this.borderColor, this.padding, this.child);
        c.setBounds(this.x, this.y, this.width, this.height);
        c.render(canvas);
    }
}
