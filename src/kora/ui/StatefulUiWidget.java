package kora.ui;

/**
 * Base class for stateful widgets that rebuild/repaint only when dirty.
 * Call {@link #setState()} or {@link #markDirty()} to schedule a rebuild.
 */
public abstract class StatefulUiWidget extends UiWidget {
    public boolean dirty;
    public int buildCount;

    public StatefulUiWidget() {
        this.dirty = true;
        this.buildCount = 0;
    }

    public void setState() {
        this.dirty = true;
    }

    public void markDirty() {
        this.dirty = true;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public int getBuildCount() {
        return this.buildCount;
    }

    public abstract UiWidget build();

    @Override
    public void render(UiCanvas canvas) {
        if (!this.dirty) {
            return;
        }
        UiWidget built = this.build();
        if (built != null) {
            built.setBounds(this.x, this.y, this.width, this.height);
            built.render(canvas);
        }
        this.buildCount = this.buildCount + 1;
        this.dirty = false;
    }
}
