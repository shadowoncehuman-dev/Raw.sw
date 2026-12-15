package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qi6 extends x80 {
    public final transient byte[][] B;
    public final transient int[] C;

    public qi6(byte[][] bArr, int[] iArr) {
        super(x80.A.x);
        this.B = bArr;
        this.C = iArr;
    }

    @Override // defpackage.x80
    public final String a() {
        return new x80(j()).a();
    }

    @Override // defpackage.x80
    public final x80 b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.B;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.C;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new x80(bArrDigest);
    }

    @Override // defpackage.x80
    public final int c() {
        return this.C[this.B.length - 1];
    }

    @Override // defpackage.x80
    public final String d() {
        return new x80(j()).d();
    }

    @Override // defpackage.x80
    public final byte[] e() {
        return j();
    }

    @Override // defpackage.x80
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x80)) {
            return false;
        }
        x80 x80Var = (x80) obj;
        return x80Var.c() == c() && h(x80Var, c());
    }

    @Override // defpackage.x80
    public final byte f(int i) {
        byte[][] bArr = this.B;
        int length = bArr.length - 1;
        int[] iArr = this.C;
        vv.g(iArr[length], i, 1L);
        int iT = j93.T(this, i);
        return bArr[iT][(i - (iT == 0 ? 0 : iArr[iT - 1])) + iArr[bArr.length + iT]];
    }

    @Override // defpackage.x80
    public final boolean g(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i >= 0 && i <= c() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iT = j93.T(this, i);
            while (i < i4) {
                int[] iArr = this.C;
                int i5 = iT == 0 ? 0 : iArr[iT - 1];
                int i6 = iArr[iT] - i5;
                byte[][] bArr2 = this.B;
                int i7 = iArr[bArr2.length + iT];
                int iMin = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr3 = bArr2[iT];
                bArr3.getClass();
                for (int i9 = 0; i9 < iMin; i9++) {
                    if (bArr3[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += iMin;
                i += iMin;
                iT++;
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.x80
    public final boolean h(x80 x80Var, int i) {
        x80Var.getClass();
        if (c() - i >= 0) {
            int iT = j93.T(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.C;
                int i4 = iT == 0 ? 0 : iArr[iT - 1];
                int i5 = iArr[iT] - i4;
                byte[][] bArr = this.B;
                int i6 = iArr[bArr.length + iT];
                int iMin = Math.min(i, i5 + i4) - i2;
                if (x80Var.g(i3, (i2 - i4) + i6, iMin, bArr[iT])) {
                    i3 += iMin;
                    i2 += iMin;
                    iT++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.x80
    public final int hashCode() {
        int i = this.y;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.B;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.C;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.y = i3;
        return i3;
    }

    @Override // defpackage.x80
    public final x80 i() {
        return new x80(j()).i();
    }

    @Override // defpackage.x80
    public final byte[] j() {
        byte[] bArr = new byte[c()];
        byte[][] bArr2 = this.B;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.C;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            zk.U(bArr2[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.x80
    public final void l(v50 v50Var, int i) {
        int iT = j93.T(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.C;
            int i3 = iT == 0 ? 0 : iArr[iT - 1];
            int i4 = iArr[iT] - i3;
            byte[][] bArr = this.B;
            int i5 = iArr[bArr.length + iT];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            hi6 hi6Var = new hi6(bArr[iT], i6, i6 + iMin, true, false);
            hi6 hi6Var2 = v50Var.x;
            if (hi6Var2 == null) {
                hi6Var.g = hi6Var;
                hi6Var.f = hi6Var;
                v50Var.x = hi6Var;
            } else {
                hi6 hi6Var3 = hi6Var2.g;
                hi6Var3.getClass();
                hi6Var3.b(hi6Var);
            }
            i2 += iMin;
            iT++;
        }
        v50Var.y += (long) i;
    }

    @Override // defpackage.x80
    public final String toString() {
        return new x80(j()).toString();
    }
}
