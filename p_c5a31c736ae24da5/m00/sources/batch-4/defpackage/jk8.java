package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jk8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ fl8 z;

    public jk8(fl8 fl8Var, long j, int i) {
        this.x = i;
        switch (i) {
            case 1:
                this.y = j;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
            default:
                this.y = j;
                Objects.requireNonNull(fl8Var);
                this.z = fl8Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        long j = this.y;
        fl8 fl8Var = this.z;
        switch (i) {
            case 0:
                ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
                ph8 ph8Var = ni8Var.B;
                ni8.e(ph8Var);
                ph8Var.I.h(j);
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.K.c(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                fl8Var.f1();
                fl8Var.h1();
                ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
                yg8 yg8Var2 = ni8Var2.C;
                ni8.g(yg8Var2);
                yg8Var2.K.b("Resetting analytics data (FE)");
                wn8 wn8Var = ni8Var2.E;
                ni8.f(wn8Var);
                wn8Var.f1();
                x40 x40Var = wn8Var.D;
                ((qn8) x40Var.z).c();
                ((ni8) ((ko8) ((wn8) x40Var.A)).y).H.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                x40Var.x = jElapsedRealtime;
                x40Var.y = jElapsedRealtime;
                ni8Var2.l().l1();
                boolean z = !ni8Var2.a();
                ph8 ph8Var2 = ni8Var2.B;
                ni8.e(ph8Var2);
                ph8Var2.D.h(j);
                ni8 ni8Var3 = (ni8) ((ko8) ph8Var2).y;
                ph8 ph8Var3 = ni8Var3.B;
                ni8.e(ph8Var3);
                if (!TextUtils.isEmpty(ph8Var3.T.A())) {
                    ph8Var2.T.B(null);
                }
                ph8Var2.N.h(0L);
                ph8Var2.O.h(0L);
                if (!ni8Var3.A.t1()) {
                    ph8Var2.p1(z);
                }
                ph8Var2.U.B(null);
                ph8Var2.V.h(0L);
                ph8Var2.W.X(null);
                bn8 bn8VarJ = ni8Var2.j();
                bn8VarJ.f1();
                bn8VarJ.h1();
                uq8 uq8VarW1 = bn8VarJ.w1(false);
                bn8VarJ.s1();
                ((ni8) ((ko8) bn8VarJ).y).i().k1();
                bn8VarJ.u1(new dm8(bn8VarJ, uq8VarW1, 0));
                ni8.f(wn8Var);
                wn8Var.C.c();
                fl8Var.Q = z;
                ni8Var2.j().k1(new AtomicReference());
                break;
        }
    }
}
