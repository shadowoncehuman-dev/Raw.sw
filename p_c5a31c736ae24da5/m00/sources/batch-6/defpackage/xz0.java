package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xz0 extends m34 {
    public static final /* synthetic */ int f0 = 0;
    public wz0 e0;

    public final void f(Canvas canvas) {
        if (this.e0.q.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        int i = Build.VERSION.SDK_INT;
        wz0 wz0Var = this.e0;
        if (i >= 26) {
            canvas.clipOutRect(wz0Var.q);
        } else {
            canvas.clipRect(wz0Var.q, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.e0 = new wz0(this.e0);
        return this;
    }

    public final void w(float f, float f2, float f3, float f4) {
        RectF rectF = this.e0.q;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
