package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p0 extends l0 {
    public final byte[] x;

    public p0(byte[] bArr) {
        byte b;
        byte b2;
        if (bArr.length < 2) {
            p70.s("UTCTime string too short");
            throw null;
        }
        this.x = bArr;
        if (bArr.length <= 0 || (b = bArr[0]) < 48 || b > 57 || bArr.length <= 1 || (b2 = bArr[1]) < 48 || b2 > 57) {
            p70.s("illegal characters in UTCTime string");
            throw null;
        }
    }

    public final boolean g(l0 l0Var) {
        if (!(l0Var instanceof p0)) {
            return false;
        }
        return Arrays.equals(this.x, ((p0) l0Var).x);
    }

    public final void h(no2 no2Var, boolean z) {
        no2Var.j0(23, z, this.x);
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
