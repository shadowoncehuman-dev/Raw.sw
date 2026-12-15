package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.horcrux.svg.CustomFilter;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p22 extends o82 {
    public String A;
    public q82 B;
    public String z;

    public final Bitmap i(HashMap map, Bitmap bitmap) {
        Bitmap bitmapJ = o82.j(map, bitmap, this.z);
        Bitmap bitmapJ2 = o82.j(map, bitmap, this.A);
        if (this.B == q82.MULTIPLY) {
            return CustomFilter.apply(bitmapJ, bitmapJ2, new x61(29));
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapJ.getWidth(), bitmapJ.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(bitmapJ, 0.0f, 0.0f, paint);
        int iOrdinal = this.B.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        } else if (iOrdinal == 3) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        } else if (iOrdinal == 4) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
        } else if (iOrdinal == 5) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
        }
        canvas.drawBitmap(bitmapJ2, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }
}
