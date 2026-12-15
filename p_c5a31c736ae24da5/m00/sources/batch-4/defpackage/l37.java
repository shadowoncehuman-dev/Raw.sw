package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l37 implements j37 {
    public static final x21 A = new x21(5);
    public final Object x = new Object();
    public volatile j37 y;
    public Object z;

    public l37(j37 j37Var) {
        this.y = j37Var;
    }

    public final Object get() {
        j37 j37Var = this.y;
        x21 x21Var = A;
        if (j37Var != x21Var) {
            synchronized (this.x) {
                try {
                    if (this.y != x21Var) {
                        Object obj = this.y.get();
                        this.z = obj;
                        this.y = x21Var;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.z;
    }

    public final String toString() {
        Object obj = this.y;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == A) {
            obj = "<supplier that returned " + this.z + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
