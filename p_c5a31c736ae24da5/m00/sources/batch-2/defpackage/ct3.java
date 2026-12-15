package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ct3 implements bp6 {
    public static final Method X;
    public static final Method Y;
    public int C;
    public int D;
    public boolean F;
    public boolean G;
    public boolean H;
    public ry0 K;
    public View L;
    public AdapterView.OnItemClickListener M;
    public AdapterView.OnItemSelectedListener N;
    public final Handler S;
    public Rect U;
    public boolean V;
    public final ag W;
    public final Context x;
    public ListAdapter y;
    public gn1 z;
    public final int A = -2;
    public int B = -2;
    public final int E = 1002;
    public int I = 0;
    public final int J = Integer.MAX_VALUE;
    public final zs3 O = new zs3(this, 1);
    public final bt3 P = new bt3(0, this);
    public final at3 Q = new at3(this);
    public final zs3 R = new zs3(this, 0);
    public final Rect T = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                X = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                Y = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public ct3(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.x = context;
        this.S = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fi5.o, i, i2);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.D = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.F = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        ag agVar = new ag(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, fi5.s, i, i2);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            agVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        agVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : l70.o(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.W = agVar;
        agVar.setInputMethodMode(1);
    }

    public final boolean a() {
        return this.W.isShowing();
    }

    public final int b() {
        return this.C;
    }

    public final void c(int i) {
        this.C = i;
    }

    public final void d() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        gn1 gn1Var;
        gn1 gn1Var2 = this.z;
        Context context = this.x;
        ag agVar = this.W;
        if (gn1Var2 == null) {
            gn1 gn1VarP = p(context, !this.V);
            this.z = gn1VarP;
            gn1VarP.setAdapter(this.y);
            this.z.setOnItemClickListener(this.M);
            this.z.setFocusable(true);
            this.z.setFocusableInTouchMode(true);
            this.z.setOnItemSelectedListener(new ws3(0, this));
            this.z.setOnScrollListener(this.Q);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.N;
            if (onItemSelectedListener != null) {
                this.z.setOnItemSelectedListener(onItemSelectedListener);
            }
            agVar.setContentView(this.z);
        }
        Drawable background = agVar.getBackground();
        Rect rect = this.T;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.F) {
                this.D = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = xs3.a(agVar, this.L, this.D, agVar.getInputMethodMode() == 2);
        int i3 = this.A;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.B;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.z.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.z.getPaddingBottom() + this.z.getPaddingTop() + i : 0);
        }
        boolean z = agVar.getInputMethodMode() == 2;
        agVar.setWindowLayoutType(this.E);
        if (agVar.isShowing()) {
            if (this.L.isAttachedToWindow()) {
                int width = this.B;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.L.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.B;
                    if (z) {
                        agVar.setWidth(i5 == -1 ? -1 : 0);
                        agVar.setHeight(0);
                    } else {
                        agVar.setWidth(i5 == -1 ? -1 : 0);
                        agVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                agVar.setOutsideTouchable(true);
                View view = this.L;
                int i6 = width;
                int i7 = this.C;
                int i8 = this.D;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                agVar.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.B;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.L.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        agVar.setWidth(width2);
        agVar.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = X;
            if (method != null) {
                try {
                    method.invoke(agVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            ys3.b(agVar, true);
        }
        agVar.setOutsideTouchable(true);
        agVar.setTouchInterceptor(this.P);
        if (this.H) {
            agVar.setOverlapAnchor(this.G);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = Y;
            if (method2 != null) {
                try {
                    method2.invoke(agVar, this.U);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            ys3.a(agVar, this.U);
        }
        agVar.showAsDropDown(this.L, this.C, this.D, this.I);
        this.z.setSelection(-1);
        if ((!this.V || this.z.isInTouchMode()) && (gn1Var = this.z) != null) {
            gn1Var.setListSelectionHidden(true);
            gn1Var.requestLayout();
        }
        if (this.V) {
            return;
        }
        this.S.post(this.R);
    }

    public final void dismiss() {
        ag agVar = this.W;
        agVar.dismiss();
        agVar.setContentView(null);
        this.z = null;
        this.S.removeCallbacks(this.O);
    }

    public final Drawable f() {
        return this.W.getBackground();
    }

    public final void h(Drawable drawable) {
        this.W.setBackgroundDrawable(drawable);
    }

    public final void j(int i) {
        this.D = i;
        this.F = true;
    }

    public final gn1 k() {
        return this.z;
    }

    public final int n() {
        if (this.F) {
            return this.D;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        ry0 ry0Var = this.K;
        if (ry0Var == null) {
            this.K = new ry0(1, this);
        } else {
            ListAdapter listAdapter2 = this.y;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(ry0Var);
            }
        }
        this.y = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.K);
        }
        gn1 gn1Var = this.z;
        if (gn1Var != null) {
            gn1Var.setAdapter(this.y);
        }
    }

    public gn1 p(Context context, boolean z) {
        return new gn1(context, z);
    }

    public final void q(int i) {
        Drawable background = this.W.getBackground();
        if (background == null) {
            this.B = i;
            return;
        }
        Rect rect = this.T;
        background.getPadding(rect);
        this.B = rect.left + rect.right + i;
    }
}
