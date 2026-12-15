package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bj5 extends ku1 {
    public static final d95 c = new d95(7);
    public fj5 a;
    public aj5 b;

    @Override // defpackage.ku1
    public final boolean canCoalesce() {
        return false;
    }

    @Override // defpackage.ku1
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // defpackage.ku1
    public final WritableMap getEventData() {
        aj5 aj5Var = this.b;
        if (aj5Var == null) {
            t73.J("eventData");
            throw null;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", aj5Var.a);
        writableMapCreateMap.putDouble("y", aj5Var.b);
        writableMapCreateMap.putDouble("absoluteX", aj5Var.c);
        writableMapCreateMap.putDouble("absoluteY", aj5Var.d);
        writableMapCreateMap.putInt("numberOfPointers", aj5Var.e);
        writableMapCreateMap.putInt("pointerType", aj5Var.f);
        writableMapCreateMap.putBoolean("pointerInside", aj5Var.g);
        return writableMapCreateMap;
    }

    @Override // defpackage.ku1
    public final String getEventName() {
        fj5 fj5Var = this.a;
        if (fj5Var == null) {
            t73.J("type");
            throw null;
        }
        switch (fj5Var.ordinal()) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return "onButtonPress";
            case 1:
                return "onButtonPressIn";
            case 2:
                return "onButtonPressOut";
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return "onButtonLongPress";
            case 4:
                return "onButtonHoverIn";
            case 5:
                return "onButtonHoverOut";
            case 6:
                return "onButtonInteractionFinished";
            default:
                c82.b();
                return null;
        }
    }

    @Override // defpackage.ku1
    public final void onDispose() {
        c.c(this);
    }
}
