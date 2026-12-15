package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dr2 extends ku1 {
    public final double a;

    public dr2(double d, int i, int i2) {
        super(i, i2);
        this.a = d;
    }

    public final short getCoalescingKey() {
        return (short) this.a;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("headerHeight", this.a);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return "topHeaderHeightChange";
    }
}
