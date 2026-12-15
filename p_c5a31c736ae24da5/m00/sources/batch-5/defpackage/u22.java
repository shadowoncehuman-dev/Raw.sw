package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u22 extends o82 {
    public ua6 A;
    public ua6 B;
    public String z;

    public final Bitmap i(HashMap map, Bitmap bitmap) {
        Bitmap bitmapJ = o82.j(map, bitmap, this.z);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        ua6 ua6Var = this.A;
        float fRelativeOnWidth = ua6Var != null ? (float) relativeOnWidth(ua6Var) : 0.0f;
        ua6 ua6Var2 = this.B;
        RectF rectF = new RectF(0.0f, 0.0f, fRelativeOnWidth, ua6Var2 != null ? (float) relativeOnHeight(ua6Var2) : 0.0f);
        getSvgView().getCtm().mapRect(rectF);
        float fWidth = rectF.left;
        if (fWidth >= 0.0f) {
            fWidth = rectF.width();
        }
        float fHeight = rectF.top;
        if (fHeight >= 0.0f) {
            fHeight = rectF.height();
        }
        canvas.drawBitmap(bitmapJ, fWidth, fHeight, (Paint) null);
        return bitmapCreateBitmap;
    }
}
