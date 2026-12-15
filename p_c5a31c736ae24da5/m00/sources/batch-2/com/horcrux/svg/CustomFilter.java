package com.horcrux.svg;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CustomFilter {
    public static Bitmap apply(Bitmap bitmap, Bitmap bitmap2, bz0 bz0Var) {
        int[] iArr;
        int[] iArr2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr3 = new int[i];
        int[] iArr4 = new int[i];
        int[] iArr5 = new int[i];
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f};
        try {
            bitmap.getPixels(iArr3, 0, width, 0, 0, width, height);
            iArr = iArr3;
            iArr2 = iArr4;
            try {
                bitmap2.getPixels(iArr2, 0, width, 0, 0, width, height);
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused) {
            }
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused2) {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = (i2 * width) + i3;
                int i5 = iArr[i4];
                fArr[0] = ((i5 >> 24) & 255) / 255.0f;
                fArr[1] = ((i5 >> 16) & 255) / 255.0f;
                fArr[2] = ((i5 >> 8) & 255) / 255.0f;
                fArr[3] = (i5 & 255) / 255.0f;
                int i6 = iArr2[i4];
                fArr2[0] = ((i6 >> 24) & 255) / 255.0f;
                fArr2[1] = ((i6 >> 16) & 255) / 255.0f;
                fArr2[2] = ((i6 >> 8) & 255) / 255.0f;
                fArr2[3] = (i6 & 255) / 255.0f;
                ((x61) bz0Var).getClass();
                float f = fArr[0];
                float f2 = 1.0f - f;
                float f3 = fArr2[0];
                float f4 = 1.0f - f3;
                float f5 = fArr[1] * f;
                float f6 = fArr2[1];
                float f7 = (f5 * f6 * f3) + (f6 * f3 * f2) + (f4 * f5);
                float f8 = fArr[2] * f;
                float f9 = fArr2[2];
                float f10 = fArr[3] * f;
                float f11 = fArr2[3];
                iArr5[i4] = normalizeFromFloats(new float[]{1.0f - (f4 * f2), f7, (f8 * f9 * f3) + (f9 * f3 * f2) + (f4 * f8), (f10 * f11 * f3) + (f11 * f3 * f2) + (f4 * f10)});
            }
        }
        return Bitmap.createBitmap(iArr5, width, height, Bitmap.Config.ARGB_8888);
    }

    public static int normalizeFromFloat(float f) {
        return Math.min(255, Math.max(0, Math.round(f * 255.0f)));
    }

    public static int normalizeFromFloats(float[] fArr) {
        if (fArr.length < 4 || normalizeFromFloat(fArr[0]) <= 0) {
            return 0;
        }
        return normalizeFromFloat(fArr[3] / fArr[0]) | (normalizeFromFloat(fArr[0]) << 24) | (normalizeFromFloat(fArr[1] / fArr[0]) << 16) | (normalizeFromFloat(fArr[2] / fArr[0]) << 8);
    }
}
