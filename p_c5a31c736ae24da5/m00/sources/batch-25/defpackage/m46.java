package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m46 implements Closeable {
    public final int A;
    public final sq2 B;
    public final fr2 C;
    public final o46 D;
    public final m46 E;
    public final m46 F;
    public final m46 G;
    public final long H;
    public final long I;
    public final ew1 J;
    public aa0 K;
    public final sa6 x;
    public final vg5 y;
    public final String z;

    public m46(sa6 sa6Var, vg5 vg5Var, String str, int i, sq2 sq2Var, fr2 fr2Var, o46 o46Var, m46 m46Var, m46 m46Var2, m46 m46Var3, long j, long j2, ew1 ew1Var) {
        sa6Var.getClass();
        vg5Var.getClass();
        str.getClass();
        this.x = sa6Var;
        this.y = vg5Var;
        this.z = str;
        this.A = i;
        this.B = sq2Var;
        this.C = fr2Var;
        this.D = o46Var;
        this.E = m46Var;
        this.F = m46Var2;
        this.G = m46Var3;
        this.H = j;
        this.I = j2;
        this.J = ew1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        o46 o46Var = this.D;
        if (o46Var != null) {
            o46Var.close();
        } else {
            a66.m("response is not eligible for a body and must not be closed");
        }
    }

    public final aa0 e() {
        aa0 aa0Var = this.K;
        if (aa0Var != null) {
            return aa0Var;
        }
        int i = aa0.n;
        aa0 aa0VarC = ej2.C(this.C);
        this.K = aa0VarC;
        return aa0VarC;
    }

    public final boolean i() {
        int i = this.A;
        return 200 <= i && i < 300;
    }

    public final k46 p() {
        k46 k46Var = new k46();
        k46Var.a = this.x;
        k46Var.b = this.y;
        k46Var.c = this.A;
        k46Var.d = this.z;
        k46Var.e = this.B;
        k46Var.f = this.C.c();
        k46Var.g = this.D;
        k46Var.h = this.E;
        k46Var.i = this.F;
        k46Var.j = this.G;
        k46Var.k = this.H;
        k46Var.l = this.I;
        k46Var.m = this.J;
        return k46Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.y + ", code=" + this.A + ", message=" + this.z + ", url=" + ((jv2) this.x.y) + '}';
    }
}
