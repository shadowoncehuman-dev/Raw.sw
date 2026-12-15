package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class um7 implements Lazy, Serializable {
    public pj2 x;
    public Object y;

    public final boolean b() {
        return this.y != so4.K;
    }

    public final Object getValue() {
        if (this.y == so4.K) {
            pj2 pj2Var = this.x;
            pj2Var.getClass();
            this.y = pj2Var.invoke();
            this.x = null;
        }
        return this.y;
    }

    public final String toString() {
        return b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
