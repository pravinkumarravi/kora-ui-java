package kora.ui;

/**
 * Input event carrying pointer or D-pad/key metadata without JDK collections.
 */
public final class UiEvent {
    public static final int POINTER_DOWN = 1;
    public static final int POINTER_UP = 2;
    public static final int POINTER_MOVE = 3;
    public static final int KEY_DOWN = 4;
    public static final int KEY_UP = 5;

    public static final int KEY_TAB = 9;
    public static final int KEY_UP_ARROW = 19;
    public static final int KEY_DOWN_ARROW = 20;
    public static final int KEY_LEFT_ARROW = 21;
    public static final int KEY_RIGHT_ARROW = 22;
    public static final int KEY_ENTER = 66;

    public int type;
    public int x;
    public int y;
    public int keyCode;

    public UiEvent(int type, int x, int y, int keyCode) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.keyCode = keyCode;
    }

    public static UiEvent pointerDown(int x, int y) {
        return new UiEvent(POINTER_DOWN, x, y, 0);
    }

    public static UiEvent pointerUp(int x, int y) {
        return new UiEvent(POINTER_UP, x, y, 0);
    }

    public static UiEvent pointerMove(int x, int y) {
        return new UiEvent(POINTER_MOVE, x, y, 0);
    }

    public static UiEvent keyDown(int keyCode) {
        return new UiEvent(KEY_DOWN, 0, 0, keyCode);
    }

    public static UiEvent keyUp(int keyCode) {
        return new UiEvent(KEY_UP, 0, 0, keyCode);
    }

    public boolean isPointer() {
        return this.type == POINTER_DOWN || this.type == POINTER_UP || this.type == POINTER_MOVE;
    }

    public boolean isKey() {
        return this.type == KEY_DOWN || this.type == KEY_UP;
    }
}
