package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.testranker.android.R;
import defpackage.dx5;
import defpackage.ox0;
import defpackage.w50;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CarouselLayoutManager extends cx5 implements mx5 {
    public final mo1 p;
    public w50 q;
    public final View.OnLayoutChangeListener r;

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new od0();
        this.r = new md0(0, this);
        this.p = new mo1();
        n0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.f);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            n0();
            F0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final float C0(float f, float f2) {
        return E0() ? f - f2 : f + f2;
    }

    public final boolean D0() {
        return this.q.y == 0;
    }

    public final boolean E0() {
        return D0() && C() == 1;
    }

    public final void F0(int i) {
        pd0 pd0Var;
        if (i != 0 && i != 1) {
            p70.s(pa3.g(i, "invalid orientation:"));
            return;
        }
        c(null);
        w50 w50Var = this.q;
        if (w50Var == null || i != w50Var.y) {
            if (i == 0) {
                pd0Var = new pd0(this, 1);
            } else {
                if (i != 1) {
                    p70.s("invalid orientation");
                    return;
                }
                pd0Var = new pd0(this, 0);
            }
            this.q = pd0Var;
            n0();
        }
    }

    public final boolean L() {
        return true;
    }

    public final void R(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        mo1 mo1Var = this.p;
        float dimension = mo1Var.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        mo1Var.a = dimension;
        float dimension2 = mo1Var.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        mo1Var.b = dimension2;
        n0();
        recyclerView.addOnLayoutChangeListener(this.r);
    }

    public final void S(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.r);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039 */
    /* JADX WARN: Code duplicated, block: B:20:0x003d */
    /* JADX WARN: Code duplicated, block: B:24:0x0047 */
    public final View T(View view, int i, ox0 ox0Var, nx5 nx5Var) {
        byte b;
        if (v() != 0) {
            int i2 = this.q.y;
            if (i == 1) {
                b = -1;
            } else if (i == 2) {
                b = 1;
            } else if (i != 17) {
                if (i != 33) {
                    if (i != 66) {
                        if (i != 130) {
                            Log.d("CarouselLayoutManager", "Unknown focus request:" + i);
                        } else if (i2 == 1) {
                            b = 1;
                        }
                        b = -2147483648;
                    } else if (i2 != 0) {
                        b = -2147483648;
                    } else if (E0()) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                } else if (i2 == 1) {
                    b = -1;
                } else {
                    b = -2147483648;
                }
            } else if (i2 != 0) {
                b = -2147483648;
            } else if (E0()) {
                b = 1;
            } else {
                b = -1;
            }
            if (b != -2147483648) {
                if (b == -1) {
                    if (cx5.H(view) != 0) {
                        int iH = cx5.H(u(0)) - 1;
                        if (iH < 0 || iH >= B()) {
                            return u(E0() ? v() - 1 : 0);
                        }
                        this.q.n();
                        throw null;
                    }
                } else if (cx5.H(view) != B() - 1) {
                    int iH2 = cx5.H(u(v() - 1)) + 1;
                    if (iH2 < 0 || iH2 >= B()) {
                        return u(E0() ? 0 : v() - 1);
                    }
                    this.q.n();
                    throw null;
                }
            }
        }
        return null;
    }

    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(cx5.H(u(0)));
            accessibilityEvent.setToIndex(cx5.H(u(v() - 1)));
        }
    }

    public final void Y(int i, int i2) {
        B();
    }

    public final void Z() {
        B();
    }

    public final PointF a(int i) {
        return null;
    }

    public final void b0(int i, int i2) {
        B();
    }

    public final boolean d() {
        return D0();
    }

    public final void d0(ox0 ox0Var, nx5 nx5Var) {
        if (nx5Var.b() > 0) {
            if ((D0() ? ((cx5) this).n : ((cx5) this).o) > 0.0f) {
                E0();
                ox0Var.d(0);
                a66.m("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
                return;
            }
        }
        i0(ox0Var);
    }

    public final boolean e() {
        return !D0();
    }

    public final void e0(nx5 nx5Var) {
        if (v() == 0) {
            return;
        }
        cx5.H(u(0));
    }

    public final int j(nx5 nx5Var) {
        v();
        return 0;
    }

    public final int k(nx5 nx5Var) {
        return 0;
    }

    public final int l(nx5 nx5Var) {
        return 0;
    }

    public final int m(nx5 nx5Var) {
        v();
        return 0;
    }

    public final boolean m0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    public final int n(nx5 nx5Var) {
        return 0;
    }

    public final int o(nx5 nx5Var) {
        return 0;
    }

    public final int o0(int i, ox0 ox0Var, nx5 nx5Var) {
        if (!D0() || v() == 0 || i == 0) {
            return 0;
        }
        ox0Var.d(0);
        a66.m("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    public final int q0(int i, ox0 ox0Var, nx5 nx5Var) {
        if (!e() || v() == 0 || i == 0) {
            return 0;
        }
        ox0Var.d(0);
        a66.m("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        return 0;
    }

    public final dx5 r() {
        return new dx5(-2, -2);
    }

    public final void y(View view, Rect rect) {
        super.y(view, rect);
        rect.centerY();
        if (D0()) {
            rect.centerX();
        }
        throw null;
    }

    public final void z0(RecyclerView recyclerView, int i) {
        nd0 nd0Var = new nd0(this, recyclerView.getContext());
        ((zr3) nd0Var).a = i;
        A0(nd0Var);
    }

    public final void p0(int i) {
    }

    public CarouselLayoutManager() {
        mo1 mo1Var = new mo1();
        new od0();
        this.r = new md0(0, this);
        this.p = mo1Var;
        n0();
        F0(0);
    }
}
