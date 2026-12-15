package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kn8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ wn8 z;

    public kn8(wn8 wn8Var, long j, int i) {
        this.x = i;
        switch (i) {
            case 1:
                this.y = j;
                Objects.requireNonNull(wn8Var);
                this.z = wn8Var;
                break;
            default:
                this.y = j;
                Objects.requireNonNull(wn8Var);
                this.z = wn8Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00af */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        wn8 wn8Var = this.z;
        switch (i) {
            case 0:
                x40 x40Var = wn8Var.D;
                wn8Var.f1();
                wn8Var.k1();
                ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                a20 a20Var = yg8Var.L;
                long j = this.y;
                a20Var.c(Long.valueOf(j), "Activity resumed, time");
                qb8 qb8Var = ni8Var.A;
                if (qb8Var.q1(null, xf8.U0)) {
                    if (qb8Var.u1() || wn8Var.B) {
                        ((wn8) x40Var.A).f1();
                        ((qn8) x40Var.z).c();
                        x40Var.x = j;
                        x40Var.y = j;
                    }
                } else if (qb8Var.u1()) {
                    ((wn8) x40Var.A).f1();
                    ((qn8) x40Var.z).c();
                    x40Var.x = j;
                    x40Var.y = j;
                } else {
                    ph8 ph8Var = ni8Var.B;
                    ni8.e(ph8Var);
                    if (ph8Var.Q.a()) {
                        ((wn8) x40Var.A).f1();
                        ((qn8) x40Var.z).c();
                        x40Var.x = j;
                        x40Var.y = j;
                    }
                }
                dz6 dz6Var = wn8Var.E;
                wn8 wn8Var2 = (wn8) dz6Var.y;
                wn8Var2.f1();
                ni8 ni8Var2 = (ni8) ((ko8) wn8Var2).y;
                on8 on8Var = (on8) dz6Var.x;
                if (on8Var != null) {
                    wn8Var2.A.removeCallbacks(on8Var);
                }
                ph8 ph8Var2 = ni8Var2.B;
                fl8 fl8Var = ni8Var2.J;
                ni8.e(ph8Var2);
                ph8Var2.Q.b(false);
                wn8Var2.f1();
                wn8Var2.B = false;
                if (ni8Var2.A.q1(null, xf8.T0)) {
                    ni8.f(fl8Var);
                    if (fl8Var.L) {
                        yg8 yg8Var2 = ni8Var2.C;
                        ni8.g(yg8Var2);
                        yg8Var2.L.b("Retrying trigger URI registration in foreground");
                        ni8.f(fl8Var);
                        fl8Var.F1();
                    }
                }
                u77 u77Var = wn8Var.C;
                wn8 wn8Var3 = (wn8) u77Var.x;
                wn8Var3.f1();
                ni8 ni8Var3 = (ni8) ((ko8) wn8Var3).y;
                if (ni8Var3.a()) {
                    ni8Var3.H.getClass();
                    u77Var.d(System.currentTimeMillis());
                    break;
                }
                break;
            default:
                wn8Var.f1();
                wn8Var.k1();
                ni8 ni8Var4 = (ni8) ((ko8) wn8Var).y;
                yg8 yg8Var3 = ni8Var4.C;
                ni8.g(yg8Var3);
                a20 a20Var2 = yg8Var3.L;
                long j2 = this.y;
                a20Var2.c(Long.valueOf(j2), "Activity paused, time");
                dz6 dz6Var2 = wn8Var.E;
                wn8 wn8Var4 = (wn8) dz6Var2.y;
                ((ni8) ((ko8) wn8Var4).y).H.getClass();
                on8 on8Var2 = new on8(dz6Var2, System.currentTimeMillis(), j2);
                dz6Var2.x = on8Var2;
                wn8Var4.A.postDelayed(on8Var2, 2000L);
                if (ni8Var4.A.u1()) {
                    ((qn8) wn8Var.D.z).c();
                }
                break;
        }
    }
}
