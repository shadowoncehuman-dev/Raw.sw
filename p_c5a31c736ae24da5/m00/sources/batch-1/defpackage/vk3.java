package defpackage;

import android.view.KeyEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vk3 extends ku1 {
    public static final Lazy g;
    public static final Lazy h;
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    static {
        uk3 uk3Var = new uk3(0);
        fq3 fq3Var = fq3.y;
        g = ej2.A(fq3Var, uk3Var);
        h = ej2.A(fq3Var, new uk3(1));
    }

    public vk3(int i, KeyEvent keyEvent, int i2) {
        super(i, i2);
        this.a = keyEvent.getKeyCode();
        this.b = keyEvent.getUnicodeChar();
        this.c = keyEvent.isAltPressed();
        this.d = keyEvent.isCtrlPressed();
        this.e = keyEvent.isMetaPressed();
        this.f = keyEvent.isShiftPressed();
    }

    @Override // defpackage.ku1
    public final boolean canCoalesce() {
        return false;
    }

    @Override // defpackage.ku1
    public final int getEventCategory() {
        return 3;
    }

    @Override // defpackage.ku1
    public final WritableMap getEventData() {
        String strValueOf;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("target", getViewTag());
        int i = this.a;
        int i2 = this.b;
        if (i2 == 0 || Character.isISOControl(i2)) {
            strValueOf = (String) ((Map) h.getValue()).get(Integer.valueOf(i));
            if (strValueOf == null) {
                strValueOf = "Unidentified";
            }
        } else {
            strValueOf = String.valueOf((char) i2);
        }
        writableMapCreateMap.putString("key", strValueOf);
        String str = (String) ((Map) g.getValue()).get(Integer.valueOf(i));
        writableMapCreateMap.putString("code", str != null ? str : "Unidentified");
        writableMapCreateMap.putBoolean("altKey", this.c);
        writableMapCreateMap.putBoolean("ctrlKey", this.d);
        writableMapCreateMap.putBoolean("metaKey", this.e);
        writableMapCreateMap.putBoolean("shiftKey", this.f);
        writableMapCreateMap.putDouble("timestamp", getTimestampMs());
        return writableMapCreateMap;
    }
}
