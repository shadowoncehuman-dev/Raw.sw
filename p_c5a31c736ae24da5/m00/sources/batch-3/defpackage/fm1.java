package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class fm1 extends ImageView {
    public static boolean D = false;
    public boolean A;
    public boolean B;
    public Object C;
    public final jl x;
    public float y;
    public ye z;

    public fm1(Context context) {
        super(context);
        this.x = new jl();
        this.y = 0.0f;
        this.A = false;
        this.B = false;
        this.C = null;
        a(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        D = z;
    }

    public final void a(Context context) {
        try {
            ej2.z();
            ye yeVar = this.z;
            if (yeVar == null) {
                yeVar = new ye();
            }
            this.z = yeVar;
            if (this.A) {
                return;
            }
            boolean z = true;
            this.A = true;
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!D || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.B = z;
        } finally {
            ej2.z();
        }
    }

    public final void b() {
        Drawable drawable;
        if (!this.B || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public float getAspectRatio() {
        return this.y;
    }

    public bm1 getController() {
        return (bm1) this.z.b;
    }

    public Object getExtraData() {
        return this.C;
    }

    public em1 getHierarchy() {
        em1 em1Var = (em1) this.z.g;
        q58.v(em1Var, "Hierarchy has not been set");
        return em1Var;
    }

    public Drawable getTopLevelDrawable() {
        em1 em1Var = (em1) this.z.g;
        if (em1Var == null) {
            return null;
        }
        return ((dm2) em1Var).d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        ye yeVar = this.z;
        ((dm1) yeVar.c).a(cm1.L);
        yeVar.e = true;
        yeVar.d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ye yeVar = this.z;
        ((dm1) yeVar.c).a(cm1.M);
        yeVar.e = false;
        yeVar.d();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
        ye yeVar = this.z;
        ((dm1) yeVar.c).a(cm1.L);
        yeVar.e = true;
        yeVar.d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        jl jlVar = this.x;
        jlVar.a = i;
        jlVar.b = i2;
        float f = this.y;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (f > 0.0f && layoutParams != null) {
            int i3 = layoutParams.height;
            if (i3 == 0 || i3 == -2) {
                jlVar.b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(jlVar.a) - paddingRight) / f) + paddingBottom), jlVar.b), 1073741824);
            } else {
                int i4 = layoutParams.width;
                if (i4 == 0 || i4 == -2) {
                    jlVar.a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(jlVar.b) - paddingBottom) * f) + paddingRight), jlVar.a), 1073741824);
                }
            }
        }
        super.onMeasure(jlVar.a, jlVar.b);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        b();
        ye yeVar = this.z;
        ((dm1) yeVar.c).a(cm1.M);
        yeVar.e = false;
        yeVar.d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bm1 bm1Var;
        ye yeVar = this.z;
        if (yeVar.f() && (bm1Var = (bm1) yeVar.b) != null) {
            q1 q1Var = (q1) bm1Var;
            Class cls = q1.s;
            g12.a.getClass();
            if (vo4.l(2)) {
                g12.m(cls, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(q1Var)), q1Var.h, motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        b();
    }

    public void setAspectRatio(float f) {
        if (f == this.y) {
            return;
        }
        this.y = f;
        requestLayout();
    }

    public void setController(bm1 bm1Var) {
        this.z.i(bm1Var);
        em1 em1Var = (em1) this.z.g;
        super.setImageDrawable(em1Var == null ? null : ((dm2) em1Var).d);
    }

    public void setExtraData(Object obj) {
        this.C = obj;
    }

    public void setHierarchy(em1 em1Var) {
        bm1 bm1Var;
        ye yeVar = this.z;
        ((dm1) yeVar.c).a(cm1.x);
        boolean zF = yeVar.f();
        em1 em1Var2 = (em1) yeVar.g;
        j66 j66Var = em1Var2 == null ? null : ((dm2) em1Var2).d;
        if (j66Var != null) {
            j66Var.B = null;
        }
        q58.v(em1Var, "Hierarchy cannot be null");
        yeVar.g = em1Var;
        j66 j66Var2 = ((dm2) em1Var).d;
        yeVar.h(j66Var2 == null || j66Var2.isVisible());
        em1 em1Var3 = (em1) yeVar.g;
        j66 j66Var3 = em1Var3 == null ? null : ((dm2) em1Var3).d;
        if (j66Var3 != null) {
            j66Var3.B = yeVar;
        }
        if (zF && (bm1Var = (bm1) yeVar.b) != null) {
            ((b45) bm1Var).r(em1Var);
        }
        em1 em1Var4 = (em1) this.z.g;
        super.setImageDrawable(em1Var4 != null ? ((dm2) em1Var4).d : null);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        a(getContext());
        this.z.i(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        a(getContext());
        this.z.i(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        a(getContext());
        this.z.i(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        a(getContext());
        this.z.i(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.B = z;
    }

    @Override // android.view.View
    public final String toString() {
        t58 t58VarE0 = hl0.e0(this);
        ye yeVar = this.z;
        t58VarE0.p(yeVar != null ? yeVar.toString() : "<no holder set>", "holder");
        return t58VarE0.toString();
    }
}
