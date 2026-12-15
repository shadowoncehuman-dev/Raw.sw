package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ml1 {
    public static final dy4 f = dy4.a(q51.z, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final dy4 g = dy4.b("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final dy4 h;
    public static final dy4 i;
    public static final vo4 j;
    public static final ArrayDeque k;
    public final x10 a;
    public final DisplayMetrics b;
    public final c71 c;
    public final ArrayList d;
    public final yq2 e = yq2.a();

    static {
        jl1 jl1Var = kl1.a;
        Boolean bool = Boolean.FALSE;
        h = dy4.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        i = dy4.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        j = new vo4(22);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        k = new ArrayDeque(0);
    }

    public ml1(ArrayList arrayList, DisplayMetrics displayMetrics, x10 x10Var, c71 c71Var) {
        this.d = arrayList;
        xq7.j(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        xq7.j(x10Var, "Argument must not be null");
        this.a = x10Var;
        xq7.j(c71Var, "Argument must not be null");
        this.c = c71Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap c(defpackage.y13 r9, android.graphics.BitmapFactory.Options r10, defpackage.ll1 r11, x10 r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r11.c()
            r9.n()
        Lc:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = qe7.b
            r4.lock()
            android.graphics.Bitmap r9 = r9.i(r10)     // Catch: java.lang.IllegalArgumentException -> L1f java.lang.Throwable -> L66
            r4.unlock()
            return r9
        L1f:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = dr0.n(r1, r6, r2, r7, r8)     // Catch: java.lang.Throwable -> L66
            r1.append(r3)     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L66
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = d(r2)     // Catch: java.lang.Throwable -> L66
            r1.append(r2)     // Catch: java.lang.Throwable -> L66
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L66
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L66
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L50
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch: java.lang.Throwable -> L66
        L50:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L65
            r12.g(r0)     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L66
            r0 = 0
            r10.inBitmap = r0     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L66
            android.graphics.Bitmap r9 = c(r9, r10, r11, r12)     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L66
            java.util.concurrent.locks.Lock r10 = qe7.b
            r10.unlock()
            return r9
        L64:
            throw r5     // Catch: java.lang.Throwable -> L66
        L65:
            throw r5     // Catch: java.lang.Throwable -> L66
        L66:
            r9 = move-exception
            java.util.concurrent.locks.Lock r10 = qe7.b
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml1.c(y13, android.graphics.BitmapFactory$Options, ll1, x10):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final y10 a(y13 y13Var, int i2, int i3, hy4 hy4Var, ll1 ll1Var) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.c.h(65536, byte[].class);
        synchronized (ml1.class) {
            arrayDeque = k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        q51 q51Var = (q51) hy4Var.c(f);
        na5 na5Var = (na5) hy4Var.c(g);
        kl1 kl1Var = (kl1) hy4Var.c(kl1.e);
        boolean zBooleanValue = ((Boolean) hy4Var.c(h)).booleanValue();
        dy4 dy4Var = i;
        try {
            y10 y10VarB = y10.b(this.a, b(y13Var, options, kl1Var, q51Var, na5Var, hy4Var.c(dy4Var) != null && ((Boolean) hy4Var.c(dy4Var)).booleanValue(), i2, i3, zBooleanValue, ll1Var));
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return y10VarB;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.c.m(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0389 */
    /* JADX WARN: Code duplicated, block: B:160:0x0394 */
    public final Bitmap b(y13 y13Var, BitmapFactory.Options options, kl1 kl1Var, q51 q51Var, na5 na5Var, boolean z, int i2, int i3, boolean z2, ll1 ll1Var) {
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        String str;
        String str2;
        x10 x10Var;
        int i8;
        int i9;
        x10 x10Var2;
        Bitmap.Config config;
        boolean zHasAlpha;
        int i10;
        int i11;
        int iFloor;
        int iFloor2;
        int iRound;
        int iRound2;
        int i12 = hx3.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        x10 x10Var3 = this.a;
        c(y13Var, options, ll1Var, x10Var3);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i13 = iArr[0];
        int i14 = iArr[1];
        String str3 = options.outMimeType;
        boolean z4 = (i13 == -1 || i14 == -1) ? false : z;
        int iE = y13Var.e();
        switch (iE) {
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                i4 = 180;
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                i4 = 90;
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                i4 = 270;
                break;
            default:
                i4 = 0;
                break;
        }
        switch (iE) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            case ma5.LONG_FIELD_NUMBER /* 4 */:
            case ma5.STRING_FIELD_NUMBER /* 5 */:
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        if (i2 != Integer.MIN_VALUE) {
            i5 = 270;
            i6 = i2;
        } else if (i4 != 90) {
            i5 = 270;
            if (i4 == 270) {
                i6 = i14;
            } else {
                i6 = i13;
            }
        } else {
            i5 = 270;
            i6 = i14;
        }
        if (i3 == Integer.MIN_VALUE) {
            i7 = (i4 == 90 || i4 == i5) ? i13 : i14;
        } else {
            i7 = i3;
        }
        ImageHeaderParser.ImageType imageTypeO = y13Var.o();
        boolean z5 = z4;
        if (i13 <= 0 || i14 <= 0) {
            str = ", density: ";
            str2 = ", target density: ";
            x10Var = x10Var3;
            i8 = i6;
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageTypeO + " with target [" + i8 + "x" + i7 + "]");
            }
        } else {
            if (i4 == 90 || i4 == 270) {
                i10 = i14;
                i11 = i13;
            } else {
                i11 = i14;
                i10 = i13;
            }
            i8 = i6;
            float fB = kl1Var.b(i10, i11, i8, i7);
            if (fB <= 0.0f) {
                StringBuilder sb = new StringBuilder("Cannot scale with factor: ");
                sb.append(fB);
                sb.append(" from: ");
                sb.append(kl1Var);
                sb.append(", source: [");
                dr0.r(sb, i13, "x", i14, "], target: [");
                sb.append(i8);
                sb.append("x");
                sb.append(i7);
                sb.append("]");
                throw new IllegalArgumentException(sb.toString());
            }
            int iA = kl1Var.a(i10, i11, i8, i7);
            if (iA == 0) {
                p70.s("Cannot round with null rounding");
                return null;
            }
            int i15 = i4;
            float f2 = i10;
            int i16 = i10;
            float f3 = i11;
            int i17 = i11;
            int i18 = (int) (((double) (fB * f3)) + 0.5d);
            int i19 = i16 / ((int) (((double) (fB * f2)) + 0.5d));
            int i20 = i17 / i18;
            int iMax = Math.max(1, Integer.highestOneBit(iA == 1 ? Math.max(i19, i20) : Math.min(i19, i20)));
            if (iA == 1 && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageTypeO == ImageHeaderParser.ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                float f4 = f3 / fMin;
                iFloor = (int) Math.ceil(f2 / fMin);
                iFloor2 = (int) Math.ceil(f4);
                int i21 = iMax / 8;
                if (i21 > 0) {
                    iFloor /= i21;
                    iFloor2 /= i21;
                }
                int i22 = iFloor2;
                iRound2 = iFloor;
                iRound = i22;
            } else if (imageTypeO == ImageHeaderParser.ImageType.PNG || imageTypeO == ImageHeaderParser.ImageType.PNG_A) {
                float f5 = iMax;
                float f6 = f3 / f5;
                iFloor = (int) Math.floor(f2 / f5);
                iFloor2 = (int) Math.floor(f6);
                int i23 = iFloor2;
                iRound2 = iFloor;
                iRound = i23;
            } else if (imageTypeO.isWebp()) {
                float f7 = iMax;
                iRound2 = Math.round(f2 / f7);
                iRound = Math.round(f3 / f7);
            } else if (i16 % iMax == 0 && i17 % iMax == 0) {
                iRound2 = i16 / iMax;
                iRound = i17 / iMax;
            } else {
                options.inJustDecodeBounds = true;
                c(y13Var, options, ll1Var, x10Var3);
                options.inJustDecodeBounds = false;
                int[] iArr2 = {options.outWidth, options.outHeight};
                int i24 = iArr2[0];
                iRound = iArr2[1];
                iRound2 = i24;
            }
            x10Var = x10Var3;
            double dB = kl1Var.b(iRound2, iRound, i8, i7);
            int iRound3 = (int) Math.round((dB <= 1.0d ? dB : 1.0d / dB) * 2.147483647E9d);
            int i25 = (int) ((((double) iRound3) * dB) + 0.5d);
            float f8 = i25 / iRound3;
            int i26 = iMax;
            int i27 = iRound;
            options.inTargetDensity = (int) (((dB / ((double) f8)) * ((double) i25)) + 0.5d);
            int iRound4 = (int) Math.round((dB <= 1.0d ? dB : 1.0d / dB) * 2.147483647E9d);
            options.inDensity = iRound4;
            int i28 = options.inTargetDensity;
            if (i28 <= 0 || iRound4 <= 0 || i28 == iRound4) {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            } else {
                options.inScaled = true;
            }
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbN = dr0.n(i13, "Calculate scaling, source: [", i14, "x", "], degreesToRotate: ");
                dr0.r(sbN, i15, ", target: [", i8, "x");
                dr0.r(sbN, i7, "], power of two scaled: [", iRound2, "x");
                sbN.append(i27);
                sbN.append("], exact scale factor: ");
                sbN.append(fB);
                sbN.append(", power of 2 sample size: ");
                sbN.append(i26);
                sbN.append(", adjusted scale factor: ");
                sbN.append(dB);
                str2 = ", target density: ";
                sbN.append(str2);
                sbN.append(options.inTargetDensity);
                str = ", density: ";
                sbN.append(str);
                sbN.append(options.inDensity);
                Log.v("Downsampler", sbN.toString());
            } else {
                str = ", density: ";
                str2 = ", target density: ";
            }
        }
        boolean zC = this.e.c(i8, i7, z5, z3);
        if (zC) {
            options.inPreferredConfig = b02.e();
            options.inMutable = false;
        }
        if (!zC) {
            if (q51Var != q51.x) {
                try {
                    zHasAlpha = y13Var.o().hasAlpha();
                } catch (IOException e) {
                    if (Log.isLoggable("Downsampler", 3)) {
                        Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + q51Var, e);
                    }
                    zHasAlpha = false;
                }
                Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config2;
                if (config2 == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                }
            } else {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
        }
        if (i13 < 0 || i14 < 0 || !z2) {
            int i29 = options.inTargetDensity;
            float f9 = (i29 <= 0 || (i9 = options.inDensity) <= 0 || i29 == i9) ? 1.0f : i29 / i9;
            int i30 = options.inSampleSize;
            float f10 = i30;
            int iCeil = (int) Math.ceil(i13 / f10);
            int iCeil2 = (int) Math.ceil(i14 / f10);
            int iRound5 = Math.round(iCeil * f9);
            int iRound6 = Math.round(iCeil2 * f9);
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbN2 = dr0.n(iRound5, "Calculated target [", iRound6, "x", "] for source [");
                dr0.r(sbN2, i13, "x", i14, "], sampleSize: ");
                sbN2.append(i30);
                sbN2.append(", targetDensity: ");
                sbN2.append(options.inTargetDensity);
                sbN2.append(str);
                sbN2.append(options.inDensity);
                sbN2.append(", density multiplier: ");
                sbN2.append(f9);
                Log.v("Downsampler", sbN2.toString());
            }
            i8 = iRound5;
            i7 = iRound6;
        }
        if (i8 <= 0 || i7 <= 0) {
            x10Var2 = x10Var;
        } else if (Build.VERSION.SDK_INT < 26) {
            config = null;
            if (config == null) {
                config = options.inPreferredConfig;
            }
            x10Var2 = x10Var;
            options.inBitmap = x10Var2.b(i8, i7, config);
        } else if (options.inPreferredConfig == b02.e()) {
            x10Var2 = x10Var;
        } else {
            config = options.outConfig;
            if (config == null) {
                config = options.inPreferredConfig;
            }
            x10Var2 = x10Var;
            options.inBitmap = x10Var2.b(i8, i7, config);
        }
        if (na5Var != null) {
            int i31 = Build.VERSION.SDK_INT;
            if (i31 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((na5Var == na5.x && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i31 >= 26) {
                ColorSpace.Named unused = ColorSpace.Named.SRGB;
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapC = c(y13Var, options, ll1Var, x10Var2);
        ll1Var.g(x10Var2, bitmapC);
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Decoded " + d(bitmapC) + " from [" + i13 + "x" + i14 + "] " + str3 + " with inBitmap " + d(options.inBitmap) + " for [" + i2 + "x" + i3 + "], sample size: " + options.inSampleSize + str + options.inDensity + str2 + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + hx3.a(jElapsedRealtimeNanos));
        }
        if (bitmapC == null) {
            return null;
        }
        bitmapC.setDensity(this.b.densityDpi);
        switch (iE) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            case ma5.LONG_FIELD_NUMBER /* 4 */:
            case ma5.STRING_FIELD_NUMBER /* 5 */:
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                Matrix matrix = new Matrix();
                switch (iE) {
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        matrix.setRotate(180.0f);
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        matrix.setRotate(90.0f);
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        matrix.setRotate(-90.0f);
                        break;
                }
                bitmapC = Bitmap.createBitmap(bitmapC, 0, 0, bitmapC.getWidth(), bitmapC.getHeight(), matrix, true);
                break;
        }
        if (!bitmapC.equals(bitmapC)) {
            x10Var2.g(bitmapC);
        }
        return bitmapC;
    }
}
