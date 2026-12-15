package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gv extends i0 {
    public final int A;
    public final i0[] B;

    public gv(byte[] bArr, i0[] i0VarArr) {
        super(bArr);
        this.B = i0VarArr;
        this.A = 1000;
    }

    public static byte[] o(i0[] i0VarArr) {
        int length = i0VarArr.length;
        if (length == 0) {
            return i0.z;
        }
        if (length == 1) {
            return i0VarArr[0].x;
        }
        int length2 = 0;
        for (i0 i0Var : i0VarArr) {
            length2 += i0Var.x.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (i0 i0Var2 : i0VarArr) {
            byte[] bArr2 = i0Var2.x;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        no2Var.m0(36, z);
        no2Var.f0(StringScratchKt.STRING_SCRATCH_MIN_CAPACITY);
        i0[] i0VarArr = this.B;
        if (i0VarArr == null) {
            int i = 0;
            while (true) {
                byte[] bArr = this.x;
                if (i >= bArr.length) {
                    break;
                }
                int iMin = Math.min(bArr.length - i, this.A);
                no2Var.m0(4, true);
                no2Var.h0(iMin);
                no2Var.g0(bArr, i, iMin);
                i += iMin;
            }
        } else {
            no2Var.o0(i0VarArr);
        }
        no2Var.f0(0);
        no2Var.f0(0);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return true;
    }

    @Override // defpackage.l0
    public final int j(boolean z) {
        int iJ = z ? 4 : 3;
        i0[] i0VarArr = this.B;
        if (i0VarArr != null) {
            for (i0 i0Var : i0VarArr) {
                iJ += i0Var.j(true);
            }
            return iJ;
        }
        byte[] bArr = this.x;
        int length = bArr.length;
        int i = this.A;
        int i2 = length / i;
        int iX = (no2.X(i, true) * i2) + iJ;
        int length2 = bArr.length - (i2 * i);
        return length2 > 0 ? no2.X(length2, true) + iX : iX;
    }
}
