package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class py implements j75 {
    public q16 A;
    public int B;
    public g75 C;
    public j57 D;
    public int E;
    public tc6 F;
    public ue2[] G;
    public long H;
    public long I;
    public boolean K;
    public boolean L;
    public z84 N;
    public cc1 O;
    public final int y;
    public final Object x = new Object();
    public final d68 z = new d68(14, false);
    public long J = Long.MIN_VALUE;
    public kb7 M = kb7.a;

    public py(int i) {
        this.y = i;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT | i4;
    }

    public static boolean n(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public final void A(ue2[] ue2VarArr, tc6 tc6Var, long j, long j2, z84 z84Var) {
        t78.s(!this.K);
        this.F = tc6Var;
        this.N = z84Var;
        if (this.J == Long.MIN_VALUE) {
            this.J = j;
        }
        this.G = ue2VarArr;
        this.H = j2;
        w(ue2VarArr, j, j2, z84Var);
    }

    public final void B(boolean z, boolean z2, long j) {
        this.K = false;
        this.I = j;
        this.J = j;
        if (!z2) {
            tc6 tc6Var = this.F;
            tc6Var.getClass();
            z2 = tc6Var.l(j - this.H) != 0;
        }
        r(z, z2, j);
    }

    public abstract int D(ue2 ue2Var);

    public int E() {
        return 0;
    }

    public boolean F(long j) {
        return false;
    }

    public final fx1 d(Exception exc, ue2 ue2Var, boolean z, int i) {
        int iD;
        if (ue2Var == null || this.L) {
            iD = 4;
        } else {
            this.L = true;
            try {
                iD = D(ue2Var) & 7;
                this.L = false;
            } catch (fx1 unused) {
                this.L = false;
                iD = 4;
            } catch (Throwable th) {
                this.L = false;
                throw th;
            }
        }
        return new fx1(1, exc, i, k(), this.B, ue2Var, ue2Var == null ? 4 : iD, this.N, z);
    }

    public long i(long j, long j2) {
        if (this.E == 1) {
            return (o() || m()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public f44 j() {
        return null;
    }

    public abstract String k();

    public final boolean l() {
        return this.J == Long.MIN_VALUE;
    }

    public abstract boolean m();

    public abstract boolean o();

    public abstract void p();

    public abstract void r(boolean z, boolean z2, long j);

    public final int y(d68 d68Var, i61 i61Var, int i) {
        tc6 tc6Var = this.F;
        tc6Var.getClass();
        int iO = tc6Var.o(d68Var, i61Var, i);
        if (iO == -4) {
            if (i61Var.i(4)) {
                this.J = Long.MIN_VALUE;
                return this.K ? -4 : -3;
            }
            long j = i61Var.D + this.H;
            i61Var.D = j;
            this.J = Math.max(this.J, j);
            return iO;
        }
        if (iO == -5) {
            ue2 ue2Var = (ue2) d68Var.z;
            ue2Var.getClass();
            long j2 = ue2Var.s;
            if (j2 != Long.MAX_VALUE) {
                te2 te2VarA = ue2Var.a();
                te2VarA.r = j2 + this.H;
                d68Var.z = new ue2(te2VarA);
            }
        }
        return iO;
    }

    public abstract void z(long j, long j2);

    public void h() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void x() {
    }

    public void C(float f, float f2) {
    }

    @Override // defpackage.j75
    public void c(int i, Object obj) {
    }

    public void q(boolean z, boolean z2) {
    }

    public void w(ue2[] ue2VarArr, long j, long j2, z84 z84Var) {
    }
}
