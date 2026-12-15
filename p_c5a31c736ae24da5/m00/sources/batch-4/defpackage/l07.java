package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l07 implements Runnable {
    public final int A;
    public final sb5 x;
    public final cz6 y;
    public final boolean z;

    public l07(sb5 sb5Var, cz6 cz6Var, boolean z, int i) {
        sb5Var.getClass();
        cz6Var.getClass();
        this.x = sb5Var;
        this.y = cz6Var;
        this.z = z;
        this.A = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        h68 h68VarB;
        boolean z = this.z;
        sb5 sb5Var = this.x;
        cz6 cz6Var = this.y;
        if (z) {
            int i = this.A;
            sb5Var.getClass();
            String str = cz6Var.a.a;
            synchronized (sb5Var.k) {
                h68VarB = sb5Var.b(str);
            }
            zD = sb5.d(str, h68VarB, i);
        } else {
            int i2 = this.A;
            sb5Var.getClass();
            String str2 = cz6Var.a.a;
            synchronized (sb5Var.k) {
                try {
                    if (sb5Var.f.get(str2) != null) {
                        fa2.m().a(sb5.l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                        zD = false;
                    } else {
                        Set set = (Set) sb5Var.h.get(str2);
                        if (set == null || !set.contains(cz6Var)) {
                            zD = false;
                        } else {
                            zD = sb5.d(str2, sb5Var.b(str2), i2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        fa2.m().a(fa2.r("StopWorkRunnable"), "StopWorkRunnable for " + this.y.a.a + "; Processor.stopWork = " + zD);
    }
}
