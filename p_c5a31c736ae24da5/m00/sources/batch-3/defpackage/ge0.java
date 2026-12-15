package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ge0 extends z10 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(rk3.a);

    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.z10
    public final Bitmap c(x10 x10Var, Bitmap bitmap, int i, int i2) {
        Paint paint = qe7.a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                float fMin = Math.min(i / bitmap.getWidth(), i2 / bitmap.getHeight());
                int iRound = Math.round(bitmap.getWidth() * fMin);
                int iRound2 = Math.round(bitmap.getHeight() * fMin);
                if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                    Bitmap bitmapH = x10Var.h((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
                    bitmapH.setHasAlpha(bitmap.hasAlpha());
                    if (Log.isLoggable("TransformationUtils", 2)) {
                        Log.v("TransformationUtils", "request: " + i + "x" + i2);
                        Log.v("TransformationUtils", "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
                        Log.v("TransformationUtils", "toReuse: " + bitmapH.getWidth() + "x" + bitmapH.getHeight());
                        StringBuilder sb = new StringBuilder("minPct:   ");
                        sb.append(fMin);
                        Log.v("TransformationUtils", sb.toString());
                    }
                    Matrix matrix = new Matrix();
                    matrix.setScale(fMin, fMin);
                    Lock lock = qe7.b;
                    lock.lock();
                    try {
                        Canvas canvas = new Canvas(bitmapH);
                        canvas.drawBitmap(bitmap, matrix, qe7.a);
                        canvas.setBitmap(null);
                        return bitmapH;
                    } finally {
                        lock.unlock();
                    }
                }
                if (Log.isLoggable("TransformationUtils", 2)) {
                    Log.v("TransformationUtils", "adjusted target size matches input, returning input");
                }
            } else if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size matches input, returning input");
                return bitmap;
            }
        } else if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
            return bitmap;
        }
        return bitmap;
    }

    public final boolean equals(Object obj) {
        return obj instanceof ge0;
    }

    public final int hashCode() {
        return -670243078;
    }
}
