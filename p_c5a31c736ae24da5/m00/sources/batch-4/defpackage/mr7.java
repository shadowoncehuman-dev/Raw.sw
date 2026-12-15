package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class mr7 extends rb {
    public double e;
    public double f;
    public aj4 g;

    public mr7(ReadableMap readableMap) {
        this.e = readableMap != null ? readableMap.getDouble("value") : Double.NaN;
        this.f = readableMap != null ? readableMap.getDouble("offset") : 0.0d;
    }

    public String c() {
        return "ValueAnimatedNode[" + ((rb) this).d + "]: value: " + this.e + " offset: " + this.f;
    }

    public Object e() {
        return null;
    }

    public final double f() {
        if (Double.isNaN(this.f + this.e)) {
            d();
        }
        return this.f + this.e;
    }
}
