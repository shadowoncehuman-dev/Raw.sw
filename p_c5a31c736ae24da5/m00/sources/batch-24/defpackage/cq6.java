package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cq6 extends bq6 {
    public final boolean A;
    public final ja4 B;
    public final Function1 C;
    public final eh7 y;
    public final List z;

    public cq6(eh7 eh7Var, List list, boolean z, ja4 ja4Var, Function1 function1) {
        eh7Var.getClass();
        list.getClass();
        ja4Var.getClass();
        this.y = eh7Var;
        this.z = list;
        this.A = z;
        this.B = ja4Var;
        this.C = function1;
        if (!(ja4Var instanceof ut1) || (ja4Var instanceof na7)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + ja4Var + '\n' + eh7Var);
    }

    @Override // defpackage.vn3
    public final ja4 I() {
        return this.B;
    }

    @Override // defpackage.vn3
    public final zg7 J() {
        zg7.y.getClass();
        return zg7.z;
    }

    @Override // defpackage.vn3
    public final eh7 L() {
        return this.y;
    }

    @Override // defpackage.vn3
    public final boolean N() {
        return this.A;
    }

    @Override // defpackage.vn3
    /* JADX INFO: renamed from: S */
    public final vn3 i0(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = (bq6) this.C.invoke(bo3Var);
        return bq6Var == null ? this : bq6Var;
    }

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: i0 */
    public final ln7 S(bo3 bo3Var) {
        bo3Var.getClass();
        bq6 bq6Var = (bq6) this.C.invoke(bo3Var);
        return bq6Var == null ? this : bq6Var;
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: o0 */
    public final bq6 h0(boolean z) {
        if (z == this.A) {
            return this;
        }
        return z ? new sp4(this, 1) : new sp4(this, 0);
    }

    @Override // defpackage.bq6
    /* JADX INFO: renamed from: q0 */
    public final bq6 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return zg7Var.isEmpty() ? this : new eq6(this, zg7Var);
    }

    @Override // defpackage.vn3
    public final List z() {
        return this.z;
    }
}
