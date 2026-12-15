package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import com.facebook.imageutils.JfifUtil;
import defpackage.ak4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0083 ¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/nativecode/Bitmaps;", "", "Landroid/graphics/Bitmap;", "dest", "src", "", "copyBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "destStride", "srcStride", "rows", "nativeCopyBitmap", "(Landroid/graphics/Bitmap;ILandroid/graphics/Bitmap;II)V", "imagepipeline-native_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class Bitmaps {
    public static final /* synthetic */ int a = 0;

    static {
        ak4.t("imagepipeline");
    }

    public static final void copyBitmap(Bitmap dest, Bitmap src) {
        dest.getClass();
        src.getClass();
        if (src.getConfig() != dest.getConfig()) {
            p70.s("Failed requirement.");
            return;
        }
        if (!dest.isMutable()) {
            p70.s("Failed requirement.");
            return;
        }
        if (dest.getWidth() != src.getWidth()) {
            p70.s("Failed requirement.");
        } else if (dest.getHeight() == src.getHeight()) {
            nativeCopyBitmap(dest, dest.getRowBytes(), src, src.getRowBytes(), dest.getHeight());
        } else {
            p70.s("Failed requirement.");
        }
    }

    private static final native void nativeCopyBitmap(Bitmap dest, int destStride, Bitmap src, int srcStride, int rows);
}
