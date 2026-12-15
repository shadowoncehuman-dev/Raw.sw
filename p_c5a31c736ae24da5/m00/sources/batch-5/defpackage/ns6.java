package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.lang.reflect.Array;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ns6 extends z10 {
    public final int b;

    public ns6(int i) {
        this.b = i;
    }

    public final void b(MessageDigest messageDigest) {
        messageDigest.getClass();
        messageDigest.update(os6.a);
        byte[] bytes = (this.b + ",4").getBytes(qf0.a);
        bytes.getClass();
        messageDigest.update(bytes);
    }

    public final Bitmap c(x10 x10Var, Bitmap bitmap, int i, int i2) {
        int i3;
        x10Var.getClass();
        bitmap.getClass();
        int i4 = this.b;
        if (i4 < 1) {
            return bitmap;
        }
        int iMax = Math.max(1, 4);
        Bitmap bitmapH = x10Var.h(Math.max(1, bitmap.getWidth() / iMax), Math.max(1, bitmap.getHeight() / iMax), Bitmap.Config.ARGB_8888);
        bitmapH.getClass();
        bitmapH.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapH);
        float f = 1.0f / iMax;
        canvas.scale(f, f);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
        if (i4 < 1) {
            bitmapH = null;
        } else {
            int width = bitmapH.getWidth();
            int height = bitmapH.getHeight();
            int i5 = width * height;
            int[] iArr = new int[i5];
            bitmapH.getPixels(iArr, 0, width, 0, 0, width, height);
            int i6 = width - 1;
            int i7 = height - 1;
            int i8 = i4 + i4;
            int i9 = i8 + 1;
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            int[] iArr4 = new int[i5];
            int[] iArr5 = new int[Math.max(width, height)];
            int i10 = (i8 + 2) >> 1;
            int i11 = i10 * i10;
            int i12 = i11 * 256;
            int[] iArr6 = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                iArr6[i14] = i14 / i11;
            }
            int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i9, 3);
            int i15 = i4 + 1;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i16 < height) {
                int[] iArr8 = iArr4;
                int i19 = -i4;
                int i20 = i13;
                int i21 = i20;
                int i22 = i21;
                int i23 = i22;
                int i24 = i23;
                int i25 = i24;
                int i26 = i25;
                int i27 = i26;
                int i28 = i27;
                while (i19 <= i4) {
                    int[] iArr9 = iArr6;
                    int[][] iArr10 = iArr7;
                    int i29 = i13;
                    int i30 = iArr[Math.min(i6, Math.max(i19, i29)) + i17];
                    int[] iArr11 = iArr10[i19 + i4];
                    iArr11[i29] = (i30 & 16711680) >> 16;
                    iArr11[1] = (i30 & 65280) >> 8;
                    iArr11[2] = i30 & 255;
                    int iAbs = i15 - Math.abs(i19);
                    int i31 = iArr11[i29];
                    int i32 = (i31 * iAbs) + i20;
                    int i33 = iArr11[1];
                    i21 = (i33 * iAbs) + i21;
                    int i34 = iArr11[2];
                    i22 = (iAbs * i34) + i22;
                    if (i19 > 0) {
                        i26 += i31;
                        i27 += i33;
                        i28 += i34;
                    } else {
                        i23 += i31;
                        i24 += i33;
                        i25 += i34;
                    }
                    i19++;
                    i20 = i32;
                    iArr6 = iArr9;
                    iArr7 = iArr10;
                    i13 = 0;
                }
                int[] iArr12 = iArr6;
                int[][] iArr13 = iArr7;
                int i35 = i20;
                int i36 = i4;
                int i37 = 0;
                while (i37 < width) {
                    iArr2[i17] = iArr12[i35];
                    iArr3[i17] = iArr12[i21];
                    iArr8[i17] = iArr12[i22];
                    int i38 = i35 - i23;
                    int i39 = i21 - i24;
                    int i40 = i22 - i25;
                    int[] iArr14 = iArr13[((i36 - i4) + i9) % i9];
                    int i41 = i23 - iArr14[0];
                    int i42 = i24 - iArr14[1];
                    int i43 = i25 - iArr14[2];
                    if (i16 == 0) {
                        i3 = i37;
                        iArr5[i3] = Math.min(i37 + i4 + 1, i6);
                    } else {
                        i3 = i37;
                    }
                    int i44 = iArr[i18 + iArr5[i3]];
                    int i45 = (i44 & 16711680) >> 16;
                    iArr14[0] = i45;
                    int i46 = (i44 & 65280) >> 8;
                    iArr14[1] = i46;
                    int i47 = i44 & 255;
                    iArr14[2] = i47;
                    int i48 = i26 + i45;
                    int i49 = i27 + i46;
                    int i50 = i28 + i47;
                    i35 = i38 + i48;
                    i21 = i39 + i49;
                    i22 = i40 + i50;
                    i36 = (i36 + 1) % i9;
                    int[] iArr15 = iArr13[i36 % i9];
                    int i51 = iArr15[0];
                    i23 = i41 + i51;
                    int i52 = iArr15[1];
                    i24 = i42 + i52;
                    int i53 = iArr15[2];
                    i25 = i43 + i53;
                    i26 = i48 - i51;
                    i27 = i49 - i52;
                    i28 = i50 - i53;
                    i17++;
                    i37 = i3 + 1;
                }
                i18 += width;
                i16++;
                iArr4 = iArr8;
                iArr6 = iArr12;
                iArr7 = iArr13;
                i13 = 0;
            }
            int[] iArr16 = iArr4;
            int[] iArr17 = iArr6;
            int[][] iArr18 = iArr7;
            int i54 = 0;
            while (i54 < width) {
                int i55 = -i4;
                int i56 = i54;
                int i57 = i55 * width;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                int i62 = 0;
                int i63 = 0;
                int i64 = 0;
                int i65 = 0;
                int i66 = 0;
                while (i55 <= i4) {
                    int i67 = i4;
                    int iMax2 = Math.max(0, i57) + i56;
                    int[] iArr19 = iArr18[i55 + i67];
                    iArr19[0] = iArr2[iMax2];
                    iArr19[1] = iArr3[iMax2];
                    iArr19[2] = iArr16[iMax2];
                    int iAbs2 = i15 - Math.abs(i55);
                    int i68 = (iArr2[iMax2] * iAbs2) + i58;
                    i59 = (iArr3[iMax2] * iAbs2) + i59;
                    i60 = (iArr16[iMax2] * iAbs2) + i60;
                    if (i55 > 0) {
                        i64 += iArr19[0];
                        i65 += iArr19[1];
                        i66 += iArr19[2];
                    } else {
                        i61 += iArr19[0];
                        i62 += iArr19[1];
                        i63 += iArr19[2];
                    }
                    if (i55 < i7) {
                        i57 += width;
                    }
                    i55++;
                    i4 = i67;
                    i58 = i68;
                }
                int i69 = i4;
                int i70 = i58;
                int i71 = i56;
                int i72 = i69;
                for (int i73 = 0; i73 < height; i73++) {
                    iArr[i71] = (iArr[i71] & (-16777216)) | (iArr17[i70] << 16) | (iArr17[i59] << 8) | iArr17[i60];
                    int i74 = i70 - i61;
                    int i75 = i59 - i62;
                    int i76 = i60 - i63;
                    int[] iArr20 = iArr18[((i72 - i69) + i9) % i9];
                    int i77 = i61 - iArr20[0];
                    int i78 = i62 - iArr20[1];
                    int i79 = i63 - iArr20[2];
                    if (i56 == 0) {
                        iArr5[i73] = Math.min(i73 + i15, i7) * width;
                    }
                    int i80 = i56 + iArr5[i73];
                    int i81 = iArr2[i80];
                    iArr20[0] = i81;
                    int i82 = iArr3[i80];
                    iArr20[1] = i82;
                    int i83 = iArr16[i80];
                    iArr20[2] = i83;
                    int i84 = i64 + i81;
                    int i85 = i65 + i82;
                    int i86 = i66 + i83;
                    i70 = i74 + i84;
                    i59 = i75 + i85;
                    i60 = i76 + i86;
                    i72 = (i72 + 1) % i9;
                    int[] iArr21 = iArr18[i72];
                    int i87 = iArr21[0];
                    i61 = i77 + i87;
                    int i88 = iArr21[1];
                    i62 = i78 + i88;
                    int i89 = iArr21[2];
                    i63 = i79 + i89;
                    i64 = i84 - i87;
                    i65 = i85 - i88;
                    i66 = i86 - i89;
                    i71 += width;
                }
                i54 = i56 + 1;
                i4 = i69;
            }
            bitmapH.setPixels(iArr, 0, width, 0, 0, width, height);
        }
        bitmapH.getClass();
        return bitmapH;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ns6) && ((ns6) obj).b == this.b;
    }

    public final int hashCode() {
        return (this.b * 1000) + 1579510388;
    }
}
