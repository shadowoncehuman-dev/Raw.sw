package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x71 {
    public final /* synthetic */ int a = 0;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public x71(ni8 ni8Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        sc8 sc8Var;
        lq7.i(str2);
        lq7.i(str3);
        this.d = str2;
        this.e = str3;
        this.f = true == TextUtils.isEmpty(str) ? null : str;
        this.b = j;
        this.c = j2;
        if (j2 != 0 && j2 > j) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.G.c(yg8.o1(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            sc8Var = new sc8(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.b("Param name can't be null");
                    it.remove();
                } else {
                    qp8 qp8Var = ni8Var.F;
                    ni8.e(qp8Var);
                    Object objN1 = qp8Var.n1(bundle2.get(next), next);
                    if (objN1 == null) {
                        yg8 yg8Var3 = ni8Var.C;
                        ni8.g(yg8Var3);
                        yg8Var3.G.c(ni8Var.G.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        qp8 qp8Var2 = ni8Var.F;
                        ni8.e(qp8Var2);
                        qp8Var2.v1(bundle2, next, objN1);
                    }
                }
            }
            sc8Var = new sc8(bundle2);
        }
        this.g = sc8Var;
    }

    public x71 a(long j, g26 g26Var) throws pz {
        long jS;
        z11 z11VarB = ((g26) this.e).b();
        z11 z11VarB2 = g26Var.b();
        Object obj = this.d;
        Object obj2 = this.f;
        if (z11VarB == null) {
            return new x71(j, g26Var, (bz) obj2, (q70) obj, this.c, z11VarB);
        }
        if (!z11VarB.A()) {
            return new x71(j, g26Var, (bz) obj2, (q70) obj, this.c, z11VarB2);
        }
        long jE = z11VarB.E(j);
        if (jE == 0) {
            return new x71(j, g26Var, (bz) obj2, (q70) obj, this.c, z11VarB2);
        }
        z11VarB2.getClass();
        long jD = z11VarB.D();
        long jC = z11VarB.c(jD);
        long j2 = jE + jD;
        long j3 = j2 - 1;
        long jG = z11VarB.g(j3, j) + z11VarB.c(j3);
        long jD2 = z11VarB2.D();
        long jC2 = z11VarB2.c(jD2);
        long j4 = this.c;
        if (jG == jC2) {
            jS = (j2 - jD2) + j4;
        } else {
            if (jG < jC2) {
                throw new pz();
            }
            jS = jC2 < jC ? j4 - (z11VarB2.s(jC, j) - jD) : (z11VarB.s(jC2, j) - jD2) + j4;
        }
        return new x71(j, g26Var, (bz) obj2, (q70) obj, jS, z11VarB2);
    }

    public long b(long j) {
        z11 z11Var = (z11) this.g;
        z11Var.getClass();
        long j2 = this.b;
        long j3 = z11Var.j(j2, j) + this.c;
        z11Var.getClass();
        return (z11Var.F(j2, j) + j3) - 1;
    }

    public long c() {
        z11 z11Var = (z11) this.g;
        z11Var.getClass();
        return z11Var.E(this.b);
    }

    public long d(long j) {
        long jE = e(j);
        z11 z11Var = (z11) this.g;
        z11Var.getClass();
        return z11Var.g(j - this.c, this.b) + jE;
    }

    public long e(long j) {
        z11 z11Var = (z11) this.g;
        z11Var.getClass();
        return z11Var.c(j - this.c);
    }

    public boolean f(long j, long j2) {
        z11 z11Var = (z11) this.g;
        z11Var.getClass();
        return z11Var.A() || j2 == -9223372036854775807L || d(j) <= j2;
    }

    public x71 g(ni8 ni8Var, long j) {
        return new x71(ni8Var, (String) this.f, (String) this.d, (String) this.e, this.b, j, (sc8) this.g);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                String string = ((sc8) this.g).toString();
                String str = (String) this.d;
                int length = String.valueOf(str).length();
                String str2 = (String) this.e;
                StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
                dr0.s(sb, "Event{appId='", str, "', name='", str2);
                return pa3.n(sb, "', params=", string, "}");
            default:
                return super.toString();
        }
    }

    public x71(ni8 ni8Var, String str, String str2, String str3, long j, long j2, sc8 sc8Var) {
        lq7.i(str2);
        lq7.i(str3);
        lq7.l(sc8Var);
        this.d = str2;
        this.e = str3;
        this.f = true == TextUtils.isEmpty(str) ? null : str;
        this.b = j;
        this.c = j2;
        if (j2 != 0 && j2 > j) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.G.d(yg8.o1(str2), yg8.o1(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.g = sc8Var;
    }

    public x71(long j, g26 g26Var, bz bzVar, q70 q70Var, long j2, z11 z11Var) {
        this.b = j;
        this.e = g26Var;
        this.f = bzVar;
        this.c = j2;
        this.d = q70Var;
        this.g = z11Var;
    }
}
