package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oh1 extends mr7 {
    public final pj4 h;
    public final int i;
    public final double j;
    public final double k;
    public double l;

    public oh1(ReadableMap readableMap, pj4 pj4Var) {
        super(null);
        this.h = pj4Var;
        this.i = readableMap.getInt("input");
        this.j = readableMap.getDouble("min");
        this.k = readableMap.getDouble("max");
        ((mr7) this).e = this.l;
    }

    public final String c() {
        int i = ((rb) this).d;
        double d = this.l;
        String strC = super.c();
        StringBuilder sbN = dr0.n(i, "DiffClampAnimatedNode[", this.i, "]: InputNodeTag: ", " min: ");
        sbN.append(this.j);
        sbN.append(" max: ");
        sbN.append(this.k);
        sbN.append(" lastValue: ");
        sbN.append(d);
        sbN.append(" super: ");
        sbN.append(strC);
        return sbN.toString();
    }

    public final void d() {
        rb rbVarI = this.h.i(this.i);
        if (rbVarI == null || !(rbVarI instanceof mr7)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.DiffClamp node");
        }
        double dF = ((mr7) rbVarI).f();
        double d = dF - this.l;
        this.l = dF;
        ((mr7) this).e = Math.min(Math.max(((mr7) this).e + d, this.j), this.k);
    }
}
