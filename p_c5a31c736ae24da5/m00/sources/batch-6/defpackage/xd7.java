package defpackage;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xd7 extends rb {
    public final pj4 e;
    public final JavaOnlyMap f;
    public final int g;
    public final int h;
    public final int i;

    public xd7(ReadableMap readableMap, pj4 pj4Var) {
        this.e = pj4Var;
        this.f = JavaOnlyMap.Companion.deepClone(readableMap.getMap("animationConfig"));
        this.g = readableMap.getInt("animationId");
        this.h = readableMap.getInt("toValue");
        this.i = readableMap.getInt("value");
    }

    public final String c() {
        StringBuilder sbN = dr0.n(((rb) this).d, "TrackingAnimatedNode[", this.g, "]: animationID: ", " toValueNode: ");
        dr0.r(sbN, this.h, " valueNode: ", this.i, " animationConfig: ");
        sbN.append(this.f);
        return sbN.toString();
    }

    public final void d() {
        int i = this.h;
        pj4 pj4Var = this.e;
        rb rbVarI = pj4Var.i(i);
        mr7 mr7Var = rbVarI instanceof mr7 ? (mr7) rbVarI : null;
        int i2 = this.i;
        JavaOnlyMap javaOnlyMap = this.f;
        if (mr7Var != null) {
            javaOnlyMap.putDouble("toValue", mr7Var.f());
        } else {
            rb rbVarI2 = pj4Var.i(i2);
            mr7 mr7Var2 = rbVarI2 instanceof mr7 ? (mr7) rbVarI2 : null;
            if (mr7Var2 == null) {
                return;
            } else {
                javaOnlyMap.putDouble("toValue", mr7Var2.f());
            }
        }
        pj4Var.p(this.g, javaOnlyMap, null, i2);
    }
}
