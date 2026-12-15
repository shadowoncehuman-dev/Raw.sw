package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fd0 extends bq6 implements kd0 {
    public final boolean A;
    public final zg7 B;
    public final ei7 y;
    public final id0 z;

    public fd0(ei7 ei7Var, id0 id0Var, boolean z, zg7 zg7Var) {
        ei7Var.getClass();
        zg7Var.getClass();
        this.y = ei7Var;
        this.z = id0Var;
        this.A = z;
        this.B = zg7Var;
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
        return this.A;
    }

    @Override // defpackage.vn3
    /* JADX INFO: renamed from: S */
    public final vn3 i0(bo3 bo3Var) {
        bo3Var.getClass();
        return new fd0(this.y.d(bo3Var), this.z, this.A, this.B);
    }

    @Override // defpackage.bq6, defpackage.ln7
    public final ln7 h0(boolean z) {
        if (z == this.A) {
            return this;
        }
        return new fd0(this.y, this.z, z, this.B);
    }

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: i0 */
    public final ln7 S(bo3 bo3Var) {
        bo3Var.getClass();
        return new fd0(this.y.d(bo3Var), this.z, this.A, this.B);
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: o0 */
    public final bq6 h0(boolean z) {
        if (z == this.A) {
            return this;
        }
        return new fd0(this.y, this.z, z, this.B);
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: q0 */
    public final bq6 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return new fd0(this.y, this.z, this.A, zg7Var);
    }

    @Override // defpackage.bq6
    public final String toString() {
        StringBuilder sb = new StringBuilder("Captured(");
        sb.append(this.y);
        sb.append(')');
        sb.append(this.A ? "?" : "");
        return sb.toString();
    }

    @Override // defpackage.vn3
    public final List z() {
        return dr1.x;
    }
}
