package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rp2 implements qd6, yw4, lw1 {
    public static final String L = fa2.r("GreedyScheduler");
    public boolean A;
    public final sb5 D;
    public final b57 E;
    public final hp0 F;
    public Boolean H;
    public final ki7 I;
    public final fk6 J;
    public final fk6 K;
    public final Context x;
    public final zc1 z;
    public final HashMap y = new HashMap();
    public final Object B = new Object();
    public final dz6 C = new dz6(0);
    public final HashMap G = new HashMap();

    public rp2(Context context, hp0 hp0Var, r57 r57Var, sb5 sb5Var, b57 b57Var, fk6 fk6Var) {
        this.x = context;
        j18 j18Var = (j18) hp0Var.j;
        this.z = new zc1(this, j18Var, (ck4) hp0Var.g);
        j18Var.getClass();
        fk6 fk6Var2 = new fk6();
        fk6Var2.x = j18Var;
        fk6Var2.y = b57Var;
        fk6Var2.z = new Object();
        fk6Var2.A = new LinkedHashMap();
        this.K = fk6Var2;
        this.J = fk6Var;
        this.I = new ki7(r57Var);
        this.F = hp0Var;
        this.D = sb5Var;
        this.E = b57Var;
    }

    public final void a(y58 y58Var, wr0 wr0Var) {
        m58 m58VarR = hm5.R(y58Var);
        boolean z = wr0Var instanceof ur0;
        b57 b57Var = this.E;
        fk6 fk6Var = this.K;
        String str = L;
        dz6 dz6Var = this.C;
        if (z) {
            if (dz6Var.b(m58VarR)) {
                return;
            }
            fa2.m().a(str, "Constraints met: Scheduling work ID " + m58VarR);
            cz6 cz6VarP = dz6Var.p(m58VarR);
            fk6Var.U(cz6VarP);
            b57Var.getClass();
            b57Var.z(cz6VarP, null);
            return;
        }
        fa2.m().a(str, "Constraints not met: Cancelling work ID " + m58VarR);
        cz6 cz6VarI = dz6Var.i(m58VarR);
        if (cz6VarI != null) {
            fk6Var.s(cz6VarI);
            int i = ((vr0) wr0Var).a;
            b57Var.getClass();
            b57Var.A(cz6VarI, i);
        }
    }

    public final void b(m58 m58Var, boolean z) {
        wb3 wb3Var;
        cz6 cz6VarI = this.C.i(m58Var);
        if (cz6VarI != null) {
            this.K.s(cz6VarI);
        }
        synchronized (this.B) {
            wb3Var = (wb3) this.y.remove(m58Var);
        }
        if (wb3Var != null) {
            fa2.m().a(L, "Stopping tracking for " + m58Var);
            wb3Var.i(null);
        }
        if (z) {
            return;
        }
        synchronized (this.B) {
            this.G.remove(m58Var);
        }
    }

    @Override // defpackage.qd6
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qd6
    public final void d(String str) {
        Runnable runnable;
        if (this.H == null) {
            this.H = Boolean.valueOf(qb5.a(this.x, this.F));
        }
        boolean zBooleanValue = this.H.booleanValue();
        String str2 = L;
        if (!zBooleanValue) {
            fa2.m().p(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.A) {
            this.D.a(this);
            this.A = true;
        }
        fa2.m().a(str2, "Cancelling work ID " + str);
        zc1 zc1Var = this.z;
        if (zc1Var != null && (runnable = (Runnable) zc1Var.d.remove(str)) != null) {
            ((Handler) zc1Var.b.y).removeCallbacks(runnable);
        }
        for (cz6 cz6Var : this.C.j(str)) {
            this.K.s(cz6Var);
            b57 b57Var = this.E;
            b57Var.getClass();
            b57Var.A(cz6Var, -512);
        }
    }

    @Override // defpackage.qd6
    public final void e(y58... y58VarArr) {
        long jMax;
        if (this.H == null) {
            this.H = Boolean.valueOf(qb5.a(this.x, this.F));
        }
        if (!this.H.booleanValue()) {
            fa2.m().p(L, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.A) {
            this.D.a(this);
            this.A = true;
        }
        HashSet<y58> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (y58 y58Var : y58VarArr) {
            if (!this.C.b(hm5.R(y58Var))) {
                synchronized (this.B) {
                    try {
                        m58 m58VarR = hm5.R(y58Var);
                        qp2 qp2Var = (qp2) this.G.get(m58VarR);
                        if (qp2Var == null) {
                            int i = y58Var.k;
                            ((ck4) this.F.g).getClass();
                            qp2Var = new qp2(i, System.currentTimeMillis());
                            this.G.put(m58VarR, qp2Var);
                        }
                        jMax = (((long) Math.max((y58Var.k - qp2Var.a) - 5, 0)) * 30000) + qp2Var.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(y58Var.a(), jMax);
                ((ck4) this.F.g).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (y58Var.b == 1) {
                    if (jCurrentTimeMillis < jMax2) {
                        zc1 zc1Var = this.z;
                        if (zc1Var != null) {
                            j18 j18Var = zc1Var.b;
                            HashMap map = zc1Var.d;
                            Runnable runnable = (Runnable) map.remove(y58Var.a);
                            if (runnable != null) {
                                ((Handler) j18Var.y).removeCallbacks(runnable);
                            }
                            jl2 jl2Var = new jl2(zc1Var, y58Var, 8, false);
                            map.put(y58Var.a, jl2Var);
                            zc1Var.c.getClass();
                            ((Handler) j18Var.y).postDelayed(jl2Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (y58Var.b()) {
                        rr0 rr0Var = y58Var.j;
                        if (rr0Var.c) {
                            fa2.m().a(L, "Ignoring " + y58Var + ". Requires device idle.");
                        } else if (rr0Var.h.isEmpty()) {
                            hashSet.add(y58Var);
                            hashSet2.add(y58Var.a);
                        } else {
                            fa2.m().a(L, "Ignoring " + y58Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.C.b(hm5.R(y58Var))) {
                        fa2.m().a(L, "Starting work for " + y58Var.a);
                        dz6 dz6Var = this.C;
                        dz6Var.getClass();
                        cz6 cz6VarP = dz6Var.p(hm5.R(y58Var));
                        this.K.U(cz6VarP);
                        b57 b57Var = this.E;
                        b57Var.getClass();
                        b57Var.z(cz6VarP, null);
                    }
                }
            }
        }
        synchronized (this.B) {
            try {
                if (!hashSet.isEmpty()) {
                    fa2.m().a(L, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (y58 y58Var2 : hashSet) {
                        m58 m58VarR2 = hm5.R(y58Var2);
                        if (!this.y.containsKey(m58VarR2)) {
                            this.y.put(m58VarR2, h58.a(this.I, y58Var2, (hv0) this.J.y, this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
