package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bc extends oh2 {
    public static final PorterDuffXfermode f = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);
    public static final PorterDuffXfermode g = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public bc(n18 n18Var, m mVar) {
        super(n18Var);
        this.frameWidth = mVar.e;
        this.frameHeight = mVar.f;
        this.frameX = mVar.c;
        this.frameY = mVar.d;
        int i = mVar.g;
        this.frameDuration = i;
        if (i == 0) {
            this.frameDuration = 100;
        }
        byte b = mVar.h;
        this.c = (b & 2) == 2;
        this.d = (b & 1) == 1;
        this.a = ((xw) mVar).b + 24;
        int i2 = ((xw) mVar).a;
        this.b = (i2 - 16) + (i2 & 1);
        this.e = mVar.i != null;
    }

    @Override // defpackage.oh2
    public final Bitmap draw(Canvas canvas, Paint paint, int i, Bitmap bitmap, w68 w68Var) {
        Bitmap bitmapDecodeByteArray;
        o18 o18Var = (o18) w68Var;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        int i2 = this.b;
        int i3 = 30 + i2;
        o18Var.X0(i3);
        o18Var.h1("RIFF");
        o18Var.j1(i3);
        o18Var.h1("WEBP");
        o18Var.j1(ir7.f);
        o18Var.j1(10);
        o18Var.W0((byte) (this.e ? 16 : 0));
        o18Var.i1(0);
        o18Var.i1(this.frameWidth - 1);
        o18Var.i1(this.frameHeight - 1);
        try {
            ((n18) this.reader).reset();
            ((n18) this.reader).skip(this.a);
            ((n18) this.reader).read(((ByteBuffer) o18Var.y).array(), ((ByteBuffer) o18Var.y).position(), i2);
        } catch (IOException e) {
            e.printStackTrace();
        }
        byte[] bArrArray = ((ByteBuffer) o18Var.y).array();
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrArray, 0, i3, options);
        } catch (IllegalArgumentException unused) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = false;
            options2.inSampleSize = i;
            options2.inMutable = true;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrArray, 0, i3, options2);
        }
        if (bitmapDecodeByteArray == null) {
            return bitmap;
        }
        if (this.c) {
            paint.setXfermode(g);
        } else {
            paint.setXfermode(f);
        }
        Rect rect = this.srcRect;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmapDecodeByteArray.getWidth();
        this.srcRect.bottom = bitmapDecodeByteArray.getHeight();
        Rect rect2 = this.dstRect;
        float f2 = i;
        float f3 = (this.frameX * 2.0f) / f2;
        rect2.left = (int) f3;
        rect2.top = (int) ((this.frameY * 2.0f) / f2);
        rect2.right = (int) (f3 + bitmapDecodeByteArray.getWidth());
        this.dstRect.bottom = (int) (((this.frameY * 2.0f) / f2) + bitmapDecodeByteArray.getHeight());
        canvas.drawBitmap(bitmapDecodeByteArray, this.srcRect, this.dstRect, paint);
        return bitmapDecodeByteArray;
    }
}
