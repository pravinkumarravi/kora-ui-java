package kora.ui;

/**
 * Sizes its child to a given width/height ratio (ratioNum / ratioDen).
 */
public class AspectRatio extends UiWidget {
    public int ratioNum;
    public int ratioDen;
    public UiWidget child;

    public AspectRatio(int ratioNum, int ratioDen, UiWidget child) {
        this.ratioNum = ratioNum < 1 ? 1 : ratioNum;
        this.ratioDen = ratioDen < 1 ? 1 : ratioDen;
        this.child = child;
    }

    @Override
    public void render(UiCanvas canvas) {
        if (this.child == null) return;
        int targetH = (this.width * this.ratioDen) / this.ratioNum;
        int cw = this.width;
        int ch = targetH;
        if (ch > this.height) {
            ch = this.height;
            cw = (this.height * this.ratioNum) / this.ratioDen;
        }
        this.child.setBounds(this.x, this.y, cw, ch);
        this.child.render(canvas);
    }
}
