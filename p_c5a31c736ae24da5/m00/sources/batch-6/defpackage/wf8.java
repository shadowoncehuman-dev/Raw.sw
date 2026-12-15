package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wf8 {
    public static final Object f = new Object();
    public final String a;
    public final xc8 b;
    public final Object c;
    public final Object d = new Object();
    public volatile Object e = null;

    public /* synthetic */ wf8(String str, Object obj, xc8 xc8Var) {
        this.a = str;
        this.c = obj;
        this.b = xc8Var;
    }

    public final Object a(Object obj) {
        synchronized (this.d) {
        }
        if (obj != null) {
            return obj;
        }
        if (lq7.e == null) {
            return this.c;
        }
        synchronized (f) {
            try {
                if (xe4.i()) {
                    return this.e == null ? this.c : this.e;
                }
                try {
                    for (wf8 wf8Var : xf8.a) {
                        if (xe4.i()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objA = null;
                        try {
                            xc8 xc8Var = wf8Var.b;
                            if (xc8Var != null) {
                                objA = xc8Var.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f) {
                            wf8Var.e = objA;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                xc8 xc8Var2 = this.b;
                if (xc8Var2 != null) {
                    try {
                        return xc8Var2.a();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
