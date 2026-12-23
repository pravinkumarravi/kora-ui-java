package kora.ui;

/**
 * Simple fixed-depth navigation stack for switching screens.
 */
public final class AppNavigator {
    private UiWidget[] stack;
    private int depth;
    private int capacity;

    public AppNavigator(int capacity) {
        this.capacity = capacity < 1 ? 1 : capacity;
        this.stack = new UiWidget[this.capacity];
        this.depth = 0;
    }

    public boolean push(UiWidget screen) {
        if (screen == null || this.depth >= this.capacity) {
            return false;
        }
        this.stack[this.depth] = screen;
        this.depth = this.depth + 1;
        return true;
    }

    public UiWidget pop() {
        if (this.depth <= 1) {
            return this.current();
        }
        this.depth = this.depth - 1;
        UiWidget popped = this.stack[this.depth];
        this.stack[this.depth] = null;
        return popped;
    }

    public UiWidget current() {
        if (this.depth <= 0) {
            return null;
        }
        return this.stack[this.depth - 1];
    }

    public int getDepth() {
        return this.depth;
    }
}
