package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import com.facebook.imageutils.JfifUtil;
import defpackage.ak4;
import defpackage.l45;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder;", "Ll45;", "OreoUtils", "n11", "imagepipeline-native_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public abstract class DalvikPurgeableDecoder implements l45 {
    public static final n11 a = new n11();

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/DalvikPurgeableDecoder$OreoUtils;", "", "imagepipeline-native_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class OreoUtils {
    }

    static {
        ak4.t("imagepipeline");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativePinBitmap(Bitmap bitmap);

    @Override // defpackage.l45
    public final s71 b(or1 or1Var, Bitmap.Config config) {
        or1Var.getClass();
        config.getClass();
        int i = or1Var.D;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            ja1.y();
            ColorSpace colorSpaceE = ja1.e();
            colorSpaceE.getClass();
            yx.y(options, colorSpaceE);
        }
        s71 s71VarQ = s71.q(or1Var.x);
        s71VarQ.getClass();
        try {
            Bitmap bitmapC = c();
            bitmapC.getClass();
            try {
                n11.a(bitmapC);
                throw null;
            } catch (Exception e) {
                bitmapC.recycle();
                v05.X(e);
                throw null;
            }
        } catch (Throwable th) {
            s71VarQ.close();
            throw th;
        }
    }

    public abstract Bitmap c();

    @Override // defpackage.l45
    public final s71 d(or1 or1Var, Bitmap.Config config, int i, ColorSpace colorSpace) {
        or1Var.getClass();
        config.getClass();
        int i2 = or1Var.D;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i2;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            if (colorSpace == null) {
                ja1.y();
                colorSpace = ja1.e();
                colorSpace.getClass();
            }
            yx.y(options, colorSpace);
        }
        s71 s71VarQ = s71.q(or1Var.x);
        s71VarQ.getClass();
        try {
            Bitmap bitmapE = e();
            bitmapE.getClass();
            try {
                n11.a(bitmapE);
                throw null;
            } catch (Exception e) {
                bitmapE.recycle();
                v05.X(e);
                throw null;
            }
        } catch (Throwable th) {
            s71VarQ.close();
            throw th;
        }
    }

    public abstract Bitmap e();
}
