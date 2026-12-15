package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d03 extends ku1 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public d03(int i, int i2, int i3, String str, String str2, int i4, int i5, int i6, int i7) {
        super(i, i2);
        this.a = i3;
        this.b = str;
        this.c = str2;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public final short getCoalescingKey() {
        return (short) this.a;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i = this.a;
        if (i == 1) {
            writableMapCreateMap.putString("error", this.b);
            return writableMapCreateMap;
        }
        if (i == 2) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("uri", this.c);
            writableMapCreateMap2.putDouble("width", this.d);
            writableMapCreateMap2.putDouble("height", this.e);
            writableMapCreateMap.putMap("source", writableMapCreateMap2);
            return writableMapCreateMap;
        }
        if (i != 5) {
            return writableMapCreateMap;
        }
        int i2 = this.f;
        writableMapCreateMap.putInt("loaded", i2);
        int i3 = this.g;
        writableMapCreateMap.putInt("total", i3);
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, ((double) i2) / ((double) i3));
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return oc8.n(this.a);
    }

    public /* synthetic */ d03(int i, int i2, int i3) {
        this(i, i2, i3, null, null, 0, 0, 0, 0);
    }
}
