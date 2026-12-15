package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bn2 extends Drawable implements Animatable {
    public boolean A;
    public int C;
    public boolean E;
    public Paint F;
    public Rect G;
    public final ub x;
    public boolean y;
    public boolean z;
    public boolean B = true;
    public final int D = -1;

    public bn2(ub ubVar) {
        this.x = ubVar;
    }

    public final void a() {
        xq7.g("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.A);
        hn2 hn2Var = (hn2) this.x.b;
        if (hn2Var.a.l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList = hn2Var.c;
        if (hn2Var.j) {
            a66.m("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (arrayList.contains(this)) {
            a66.m("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !hn2Var.f) {
            hn2Var.f = true;
            hn2Var.j = false;
            hn2Var.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.A) {
            return;
        }
        if (this.E) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.G == null) {
                this.G = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.G);
            this.E = false;
        }
        hn2 hn2Var = (hn2) this.x.b;
        fn2 fn2Var = hn2Var.i;
        Bitmap bitmap = fn2Var != null ? fn2Var.D : hn2Var.l;
        if (this.G == null) {
            this.G = new Rect();
        }
        Rect rect = this.G;
        if (this.F == null) {
            this.F = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.F);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.x;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((hn2) this.x.b).p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((hn2) this.x.b).o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.y;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.E = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.F == null) {
            this.F = new Paint(2);
        }
        this.F.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.F == null) {
            this.F = new Paint(2);
        }
        this.F.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        xq7.g("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.A);
        this.B = z;
        if (!z) {
            this.y = false;
            hn2 hn2Var = (hn2) this.x.b;
            ArrayList arrayList = hn2Var.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                hn2Var.f = false;
            }
        } else if (this.z) {
            a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.z = true;
        this.C = 0;
        if (this.B) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.z = false;
        this.y = false;
        hn2 hn2Var = (hn2) this.x.b;
        ArrayList arrayList = hn2Var.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            hn2Var.f = false;
        }
    }
}
