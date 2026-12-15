package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zf4 extends mr7 {
    public final pj4 h;
    public final int i;
    public final double j;

    public zf4(ReadableMap readableMap, pj4 pj4Var) {
        super(null);
        this.h = pj4Var;
        this.i = readableMap.getInt("input");
        this.j = readableMap.getDouble("modulus");
    }

    public final String c() {
        int i = ((rb) this).d;
        String strC = super.c();
        StringBuilder sbN = dr0.n(i, "NativeAnimatedNodesManager[", this.i, "] inputNode: ", " modulus: ");
        sbN.append(this.j);
        sbN.append(" super: ");
        sbN.append(strC);
        return sbN.toString();
    }

    public final void d() {
        rb rbVarI = this.h.i(this.i);
        if (!(rbVarI instanceof mr7)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double dF = ((mr7) rbVarI).f();
        double d = this.j;
        ((mr7) this).e = ((dF % d) + d) % d;
    }
}
