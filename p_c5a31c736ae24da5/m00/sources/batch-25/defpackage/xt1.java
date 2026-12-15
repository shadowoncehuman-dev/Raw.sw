package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xt1 extends bq6 {
    public final zt1 A;
    public final List B;
    public final boolean C;
    public final String[] D;
    public final String E;
    public final eh7 y;
    public final ut1 z;

    public xt1(eh7 eh7Var, ut1 ut1Var, zt1 zt1Var, List list, boolean z, String... strArr) {
        zt1Var.getClass();
        list.getClass();
        this.y = eh7Var;
        this.z = ut1Var;
        this.A = zt1Var;
        this.B = list;
        this.C = z;
        this.D = strArr;
        String str = zt1Var.x;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.E = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public final ja4 I() {
        return this.z;
    }

    public final zg7 J() {
        zg7.y.getClass();
        return zg7.z;
    }

    public final eh7 L() {
        return this.y;
    }

    public final boolean N() {
        return this.C;
    }

    public final vn3 S(bo3 bo3Var) {
        bo3Var.getClass();
        return this;
    }

    public final ln7 i0(bo3 bo3Var) {
        bo3Var.getClass();
        return this;
    }

    public final ln7 k0(zg7 zg7Var) {
        zg7Var.getClass();
        return this;
    }

    public final bq6 o0(boolean z) {
        String[] strArr = this.D;
        return new xt1(this.y, this.z, this.A, this.B, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final bq6 q0(zg7 zg7Var) {
        zg7Var.getClass();
        return this;
    }

    public final List z() {
        return this.B;
    }
}
