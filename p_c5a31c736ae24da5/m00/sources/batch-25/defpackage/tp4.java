package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tp4 extends jd1 implements uz0 {
    public final bq6 y;

    public tp4(bq6 bq6Var) {
        bq6Var.getClass();
        this.y = bq6Var;
    }

    public final boolean N() {
        return false;
    }

    public final ln7 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return new tp4(this.y.q0(zg7Var));
    }

    public final ln7 m(vn3 vn3Var) {
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        if (!oi7.f(ln7VarD0) && !oi7.e(ln7VarD0)) {
            return ln7VarD0;
        }
        if (ln7VarD0 instanceof bq6) {
            bq6 bq6Var = (bq6) ln7VarD0;
            bq6 bq6VarO0 = bq6Var.o0(false);
            return !oi7.f(bq6Var) ? bq6VarO0 : new tp4(bq6VarO0);
        }
        if (!(ln7VarD0 instanceof ab2)) {
            c82.b();
            return null;
        }
        ab2 ab2Var = (ab2) ln7VarD0;
        bq6 bq6Var2 = ab2Var.y;
        bq6 bq6VarO1 = bq6Var2.o0(false);
        if (oi7.f(bq6Var2)) {
            bq6VarO1 = new tp4(bq6VarO1);
        }
        bq6 bq6Var3 = ab2Var.z;
        bq6 bq6VarO2 = bq6Var3.o0(false);
        if (oi7.f(bq6Var3)) {
            bq6VarO2 = new tp4(bq6VarO2);
        }
        return sn2.D(l70.k(bq6VarO1, bq6VarO2), sn2.k(ln7VarD0));
    }

    public final bq6 o0(boolean z) {
        return z ? this.y.o0(true) : this;
    }

    public final boolean q() {
        return true;
    }

    public final bq6 q0(zg7 zg7Var) {
        zg7Var.getClass();
        return new tp4(this.y.q0(zg7Var));
    }

    public final bq6 r0() {
        return this.y;
    }

    public final jd1 u0(bq6 bq6Var) {
        return new tp4(bq6Var);
    }
}
