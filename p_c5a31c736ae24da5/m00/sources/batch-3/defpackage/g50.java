package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g50 {
    public volatile Object a;
    public final Object b;
    public volatile f50 c = f50.x;
    public volatile String d = "";

    public g50(o77 o77Var) {
        this.a = o77Var;
        this.b = this.a;
    }

    public final synchronized Object a() {
        Object obj;
        obj = this.a;
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return obj;
    }

    public final synchronized Object b() {
        return this.a;
    }

    public final Object c(yo5 yo5Var) {
        boolean z;
        Object objA;
        Object objA2;
        synchronized (this) {
            f50 f50Var = this.c;
            f50 f50Var2 = f50.z;
            if (f50Var == f50Var2) {
                return a();
            }
            if (this.c == f50.A) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.d);
            }
            f50 f50Var3 = this.c;
            f50 f50Var4 = f50.y;
            boolean z2 = false;
            if (f50Var3 != f50Var4) {
                this.c = f50Var4;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    this.a = yo5Var.a();
                    synchronized (this) {
                        this.c = f50Var2;
                        notifyAll();
                        objA = a();
                    }
                    return objA;
                } catch (RuntimeException e) {
                    synchronized (this) {
                        this.c = f50.A;
                        this.d = String.valueOf(e.getMessage());
                        notifyAll();
                        a66.h("BridgelessAtomicRef: Failed to create object.", e);
                        return null;
                    }
                }
            }
            synchronized (this) {
                while (this.c == f50.y) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                if (this.c == f50.A) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.d);
                }
                objA2 = a();
            }
            return objA2;
        }
    }

    public final synchronized void d() {
        this.a = this.b;
        this.c = f50.x;
        this.d = "";
    }
}
