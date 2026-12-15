package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n01 extends l0 {
    public final byte[] x;

    public n01(byte[] bArr) {
        this.x = bArr;
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof n01) {
            return Arrays.equals(this.x, ((n01) l0Var).x);
        }
        return false;
    }

    public final void h(no2 no2Var, boolean z) {
        no2Var.j0(27, z, this.x);
    }

    public final int hashCode() {
        return bj2.j(this.x);
    }

    public final boolean i() {
        return false;
    }

    public final int j(boolean z) {
        return no2.X(this.x.length, z);
    }

    public final String toString() {
        return k17.a(this.x);
    }
}
