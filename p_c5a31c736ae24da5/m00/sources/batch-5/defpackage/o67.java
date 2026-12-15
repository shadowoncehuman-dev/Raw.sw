package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o67 extends ku1 {
    public final String a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final f67 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o67(int i, int i2, String str, int i3, boolean z, boolean z2, f67 f67Var) {
        super(i, i2);
        str.getClass();
        this.a = str;
        this.b = i3;
        this.c = z;
        this.d = z2;
        this.e = f67Var;
    }

    public final boolean canCoalesce() {
        return false;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("selectedScreenKey", this.a);
        writableMapCreateMap.putInt("provenance", this.b);
        writableMapCreateMap.putBoolean("isRepeated", this.c);
        writableMapCreateMap.putBoolean("hasTriggeredSpecialEffect", this.d);
        writableMapCreateMap.putString("actionOrigin", this.e.toString());
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return "topTabSelected";
    }
}
