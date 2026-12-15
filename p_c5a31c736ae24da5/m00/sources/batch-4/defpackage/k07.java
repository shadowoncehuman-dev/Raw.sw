package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k07 extends oh2 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k07(Reader reader, int i) {
        super(reader);
        this.a = i;
    }

    public final Bitmap draw(Canvas canvas, Paint paint, int i, Bitmap bitmap, w68 w68Var) {
        IOException e;
        Bitmap bitmapDecodeStream;
        IOException e2;
        Bitmap bitmapDecodeStream2;
        Bitmap bitmap2 = null;
        switch (this.a) {
            case 0:
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                options.inSampleSize = i;
                options.inMutable = true;
                options.inBitmap = bitmap;
                try {
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(((n18) ((oh2) this).reader).toInputStream(), null, options);
                    } catch (IllegalArgumentException e3) {
                        e3.printStackTrace();
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = false;
                        options2.inSampleSize = i;
                        options2.inMutable = true;
                        bitmapDecodeStream = BitmapFactory.decodeStream(((n18) ((oh2) this).reader).toInputStream(), null, options2);
                    }
                    try {
                        paint.setXfermode(null);
                        canvas.drawBitmap(bitmapDecodeStream, 0.0f, 0.0f, paint);
                        return bitmapDecodeStream;
                    } catch (IOException e4) {
                        bitmap2 = bitmapDecodeStream;
                        e = e4;
                        e.printStackTrace();
                        return bitmap2;
                    }
                } catch (IOException e5) {
                    e = e5;
                    e.printStackTrace();
                    return bitmap2;
                }
                break;
            default:
                BitmapFactory.Options options3 = new BitmapFactory.Options();
                options3.inJustDecodeBounds = false;
                options3.inSampleSize = i;
                options3.inMutable = true;
                options3.inBitmap = bitmap;
                try {
                    ((s) ((oh2) this).reader).reset();
                    try {
                        bitmapDecodeStream2 = BitmapFactory.decodeStream(((s) ((oh2) this).reader).toInputStream(), null, options3);
                    } catch (IllegalArgumentException unused) {
                        BitmapFactory.Options options4 = new BitmapFactory.Options();
                        options4.inJustDecodeBounds = false;
                        options4.inSampleSize = i;
                        options4.inMutable = true;
                        bitmapDecodeStream2 = BitmapFactory.decodeStream(((s) ((oh2) this).reader).toInputStream(), null, options4);
                    }
                    try {
                        paint.setXfermode(null);
                        canvas.drawBitmap(bitmapDecodeStream2, 0.0f, 0.0f, paint);
                        return bitmapDecodeStream2;
                    } catch (IOException e6) {
                        bitmap2 = bitmapDecodeStream2;
                        e2 = e6;
                        e2.printStackTrace();
                        return bitmap2;
                    }
                } catch (IOException e7) {
                    e2 = e7;
                    e2.printStackTrace();
                    return bitmap2;
                }
                break;
        }
    }
}
