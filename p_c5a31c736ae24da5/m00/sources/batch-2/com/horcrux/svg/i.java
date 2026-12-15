package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import defpackage.d23;
import defpackage.q58;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i extends RenderableView {
    public ua6 A;
    public String B;
    public int C;
    public int D;
    public String E;
    public int F;
    public final AtomicBoolean G;
    public ua6 x;
    public ua6 y;
    public ua6 z;

    public i(z97 z97Var) {
        super(z97Var);
        this.G = new AtomicBoolean(false);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        Uri uriC;
        if (this.G.get()) {
            return;
        }
        w13 w13Var = w13.q;
        q58.v(w13Var, "ImagePipelineFactory was not initialized!");
        t13 t13VarC = w13Var.c();
        ReactContext reactContext = this.mContext;
        String str = this.B;
        reactContext.getClass();
        ((28 & 16) != 0 ? fz2.x : null).getClass();
        try {
            uriC = Uri.parse(str);
            if (uriC.getScheme() == null) {
                uriC = w36.c(reactContext, str);
            }
        } catch (NullPointerException unused) {
            uriC = w36.c(reactContext, str);
        }
        d23 d23VarA = f23.d(uriC).a();
        t13VarC.h.getClass();
        s71 s71Var = t13VarC.f.get(o71.n(d23VarA));
        try {
            boolean Z = s71.Z(s71Var);
            s71.w(s71Var);
            if (!Z) {
                this.G.set(true);
                n1 n1VarA = t13VarC.a(d23VarA, this.mContext, null, null, null);
                h hVar = new h(this);
                if (qk7.y == null) {
                    qk7.y = new qk7();
                }
                n1VarA.l(hVar, qk7.y);
                return;
            }
            float f2 = f * this.mOpacity;
            ReactContext reactContext2 = this.mContext;
            c23 c23Var = c23.A;
            CancellationException cancellationException = t13.k;
            n1 n1VarA2 = t13VarC.a(d23VarA, reactContext2, c23Var, null, null);
            try {
                try {
                    s71 s71Var2 = (s71) n1VarA2.a();
                    try {
                        if (s71Var2 == null) {
                            n1VarA2.close();
                            return;
                        }
                        try {
                            bk0 bk0Var = (bk0) s71Var2.J();
                            if (!(bk0Var instanceof t71)) {
                                s71Var2.close();
                                n1VarA2.close();
                                return;
                            }
                            Bitmap bitmap = ((t71) bk0Var).B;
                            if (bitmap == null) {
                                s71Var2.close();
                                n1VarA2.close();
                            } else {
                                i(canvas, paint, bitmap, f2);
                                s71Var2.close();
                                n1VarA2.close();
                            }
                        } catch (Exception e) {
                            throw new IllegalStateException(e);
                        }
                    } catch (Throwable th) {
                        s71Var2.close();
                        throw th;
                    }
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (Throwable th2) {
                n1VarA2.close();
                throw th2;
            }
        } catch (Throwable th3) {
            s71.w(s71Var);
            throw th3;
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        this.mPath = path;
        path.addRect(j(), Path.Direction.CW);
        return this.mPath;
    }

    public final void i(Canvas canvas, Paint paint, Bitmap bitmap, float f) {
        if (this.C == 0 || this.D == 0) {
            this.C = bitmap.getWidth();
            this.D = bitmap.getHeight();
        }
        RectF rectFJ = j();
        RectF rectF = new RectF(0.0f, 0.0f, this.C, this.D);
        a51.m(rectF, rectFJ, this.E, this.F).mapRect(rectF);
        canvas.clipPath(getPath(canvas, paint));
        Path clipPath = getClipPath(canvas, paint);
        if (clipPath != null) {
            canvas.clipPath(clipPath);
        }
        Paint paint2 = new Paint();
        paint2.setAlpha((int) (f * 255.0f));
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint2);
        this.mCTM.mapRect(rectF);
        setClientRect(rectF);
    }

    public final RectF j() {
        double dRelativeOnWidth = relativeOnWidth(this.x);
        double dRelativeOnHeight = relativeOnHeight(this.y);
        double dRelativeOnWidth2 = relativeOnWidth(this.z);
        double dRelativeOnHeight2 = relativeOnHeight(this.A);
        if (dRelativeOnWidth2 == 0.0d) {
            dRelativeOnWidth2 = this.C * this.mScale;
        }
        if (dRelativeOnHeight2 == 0.0d) {
            dRelativeOnHeight2 = this.D * this.mScale;
        }
        return new RectF((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) (dRelativeOnWidth + dRelativeOnWidth2), (float) (dRelativeOnHeight + dRelativeOnHeight2));
    }
}
