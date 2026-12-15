package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e68 implements Runnable {
    public final f68 x;
    public final m58 y;

    public e68(f68 f68Var, m58 m58Var) {
        this.x = f68Var;
        this.y = m58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.x.d) {
            try {
                if (((e68) this.x.b.remove(this.y)) != null) {
                    yc1 yc1Var = (yc1) this.x.c.remove(this.y);
                    if (yc1Var != null) {
                        m58 m58Var = this.y;
                        fa2.m().a(yc1.L, "Exceeded time limits on execution for " + m58Var);
                        yc1Var.E.execute(new xc1(yc1Var, 0));
                    }
                } else {
                    fa2.m().a("WrkTimerRunnable", "Timer with " + this.y + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
