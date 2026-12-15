package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 extends l0 {
    public static final a0[] y = new a0[12];
    public final byte[] x;

    public a0(byte[] bArr, boolean z) {
        if (e0.o(bArr)) {
            p70.s("malformed enumerated");
            throw null;
        }
        int i = 0;
        if ((bArr[0] & 128) != 0) {
            p70.s("enumerated must be non-negative");
            throw null;
        }
        this.x = z ? bj2.f(bArr) : bArr;
        int length = bArr.length - 1;
        while (i < length) {
            byte b = bArr[i];
            i++;
            if (b != (bArr[i] >> 7)) {
                return;
            }
        }
    }

    public static a0 o(byte[] bArr, boolean z) {
        if (bArr.length > 1) {
            return new a0(bArr, z);
        }
        if (bArr.length == 0) {
            p70.s("ENUMERATED has zero length");
            return null;
        }
        int i = bArr[0] & 255;
        if (i >= 12) {
            return new a0(bArr, z);
        }
        a0[] a0VarArr = y;
        a0 a0Var = a0VarArr[i];
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(bArr, z);
        a0VarArr[i] = a0Var2;
        return a0Var2;
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (l0Var instanceof a0) {
            return Arrays.equals(this.x, ((a0) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        no2Var.j0(10, z, this.x);
    }

    @Override // defpackage.l0
    public final int hashCode() {
        return bj2.j(this.x);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.l0
    public final int j(boolean z) {
        return no2.X(this.x.length, z);
    }
}
