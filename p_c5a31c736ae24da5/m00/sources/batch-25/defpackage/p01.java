package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p01 extends l0 {
    public final byte[] x;

    static {
        new u(1, p01.class);
    }

    public p01(byte[] bArr) {
        if (bArr != null) {
            this.x = bArr;
        } else {
            of7.p("'contents' cannot be null");
            throw null;
        }
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof p01) {
            return Arrays.equals(this.x, ((p01) l0Var).x);
        }
        return false;
    }

    public final void h(no2 no2Var, boolean z) {
        no2Var.j0(25, z, this.x);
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
}
