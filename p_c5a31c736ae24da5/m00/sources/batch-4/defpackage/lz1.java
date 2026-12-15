package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.ImageView;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.records.ContentPosition;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lz1 extends yf {
    public long A;
    public r23 B;
    public boolean C;
    public ContentFit D;
    public ContentFit E;
    public ContentPosition F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(Activity activity) {
        super(activity);
        activity.getClass();
        setClipToOutline(true);
        setScaleType(ImageView.ScaleType.MATRIX);
        this.D = ContentFit.Cover;
        this.E = ContentFit.ScaleDown;
        ContentPosition.Companion.getClass();
        this.F = ContentPosition.access$getCenter$cp();
    }

    public static void d(lz1 lz1Var, Drawable drawable, ContentFit contentFit, ContentPosition contentPosition, Integer num, Integer num2, int i) {
        if ((i & 4) != 0) {
            ContentPosition.Companion.getClass();
            contentPosition = ContentPosition.access$getCenter$cp();
        }
        if ((i & 8) != 0) {
            r23 r23Var = lz1Var.B;
            num = r23Var != null ? Integer.valueOf(r23Var.C) : null;
        }
        if ((i & 16) != 0) {
            r23 r23Var2 = lz1Var.B;
            num2 = r23Var2 != null ? Integer.valueOf(r23Var2.B) : null;
        }
        RectF rectF = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        RectF rectF2 = new RectF(0.0f, 0.0f, lz1Var.getWidth(), lz1Var.getHeight());
        Matrix matrix$expo_image_release = contentFit.toMatrix$expo_image_release(rectF, rectF2, num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1);
        matrix$expo_image_release.mapRect(rectF);
        contentPosition.apply$expo_image_release(matrix$expo_image_release, rectF, rectF2);
        lz1Var.setImageMatrix(matrix$expo_image_release);
    }

    public final void c() {
        if (getDrawable() == null) {
            return;
        }
        if (!this.C) {
            Drawable drawable = getDrawable();
            drawable.getClass();
            d(this, drawable, this.D, this.F, null, null, 24);
            return;
        }
        Drawable drawable2 = getDrawable();
        drawable2.getClass();
        ContentFit contentFit = this.E;
        r23 r23Var = this.B;
        Integer numValueOf = r23Var != null ? Integer.valueOf(r23Var.D) : null;
        r23 r23Var2 = this.B;
        d(this, drawable2, contentFit, null, r23Var2 != null ? Integer.valueOf(r23Var2.E) : null, numValueOf, 4);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        z26 requestManager$expo_image_release;
        canvas.getClass();
        Drawable drawable = getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null && bitmap.isRecycled()) {
            Log.e("ExpoImage", "Trying to use a recycled bitmap");
            r23 r23VarE = e();
            if (r23VarE != null) {
                ViewParent parent = getParent();
                ExpoImageViewWrapper expoImageViewWrapper = parent instanceof ExpoImageViewWrapper ? (ExpoImageViewWrapper) parent : null;
                if (expoImageViewWrapper != null && (requestManager$expo_image_release = expoImageViewWrapper.getRequestManager$expo_image_release()) != null) {
                    r23VarE.I.a();
                    requestManager$expo_image_release.k(r23VarE);
                }
            }
        }
        super.draw(canvas);
    }

    public final r23 e() {
        r23 r23Var = this.B;
        if (r23Var != null) {
            r23Var.z = false;
        } else {
            r23Var = null;
        }
        setCurrentTarget(null);
        animate().cancel();
        animate().setListener(null);
        setAlpha(1.0f);
        setImageDrawable(null);
        setVisibility(8);
        this.C = false;
        return r23Var;
    }

    public final void f() {
        if (Build.VERSION.SDK_INT < 28) {
            int i = (!(getDrawable() instanceof fb6) || getWidth() <= 0 || getHeight() <= 0 || ((long) getWidth()) * ((long) getHeight()) > ((long) (ViewConfiguration.get(getContext()).getScaledMaximumDrawingCacheSize() / 4))) ? 0 : 1;
            if (getLayerType() != i) {
                setLayerType(i, null);
            }
        }
    }

    public final ContentFit getContentFit$expo_image_release() {
        return this.D;
    }

    public final ContentPosition getContentPosition$expo_image_release() {
        return this.F;
    }

    public final r23 getCurrentTarget() {
        return this.B;
    }

    public final ContentFit getPlaceholderContentFit$expo_image_release() {
        return this.E;
    }

    public final long getTargetBindingId$expo_image_release() {
        return this.A;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f();
        c();
    }

    public final void setContentFit$expo_image_release(ContentFit contentFit) {
        contentFit.getClass();
        this.D = contentFit;
    }

    public final void setContentPosition$expo_image_release(ContentPosition contentPosition) {
        contentPosition.getClass();
        this.F = contentPosition;
    }

    public final void setCurrentTarget(r23 r23Var) {
        this.B = r23Var;
        this.A++;
    }

    @Override // defpackage.yf, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        f();
    }

    public final void setPlaceholder(boolean z) {
        this.C = z;
    }

    public final void setPlaceholderContentFit$expo_image_release(ContentFit contentFit) {
        contentFit.getClass();
        this.E = contentFit;
    }

    public final void setTintColor$expo_image_release(Integer num) {
        if (num != null) {
            setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            clearColorFilter();
        }
    }
}
