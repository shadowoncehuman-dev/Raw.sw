package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sc1 extends jd1 implements uz0, u56 {
    public final bq6 y;
    public final boolean z;

    public sc1(bq6 bq6Var, boolean z) {
        this.y = bq6Var;
        this.z = z;
    }

    public final boolean N() {
        return false;
    }

    public final ln7 m(vn3 vn3Var) {
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        sc1 sc1VarQ = pr2.q(ln7VarD0, this.z);
        if (sc1VarQ != null) {
            return sc1VarQ;
        }
        bq6 bq6VarJ = pb6.J(ln7VarD0);
        return bq6VarJ != null ? bq6VarJ : ln7VarD0.h0(false);
    }

    public final bq6 o0(boolean z) {
        return z ? this.y.o0(z) : this;
    }

    public final boolean q() {
        bq6 bq6Var = this.y;
        bq6Var.L();
        return bq6Var.L().a() instanceof ai7;
    }

    public final bq6 q0(zg7 zg7Var) {
        zg7Var.getClass();
        return new sc1(this.y.q0(zg7Var), this.z);
    }

    public final bq6 r0() {
        return this.y;
    }

    public final String toString() {
        return this.y + " & Any";
    }

    public final jd1 u0(bq6 bq6Var) {
        return new sc1(bq6Var, this.z);
    }
}
