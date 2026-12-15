package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dv extends v {
    public final int A;
    public final v[] B;

    public dv(v[] vVarArr) {
        super(r(vVarArr));
        this.B = vVarArr;
        this.A = 1000;
    }

    public static byte[] r(v[] vVarArr) {
        int length = vVarArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return vVarArr[0].x;
        }
        int i = length - 1;
        int length2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr = vVarArr[i2].x;
            if (bArr[0] != 0) {
                p70.s("only the last nested bitstring can have padding");
                return null;
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = vVarArr[i].x;
        byte b = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b;
        int i3 = 1;
        for (v vVar : vVarArr) {
            byte[] bArr4 = vVar.x;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i3, length3);
            i3 += length3;
        }
        return bArr3;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        boolean zI = i();
        byte[] bArr = this.x;
        if (!zI) {
            int length = bArr.length;
            no2Var.m0(3, z);
            no2Var.h0(length);
            no2Var.g0(bArr, 0, length);
            return;
        }
        no2Var.m0(35, z);
        no2Var.f0(StringScratchKt.STRING_SCRATCH_MIN_CAPACITY);
        v[] vVarArr = this.B;
        if (vVarArr != null) {
            no2Var.o0(vVarArr);
        } else if (bArr.length >= 2) {
            byte b = bArr[0];
            int length2 = bArr.length;
            int i = length2 - 1;
            int i2 = this.A;
            int i3 = i2 - 1;
            while (i > i3) {
                no2Var.f0(3);
                no2Var.h0(i2);
                no2Var.f0(0);
                no2Var.g0(bArr, length2 - i, i3);
                i -= i3;
            }
            no2Var.f0(3);
            no2Var.h0(i + 1);
            no2Var.f0(b);
            no2Var.g0(bArr, length2 - i, i);
        }
        no2Var.f0(0);
        no2Var.f0(0);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return this.B != null || this.x.length > this.A;
    }

    @Override // defpackage.l0
    public final int j(boolean z) {
        boolean zI = i();
        byte[] bArr = this.x;
        if (!zI) {
            return no2.X(bArr.length, z);
        }
        int iJ = z ? 4 : 3;
        v[] vVarArr = this.B;
        if (vVarArr != null) {
            for (v vVar : vVarArr) {
                iJ += vVar.j(true);
            }
            return iJ;
        }
        if (bArr.length < 2) {
            return iJ;
        }
        int length = bArr.length - 2;
        int i = this.A;
        int i2 = i - 1;
        int i3 = length / i2;
        return no2.X(bArr.length - (i2 * i3), true) + (no2.X(i, true) * i3) + iJ;
    }

    public dv(byte[] bArr, int i) {
        super(bArr, i);
        this.B = null;
        this.A = 1000;
    }
}
