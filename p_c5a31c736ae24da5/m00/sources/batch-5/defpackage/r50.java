package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r50 extends iy implements w10 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r50(vo4 vo4Var, m85 m85Var, wo4 wo4Var) {
        super(vo4Var, m85Var, wo4Var);
        vo4Var.getClass();
        m85Var.getClass();
        wo4Var.getClass();
        ((iy) this).F.getClass();
    }

    public final Object a(int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i) / 2.0d), Bitmap.Config.RGB_565);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    public final void b(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        bitmap.recycle();
    }

    public final int f(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return bitmap.getAllocationByteCount();
    }

    public final Object h(p50 p50Var) {
        Bitmap bitmap = (Bitmap) super.h(p50Var);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    public final boolean i(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return !bitmap.isRecycled() && bitmap.isMutable();
    }

    public final int e(int i) {
        return i;
    }

    public final int g(int i) {
        return i;
    }
}
