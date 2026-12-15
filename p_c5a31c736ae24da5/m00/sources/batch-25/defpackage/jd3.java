package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jd3 extends v05 {
    public final wd7 g;

    public jd3(wd7 wd7Var, sc3 sc3Var) {
        sc3Var.getClass();
        this.g = wd7Var;
    }

    public final int h(pj6 pj6Var) {
        pj6Var.getClass();
        throw new IllegalStateException("unsupported");
    }

    public final int n() {
        wd7 wd7Var = this.g;
        String strO = wd7Var.o();
        try {
            strO.getClass();
            vj7 vj7VarC = e74.C(strO);
            if (vj7VarC != null) {
                return vj7VarC.x;
            }
            t17.X(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            wd7.q(wd7Var, d37.i('\'', "Failed to parse type 'UInt' for input '", strO), 0, 6);
            throw null;
        }
    }

    public final long t() {
        wd7 wd7Var = this.g;
        String strO = wd7Var.o();
        try {
            strO.getClass();
            ak7 ak7VarD = e74.D(strO);
            if (ak7VarD != null) {
                return ak7VarD.x;
            }
            t17.X(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            wd7.q(wd7Var, d37.i('\'', "Failed to parse type 'ULong' for input '", strO), 0, 6);
            throw null;
        }
    }

    public final byte x() {
        ij7 ij7Var;
        wd7 wd7Var = this.g;
        String strO = wd7Var.o();
        try {
            strO.getClass();
            vj7 vj7VarC = e74.C(strO);
            if (vj7VarC != null) {
                int i = vj7VarC.x;
                if (Integer.compare(Integer.MIN_VALUE ^ i, -2147483393) > 0) {
                    ij7Var = null;
                } else {
                    ij7Var = new ij7((byte) i);
                }
            } else {
                ij7Var = null;
            }
            if (ij7Var != null) {
                return ij7Var.x;
            }
            t17.X(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            wd7.q(wd7Var, d37.i('\'', "Failed to parse type 'UByte' for input '", strO), 0, 6);
            throw null;
        }
    }

    public final short z() {
        gk7 gk7Var;
        wd7 wd7Var = this.g;
        String strO = wd7Var.o();
        try {
            strO.getClass();
            vj7 vj7VarC = e74.C(strO);
            if (vj7VarC != null) {
                int i = vj7VarC.x;
                if (Integer.compare(Integer.MIN_VALUE ^ i, -2147418113) > 0) {
                    gk7Var = null;
                } else {
                    gk7Var = new gk7((short) i);
                }
            } else {
                gk7Var = null;
            }
            if (gk7Var != null) {
                return gk7Var.x;
            }
            t17.X(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            wd7.q(wd7Var, d37.i('\'', "Failed to parse type 'UShort' for input '", strO), 0, 6);
            throw null;
        }
    }
}
