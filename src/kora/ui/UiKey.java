package kora.ui;

/**
 * Stable integer key identifying a widget across rebuilds and focus traversal.
 */
public final class UiKey {
    public int id;

    public UiKey(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public boolean matches(UiKey other) {
        if (other == null) {
            return false;
        }
        return this.id == other.id;
    }
}
