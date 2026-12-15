package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class to6 extends ku1 {
    public final int a;
    public final boolean b;

    public to6(int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.a = i3;
        this.b = z;
    }

    public final short getCoalescingKey() {
        return (short) 0;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("index", this.a);
        writableMapCreateMap.putBoolean("isStable", this.b);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return "topSheetDetentChanged";
    }
}
