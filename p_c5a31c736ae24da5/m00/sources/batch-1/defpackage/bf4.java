package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bf4 {
    public static final ArrayDeque b = new ArrayDeque(0);
    public Object a;

    public static bf4 a(Object obj) {
        bf4 bf4Var;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            bf4Var = (bf4) arrayDeque.poll();
        }
        if (bf4Var == null) {
            bf4Var = new bf4();
        }
        bf4Var.a = obj;
        return bf4Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bf4) && this.a.equals(((bf4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
