package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class z10 implements oe7 {
    public final p36 a(Context context, p36 p36Var, int i, int i2) {
        if (!hl0.R(i, i2)) {
            p70.s(dr0.f(i, "Cannot apply transformation on width: ", i2, " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
            return null;
        }
        x10 x10Var = a.a(context).y;
        Bitmap bitmap = (Bitmap) p36Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(x10Var, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? p36Var : y10.b(x10Var, bitmapC);
    }

    public abstract Bitmap c(x10 x10Var, Bitmap bitmap, int i, int i2);
}
