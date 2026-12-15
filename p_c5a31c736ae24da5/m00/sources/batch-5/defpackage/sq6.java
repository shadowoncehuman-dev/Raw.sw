package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sq6 implements k64, gu3 {
    public final wo4 A;
    public final qi2 B;
    public final nd7 C;
    public final ArrayList D = new ArrayList();
    public final long E;
    public final t58 F;
    public final ue2 G;
    public final boolean H;
    public boolean I;
    public byte[] J;
    public int K;
    public final f31 x;
    public final t21 y;
    public final h71 z;

    public sq6(f31 f31Var, t21 t21Var, h71 h71Var, ue2 ue2Var, long j, wo4 wo4Var, qi2 qi2Var, boolean z, r06 r06Var) {
        this.x = f31Var;
        this.y = t21Var;
        this.z = h71Var;
        this.G = ue2Var;
        this.E = j;
        this.A = wo4Var;
        this.B = qi2Var;
        this.H = z;
        this.C = new nd7(new md7[]{new md7("", new ue2[]{ue2Var})});
        this.F = r06Var != null ? new t58(2, r06Var) : new t58("SingleSampleMediaPeriod", 2);
    }

    public final boolean d() {
        return this.F.M();
    }

    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        rq6 rq6Var = (rq6) iu3Var;
        h07 h07Var = rq6Var.y;
        au3 au3Var = new au3(rq6Var.x, h07Var.z, h07Var.A, j, j2, h07Var.y);
        this.A.getClass();
        this.B.G(au3Var, 1, -1, null, 0, null, 0L, this.E);
    }

    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < jy1VarArr.length; i++) {
            tc6 tc6Var = tc6VarArr[i];
            ArrayList arrayList = this.D;
            if (tc6Var != null && (jy1VarArr[i] == null || !zArr[i])) {
                arrayList.remove(tc6Var);
                tc6VarArr[i] = null;
            }
            if (tc6VarArr[i] == null && jy1VarArr[i] != null) {
                qq6 qq6Var = new qq6(this);
                arrayList.add(qq6Var);
                tc6VarArr[i] = qq6Var;
                zArr2[i] = true;
            }
        }
        return j;
    }

    public final long g() {
        return (this.I || this.F.M()) ? Long.MIN_VALUE : 0L;
    }

    public final void j(iu3 iu3Var, long j, long j2) {
        rq6 rq6Var = (rq6) iu3Var;
        this.K = (int) rq6Var.y.y;
        byte[] bArr = rq6Var.z;
        bArr.getClass();
        this.J = bArr;
        this.I = true;
        h07 h07Var = rq6Var.y;
        au3 au3Var = new au3(rq6Var.x, h07Var.z, h07Var.A, j, j2, this.K);
        this.A.getClass();
        this.B.I(au3Var, 1, -1, this.G, 0, null, 0L, this.E);
    }

    public final long k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.D;
            if (i >= arrayList.size()) {
                return j;
            }
            qq6 qq6Var = (qq6) arrayList.get(i);
            if (qq6Var.x == 2) {
                qq6Var.x = 1;
            }
            i++;
        }
    }

    public final void m(iu3 iu3Var, long j, long j2, int i) {
        rq6 rq6Var = (rq6) iu3Var;
        h07 h07Var = rq6Var.y;
        this.B.M(i == 0 ? new au3(rq6Var.x, j) : new au3(rq6Var.x, h07Var.z, h07Var.A, j, j2, h07Var.y), 1, -1, this.G, 0, null, 0L, this.E, i);
    }

    public final long n() {
        return -9223372036854775807L;
    }

    public final void p(j64 j64Var, long j) {
        j64Var.b(this);
    }

    public final nd7 q() {
        return this.C;
    }

    public final boolean r(hv3 hv3Var) {
        if (this.I) {
            return false;
        }
        t58 t58Var = this.F;
        if (t58Var.M() || t58Var.I()) {
            return false;
        }
        w21 w21VarM = this.y.m();
        h71 h71Var = this.z;
        if (h71Var != null) {
            w21VarM.w(h71Var);
        }
        rq6 rq6Var = new rq6(w21VarM, this.x);
        this.A.getClass();
        t58Var.Q(rq6Var, this, 3);
        return true;
    }

    public final long s() {
        return this.I ? Long.MIN_VALUE : 0L;
    }

    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        IOException iOException2;
        x53 x53Var;
        rq6 rq6Var = (rq6) iu3Var;
        h07 h07Var = rq6Var.y;
        au3 au3Var = new au3(rq6Var.x, h07Var.z, h07Var.A, j, j2, h07Var.y);
        String str = sq7.a;
        this.A.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof b15) || (cause instanceof FileNotFoundException) || (cause instanceof xu2) || (cause instanceof mu3) || ((cause instanceof z21) && ((z21) cause).x == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        boolean z = jMin == -9223372036854775807L || i >= 3;
        if (this.H && z) {
            iOException2 = iOException;
            q40.J("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException2);
            this.I = true;
            x53Var = t58.C;
        } else {
            iOException2 = iOException;
            x53Var = jMin != -9223372036854775807L ? new x53(0, jMin, false) : t58.D;
        }
        this.B.J(au3Var, 1, -1, this.G, 0, null, 0L, this.E, iOException2, !x53Var.a());
        return x53Var;
    }

    public final void i() {
    }

    public final void x(long j) {
    }

    public final long c(long j, ai6 ai6Var) {
        return j;
    }

    public final void t(long j, boolean z) {
    }
}
