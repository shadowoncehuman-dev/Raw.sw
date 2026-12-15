package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hi5 extends uu5 {
    public PorterDuffXfermode A;
    public int B;
    public Bitmap x;
    public boolean y;
    public Paint z;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmapCreateBitmap;
        Paint paint = this.z;
        super.dispatchDraw(canvas);
        if (this.y) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(0);
                Bitmap bitmap = this.x;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                if (childAt.getMeasuredWidth() <= 0 || childAt.getMeasuredHeight() <= 0) {
                    bitmapCreateBitmap = null;
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    childAt.draw(new Canvas(bitmapCreateBitmap));
                }
                this.x = bitmapCreateBitmap;
                childAt.setVisibility(4);
            }
            this.y = false;
        }
        if (this.x != null) {
            setLayerType(this.B, paint);
            paint.setXfermode(this.A);
            canvas.drawBitmap(this.x, 0.0f, 0.0f, paint);
            paint.setXfermode(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        View childAt;
        super.onDescendantInvalidated(view, view2);
        if (!this.y && (childAt = getChildAt(0)) != null && childAt.equals(view)) {
            this.y = true;
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.y = true;
        }
    }

    public void setRenderingMode(String str) {
        this.B = str.equals("software") ? 1 : 2;
    }
}
