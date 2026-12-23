import kora.ui.AppBar;
import kora.ui.Button;
import kora.ui.Color;
import kora.ui.Column;
import kora.ui.Divider;
import kora.ui.FocusManager;
import kora.ui.KoraApp;
import kora.ui.Row;
import kora.ui.Scaffold;
import kora.ui.SnackBar;
import kora.ui.Switch;
import kora.ui.UiCanvas;
import kora.ui.UiEvent;
import kora.ui.UiWidget;

/**
 * Compose/Flutter-style LauncherDemoApp running on KoraVM via kbc-cli + kora-emu.
 * Builds Scaffold -> AppBar + Column(Row(Button, Button), Divider, Switch) + SnackBar,
 * exercises UiEvent + FocusManager once, renders into a 320x240 RGBA8 UiCanvas,
 * and presents via KoraHost display calls.
 */
public final class LauncherDemoApp {
    private LauncherDemoApp() {}

    private static UiWidget buildBody() {
        Row actions = new Row(
            new Button("OK", Color.SUCCESS, Color.WHITE),
            new Button("BACK", Color.DANGER, Color.WHITE),
            8
        );
        return new Column(
            actions,
            new Divider(2, Color.ACCENT),
            new Switch(true, Color.ACCENT, Color.MUTED),
            8
        );
    }

    private static Scaffold buildRoot() {
        return new Scaffold(
            Color.NAVY,
            new AppBar("KoraUI", Color.PRIMARY, Color.WHITE),
            buildBody(),
            new SnackBar("READY", Color.SURFACE, Color.ACCENT, true)
        );
    }

    private static int exerciseInput() {
        FocusManager focus = new FocusManager(1, 3);
        UiEvent ev = UiEvent.keyDown(UiEvent.KEY_TAB);
        focus.handleKey(ev.keyCode);
        return focus.getFocusedId();
    }

    public static int renderFrame(UiCanvas canvas) {
        KoraApp app = new KoraApp("LauncherDemo", buildRoot(), 320, 240);
        app.renderFrame(canvas);
        return canvas.getDrawCalls();
    }

    public static int main() {
        KoraHost.log("LauncherDemoApp: init 320x240");

        UiCanvas canvas = new UiCanvas(320, 240);
        int calls = renderFrame(canvas);
        int focused = exerciseInput();

        KoraHost.displayCreateView(1);
        KoraHost.displayImportBuffer(1, 320, 240, 1280);
        KoraHost.displayPresent(10, 11);

        KoraHost.log("LauncherDemoApp: frame #1 presented");
        KoraHost.printInt(calls);
        KoraHost.printInt(focused);
        return 0;
    }
}
