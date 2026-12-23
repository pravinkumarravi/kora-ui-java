package kora.ui;

/**
 * Tracks the currently focused widgetId and supports D-pad / tab traversal
 * over a bounded circular range of focusable IDs.
 */
public final class FocusManager {
    private int focusedId;
    private int minId;
    private int maxId;

    public FocusManager(int minId, int maxId) {
        this.minId = minId;
        if (maxId < minId) {
            this.maxId = minId;
        } else {
            this.maxId = maxId;
        }
        this.focusedId = minId;
    }

    public int getFocusedId() {
        return this.focusedId;
    }

    public void setFocusedId(int id) {
        if (id < this.minId) {
            this.focusedId = this.minId;
        } else if (id > this.maxId) {
            this.focusedId = this.maxId;
        } else {
            this.focusedId = id;
        }
    }

    public void moveNext() {
        int next = this.focusedId + 1;
        if (next > this.maxId) {
            next = this.minId;
        }
        this.focusedId = next;
    }

    public void movePrev() {
        int prev = this.focusedId - 1;
        if (prev < this.minId) {
            prev = this.maxId;
        }
        this.focusedId = prev;
    }

    public boolean handleKey(int keyCode) {
        if (keyCode == UiEvent.KEY_TAB || keyCode == UiEvent.KEY_DOWN_ARROW || keyCode == UiEvent.KEY_RIGHT_ARROW) {
            this.moveNext();
            return true;
        }
        if (keyCode == UiEvent.KEY_UP_ARROW || keyCode == UiEvent.KEY_LEFT_ARROW) {
            this.movePrev();
            return true;
        }
        return false;
    }
}
