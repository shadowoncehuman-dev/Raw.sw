package defpackage;

import android.os.Build;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public enum tq2 {
    /* JADX INFO: Fake field, exist only in values array */
    CONFIRM("confirm"),
    /* JADX INFO: Fake field, exist only in values array */
    REJECT("reject"),
    /* JADX INFO: Fake field, exist only in values array */
    GESTURE_START("gesture-start"),
    /* JADX INFO: Fake field, exist only in values array */
    GESTURE_END("gesture-end"),
    /* JADX INFO: Fake field, exist only in values array */
    TOGGLE_ON("toggle-on"),
    /* JADX INFO: Fake field, exist only in values array */
    TOGGLE_OFF("toggle-off"),
    /* JADX INFO: Fake field, exist only in values array */
    CLOCK_TICK("clock-tick"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTEXT_CLICK("context-click"),
    /* JADX INFO: Fake field, exist only in values array */
    DRAG_START("drag-start"),
    /* JADX INFO: Fake field, exist only in values array */
    KEYBOARD_TAP("keyboard-tap"),
    /* JADX INFO: Fake field, exist only in values array */
    KEYBOARD_PRESS("keyboard-press"),
    /* JADX INFO: Fake field, exist only in values array */
    KEYBOARD_RELEASE("keyboard-release"),
    /* JADX INFO: Fake field, exist only in values array */
    LONG_PRESS("long-press"),
    /* JADX INFO: Fake field, exist only in values array */
    VIRTUAL_KEY("virtual-key"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_HAPTICS("no-haptics"),
    /* JADX INFO: Fake field, exist only in values array */
    SEGMENT_TICK("segment-tick"),
    /* JADX INFO: Fake field, exist only in values array */
    SEGMENT_FREQUENT_TICK("segment-frequent-tick"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_HANDLE_MOVE("text-handle-move"),
    /* JADX INFO: Fake field, exist only in values array */
    VIRTUAL_KEY_RELEASE("virtual-key-release");

    private final String x;

    tq2(String str) {
        this.x = str;
    }

    public static int a(tq2 tq2Var) throws uq2 {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        switch (tq2Var.ordinal()) {
            case 0:
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
            case 2:
            case 3:
                i = 30;
                break;
            case 4:
            case 5:
            case 8:
            case 14:
            case 15:
            case 16:
                i = 34;
                break;
            case 6:
            case 7:
            case 9:
            case 12:
            case 13:
                i = 1;
                break;
            case 10:
            case 11:
            case 17:
            case 18:
                i = 27;
                break;
            default:
                c82.b();
                return 0;
        }
        if (i2 < i) {
            String str = tq2Var.x;
            str.getClass();
            throw new uq2("This device doesn't support the selected haptic type: ".concat(str), null);
        }
        switch (tq2Var.ordinal()) {
            case 0:
                return 16;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return 17;
            case 2:
                return 12;
            case 3:
                return 13;
            case 4:
                return 21;
            case 5:
                return 22;
            case 6:
                return 4;
            case 7:
                return 6;
            case 8:
                return 25;
            case 9:
            case 10:
                return 3;
            case 11:
                return 7;
            case 12:
                return 0;
            case 13:
                return 1;
            case 14:
                return -1;
            case 15:
                return 26;
            case 16:
                return 27;
            case 17:
                return 9;
            case 18:
                return 8;
            default:
                c82.b();
                return 0;
        }
    }
}
