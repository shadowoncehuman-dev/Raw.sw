package defpackage;

import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class al1 implements Provider {
    public static final Object z = new Object();
    public volatile n12 x;
    public volatile Object y;

    public static Provider a(n12 n12Var) {
        if (n12Var instanceof al1) {
            return n12Var;
        }
        al1 al1Var = new al1();
        al1Var.y = z;
        al1Var.x = n12Var;
        return al1Var;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        Object obj;
        Object obj2 = this.y;
        Object obj3 = z;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.y;
                if (obj == obj3) {
                    obj = this.x.get();
                    Object obj4 = this.y;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.y = obj;
                    this.x = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
