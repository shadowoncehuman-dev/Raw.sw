package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xt5 extends ku1 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt5(int i, int i2, String str, int i3, int i4, int i5) {
        super(i, i2);
        str.getClass();
        this.a = str;
        this.b = i3;
        this.c = i4;
        this.d = i5;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", this.a);
        writableMapCreateMap.putInt("eventCount", this.b);
        writableMapCreateMap.putInt("target", getViewTag());
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("start", this.c);
        writableMapCreateMap2.putInt("end", this.d);
        writableMapCreateMap.putMap("selection", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return "topChange";
    }
}
