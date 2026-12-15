package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.facebook.animated.gif.GifFrame;
import com.facebook.animated.gif.GifImage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ib {
    public final s9 a;
    public final fk6 b;
    public final GifImage c;
    public final Rect d;
    public final int[] e;
    public final int f;
    public final kb[] g;
    public final boolean h;
    public final Paint i;
    public Bitmap j;

    public ib(s9 s9Var, fk6 fk6Var, Rect rect, boolean z) {
        new Rect();
        new Rect();
        this.a = s9Var;
        this.b = fk6Var;
        GifImage gifImage = (GifImage) fk6Var.y;
        this.c = gifImage;
        int[] iArrF = gifImage.f();
        this.e = iArrF;
        s9Var.getClass();
        iArrF.getClass();
        int length = iArrF.length;
        for (int i = 0; i < length; i++) {
            if (iArrF[i] < 11) {
                iArrF[i] = 100;
            }
        }
        s9 s9Var2 = this.a;
        int[] iArr = this.e;
        s9Var2.getClass();
        iArr.getClass();
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        this.f = i2;
        s9 s9Var3 = this.a;
        int[] iArr2 = this.e;
        s9Var3.getClass();
        iArr2.getClass();
        int[] iArr3 = new int[iArr2.length];
        int length2 = iArr2.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length2; i5++) {
            iArr3[i5] = i4;
            i4 += iArr2[i5];
        }
        this.d = a(this.c, rect);
        this.h = z;
        this.g = new kb[this.c.e()];
        for (int i6 = 0; i6 < this.c.e(); i6++) {
            this.g[i6] = this.c.g(i6);
        }
        Paint paint = new Paint();
        this.i = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static Rect a(GifImage gifImage, Rect rect) {
        return rect == null ? new Rect(0, 0, gifImage.k(), gifImage.h()) : new Rect(0, 0, Math.min(rect.width(), gifImage.k()), Math.min(rect.height(), gifImage.h()));
    }

    public final synchronized Bitmap b(int i, int i2) {
        try {
            Bitmap bitmap = this.j;
            if (bitmap != null && (bitmap.getWidth() < i || this.j.getHeight() < i2)) {
                synchronized (this) {
                    Bitmap bitmap2 = this.j;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        this.j = null;
                    }
                }
            }
            if (this.j == null) {
                this.j = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            }
            this.j.eraseColor(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    public final void c(Canvas canvas, int i) {
        GifFrame gifFrameD = this.c.d(i);
        try {
            if (gifFrameD.d() > 0 && gifFrameD.c() > 0) {
                d(canvas, gifFrameD);
            }
        } finally {
            gifFrameD.a();
        }
    }

    public final void d(Canvas canvas, GifFrame gifFrame) {
        int iD;
        int iC;
        int iE;
        int iF;
        if (this.h) {
            float fMax = Math.max(gifFrame.d() / Math.min(gifFrame.d(), canvas.getWidth()), gifFrame.c() / Math.min(gifFrame.c(), canvas.getHeight()));
            iD = (int) (gifFrame.d() / fMax);
            iC = (int) (gifFrame.c() / fMax);
            iE = (int) (gifFrame.e() / fMax);
            iF = (int) (gifFrame.f() / fMax);
        } else {
            iD = gifFrame.d();
            iC = gifFrame.c();
            iE = gifFrame.e();
            iF = gifFrame.f();
        }
        synchronized (this) {
            Bitmap bitmapB = b(iD, iC);
            this.j = bitmapB;
            gifFrame.g(iD, iC, bitmapB);
            canvas.save();
            canvas.translate(iE, iF);
            canvas.drawBitmap(this.j, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    public final void e(Canvas canvas, GifFrame gifFrame, kb kbVar, kb kbVar2) {
        Rect rect = this.d;
        if (rect == null || rect.width() <= 0 || this.d.height() <= 0) {
            return;
        }
        float width = canvas.getWidth() / this.d.width();
        if (kbVar2 != null && kbVar2.e == 2) {
            int iCeil = (int) Math.ceil(kbVar2.c * width);
            int iCeil2 = (int) Math.ceil(kbVar2.d * width);
            int iCeil3 = (int) Math.ceil(kbVar2.a * width);
            int iCeil4 = (int) Math.ceil(kbVar2.b * width);
            canvas.drawRect(new Rect(iCeil3, iCeil4, iCeil + iCeil3, iCeil2 + iCeil4), this.i);
        }
        int iD = gifFrame.d();
        int iC = gifFrame.c();
        Rect rect2 = new Rect(0, 0, iD, iC);
        int i = (int) (iD * width);
        int i2 = (int) (iC * width);
        int iE = (int) (gifFrame.e() * width);
        int iF = (int) (gifFrame.f() * width);
        Rect rect3 = new Rect(iE, iF, i + iE, i2 + iF);
        synchronized (this) {
            Bitmap bitmapB = b(iD, iC);
            gifFrame.g(iD, iC, bitmapB);
            canvas.drawBitmap(bitmapB, rect2, rect3, (Paint) null);
        }
    }
}
