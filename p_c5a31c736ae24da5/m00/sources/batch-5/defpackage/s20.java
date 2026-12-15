package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s20 implements i21 {
    public final String x;
    public final int y;
    public final int z;

    public s20(String str, int i, int i2) {
        this.x = str;
        this.y = i;
        this.z = i2;
    }

    public final Class b() {
        return Bitmap.class;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0216 */
    public final void d(ib5 ib5Var, h21 h21Var) {
        Bitmap bitmapCreateBitmap;
        double[] dArr;
        double[] dArr2;
        int i;
        int i2;
        char c;
        float[] fArr;
        ib5Var.getClass();
        HashMap map = z20.a;
        String str = this.x;
        if (str != null) {
            int i3 = 6;
            if (str.length() < 6) {
                bitmapCreateBitmap = null;
            } else {
                int i4 = 0;
                char c2 = 1;
                int iA = z20.a(0, 1, str);
                int i5 = (iA % 9) + 1;
                int i6 = (iA / 9) + 1;
                if (str.length() != (i5 * 2 * i6) + 4) {
                    bitmapCreateBitmap = null;
                } else {
                    int i7 = 2;
                    float fA = (z20.a(1, 2, str) + 1) / 166.0f;
                    int i8 = i5 * i6;
                    float[][] fArr2 = new float[i8][];
                    int i9 = 0;
                    while (i9 < i8) {
                        if (i9 == 0) {
                            int iA2 = z20.a(i7, i3, str);
                            i = i4;
                            float fQ = eo7.Q(iA2 >> 16);
                            float fQ2 = eo7.Q((iA2 >> 8) & 255);
                            float fQ3 = eo7.Q(iA2 & 255);
                            fArr = new float[3];
                            fArr[i] = fQ;
                            fArr[c2] = fQ2;
                            fArr[i7] = fQ3;
                            c = c2;
                            i2 = i7;
                        } else {
                            i = i4;
                            int i10 = i9 * 2;
                            int iA3 = z20.a(i10 + 4, i10 + i3, str);
                            float f = 1.0f * fA;
                            float f2 = ((iA3 / 361) - 9) / 9.0f;
                            i2 = i7;
                            float fCopySign = Math.copySign((float) Math.pow(f2, 2.0d), f2) * f;
                            float f3 = (((iA3 / 19) % 19) - 9) / 9.0f;
                            c = c2;
                            float fCopySign2 = Math.copySign((float) Math.pow(f3, 2.0d), f3) * f;
                            float f4 = ((iA3 % 19) - 9) / 9.0f;
                            float fCopySign3 = Math.copySign((float) Math.pow(f4, 2.0d), f4) * f;
                            fArr = new float[3];
                            fArr[i] = fCopySign;
                            fArr[c] = fCopySign2;
                            fArr[i2] = fCopySign3;
                        }
                        fArr2[i9] = fArr;
                        i9++;
                        i4 = i;
                        i6 = i6;
                        i7 = i2;
                        fA = fA;
                        c2 = c;
                        i3 = 6;
                    }
                    int i11 = i4;
                    char c3 = c2;
                    int i12 = i6;
                    int i13 = i7;
                    HashMap map2 = z20.b;
                    HashMap map3 = z20.a;
                    int i14 = this.y;
                    int i15 = this.z;
                    int[] iArr = new int[i14 * i15];
                    int i16 = i14 * i5;
                    boolean zContainsKey = map3.containsKey(Integer.valueOf(i16));
                    boolean z = !zContainsKey;
                    if (zContainsKey) {
                        Object obj = map3.get(Integer.valueOf(i16));
                        obj.getClass();
                        dArr = (double[]) obj;
                    } else {
                        dArr = new double[i16];
                        map3.put(Integer.valueOf(i16), dArr);
                    }
                    double[] dArr3 = dArr;
                    int i17 = i15 * i12;
                    boolean zContainsKey2 = map2.containsKey(Integer.valueOf(i17));
                    boolean z2 = !zContainsKey2;
                    if (zContainsKey2) {
                        Object obj2 = map2.get(Integer.valueOf(i17));
                        obj2.getClass();
                        dArr2 = (double[]) obj2;
                    } else {
                        dArr2 = new double[i17];
                        map2.put(Integer.valueOf(i17), dArr2);
                    }
                    int i18 = i11;
                    while (i18 < i15) {
                        int i19 = i11;
                        while (i19 < i14) {
                            float f5 = 0.0f;
                            int i20 = i15;
                            float f6 = 0.0f;
                            float f7 = 0.0f;
                            float[][] fArr3 = fArr2;
                            int i21 = i12;
                            int i22 = i11;
                            while (i22 < i21) {
                                float f8 = f7;
                                int i23 = i11;
                                while (i23 < i5) {
                                    double dB = z20.b(dArr3, z, i23, i5, i19, i14);
                                    float[][] fArr4 = fArr3;
                                    int i24 = i21;
                                    int i25 = i18;
                                    int i26 = i19;
                                    double[] dArr4 = dArr2;
                                    int i27 = i14;
                                    boolean z3 = z2;
                                    double dB2 = z20.b(dArr4, z3, i22, i24, i25, i20);
                                    float f9 = f5;
                                    int i28 = i20;
                                    float f10 = f6;
                                    float f11 = (float) (dB * dB2);
                                    float[] fArr5 = fArr4[(i22 * i5) + i23];
                                    float f12 = (fArr5[i11] * f11) + f9;
                                    float f13 = (fArr5[c3] * f11) + f10;
                                    f8 = (fArr5[i13] * f11) + f8;
                                    i23++;
                                    fArr3 = fArr4;
                                    i21 = i24;
                                    f6 = f13;
                                    f5 = f12;
                                    i20 = i28;
                                    z2 = z3;
                                    i14 = i27;
                                    dArr2 = dArr4;
                                    i19 = i26;
                                    i18 = i25;
                                }
                                int i29 = i18;
                                int i30 = i19;
                                double[] dArr5 = dArr2;
                                i22++;
                                fArr3 = fArr3;
                                i21 = i21;
                                f5 = f5;
                                f7 = f8;
                                i20 = i20;
                                z2 = z2;
                                i14 = i14;
                                dArr2 = dArr5;
                                i19 = i30;
                                i18 = i29;
                            }
                            float[][] fArr6 = fArr3;
                            int i31 = i21;
                            int i32 = i18;
                            int i33 = i19;
                            double[] dArr6 = dArr2;
                            int i34 = i14;
                            iArr[(i34 * i32) + i33] = Color.rgb(z20.c(f5), z20.c(f6), z20.c(f7));
                            fArr2 = fArr6;
                            i15 = i20;
                            z2 = z2;
                            i14 = i34;
                            dArr2 = dArr6;
                            i19 = i33 + 1;
                            i18 = i32;
                            i12 = i31;
                        }
                        double[] dArr7 = dArr2;
                        i18++;
                        i15 = i15;
                        z2 = z2;
                        i12 = i12;
                        i14 = i14;
                        dArr2 = dArr7;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(iArr, i14, i15, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                }
            }
        } else {
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            h21Var.e(new a30(dr0.j("Cannot decode provided blurhash '", str, "'"), null));
        } else {
            h21Var.s(bitmapCreateBitmap);
        }
    }

    public final u21 f() {
        return u21.x;
    }

    public final void c() {
    }

    public final void cancel() {
    }
}
