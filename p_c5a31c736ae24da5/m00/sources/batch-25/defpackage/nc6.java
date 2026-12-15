package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nc6 implements Lazy, Serializable {
    public static final AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(nc6.class, Object.class, "y");
    public volatile pj2 x;
    public volatile Object y;

    public final boolean b() {
        return this.y != so4.K;
    }

    public final Object getValue() {
        Object obj = this.y;
        so4 so4Var = so4.K;
        if (obj != so4Var) {
            return obj;
        }
        pj2 pj2Var = this.x;
        if (pj2Var != null) {
            Object objInvoke = pj2Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, so4Var, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != so4Var) {
                }
            }
            this.x = null;
            return objInvoke;
        }
        return this.y;
    }

    public final String toString() {
        return b() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
