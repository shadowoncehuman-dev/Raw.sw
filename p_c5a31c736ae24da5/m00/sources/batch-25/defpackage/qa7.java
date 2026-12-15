package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qa7 {
    public final int a;
    public final int b;
    public float c;
    public final float[] d;
    public float e;

    public qa7(int i, int i2) {
        this.a = i;
        this.b = i2;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i3 > 0 ? 0 : 1;
            while (true) {
                int i6 = this.b;
                if (i5 * i6 < (i6 - i3) * this.a) {
                    i4++;
                    i5++;
                }
            }
            i3++;
        }
        this.d = new float[i4];
    }

    public final void a(int i, int i2, float[] fArr) {
        float[] fArr2;
        double d;
        float[] fArr3 = new float[i];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            fArr2 = this.d;
            int i5 = this.b;
            if (i3 >= i5) {
                break;
            }
            int i6 = 0;
            while (i6 * i5 < (i5 - i3) * this.a) {
                int i7 = 0;
                while (true) {
                    d = 3.141592653589793d;
                    if (i7 >= i) {
                        break;
                    }
                    fArr3[i7] = (float) Math.cos((3.141592653589793d / ((double) i)) * ((double) i6) * ((double) (i7 + 0.5f)));
                    i7++;
                    i5 = i5;
                }
                int i8 = i5;
                int i9 = 0;
                float f = 0.0f;
                while (i9 < i2) {
                    double d2 = d;
                    float[] fArr4 = fArr2;
                    float fCos = (float) Math.cos((d2 / ((double) i2)) * ((double) i3) * ((double) (i9 + 0.5f)));
                    for (int i10 = 0; i10 < i; i10++) {
                        f += fArr[(i9 * i) + i10] * fArr3[i10] * fCos;
                    }
                    i9++;
                    d = d2;
                    fArr2 = fArr4;
                }
                float[] fArr5 = fArr2;
                float f2 = f / (i * i2);
                if (i6 > 0 || i3 > 0) {
                    fArr5[i4] = f2;
                    this.e = Math.max(this.e, Math.abs(f2));
                    i4++;
                } else {
                    this.c = f2;
                }
                i6++;
                i5 = i8;
                fArr2 = fArr5;
            }
            i3++;
        }
        if (this.e > 0.0f) {
            int length = fArr2.length;
            for (int i11 = 0; i11 < length; i11++) {
                fArr2[i11] = ((0.5f / this.e) * fArr2[i11]) + 0.5f;
            }
        }
    }

    public final int b(byte[] bArr, int i, int i2) {
        for (float f : this.d) {
            int i3 = (i2 >> 1) + i;
            bArr[i3] = (byte) ((Math.round(f * 15.0f) << ((i2 & 1) << 2)) | bArr[i3]);
            i2++;
        }
        return i2;
    }
}
