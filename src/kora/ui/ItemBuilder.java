package kora.ui;

/**
 * Named builder interface for ListView/GridView items (no lambdas/invokedynamic).
 */
public interface ItemBuilder {
    UiWidget buildItem(int index);
}
