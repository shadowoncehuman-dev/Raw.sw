package com.canhub.cropper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.testranker.android.R;
import defpackage.c20;
import defpackage.rx0;
import defpackage.vx0;
import defpackage.yx0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CropImageView extends FrameLayout implements yx0 {
    public final Matrix A;
    public final ProgressBar B;
    public final float[] C;
    public final float[] D;
    public jx0 E;
    public Bitmap F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public xx0 N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public String R;
    public float S;
    public int T;
    public boolean U;
    public boolean V;
    public int W;
    public vx0 a0;
    public rx0 b0;
    public Uri c0;
    public int d0;
    public float e0;
    public float f0;
    public float g0;
    public RectF h0;
    public int i0;
    public boolean j0;
    public WeakReference k0;
    public WeakReference l0;
    public Uri m0;
    public final ImageView x;
    public final CropOverlayView y;
    public final Matrix z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:17:0x0066 */
    /* JADX WARN: Code duplicated, block: B:18:0x0068 */
    /* JADX WARN: Code duplicated, block: B:29:0x0250 */
    /* JADX WARN: Code duplicated, block: B:34:0x0272 */
    public CropImageView(Context context, AttributeSet attributeSet) {
        mx0 mx0Var;
        TypedArray typedArrayObtainStyledAttributes;
        mx0 mx0Var2;
        boolean z;
        Intent intent;
        Bundle bundleExtra;
        super(context, attributeSet);
        context.getClass();
        this.z = new Matrix();
        this.A = new Matrix();
        this.C = new float[8];
        this.D = new float[8];
        this.P = true;
        this.R = "";
        this.S = 20.0f;
        this.T = -1;
        this.U = true;
        this.V = true;
        this.d0 = 1;
        this.e0 = 1.0f;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            Parcelable parcelable = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
            mx0Var = (mx0) (parcelable instanceof mx0 ? parcelable : null);
            if (mx0Var == null) {
                if (attributeSet != null) {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, th5.a, 0, 0);
                    typedArrayObtainStyledAttributes.getClass();
                    mx0Var2 = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
                    try {
                        this.O = typedArrayObtainStyledAttributes.getBoolean(29, this.O);
                        xx0 xx0Var = (xx0) xx0.B.get(typedArrayObtainStyledAttributes.getInt(30, mx0Var2.F.ordinal()));
                        px0 px0Var = (px0) px0.A.get(typedArrayObtainStyledAttributes.getInt(31, mx0Var2.z.ordinal()));
                        nx0 nx0Var = (nx0) nx0.A.get(typedArrayObtainStyledAttributes.getInt(0, mx0Var2.A.ordinal()));
                        qx0 qx0Var = (qx0) qx0.A.get(typedArrayObtainStyledAttributes.getInt(17, mx0Var2.E.ordinal()));
                        int integer = typedArrayObtainStyledAttributes.getInteger(1, mx0Var2.R);
                        int integer2 = typedArrayObtainStyledAttributes.getInteger(2, mx0Var2.S);
                        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, mx0Var2.K);
                        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(28, mx0Var2.L);
                        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(11, mx0Var2.M);
                        float dimension = typedArrayObtainStyledAttributes.getDimension(13, mx0Var2.B);
                        float dimension2 = typedArrayObtainStyledAttributes.getDimension(35, mx0Var2.C);
                        float dimension3 = typedArrayObtainStyledAttributes.getDimension(36, mx0Var2.D);
                        float f = typedArrayObtainStyledAttributes.getFloat(20, mx0Var2.P);
                        int integer3 = typedArrayObtainStyledAttributes.getInteger(12, mx0Var2.Z);
                        float dimension4 = typedArrayObtainStyledAttributes.getDimension(10, mx0Var2.T);
                        int integer4 = typedArrayObtainStyledAttributes.getInteger(9, mx0Var2.U);
                        float dimension5 = typedArrayObtainStyledAttributes.getDimension(8, mx0Var2.V);
                        float dimension6 = typedArrayObtainStyledAttributes.getDimension(7, mx0Var2.W);
                        float dimension7 = typedArrayObtainStyledAttributes.getDimension(6, mx0Var2.X);
                        int integer5 = typedArrayObtainStyledAttributes.getInteger(5, mx0Var2.Y);
                        float dimension8 = typedArrayObtainStyledAttributes.getDimension(19, mx0Var2.a0);
                        int integer6 = typedArrayObtainStyledAttributes.getInteger(18, mx0Var2.b0);
                        int integer7 = typedArrayObtainStyledAttributes.getInteger(4, mx0Var2.c0);
                        int dimension9 = (int) typedArrayObtainStyledAttributes.getDimension(27, mx0Var2.d0);
                        int dimension10 = (int) typedArrayObtainStyledAttributes.getDimension(26, mx0Var2.e0);
                        int i = (int) typedArrayObtainStyledAttributes.getFloat(25, mx0Var2.f0);
                        int i2 = (int) typedArrayObtainStyledAttributes.getFloat(24, mx0Var2.g0);
                        int i3 = (int) typedArrayObtainStyledAttributes.getFloat(22, mx0Var2.h0);
                        int i4 = (int) typedArrayObtainStyledAttributes.getFloat(21, mx0Var2.i0);
                        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(15, mx0Var2.z0);
                        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(15, mx0Var2.A0);
                        float dimension11 = typedArrayObtainStyledAttributes.getDimension(39, mx0Var2.H0);
                        int integer8 = typedArrayObtainStyledAttributes.getInteger(38, mx0Var2.I0);
                        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(33, mx0Var2.H);
                        int integer9 = typedArrayObtainStyledAttributes.getInteger(23, mx0Var2.O);
                        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(32, mx0Var2.G);
                        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(34, mx0Var2.I);
                        String string = typedArrayObtainStyledAttributes.getString(37);
                        if (typedArrayObtainStyledAttributes.getBoolean(14, mx0Var2.Q)) {
                            z = true;
                        } else {
                            z = true;
                        }
                        mx0 mx0Var3 = new mx0(px0Var, nx0Var, dimension, dimension2, dimension3, qx0Var, xx0Var, z8, z7, z9, z2, z3, z4, integer9, f, z, integer, integer2, dimension4, integer4, dimension5, dimension6, dimension7, integer5, integer3, dimension8, integer6, integer7, dimension9, dimension10, i, i2, i3, i4, z5, z6, dimension11, integer8, string, 69635, 1061158848, 62);
                        typedArrayObtainStyledAttributes.recycle();
                        mx0Var = mx0Var3;
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes.recycle();
                        throw th;
                    }
                } else {
                    mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
                }
            }
        } else if (attributeSet != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, th5.a, 0, 0);
            typedArrayObtainStyledAttributes.getClass();
            mx0Var2 = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
            try {
                this.O = typedArrayObtainStyledAttributes.getBoolean(29, this.O);
                xx0 xx0Var2 = (xx0) xx0.B.get(typedArrayObtainStyledAttributes.getInt(30, mx0Var2.F.ordinal()));
                px0 px0Var2 = (px0) px0.A.get(typedArrayObtainStyledAttributes.getInt(31, mx0Var2.z.ordinal()));
                nx0 nx0Var2 = (nx0) nx0.A.get(typedArrayObtainStyledAttributes.getInt(0, mx0Var2.A.ordinal()));
                qx0 qx0Var2 = (qx0) qx0.A.get(typedArrayObtainStyledAttributes.getInt(17, mx0Var2.E.ordinal()));
                int integer10 = typedArrayObtainStyledAttributes.getInteger(1, mx0Var2.R);
                int integer11 = typedArrayObtainStyledAttributes.getInteger(2, mx0Var2.S);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(3, mx0Var2.K);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(28, mx0Var2.L);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(11, mx0Var2.M);
                float dimension12 = typedArrayObtainStyledAttributes.getDimension(13, mx0Var2.B);
                float dimension13 = typedArrayObtainStyledAttributes.getDimension(35, mx0Var2.C);
                float dimension14 = typedArrayObtainStyledAttributes.getDimension(36, mx0Var2.D);
                float f2 = typedArrayObtainStyledAttributes.getFloat(20, mx0Var2.P);
                int integer12 = typedArrayObtainStyledAttributes.getInteger(12, mx0Var2.Z);
                float dimension15 = typedArrayObtainStyledAttributes.getDimension(10, mx0Var2.T);
                int integer13 = typedArrayObtainStyledAttributes.getInteger(9, mx0Var2.U);
                float dimension16 = typedArrayObtainStyledAttributes.getDimension(8, mx0Var2.V);
                float dimension17 = typedArrayObtainStyledAttributes.getDimension(7, mx0Var2.W);
                float dimension18 = typedArrayObtainStyledAttributes.getDimension(6, mx0Var2.X);
                int integer14 = typedArrayObtainStyledAttributes.getInteger(5, mx0Var2.Y);
                float dimension19 = typedArrayObtainStyledAttributes.getDimension(19, mx0Var2.a0);
                int integer15 = typedArrayObtainStyledAttributes.getInteger(18, mx0Var2.b0);
                int integer16 = typedArrayObtainStyledAttributes.getInteger(4, mx0Var2.c0);
                int dimension20 = (int) typedArrayObtainStyledAttributes.getDimension(27, mx0Var2.d0);
                int dimension110 = (int) typedArrayObtainStyledAttributes.getDimension(26, mx0Var2.e0);
                int i5 = (int) typedArrayObtainStyledAttributes.getFloat(25, mx0Var2.f0);
                int i6 = (int) typedArrayObtainStyledAttributes.getFloat(24, mx0Var2.g0);
                int i7 = (int) typedArrayObtainStyledAttributes.getFloat(22, mx0Var2.h0);
                int i8 = (int) typedArrayObtainStyledAttributes.getFloat(21, mx0Var2.i0);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(15, mx0Var2.z0);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(15, mx0Var2.A0);
                float dimension111 = typedArrayObtainStyledAttributes.getDimension(39, mx0Var2.H0);
                int integer17 = typedArrayObtainStyledAttributes.getInteger(38, mx0Var2.I0);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(33, mx0Var2.H);
                int integer18 = typedArrayObtainStyledAttributes.getInteger(23, mx0Var2.O);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(32, mx0Var2.G);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(34, mx0Var2.I);
                String string2 = typedArrayObtainStyledAttributes.getString(37);
                if (typedArrayObtainStyledAttributes.getBoolean(14, mx0Var2.Q) || (typedArrayObtainStyledAttributes.hasValue(1) && typedArrayObtainStyledAttributes.hasValue(1))) {
                    z = true;
                } else {
                    z = false;
                }
                mx0 mx0Var4 = new mx0(px0Var2, nx0Var2, dimension12, dimension13, dimension14, qx0Var2, xx0Var2, z16, z15, z17, z10, z11, z12, integer18, f2, z, integer10, integer11, dimension15, integer13, dimension16, dimension17, dimension18, integer14, integer12, dimension19, integer15, integer16, dimension20, dimension110, i5, i6, i7, i8, z13, z14, dimension111, integer17, string2, 69635, 1061158848, 62);
                typedArrayObtainStyledAttributes.recycle();
                mx0Var = mx0Var4;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
        }
        this.N = mx0Var.F;
        this.V = mx0Var.K;
        this.W = mx0Var.O;
        this.S = mx0Var.H0;
        this.Q = mx0Var.H;
        this.P = mx0Var.G;
        this.U = mx0Var.I;
        this.I = mx0Var.z0;
        this.J = mx0Var.A0;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ImageView_image);
        this.x = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(R.id.CropOverlayView);
        this.y = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(this);
        cropOverlayView.setInitialAttributeValues(mx0Var);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.CropProgressBar);
        this.B = progressBar;
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(mx0Var.J));
        i();
    }

    public final void a(float f, float f2, boolean z, boolean z2) {
        Bitmap bitmap = this.F;
        if (bitmap != null) {
            if (f <= 0.0f || f2 <= 0.0f) {
                return;
            }
            Matrix matrix = this.z;
            Matrix matrix2 = this.A;
            matrix.invert(matrix2);
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            matrix2.mapRect(cropWindowRect);
            matrix.reset();
            matrix.postTranslate((f - bitmap.getWidth()) / 2.0f, (f2 - bitmap.getHeight()) / 2.0f);
            e();
            int i = this.H;
            float[] fArr = this.C;
            if (i > 0) {
                Rect rect = c20.a;
                fArr.getClass();
                matrix.postRotate(i, (c20.n(fArr) + c20.o(fArr)) / 2.0f, (c20.p(fArr) + c20.l(fArr)) / 2.0f);
                e();
            }
            Rect rect2 = c20.a;
            fArr.getClass();
            float fMin = Math.min(f / (c20.o(fArr) - c20.n(fArr)), f2 / (c20.l(fArr) - c20.p(fArr)));
            xx0 xx0Var = this.N;
            xx0 xx0Var2 = xx0.x;
            xx0 xx0Var3 = xx0.y;
            if (xx0Var == xx0Var2 || ((xx0Var == xx0.z && fMin < 1.0f) || (fMin > 1.0f && this.V))) {
                matrix.postScale(fMin, fMin, (c20.n(fArr) + c20.o(fArr)) / 2.0f, (c20.p(fArr) + c20.l(fArr)) / 2.0f);
                e();
            } else if (xx0Var == xx0Var3) {
                this.e0 = Math.max(getWidth() / (c20.o(fArr) - c20.n(fArr)), getHeight() / (c20.l(fArr) - c20.p(fArr)));
            }
            boolean z3 = this.I;
            float f3 = this.e0;
            float f4 = z3 ? -f3 : f3;
            if (this.J) {
                f3 = -f3;
            }
            matrix.postScale(f4, f3, (c20.n(fArr) + c20.o(fArr)) / 2.0f, (c20.p(fArr) + c20.l(fArr)) / 2.0f);
            e();
            matrix.mapRect(cropWindowRect);
            if (this.N == xx0Var3 && z && !z2) {
                this.f0 = 0.0f;
                this.g0 = 0.0f;
            } else if (z) {
                this.f0 = f > c20.o(fArr) - c20.n(fArr) ? 0.0f : Math.max(Math.min((f / 2.0f) - cropWindowRect.centerX(), -c20.n(fArr)), getWidth() - c20.o(fArr)) / f4;
                this.g0 = f2 <= c20.l(fArr) - c20.p(fArr) ? Math.max(Math.min((f2 / 2.0f) - cropWindowRect.centerY(), -c20.p(fArr)), getHeight() - c20.l(fArr)) / f3 : 0.0f;
            } else {
                this.f0 = Math.min(Math.max(this.f0 * f4, -cropWindowRect.left), (-cropWindowRect.right) + f) / f4;
                this.g0 = Math.min(Math.max(this.g0 * f3, -cropWindowRect.top), (-cropWindowRect.bottom) + f2) / f3;
            }
            matrix.postTranslate(this.f0 * f4, this.g0 * f3);
            cropWindowRect.offset(this.f0 * f4, this.g0 * f3);
            cropOverlayView.setCropWindowRect(cropWindowRect);
            e();
            cropOverlayView.invalidate();
            ImageView imageView = this.x;
            if (z2) {
                jx0 jx0Var = this.E;
                jx0Var.getClass();
                System.arraycopy(fArr, 0, jx0Var.A, 0, 8);
                jx0Var.C.set(jx0Var.y.getCropWindowRect());
                matrix.getValues(jx0Var.E);
                imageView.startAnimation(this.E);
            } else {
                imageView.setImageMatrix(matrix);
            }
            j(false);
        }
    }

    public final void b() {
        Bitmap bitmap = this.F;
        if (bitmap != null && (this.M > 0 || this.c0 != null)) {
            bitmap.getClass();
            bitmap.recycle();
        }
        this.F = null;
        this.M = 0;
        this.c0 = null;
        this.d0 = 1;
        this.H = 0;
        this.e0 = 1.0f;
        this.f0 = 0.0f;
        this.g0 = 0.0f;
        this.z.reset();
        this.h0 = null;
        this.i0 = 0;
        this.x.setImageBitmap(null);
        h();
    }

    public final void c(Bitmap.CompressFormat compressFormat, int i, int i2, int i3, wx0 wx0Var, Uri uri) {
        compressFormat.getClass();
        wx0Var.getClass();
        if (this.b0 == null) {
            p70.s("mOnCropImageCompleteListener is not set");
            return;
        }
        Bitmap bitmap = this.F;
        if (bitmap != null) {
            WeakReference weakReference = this.l0;
            d10 d10Var = weakReference != null ? (d10) weakReference.get() : null;
            if (d10Var != null) {
                d10Var.Q.i(null);
            }
            Pair pair = (this.d0 > 1 || wx0Var == wx0.y) ? new Pair(Integer.valueOf(bitmap.getWidth() * this.d0), Integer.valueOf(bitmap.getHeight() * this.d0)) : new Pair(0, 0);
            Integer num = (Integer) pair.first;
            Integer num2 = (Integer) pair.second;
            Context context = getContext();
            context.getClass();
            WeakReference weakReference2 = new WeakReference(this);
            Uri uri2 = this.c0;
            float[] cropPoints = getCropPoints();
            int i4 = this.H;
            num.getClass();
            int iIntValue = num.intValue();
            num2.getClass();
            int iIntValue2 = num2.intValue();
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            boolean z = cropOverlayView.a0;
            int i5 = 0;
            int aspectRatioX = cropOverlayView.getAspectRatioX();
            int aspectRatioY = cropOverlayView.getAspectRatioY();
            wx0 wx0Var2 = wx0.x;
            int i6 = wx0Var != wx0Var2 ? i2 : 0;
            if (wx0Var != wx0Var2) {
                i5 = i3;
            }
            WeakReference weakReference3 = new WeakReference(new d10(context, weakReference2, uri2, bitmap, cropPoints, i4, iIntValue, iIntValue2, z, aspectRatioX, aspectRatioY, i6, i5, this.I, this.J, wx0Var, compressFormat, i, uri == null ? this.m0 : uri));
            this.l0 = weakReference3;
            Object obj = weakReference3.get();
            obj.getClass();
            d10 d10Var2 = (d10) obj;
            d10Var2.Q = qj8.q(d10Var2, xj1.a, null, new ii(4, null, d10Var2), 2);
            i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008a */
    public final void d(boolean z, boolean z2) {
        float fMax;
        int width = getWidth();
        int height = getHeight();
        if (this.F == null || width <= 0 || height <= 0) {
            return;
        }
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        RectF cropWindowRect = cropOverlayView.getCropWindowRect();
        if (z) {
            if (cropWindowRect.left < 0.0f || cropWindowRect.top < 0.0f || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                a(width, height, false, false);
                return;
            }
            return;
        }
        if (this.V || this.e0 > 1.0f) {
            if (this.e0 < this.W) {
                float f = width;
                if (cropWindowRect.width() < f * 0.5f) {
                    float f2 = height;
                    if (cropWindowRect.height() < 0.5f * f2) {
                        fMax = Math.min(this.W, Math.min(f / ((cropWindowRect.width() / this.e0) / 0.64f), f2 / ((cropWindowRect.height() / this.e0) / 0.64f)));
                    } else {
                        fMax = 0.0f;
                    }
                } else {
                    fMax = 0.0f;
                }
            } else {
                fMax = 0.0f;
            }
            if (this.e0 > 1.0f) {
                float f3 = width;
                if (cropWindowRect.width() > f3 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                    fMax = Math.max(1.0f, Math.min(f3 / ((cropWindowRect.width() / this.e0) / 0.51f), height / ((cropWindowRect.height() / this.e0) / 0.51f)));
                }
            }
            float f4 = this.V ? fMax : 1.0f;
            if (f4 <= 0.0f || f4 == this.e0) {
                return;
            }
            if (z2) {
                if (this.E == null) {
                    this.E = new jx0(this.x, cropOverlayView);
                }
                jx0 jx0Var = this.E;
                jx0Var.getClass();
                float[] fArr = this.C;
                fArr.getClass();
                Matrix matrix = this.z;
                matrix.getClass();
                jx0Var.reset();
                System.arraycopy(fArr, 0, jx0Var.z, 0, 8);
                jx0Var.B.set(jx0Var.y.getCropWindowRect());
                matrix.getValues(jx0Var.D);
            }
            this.e0 = f4;
            a(width, height, true, z2);
        }
    }

    public final void e() {
        float[] fArr = this.C;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Bitmap bitmap = this.F;
        bitmap.getClass();
        fArr[2] = bitmap.getWidth();
        fArr[3] = 0.0f;
        Bitmap bitmap2 = this.F;
        bitmap2.getClass();
        fArr[4] = bitmap2.getWidth();
        Bitmap bitmap3 = this.F;
        bitmap3.getClass();
        fArr[5] = bitmap3.getHeight();
        fArr[6] = 0.0f;
        Bitmap bitmap4 = this.F;
        bitmap4.getClass();
        fArr[7] = bitmap4.getHeight();
        Matrix matrix = this.z;
        matrix.mapPoints(fArr);
        float[] fArr2 = this.D;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 100.0f;
        fArr2[3] = 0.0f;
        fArr2[4] = 100.0f;
        fArr2[5] = 100.0f;
        fArr2[6] = 0.0f;
        fArr2[7] = 100.0f;
        matrix.mapPoints(fArr2);
    }

    public final void f(int i) {
        if (this.F != null) {
            int i2 = i < 0 ? (i % 360) + 360 : i % 360;
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            boolean z = !cropOverlayView.a0 && ((46 <= i2 && i2 < 135) || (216 <= i2 && i2 < 305));
            RectF rectF = c20.c;
            rectF.set(cropOverlayView.getCropWindowRect());
            float fHeight = (z ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z ? rectF.width() : rectF.height()) / 2.0f;
            if (z) {
                boolean z2 = this.I;
                this.I = this.J;
                this.J = z2;
            }
            Matrix matrix = this.z;
            Matrix matrix2 = this.A;
            matrix.invert(matrix2);
            float[] fArr = c20.d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            matrix2.mapPoints(fArr);
            this.H = (this.H + i2) % 360;
            a(getWidth(), getHeight(), true, false);
            float[] fArr2 = c20.e;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = this.e0 / ((float) Math.sqrt(Math.pow(fArr2[5] - fArr2[3], 2.0d) + Math.pow(fArr2[4] - fArr2[2], 2.0d)));
            this.e0 = fSqrt;
            this.e0 = Math.max(fSqrt, 1.0f);
            a(getWidth(), getHeight(), true, false);
            matrix.mapPoints(fArr2, fArr);
            float fSqrt2 = (float) Math.sqrt(Math.pow(fArr2[5] - fArr2[3], 2.0d) + Math.pow(fArr2[4] - fArr2[2], 2.0d));
            float f = fHeight * fSqrt2;
            float f2 = fWidth * fSqrt2;
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            rectF.set(f3 - f, f4 - f2, f3 + f, f4 + f2);
            cropOverlayView.g();
            cropOverlayView.setCropWindowRect(rectF);
            a(getWidth(), getHeight(), true, false);
            d(false, false);
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            cropOverlayView.e(cropWindowRect);
            cy0 cy0Var = cropOverlayView.D;
            cy0Var.getClass();
            cy0Var.a.set(cropWindowRect);
        }
    }

    public final void g(Bitmap bitmap, int i, Uri uri, int i2, int i3) {
        Bitmap bitmap2 = this.F;
        if (bitmap2 == null || !t73.d(bitmap2, bitmap)) {
            b();
            this.F = bitmap;
            this.x.setImageBitmap(bitmap);
            this.c0 = uri;
            this.M = i;
            this.d0 = i2;
            this.H = i3;
            a(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.y;
            if (cropOverlayView != null) {
                cropOverlayView.g();
                h();
            }
        }
    }

    public final Pair<Integer, Integer> getAspectRatio() {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        return new Pair<>(Integer.valueOf(cropOverlayView.getAspectRatioX()), Integer.valueOf(cropOverlayView.getAspectRatioY()));
    }

    public final nx0 getCornerShape() {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        return cropOverlayView.getCornerShape();
    }

    public final String getCropLabelText() {
        return this.R;
    }

    public final int getCropLabelTextColor() {
        return this.T;
    }

    public final float getCropLabelTextSize() {
        return this.S;
    }

    public final float[] getCropPoints() {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        RectF cropWindowRect = cropOverlayView.getCropWindowRect();
        float f = cropWindowRect.left;
        float f2 = cropWindowRect.top;
        float f3 = cropWindowRect.right;
        float f4 = cropWindowRect.bottom;
        float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
        Matrix matrix = this.z;
        Matrix matrix2 = this.A;
        matrix.invert(matrix2);
        matrix2.mapPoints(fArr);
        float[] fArr2 = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr2[i] = fArr[i] * this.d0;
        }
        return fArr2;
    }

    public final Rect getCropRect() {
        int i = this.d0;
        Bitmap bitmap = this.F;
        if (bitmap == null) {
            return null;
        }
        float[] cropPoints = getCropPoints();
        int width = bitmap.getWidth() * i;
        int height = i * bitmap.getHeight();
        Rect rect = c20.a;
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        return c20.m(cropPoints, width, height, cropOverlayView.a0, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY());
    }

    public final px0 getCropShape() {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        return cropOverlayView.getCropShape();
    }

    public final RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            return cropOverlayView.getCropWindowRect();
        }
        return null;
    }

    public final Bitmap getCroppedImage() {
        sw swVarE;
        Bitmap bitmap = this.F;
        if (bitmap == null) {
            return null;
        }
        Uri uri = this.c0;
        CropOverlayView cropOverlayView = this.y;
        if (uri == null || this.d0 <= 1) {
            Rect rect = c20.a;
            float[] cropPoints = getCropPoints();
            int i = this.H;
            cropOverlayView.getClass();
            swVarE = c20.e(bitmap, cropPoints, i, cropOverlayView.a0, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), this.I, this.J);
        } else {
            Rect rect2 = c20.a;
            Context context = getContext();
            context.getClass();
            Uri uri2 = this.c0;
            float[] cropPoints2 = getCropPoints();
            int i2 = this.H;
            Bitmap bitmap2 = this.F;
            bitmap2.getClass();
            int width = bitmap2.getWidth() * this.d0;
            Bitmap bitmap3 = this.F;
            bitmap3.getClass();
            int height = bitmap3.getHeight() * this.d0;
            cropOverlayView.getClass();
            swVarE = c20.c(context, uri2, cropPoints2, i2, width, height, cropOverlayView.a0, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), 0, 0, this.I, this.J);
        }
        return c20.q((Bitmap) swVarE.z, 0, 0, wx0.z);
    }

    public final Uri getCustomOutputUri() {
        return this.m0;
    }

    public final qx0 getGuidelines() {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        return cropOverlayView.getGuidelines();
    }

    public final int getImageResource() {
        return this.M;
    }

    public final Uri getImageUri() {
        return this.c0;
    }

    public final int getMaxZoom() {
        return this.W;
    }

    public final int getRotatedDegrees() {
        return this.H;
    }

    public final xx0 getScaleType() {
        return this.N;
    }

    public final Rect getWholeImageRect() {
        int i = this.d0;
        Bitmap bitmap = this.F;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i, bitmap.getHeight() * i);
    }

    public final void h() {
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.P || this.F == null) ? 4 : 0);
        }
    }

    public final void i() {
        this.B.setVisibility(this.U && ((this.F == null && this.k0 != null) || this.l0 != null) ? 0 : 4);
    }

    public final void j(boolean z) {
        Bitmap bitmap = this.F;
        CropOverlayView cropOverlayView = this.y;
        if (bitmap != null && !z) {
            float f = this.d0 * 100.0f;
            Rect rect = c20.a;
            float[] fArr = this.D;
            fArr.getClass();
            float fO = f / (c20.o(fArr) - c20.n(fArr));
            float fL = (this.d0 * 100.0f) / (c20.l(fArr) - c20.p(fArr));
            cropOverlayView.getClass();
            float width = getWidth();
            float height = getHeight();
            cy0 cy0Var = cropOverlayView.D;
            cy0Var.e = width;
            cy0Var.f = height;
            cy0Var.k = fO;
            cy0Var.l = fL;
        }
        cropOverlayView.getClass();
        cropOverlayView.h(getWidth(), getHeight(), z ? null : this.C);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.K <= 0 || this.L <= 0) {
            j(true);
            return;
        }
        if (this.F == null) {
            j(true);
            return;
        }
        float f = i3 - i;
        float f2 = i4 - i2;
        a(f, f2, true, false);
        RectF rectF = this.h0;
        if (rectF == null) {
            if (this.j0) {
                this.j0 = false;
                d(false, false);
                return;
            }
            return;
        }
        int i5 = this.i0;
        if (i5 != this.G) {
            this.H = i5;
            a(f, f2, true, false);
            this.i0 = 0;
        }
        this.z.mapRect(this.h0);
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            cropOverlayView.setCropWindowRect(rectF);
        }
        d(false, false);
        if (cropOverlayView != null) {
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            cropOverlayView.e(cropWindowRect);
            cy0 cy0Var = cropOverlayView.D;
            cy0Var.getClass();
            cy0Var.a.set(cropWindowRect);
        }
        this.h0 = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int width;
        int height;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.F;
        if (bitmap == null) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (size2 == 0) {
            size2 = bitmap.getHeight();
        }
        double width2 = size < bitmap.getWidth() ? ((double) size) / ((double) bitmap.getWidth()) : Double.POSITIVE_INFINITY;
        double height2 = size2 < bitmap.getHeight() ? ((double) size2) / ((double) bitmap.getHeight()) : Double.POSITIVE_INFINITY;
        if (width2 == Double.POSITIVE_INFINITY && height2 == Double.POSITIVE_INFINITY) {
            width = bitmap.getWidth();
            height = bitmap.getHeight();
        } else if (width2 <= height2) {
            height = (int) (((double) bitmap.getHeight()) * width2);
            width = size;
        } else {
            width = (int) (((double) bitmap.getWidth()) * height2);
            height = size2;
        }
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(width, size);
        } else if (mode != 1073741824) {
            size = width;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(height, size2);
        } else if (mode2 != 1073741824) {
            size2 = height;
        }
        this.K = size;
        this.L = size2;
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0067 */
    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        CropImageView cropImageView;
        Bitmap bitmap;
        parcelable.getClass();
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        if (this.k0 == null && this.c0 == null && this.F == null && this.M == 0) {
            Bundle bundle = (Bundle) parcelable;
            Parcelable parcelable2 = bundle.getParcelable("LOADED_IMAGE_URI");
            if (!(parcelable2 instanceof Uri)) {
                parcelable2 = null;
            }
            Uri uri = (Uri) parcelable2;
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string != null) {
                    Rect rect = c20.a;
                    Pair pair = c20.g;
                    if (pair != null) {
                        bitmap = t73.d(pair.first, string) ? (Bitmap) ((WeakReference) pair.second).get() : null;
                    } else {
                        bitmap = null;
                    }
                    c20.g = null;
                    if (bitmap == null || bitmap.isRecycled()) {
                        cropImageView = this;
                    } else {
                        cropImageView = this;
                        cropImageView.g(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                } else {
                    cropImageView = this;
                }
                if (cropImageView.c0 == null) {
                    cropImageView.setImageUriAsync(uri);
                }
            } else {
                cropImageView = this;
                int i = bundle.getInt("LOADED_IMAGE_RESOURCE");
                if (i > 0) {
                    cropImageView.setImageResource(i);
                } else {
                    Parcelable parcelable3 = bundle.getParcelable("LOADING_IMAGE_URI");
                    if (!(parcelable3 instanceof Uri)) {
                        parcelable3 = null;
                    }
                    Uri uri2 = (Uri) parcelable3;
                    if (uri2 != null) {
                        cropImageView.setImageUriAsync(uri2);
                    }
                }
            }
            int i2 = bundle.getInt("DEGREES_ROTATED");
            cropImageView.i0 = i2;
            cropImageView.H = i2;
            Parcelable parcelable4 = bundle.getParcelable("INITIAL_CROP_RECT");
            if (!(parcelable4 instanceof Rect)) {
                parcelable4 = null;
            }
            Rect rect2 = (Rect) parcelable4;
            CropOverlayView cropOverlayView = cropImageView.y;
            if (rect2 != null && (rect2.width() > 0 || rect2.height() > 0)) {
                cropOverlayView.getClass();
                cropOverlayView.setInitialCropWindowRect(rect2);
            }
            Parcelable parcelable5 = bundle.getParcelable("CROP_WINDOW_RECT");
            if (!(parcelable5 instanceof RectF)) {
                parcelable5 = null;
            }
            RectF rectF = (RectF) parcelable5;
            if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                cropImageView.h0 = rectF;
            }
            cropOverlayView.getClass();
            String string2 = bundle.getString("CROP_SHAPE");
            string2.getClass();
            cropOverlayView.setCropShape(px0.valueOf(string2));
            cropImageView.V = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            cropImageView.W = bundle.getInt("CROP_MAX_ZOOM");
            cropImageView.I = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
            cropImageView.J = bundle.getBoolean("CROP_FLIP_VERTICALLY");
            boolean z = bundle.getBoolean("SHOW_CROP_LABEL");
            cropImageView.Q = z;
            cropOverlayView.setCropperTextLabelVisibility(z);
        } else {
            cropImageView = this;
        }
        Parcelable parcelable6 = ((Bundle) parcelable).getParcelable("instanceState");
        super.onRestoreInstanceState(parcelable6 != null ? parcelable6 : null);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() throws Throwable {
        Uri uriR;
        if (this.c0 == null && this.F == null && this.M < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        if (this.O && this.c0 == null && this.M < 1) {
            Rect rect = c20.a;
            Context context = getContext();
            context.getClass();
            Bitmap bitmap = this.F;
            Uri uri = this.m0;
            try {
                bitmap.getClass();
                uriR = c20.r(context, bitmap, Bitmap.CompressFormat.JPEG, 95, uri);
            } catch (Exception e) {
                Log.w("AIC", "Failed to write bitmap to temp file for image-cropper save instance state", e);
                uriR = null;
            }
        } else {
            uriR = this.c0;
        }
        if (uriR != null && this.F != null) {
            String strE = dr0.e();
            Rect rect2 = c20.a;
            c20.g = new Pair(strE, new WeakReference(this.F));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", strE);
        }
        WeakReference weakReference = this.k0;
        p10 p10Var = weakReference != null ? (p10) weakReference.get() : null;
        if (p10Var != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", p10Var.y);
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uriR);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.M);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.d0);
        bundle.putInt("DEGREES_ROTATED", this.H);
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        bundle.putParcelable("INITIAL_CROP_RECT", cropOverlayView.getInitialCropWindowRect());
        RectF rectF = c20.c;
        rectF.set(cropOverlayView.getCropWindowRect());
        Matrix matrix = this.z;
        Matrix matrix2 = this.A;
        matrix.invert(matrix2);
        matrix2.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        px0 cropShape = cropOverlayView.getCropShape();
        cropShape.getClass();
        bundle.putString("CROP_SHAPE", cropShape.name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.V);
        bundle.putInt("CROP_MAX_ZOOM", this.W);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.I);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.J);
        bundle.putBoolean("SHOW_CROP_LABEL", this.Q);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.j0 = i3 > 0 && i4 > 0;
    }

    public final void setAutoZoomEnabled(boolean z) {
        if (this.V != z) {
            this.V = z;
            d(false, false);
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            cropOverlayView.invalidate();
        }
    }

    public final void setCenterMoveEnabled(boolean z) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        if (cropOverlayView.C != z) {
            cropOverlayView.C = z;
            d(false, false);
            cropOverlayView.invalidate();
        }
    }

    public final void setCornerShape(nx0 nx0Var) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        nx0Var.getClass();
        cropOverlayView.setCropCornerShape(nx0Var);
    }

    public final void setCropLabelText(String str) {
        str.getClass();
        this.R = str;
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            cropOverlayView.setCropLabelText(str);
        }
    }

    public final void setCropLabelTextColor(int i) {
        this.T = i;
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            cropOverlayView.setCropLabelTextColor(i);
        }
    }

    public final void setCropLabelTextSize(float f) {
        this.S = getCropLabelTextSize();
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            cropOverlayView.setCropLabelTextSize(f);
        }
    }

    public final void setCropRect(Rect rect) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        cropOverlayView.setInitialCropWindowRect(rect);
    }

    public final void setCropShape(px0 px0Var) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        px0Var.getClass();
        cropOverlayView.setCropShape(px0Var);
    }

    public final void setCustomOutputUri(Uri uri) {
        this.m0 = uri;
    }

    public final void setFixedAspectRatio(boolean z) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        cropOverlayView.setFixedAspectRatio(z);
    }

    public final void setFlippedHorizontally(boolean z) {
        if (this.I != z) {
            this.I = z;
            a(getWidth(), getHeight(), true, false);
        }
    }

    public final void setFlippedVertically(boolean z) {
        if (this.J != z) {
            this.J = z;
            a(getWidth(), getHeight(), true, false);
        }
    }

    public final void setGuidelines(qx0 qx0Var) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        qx0Var.getClass();
        cropOverlayView.setGuidelines(qx0Var);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        cropOverlayView.setInitialCropWindowRect(null);
        g(bitmap, 0, null, 1, 0);
    }

    public final void setImageCropOptions(mx0 mx0Var) {
        mx0Var.getClass();
        boolean z = mx0Var.K;
        boolean z2 = mx0Var.I;
        boolean z3 = mx0Var.G;
        setScaleType(mx0Var.F);
        this.m0 = mx0Var.m0;
        CropOverlayView cropOverlayView = this.y;
        if (cropOverlayView != null) {
            cropOverlayView.setInitialAttributeValues(mx0Var);
        }
        setMultiTouchEnabled(mx0Var.L);
        setCenterMoveEnabled(mx0Var.M);
        setShowCropOverlay(z3);
        setShowProgressBar(z2);
        setAutoZoomEnabled(z);
        setMaxZoom(mx0Var.O);
        setFlippedHorizontally(mx0Var.z0);
        setFlippedVertically(mx0Var.A0);
        this.V = z;
        this.P = z3;
        this.U = z2;
        this.B.setIndeterminateTintList(ColorStateList.valueOf(mx0Var.J));
    }

    public final void setImageResource(int i) {
        if (i != 0) {
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            cropOverlayView.setInitialCropWindowRect(null);
            g(BitmapFactory.decodeResource(getResources(), i), i, null, 1, 0);
        }
    }

    public final void setImageUriAsync(Uri uri) {
        p10 p10Var;
        if (uri != null) {
            WeakReference weakReference = this.k0;
            if (weakReference != null && (p10Var = (p10) weakReference.get()) != null) {
                p10Var.C.i(null);
            }
            b();
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            cropOverlayView.setInitialCropWindowRect(null);
            Context context = getContext();
            context.getClass();
            WeakReference weakReference2 = new WeakReference(new p10(context, this, uri));
            this.k0 = weakReference2;
            p10 p10Var2 = (p10) weakReference2.get();
            if (p10Var2 != null) {
                p10Var2.C = qj8.q(p10Var2, xj1.a, null, new ii(5, null, p10Var2), 2);
            }
            i();
        }
    }

    public final void setMaxZoom(int i) {
        if (this.W == i || i <= 0) {
            return;
        }
        this.W = i;
        d(false, false);
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        cropOverlayView.invalidate();
    }

    public final void setMultiTouchEnabled(boolean z) {
        CropOverlayView cropOverlayView = this.y;
        cropOverlayView.getClass();
        if (cropOverlayView.B != z) {
            cropOverlayView.B = z;
            if (z && cropOverlayView.A == null) {
                cropOverlayView.A = new ScaleGestureDetector(cropOverlayView.getContext(), new zx0(cropOverlayView));
            }
            d(false, false);
            cropOverlayView.invalidate();
        }
    }

    public final void setOnCropImageCompleteListener(rx0 rx0Var) {
        this.b0 = rx0Var;
    }

    public final void setOnSetImageUriCompleteListener(vx0 vx0Var) {
        this.a0 = vx0Var;
    }

    public final void setRotatedDegrees(int i) {
        int i2 = this.H;
        if (i2 != i) {
            f(i - i2);
        }
    }

    public final void setSaveBitmapToInstanceState(boolean z) {
        this.O = z;
    }

    public final void setScaleType(xx0 xx0Var) {
        xx0Var.getClass();
        if (xx0Var != this.N) {
            this.N = xx0Var;
            this.e0 = 1.0f;
            this.g0 = 0.0f;
            this.f0 = 0.0f;
            CropOverlayView cropOverlayView = this.y;
            if (cropOverlayView != null) {
                cropOverlayView.g();
            }
            requestLayout();
        }
    }

    public final void setShowCropLabel(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            CropOverlayView cropOverlayView = this.y;
            if (cropOverlayView != null) {
                cropOverlayView.setCropperTextLabelVisibility(z);
            }
        }
    }

    public final void setShowCropOverlay(boolean z) {
        if (this.P != z) {
            this.P = z;
            h();
        }
    }

    public final void setShowProgressBar(boolean z) {
        if (this.U != z) {
            this.U = z;
            i();
        }
    }

    public final void setSnapRadius(float f) {
        if (f >= 0.0f) {
            CropOverlayView cropOverlayView = this.y;
            cropOverlayView.getClass();
            cropOverlayView.setSnapRadius(f);
        }
    }

    public final void setOnCropWindowChangedListener(ux0 ux0Var) {
    }

    public final void setOnSetCropOverlayMovedListener(sx0 sx0Var) {
    }

    public final void setOnSetCropOverlayReleasedListener(tx0 tx0Var) {
    }

    public /* synthetic */ CropImageView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropImageView(Context context) {
        this(context, null, 2, null);
        context.getClass();
    }
}
