package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import com.facebook.imageutils.TiffUtil;
import defpackage.l23;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NativeJpegTranscoder implements l23 {
    public boolean x;
    public int y;
    public boolean z;

    public static void f(InputStream inputStream, ya4 ya4Var, int i, int i2, int i3) {
        zj4.p();
        q58.s(Boolean.valueOf(i2 >= 1));
        q58.s(Boolean.valueOf(i2 <= 16));
        q58.s(Boolean.valueOf(i3 >= 0));
        q58.s(Boolean.valueOf(i3 <= 100));
        f33 f33Var = kc3.a;
        q58.s(Boolean.valueOf(i >= 0 && i <= 270 && i % 90 == 0));
        q58.t("no transformation requested", (i2 == 8 && i == 0) ? false : true);
        nativeTranscodeJpeg(inputStream, ya4Var, i, i2, i3);
    }

    public static void g(InputStream inputStream, ya4 ya4Var, int i, int i2, int i3) {
        boolean z;
        zj4.p();
        q58.s(Boolean.valueOf(i2 >= 1));
        q58.s(Boolean.valueOf(i2 <= 16));
        q58.s(Boolean.valueOf(i3 >= 0));
        q58.s(Boolean.valueOf(i3 <= 100));
        f33 f33Var = kc3.a;
        switch (i) {
            case 1:
            case 2:
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        q58.s(Boolean.valueOf(z));
        q58.t("no transformation requested", (i2 == 8 && i == 1) ? false : true);
        nativeTranscodeJpegWithExifOrientation(inputStream, ya4Var, i, i2, i3);
    }

    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3);

    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3);

    @Override // defpackage.l23
    public final String a() {
        return "NativeJpegTranscoder";
    }

    @Override // defpackage.l23
    public final sw b(or1 or1Var, ya4 ya4Var, u66 u66Var, k36 k36Var, ColorSpace colorSpace) {
        Integer num = 85;
        if (u66Var == null) {
            u66Var = u66.b;
        }
        int iO = q23.o(u66Var, k36Var, or1Var, this.y);
        try {
            int iC = kc3.c(u66Var, k36Var, or1Var, this.x);
            int iMax = Math.max(1, 8 / iO);
            if (this.z) {
                iC = iMax;
            }
            InputStream inputStreamW = or1Var.w();
            f33 f33Var = kc3.a;
            or1Var.m0();
            if (f33Var.contains(Integer.valueOf(or1Var.A))) {
                int iA = kc3.a(u66Var, or1Var);
                q58.v(inputStreamW, "Cannot transcode from null input stream!");
                g(inputStreamW, ya4Var, iA, iC, num.intValue());
            } else {
                int iB = kc3.b(u66Var, or1Var);
                q58.v(inputStreamW, "Cannot transcode from null input stream!");
                f(inputStreamW, ya4Var, iB, iC, num.intValue());
            }
            ek0.a(inputStreamW);
            return new sw(iO != 1 ? 0 : 1, i91.a);
        } catch (Throwable th) {
            ek0.a(null);
            throw th;
        }
    }

    @Override // defpackage.l23
    public final boolean c(sz2 sz2Var) {
        return sz2Var == i91.a;
    }

    @Override // defpackage.l23
    public final boolean d(or1 or1Var, u66 u66Var, k36 k36Var) {
        if (u66Var == null) {
            u66Var = u66.b;
        }
        return kc3.c(u66Var, k36Var, or1Var, this.x) < 8;
    }

    @Override // defpackage.l23
    public final void e(sz2 sz2Var) {
    }
}
