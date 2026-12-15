package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eo4 extends bq6 implements kd0 {
    public final ln7 A;
    public final zg7 B;
    public final boolean C;
    public final boolean D;
    public final ed0 y;
    public final fo4 z;

    /* JADX WARN: Illegal instructions before constructor call */
    public eo4(ed0 ed0Var, fo4 fo4Var, ln7 ln7Var, zg7 zg7Var, boolean z, int i) {
        if ((i & 8) != 0) {
            zg7.y.getClass();
            zg7Var = zg7.z;
        }
        this(ed0Var, fo4Var, ln7Var, zg7Var, (i & 16) != 0 ? false : z, false);
    }

    @Override // defpackage.vn3
    public final ja4 I() {
        return au1.a(vt1.y, true, new String[0]);
    }

    @Override // defpackage.vn3
    public final zg7 J() {
        return this.B;
    }

    @Override // defpackage.vn3
    public final eh7 L() {
        return this.z;
    }

    @Override // defpackage.vn3
    public final boolean N() {
        return this.C;
    }

    @Override // defpackage.bq6, defpackage.ln7
    public final ln7 h0(boolean z) {
        return new eo4(this.y, this.z, this.A, this.B, z, 32);
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: o0 */
    public final bq6 h0(boolean z) {
        return new eo4(this.y, this.z, this.A, this.B, z, 32);
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: q0 */
    public final bq6 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return new eo4(this.y, this.z, this.A, zg7Var, this.C, this.D);
    }

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final eo4 S(bo3 bo3Var) {
        bo3Var.getClass();
        fo4 fo4Var = this.z;
        fo4Var.getClass();
        ei7 ei7VarD = fo4Var.a.d(bo3Var);
        t4 t4Var = fo4Var.b != null ? new t4(fo4Var, bo3Var, 22, false) : null;
        fo4 fo4Var2 = fo4Var.c;
        if (fo4Var2 == null) {
            fo4Var2 = fo4Var;
        }
        fo4 fo4Var3 = new fo4(ei7VarD, t4Var, fo4Var2, fo4Var.d);
        ln7 ln7Var = this.A;
        return new eo4(this.y, fo4Var3, ln7Var != null ? ln7Var : null, this.B, this.C, 32);
    }

    @Override // defpackage.vn3
    public final List z() {
        return dr1.x;
    }

    public eo4(ed0 ed0Var, fo4 fo4Var, ln7 ln7Var, zg7 zg7Var, boolean z, boolean z2) {
        ed0Var.getClass();
        fo4Var.getClass();
        zg7Var.getClass();
        this.y = ed0Var;
        this.z = fo4Var;
        this.A = ln7Var;
        this.B = zg7Var;
        this.C = z;
        this.D = z2;
    }
}
