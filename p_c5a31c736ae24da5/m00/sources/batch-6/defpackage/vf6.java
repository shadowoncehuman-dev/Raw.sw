package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vf6 extends ku1 {
    public final float a;
    public final boolean b;
    public final boolean c;
    public final short d;

    public vf6(int i, int i2, float f, boolean z, boolean z2, short s) {
        super(i, i2);
        this.a = f;
        this.b = z;
        this.c = z2;
        this.d = s;
    }

    public final short getCoalescingKey() {
        return this.d;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("progress", this.a);
        writableMapCreateMap.putInt("closing", this.b ? 1 : 0);
        writableMapCreateMap.putInt("goingForward", this.c ? 1 : 0);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return "topTransitionProgress";
    }
}
