package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c24 implements k64, j64 {
    public b94 A;
    public k64 B;
    public j64 C;
    public long D = -9223372036854775807L;
    public final z84 x;
    public final long y;
    public final r9 z;

    public c24(z84 z84Var, r9 r9Var, long j) {
        this.x = z84Var;
        this.z = r9Var;
        this.y = j;
    }

    public final void a(z84 z84Var) {
        long j = this.D;
        if (j == -9223372036854775807L) {
            j = this.y;
        }
        b94 b94Var = this.A;
        b94Var.getClass();
        k64 k64VarB = b94Var.b(z84Var, this.z, j);
        this.B = k64VarB;
        if (this.C != null) {
            k64VarB.p(this, j);
        }
    }

    @Override // defpackage.j64
    public final void b(k64 k64Var) {
        j64 j64Var = this.C;
        String str = sq7.a;
        j64Var.b(this);
    }

    @Override // defpackage.k64
    public final long c(long j, ai6 ai6Var) {
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.c(j, ai6Var);
    }

    @Override // defpackage.gj6
    public final boolean d() {
        k64 k64Var = this.B;
        return k64Var != null && k64Var.d();
    }

    @Override // defpackage.k64
    public final long f(jy1[] jy1VarArr, boolean[] zArr, tc6[] tc6VarArr, boolean[] zArr2, long j) {
        long j2 = this.D;
        if (j2 != -9223372036854775807L && j == this.y) {
            j = j2;
        }
        this.D = -9223372036854775807L;
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.f(jy1VarArr, zArr, tc6VarArr, zArr2, j);
    }

    @Override // defpackage.gj6
    public final long g() {
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.g();
    }

    @Override // defpackage.fj6
    public final void h(gj6 gj6Var) {
        j64 j64Var = this.C;
        String str = sq7.a;
        j64Var.h(this);
    }

    @Override // defpackage.k64
    public final void i() {
        k64 k64Var = this.B;
        if (k64Var != null) {
            k64Var.i();
            return;
        }
        b94 b94Var = this.A;
        if (b94Var != null) {
            b94Var.d();
        }
    }

    @Override // defpackage.k64
    public final long k(long j) {
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.k(j);
    }

    @Override // defpackage.k64
    public final long n() {
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.n();
    }

    @Override // defpackage.k64
    public final void p(j64 j64Var, long j) {
        this.C = j64Var;
        k64 k64Var = this.B;
        if (k64Var != null) {
            long j2 = this.D;
            if (j2 == -9223372036854775807L) {
                j2 = this.y;
            }
            k64Var.p(this, j2);
        }
    }

    @Override // defpackage.k64
    public final nd7 q() {
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.q();
    }

    @Override // defpackage.gj6
    public final boolean r(hv3 hv3Var) {
        k64 k64Var = this.B;
        return k64Var != null && k64Var.r(hv3Var);
    }

    @Override // defpackage.gj6
    public final long s() {
        k64 k64Var = this.B;
        String str = sq7.a;
        return k64Var.s();
    }

    @Override // defpackage.k64
    public final void t(long j, boolean z) {
        k64 k64Var = this.B;
        String str = sq7.a;
        k64Var.t(j, z);
    }

    @Override // defpackage.gj6
    public final void x(long j) {
        k64 k64Var = this.B;
        String str = sq7.a;
        k64Var.x(j);
    }
}
