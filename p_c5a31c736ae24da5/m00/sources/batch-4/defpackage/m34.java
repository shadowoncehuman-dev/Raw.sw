package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import io.sentry.a2;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m34 extends Drawable implements ym6 {
    public static final Paint c0;
    public static final l34[] d0;
    public final rm6[] A;
    public final BitSet B;
    public boolean C;
    public boolean D;
    public final Matrix E;
    public final Path F;
    public final Path G;
    public final RectF H;
    public final RectF I;
    public final Region J;
    public final Region K;
    public final Paint L;
    public final Paint M;
    public final vl6 N;
    public final no2 O;
    public final q94 P;
    public PorterDuffColorFilter Q;
    public PorterDuffColorFilter R;
    public int S;
    public final RectF T;
    public final boolean U;
    public boolean V;
    public am6 W;
    public ov6 X;
    public final nv6[] Y;
    public float[] Z;
    public float[] a0;
    public js b0;
    public final r21 x;
    public k34 y;
    public final rm6[] z;

    static {
        Paint paint = new Paint(1);
        c0 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        d0 = new l34[4];
        int i = 0;
        while (true) {
            l34[] l34VarArr = d0;
            if (i >= l34VarArr.length) {
                return;
            }
            l34VarArr[i] = new l34(i);
            i++;
        }
    }

    public m34(k34 k34Var) {
        this.x = new r21(this);
        this.z = new rm6[4];
        this.A = new rm6[4];
        this.B = new BitSet(8);
        this.E = new Matrix();
        this.F = new Path();
        this.G = new Path();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new Region();
        this.K = new Region();
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.M = paint2;
        this.N = new vl6();
        this.P = Looper.getMainLooper().getThread() == Thread.currentThread() ? bm6.a : new q94();
        this.T = new RectF();
        this.U = true;
        this.V = true;
        this.Y = new nv6[4];
        this.y = k34Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        u();
        s(getState());
        this.O = new no2(this);
    }

    public final void b(Path path, RectF rectF) {
        this.P.b(this.y.a.c(), this.Z, this.y.i, rectF, this.O, path);
        if (this.y.h != 1.0f) {
            Matrix matrix = this.E;
            matrix.reset();
            float f = this.y.h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.T, true);
    }

    public final int c(int i) {
        k34 k34Var = this.y;
        float f = k34Var.m + 0.0f + k34Var.l;
        sp1 sp1Var = k34Var.b;
        return sp1Var != null ? sp1Var.a(f, i) : i;
    }

    public final void d(Canvas canvas) {
        if (this.B.cardinality() > 0) {
            Log.w("m34", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.y.o;
        Path path = this.F;
        vl6 vl6Var = this.N;
        if (i != 0) {
            canvas.drawPath(path, (Paint) vl6Var.d);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            rm6 rm6Var = this.z[i2];
            int i3 = this.y.n;
            Matrix matrix = rm6.b;
            rm6Var.a(matrix, vl6Var, i3, canvas);
            this.A[i2].a(matrix, vl6Var, this.y.n, canvas);
        }
        if (this.U) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.y.o));
            int iCos = (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.y.o));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, c0);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.Q;
        Paint paint2 = this.L;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i = this.y.k;
        paint2.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.R;
        Paint paint3 = this.M;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.y.j);
        int alpha2 = paint3.getAlpha();
        int i2 = this.y.k;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = k() || !n();
        Paint.Style style = this.y.p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z2 = this.C;
            paint = paint2;
            Path path = this.F;
            if (z2) {
                if (z) {
                    b(path, g());
                }
                this.C = false;
            }
            if (k()) {
                canvas.save();
                canvas.translate((int) (((double) this.y.o) * Math.sin(Math.toRadians(0.0d))), (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.y.o)));
                if (this.U) {
                    Rect bounds = getBounds();
                    RectF rectF = this.T;
                    int iWidth = (int) (rectF.width() - bounds.width());
                    int iHeight = (int) (rectF.height() - bounds.height());
                    if (iWidth < 0 || iHeight < 0) {
                        a2.j(dr0.n(iWidth, "Invalid shadow bounds. Check that the treatments result in a valid path. extra width: ", iHeight, " extra height: ", " path bounds: "), rectF);
                        return;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.y.n * 2) + ((int) rectF.width()) + iWidth, (this.y.n * 2) + ((int) rectF.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    int i3 = bounds.left;
                    int i4 = this.y.n;
                    float f = (i3 - i4) - iWidth;
                    float f2 = (bounds.top - i4) - iHeight;
                    canvas2.translate(-f, -f2);
                    d(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    d(canvas);
                    canvas.restore();
                }
            }
            e(canvas, paint, path, this.y.a.c(), this.Z, g());
        } else {
            paint = paint2;
        }
        if (l()) {
            if (this.D) {
                am6 am6VarI = i();
                zl6 zl6VarJ = am6VarI.j();
                av0 av0Var = am6VarI.e;
                r21 r21Var = this.x;
                zl6VarJ.e = r21Var.g(av0Var);
                zl6VarJ.f = r21Var.g(am6VarI.f);
                zl6VarJ.h = r21Var.g(am6VarI.h);
                zl6VarJ.g = r21Var.g(am6VarI.g);
                this.W = zl6VarJ.a();
                float[] fArr = this.Z;
                if (fArr != null) {
                    if (this.a0 == null) {
                        this.a0 = new float[fArr.length];
                    }
                    float fJ = j();
                    int i5 = 0;
                    while (true) {
                        float[] fArr2 = this.Z;
                        if (i5 >= fArr2.length) {
                            break;
                        }
                        this.a0[i5] = Math.max(0.0f, fArr2[i5] - fJ);
                        i5++;
                    }
                } else {
                    this.a0 = null;
                }
                if (z) {
                    am6 am6Var = this.W;
                    float[] fArr3 = this.a0;
                    float f3 = this.y.i;
                    RectF rectFG = g();
                    RectF rectF2 = this.I;
                    rectF2.set(rectFG);
                    float fJ2 = j();
                    rectF2.inset(fJ2, fJ2);
                    this.P.b(am6Var, fArr3, f3, rectF2, null, this.G);
                }
                this.D = false;
            }
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017 */
    public final void e(Canvas canvas, Paint paint, Path path, am6 am6Var, float[] fArr, RectF rectF) {
        float fA;
        if (fArr == null) {
            if (am6Var.i(rectF)) {
                fA = am6Var.e.a(rectF);
            } else {
                fA = -1.0f;
            }
        } else if (this.V) {
            fA = fArr[0];
        } else {
            fA = -1.0f;
        }
        if (fA < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f = fA * this.y.i;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    public void f(Canvas canvas) {
        am6 am6Var = this.W;
        float[] fArr = this.a0;
        RectF rectFG = g();
        RectF rectF = this.I;
        rectF.set(rectFG);
        float fJ = j();
        rectF.inset(fJ, fJ);
        e(canvas, this.M, this.G, am6Var, fArr, rectF);
    }

    public final RectF g() {
        Rect bounds = getBounds();
        RectF rectF = this.H;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.y.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.y;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031 */
    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        float fA;
        this.y.getClass();
        RectF rectFG = g();
        if (rectFG.isEmpty()) {
            return;
        }
        am6 am6VarC = this.y.a.c();
        float[] fArr = this.Z;
        if (fArr == null) {
            if (am6VarC.i(rectFG)) {
                fA = am6VarC.e.a(rectFG);
            } else {
                fA = -1.0f;
            }
        } else if (this.V) {
            fA = fArr[0];
        } else {
            fA = -1.0f;
        }
        if (fA >= 0.0f) {
            outline.setRoundRect(getBounds(), fA * this.y.i);
            return;
        }
        boolean z = this.C;
        Path path = this.F;
        if (z) {
            b(path, rectFG);
            this.C = false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            yl1.a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                xl1.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            xl1.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.y.g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.J;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.F;
        b(path, rectFG);
        Region region2 = this.K;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final float h() {
        float[] fArr = this.Z;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFG = g();
        am6 am6VarI = i();
        q94 q94Var = this.P;
        q94Var.getClass();
        float fA = am6VarI.e.a(rectFG);
        am6 am6VarI2 = i();
        q94Var.getClass();
        float fA2 = am6VarI2.h.a(rectFG) + fA;
        am6 am6VarI3 = i();
        q94Var.getClass();
        float fA3 = fA2 - am6VarI3.g.a(rectFG);
        am6 am6VarI4 = i();
        q94Var.getClass();
        return (fA3 - am6VarI4.f.a(rectFG)) / 2.0f;
    }

    public final am6 i() {
        return this.y.a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.C = true;
        this.D = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.y.e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.y.getClass();
        ColorStateList colorStateList2 = this.y.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.y.c;
        return (colorStateList3 != null && colorStateList3.isStateful()) || this.y.a.m();
    }

    public final float j() {
        if (l()) {
            return this.M.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final boolean k() {
        k34 k34Var = this.y;
        k34Var.getClass();
        return k34Var.n > 0 && !n() && !this.F.isConvex() && Build.VERSION.SDK_INT < 29;
    }

    public final boolean l() {
        Paint.Style style = this.y.p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.M.getStrokeWidth() > 0.0f;
    }

    public final void m(Context context) {
        this.y.b = new sp1(context);
        v();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.y = new k34(this.y);
        return this;
    }

    public final boolean n() {
        if (this.y.a.b(getState()).i(g())) {
            return this.Z == null || this.V;
        }
        return false;
    }

    public final void o(ov6 ov6Var) {
        if (this.X == ov6Var) {
            return;
        }
        this.X = ov6Var;
        int i = 0;
        while (true) {
            nv6[] nv6VarArr = this.Y;
            if (i >= nv6VarArr.length) {
                t(getState(), true);
                invalidateSelf();
                return;
            }
            if (nv6VarArr[i] == null) {
                nv6VarArr[i] = new nv6(this, d0[i]);
            }
            nv6 nv6Var = nv6VarArr[i];
            ov6 ov6Var2 = new ov6();
            ov6Var2.a((float) ov6Var.b);
            double d = ov6Var.a;
            ov6Var2.b((float) (d * d));
            nv6Var.m = ov6Var2;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.C = true;
        this.D = true;
        super.onBoundsChange(rect);
        if (!this.y.a.m() || rect.isEmpty()) {
            return;
        }
        t(getState(), true);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.v87
    public boolean onStateChange(int[] iArr) {
        if (this.y.a.m()) {
            t(iArr, false);
        }
        boolean z = s(iArr) || u();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final void p(float f) {
        k34 k34Var = this.y;
        if (k34Var.m != f) {
            k34Var.m = f;
            v();
        }
    }

    public final void q(ColorStateList colorStateList) {
        k34 k34Var = this.y;
        if (k34Var.c != colorStateList) {
            k34Var.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void r(yl6 yl6Var) {
        if (yl6Var instanceof am6) {
            setShapeAppearanceModel((am6) yl6Var);
            return;
        }
        sz6 sz6Var = (sz6) yl6Var;
        k34 k34Var = this.y;
        if (k34Var.a != sz6Var) {
            k34Var.a = sz6Var;
            t(getState(), true);
            invalidateSelf();
        }
    }

    public final boolean s(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.y.c == null || color2 == (colorForState2 = this.y.c.getColorForState(iArr, (color2 = (paint2 = this.L).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.y.d == null || color == (colorForState = this.y.d.getColorForState(iArr, (color = (paint = this.M).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        k34 k34Var = this.y;
        if (k34Var.k != i) {
            k34Var.k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.y.getClass();
        super.invalidateSelf();
    }

    public final void setShapeAppearanceModel(am6 am6Var) {
        this.y.a = am6Var;
        this.Z = null;
        this.a0 = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.y.e = colorStateList;
        u();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        k34 k34Var = this.y;
        if (k34Var.f != mode) {
            k34Var.f = mode;
            u();
            super.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 */
    public final void t(int[] iArr, boolean z) {
        boolean z2;
        av0 av0Var;
        RectF rectFG = g();
        if (!this.y.a.m() || rectFG.isEmpty()) {
            return;
        }
        int i = 0;
        boolean z3 = z | (this.X == null);
        if (this.Z == null) {
            this.Z = new float[4];
        }
        am6 am6VarB = this.y.a.b(iArr);
        float[] fArr = this.Z;
        if (fArr.length > 1) {
            float f = fArr[0];
            int i2 = 1;
            while (true) {
                if (i2 < fArr.length) {
                    if (fArr[i2] == f) {
                        i2++;
                        continue;
                    }
                } else if (am6VarB.i(g())) {
                    z2 = true;
                }
                z2 = false;
            }
        } else if (am6VarB.i(g())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.V = z2;
        if (!z2) {
            this.C = true;
            this.D = true;
        }
        while (i < 4) {
            this.P.getClass();
            if (i == 1) {
                av0Var = am6VarB.g;
            } else if (i != 2) {
                av0Var = i != 3 ? am6VarB.f : am6VarB.e;
            } else {
                av0Var = am6VarB.h;
            }
            float fA = av0Var.a(rectFG);
            if (z3) {
                this.Z[i] = fA;
            }
            nv6[] nv6VarArr = this.Y;
            nv6 nv6Var = nv6VarArr[i];
            if (nv6Var != null) {
                nv6Var.a(fA);
                if (z3) {
                    nv6VarArr[i].d();
                }
            }
            i++;
        }
        if (z3) {
            invalidateSelf();
        }
    }

    public final boolean u() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.Q;
        PorterDuffColorFilter porterDuffColorFilter3 = this.R;
        k34 k34Var = this.y;
        ColorStateList colorStateList = k34Var.e;
        PorterDuff.Mode mode = k34Var.f;
        if (colorStateList == null || mode == null) {
            int color = this.L.getColor();
            int iC = c(color);
            this.S = iC;
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iC2 = c(colorStateList.getColorForState(getState(), 0));
            this.S = iC2;
            porterDuffColorFilter = new PorterDuffColorFilter(iC2, mode);
        }
        this.Q = porterDuffColorFilter;
        this.y.getClass();
        this.R = null;
        this.y.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.Q) && Objects.equals(porterDuffColorFilter3, this.R)) ? false : true;
    }

    public final void v() {
        k34 k34Var = this.y;
        float f = k34Var.m + 0.0f;
        k34Var.n = (int) Math.ceil(0.75f * f);
        this.y.o = (int) Math.ceil(f * 0.25f);
        u();
        if (k() || !n()) {
            invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public m34(Context context, AttributeSet attributeSet, int i, int i2) {
        this(am6.g(context, attributeSet, i, i2).a());
    }

    public m34(am6 am6Var) {
        this(new k34(am6Var));
    }

    public m34(yl6 yl6Var) {
        this(new k34(yl6Var));
    }

    public m34() {
        this(new am6());
    }
}
