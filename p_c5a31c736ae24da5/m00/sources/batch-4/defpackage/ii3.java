package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ii3 extends ku1 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii3(int i, int i2, q67 q67Var, t67 t67Var, s67 s67Var) {
        super(i, i2);
        q67Var.getClass();
        this.b = q67Var;
        this.c = t67Var;
        this.d = s67Var;
    }

    public final boolean canCoalesce() {
        switch (this.a) {
            case 0:
                return ((Short) this.d) != null;
            default:
                return false;
        }
    }

    public short getCoalescingKey() {
        switch (this.a) {
            case 0:
                Short sh = (Short) this.d;
                if (sh != null) {
                    return sh.shortValue();
                }
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    public final WritableMap getEventData() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                WritableMap writableMap = (WritableMap) obj;
                return writableMap == null ? Arguments.createMap() : writableMap;
            default:
                WritableMap writableMapCreateMap = Arguments.createMap();
                q67 q67Var = (q67) this.b;
                writableMapCreateMap.putString("selectedScreenKey", q67Var.a);
                writableMapCreateMap.putInt("provenance", q67Var.b);
                t67 t67Var = (t67) obj;
                writableMapCreateMap.putString("rejectedScreenKey", t67Var.a);
                writableMapCreateMap.putInt("rejectedBaseProvenance", t67Var.b);
                writableMapCreateMap.putString("rejectionReason", ((s67) this.d).toString());
                return writableMapCreateMap;
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return qj8.t((String) this.b);
            default:
                return "topTabSelectionRejected";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii3(int i, int i2, String str, WritableMap writableMap, Short sh) {
        super(i, i2);
        str.getClass();
        this.b = str;
        this.c = writableMap;
        this.d = sh;
    }
}
