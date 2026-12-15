package defpackage;

import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.canhub.cropper.CropOverlayView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jx0 extends Animation implements Animation.AnimationListener {
    public final float[] A;
    public final RectF B;
    public final RectF C;
    public final float[] D;
    public final float[] E;
    public final ImageView x;
    public final CropOverlayView y;
    public final float[] z;

    public jx0(ImageView imageView, CropOverlayView cropOverlayView) {
        imageView.getClass();
        cropOverlayView.getClass();
        this.x = imageView;
        this.y = cropOverlayView;
        this.z = new float[8];
        this.A = new float[8];
        this.B = new RectF();
        this.C = new RectF();
        this.D = new float[9];
        this.E = new float[9];
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        transformation.getClass();
        RectF rectF = new RectF();
        RectF rectF2 = this.B;
        float f2 = rectF2.left;
        RectF rectF3 = this.C;
        rectF.left = dr0.a(rectF3.left, f2, f, f2);
        float f3 = rectF2.top;
        rectF.top = dr0.a(rectF3.top, f3, f, f3);
        float f4 = rectF2.right;
        rectF.right = dr0.a(rectF3.right, f4, f, f4);
        float f5 = rectF2.bottom;
        rectF.bottom = dr0.a(rectF3.bottom, f5, f, f5);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            float f6 = this.z[i];
            fArr[i] = dr0.a(this.A[i], f6, f, f6);
        }
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.setCropWindowRect(rectF);
        ImageView imageView = this.x;
        cropOverlayView.h(imageView.getWidth(), imageView.getHeight(), fArr);
        cropOverlayView.invalidate();
        float[] fArr2 = new float[9];
        for (int i2 = 0; i2 < 9; i2++) {
            float f7 = this.D[i2];
            fArr2[i2] = dr0.a(this.E[i2], f7, f, f7);
        }
        imageView.getImageMatrix().setValues(fArr2);
        imageView.invalidate();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        this.x.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
    }
}
