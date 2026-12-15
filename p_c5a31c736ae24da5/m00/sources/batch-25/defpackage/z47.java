package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z47 implements Lazy, Serializable {
    public pj2 x;
    public volatile Object y;
    public final Object z;

    public z47(pj2 pj2Var) {
        pj2Var.getClass();
        this.x = pj2Var;
        this.y = so4.K;
        this.z = this;
    }

    public final boolean b() {
        return this.y != so4.K;
    }

    public final Object getValue() {
        Object objInvoke;
        Object obj = this.y;
        so4 so4Var = so4.K;
        if (obj != so4Var) {
            return obj;
        }
        synchronized (this.z) {
            objInvoke = this.y;
            if (objInvoke == so4Var) {
                pj2 pj2Var = this.x;
                pj2Var.getClass();
                objInvoke = pj2Var.invoke();
                this.y = objInvoke;
                this.x = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
