package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gp2 {
    public final float[] a;
    public final int[] b;

    public gp2(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(gp2 gp2Var) {
        int i = 0;
        while (true) {
            int[] iArr = gp2Var.b;
            if (i >= iArr.length) {
                return;
            }
            this.a[i] = gp2Var.a[i];
            this.b[i] = iArr[i];
            i++;
        }
    }

    public final gp2 b(float[] fArr) {
        int iJ;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iJ = iArr2[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iJ = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    iJ = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    iJ = x78.j((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                }
            }
            iArr[i] = iJ;
        }
        return new gp2(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gp2.class != obj.getClass()) {
            return false;
        }
        gp2 gp2Var = (gp2) obj;
        return Arrays.equals(this.a, gp2Var.a) && Arrays.equals(this.b, gp2Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }
}
