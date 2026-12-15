package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k37 implements j37, Serializable {
    public transient Object A;
    public final transient Object x = new Object();
    public final j37 y;
    public volatile transient boolean z;

    public k37(j37 j37Var) {
        this.y = j37Var;
    }

    public final Object get() {
        if (!this.z) {
            synchronized (this.x) {
                try {
                    if (!this.z) {
                        Object obj = this.y.get();
                        this.A = obj;
                        this.z = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.A;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.z) {
            obj = "<supplier that returned " + this.A + ">";
        } else {
            obj = this.y;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
