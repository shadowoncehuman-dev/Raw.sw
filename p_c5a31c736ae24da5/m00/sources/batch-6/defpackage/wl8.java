package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wl8 extends ag8 {
    public volatile pl8 A;
    public volatile pl8 B;
    public pl8 C;
    public final ConcurrentHashMap D;
    public me8 E;
    public volatile boolean F;
    public volatile pl8 G;
    public pl8 H;
    public boolean I;
    public final Object J;

    public wl8(ni8 ni8Var) {
        super(ni8Var);
        this.J = new Object();
        this.D = new ConcurrentHashMap();
    }

    public final boolean j1() {
        return false;
    }

    public final void k1(pl8 pl8Var, boolean z, long j) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        fe8 fe8Var = ni8Var.K;
        ni8.d(fe8Var);
        ni8Var.H.getClass();
        fe8Var.j1(SystemClock.elapsedRealtime());
        boolean z2 = pl8Var != null && pl8Var.d;
        wn8 wn8Var = ni8Var.E;
        ni8.f(wn8Var);
        if (!wn8Var.D.a(z2, z, j) || pl8Var == null) {
            return;
        }
        pl8Var.d = false;
    }

    public final pl8 l1(me8 me8Var) {
        lq7.l(me8Var);
        Integer numValueOf = Integer.valueOf(me8Var.x);
        ConcurrentHashMap concurrentHashMap = this.D;
        pl8 pl8Var = (pl8) concurrentHashMap.get(numValueOf);
        if (pl8Var == null) {
            String strN1 = n1(me8Var.y);
            qp8 qp8Var = ((ni8) ((ko8) this).y).F;
            ni8.e(qp8Var);
            pl8 pl8Var2 = new pl8(qp8Var.c2(), null, strN1);
            concurrentHashMap.put(numValueOf, pl8Var2);
            pl8Var = pl8Var2;
        }
        return this.G != null ? this.G : pl8Var;
    }

    public final pl8 m1(boolean z) {
        h1();
        f1();
        pl8 pl8Var = this.C;
        return (z && pl8Var == null) ? this.H : pl8Var;
    }

    public final String n1(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        ni8 ni8Var = (ni8) ((ko8) this).y;
        int length2 = str2.length();
        ni8Var.A.getClass();
        if (length2 <= 500) {
            return str2;
        }
        ni8Var.A.getClass();
        return str2.substring(0, 500);
    }

    public final void o1(me8 me8Var, Bundle bundle) {
        Bundle bundle2;
        if (!((ni8) ((ko8) this).y).A.u1() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.D.put(Integer.valueOf(me8Var.x), new pl8(bundle2.getLong("id"), bundle2.getString("name"), bundle2.getString("referrer_name")));
    }

    public final void p1(String str, pl8 pl8Var, boolean z) {
        pl8 pl8Var2;
        pl8 pl8Var3 = this.A == null ? this.B : this.A;
        if (pl8Var.b == null) {
            pl8Var2 = new pl8(pl8Var.a, str != null ? n1(str) : null, pl8Var.c, pl8Var.e, pl8Var.f);
        } else {
            pl8Var2 = pl8Var;
        }
        this.B = this.A;
        this.A = pl8Var2;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ni8Var.H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.p1(new rl8(this, pl8Var2, pl8Var3, jElapsedRealtime, z));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033 */
    public final void q1(pl8 pl8Var, pl8 pl8Var2, long j, boolean z, Bundle bundle) {
        boolean z2;
        boolean z3 = pl8Var.e;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        boolean z4 = false;
        if (pl8Var2 != null) {
            if (pl8Var2.c == pl8Var.c && Objects.equals(pl8Var2.b, pl8Var.b) && Objects.equals(pl8Var2.a, pl8Var.a)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z && this.C != null) {
            z4 = true;
        }
        if (z2) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            qp8.X1(pl8Var, bundle2, true);
            if (pl8Var2 != null) {
                String str = pl8Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = pl8Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", pl8Var2.c);
            }
            if (z4) {
                wn8 wn8Var = ni8Var.E;
                ni8.f(wn8Var);
                x40 x40Var = wn8Var.D;
                long j2 = j - x40Var.y;
                x40Var.y = j;
                if (j2 > 0) {
                    qp8 qp8Var = ni8Var.F;
                    ni8.e(qp8Var);
                    qp8Var.N1(bundle2, j2);
                }
            }
            if (!ni8Var.A.u1()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != z3 ? "auto" : "app";
            ni8Var.H.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z3) {
                long j3 = pl8Var.f;
                if (j3 != 0) {
                    jCurrentTimeMillis = j3;
                }
            }
            fl8 fl8Var = ni8Var.J;
            ni8.f(fl8Var);
            fl8Var.o1(jCurrentTimeMillis, bundle2, str3, "_vs");
        }
        if (z4) {
            k1(this.C, true, j);
        }
        this.C = pl8Var;
        if (z3) {
            this.H = pl8Var;
        }
        bn8 bn8VarJ = ni8Var.j();
        bn8VarJ.f1();
        bn8VarJ.h1();
        bn8VarJ.u1(new e98(bn8VarJ, pl8Var));
    }
}
