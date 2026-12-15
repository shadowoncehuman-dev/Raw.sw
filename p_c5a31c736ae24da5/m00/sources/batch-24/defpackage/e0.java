package defpackage;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 extends l0 {
    public final byte[] x;

    static {
        new u(2, e0.class);
    }

    public e0(byte[] bArr) {
        if (o(bArr)) {
            p70.s("malformed integer");
            throw null;
        }
        this.x = bArr;
        int length = bArr.length - 1;
        int i = 0;
        while (i < length) {
            byte b = bArr[i];
            i++;
            if (b != (bArr[i] >> 7)) {
                return;
            }
        }
    }

    public static boolean o(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || kd5.a("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (l0Var instanceof e0) {
            return Arrays.equals(this.x, ((e0) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        no2Var.j0(2, z, this.x);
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

    public final String toString() {
        return new BigInteger(this.x).toString();
    }
}
