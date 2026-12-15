package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w66 extends f76 {
    public static final /* synthetic */ int V = 0;
    public final Paint R;
    public final Bitmap S;
    public WeakReference T;
    public RectF U;

    public w66(Resources resources, Bitmap bitmap, Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.R = paint2;
        Paint paint3 = new Paint(1);
        this.U = null;
        this.S = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
    }

    public final void d() {
        super.d();
        if (this.U == null) {
            this.U = new RectF();
        }
        ((f76) this).N.mapRect(this.U, ((f76) this).G);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Shader shader;
        ej2.z();
        boolean z = ((f76) this).y;
        Bitmap bitmap = this.S;
        if (!(z && bitmap != null)) {
            super.draw(canvas);
            ej2.z();
            return;
        }
        d();
        a();
        WeakReference weakReference = this.T;
        Paint paint = this.R;
        if (weakReference == null || weakReference.get() != bitmap) {
            this.T = new WeakReference(bitmap);
            if (bitmap != null && !bitmap.isRecycled()) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                ((f76) this).A = true;
            }
        }
        if (((f76) this).A && (shader = paint.getShader()) != null) {
            shader.setLocalMatrix(((f76) this).N);
            ((f76) this).A = false;
        }
        paint.setFilterBitmap(((f76) this).O);
        int iSave = canvas.save();
        canvas.concat(((f76) this).M);
        RectF rectF = this.U;
        Path path = ((f76) this).z;
        if (rectF != null) {
            int iSave2 = canvas.save();
            canvas.clipRect(this.U);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(iSave2);
        } else {
            canvas.drawPath(path, paint);
        }
        canvas.restoreToCount(iSave);
        ej2.z();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        super.setAlpha(i);
        Paint paint = this.R;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            super.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.R.setColorFilter(colorFilter);
    }

    public final void l() {
    }
}
