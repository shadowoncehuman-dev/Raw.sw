package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class fc8 {
    public static volatile nm5 d;
    public final nj8 a;
    public final e98 b;
    public volatile long c;

    public fc8(nj8 nj8Var) {
        lq7.l(nj8Var);
        this.a = nj8Var;
        this.b = new e98(this, 1, nj8Var);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            nj8 nj8Var = this.a;
            nj8Var.h0().getClass();
            this.c = System.currentTimeMillis();
            if (d().postDelayed(this.b, j)) {
                return;
            }
            nj8Var.q().D.c(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    public final void c() {
        this.c = 0L;
        d().removeCallbacks(this.b);
    }

    public final Handler d() {
        nm5 nm5Var;
        if (d != null) {
            return d;
        }
        synchronized (fc8.class) {
            try {
                if (d == null) {
                    d = new nm5(this.a.d0().getMainLooper(), 3);
                }
                nm5Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nm5Var;
    }
}
