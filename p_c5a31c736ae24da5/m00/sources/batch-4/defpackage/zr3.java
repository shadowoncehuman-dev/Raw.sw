package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class zr3 {
    public int a = -1;
    public RecyclerView b;
    public cx5 c;
    public boolean d;
    public boolean e;
    public View f;
    public final lx5 g;
    public boolean h;
    public final LinearInterpolator i;
    public final DecelerateInterpolator j;
    public PointF k;
    public final DisplayMetrics l;
    public boolean m;
    public float n;
    public int o;
    public int p;

    public zr3(Context context) {
        lx5 lx5Var = new lx5();
        lx5Var.d = -1;
        lx5Var.f = false;
        lx5Var.g = 0;
        lx5Var.a = 0;
        lx5Var.b = 0;
        lx5Var.c = Integer.MIN_VALUE;
        lx5Var.e = null;
        this.g = lx5Var;
        this.i = new LinearInterpolator();
        this.j = new DecelerateInterpolator();
        this.m = false;
        this.o = 0;
        this.p = 0;
        this.l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            p70.s("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int b(View view, int i) {
        cx5 cx5Var = this.c;
        if (cx5Var == null || !cx5Var.d()) {
            return 0;
        }
        dx5 dx5Var = (dx5) view.getLayoutParams();
        return a((view.getLeft() - ((dx5) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) dx5Var).leftMargin, view.getRight() + ((dx5) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) dx5Var).rightMargin, cx5Var.E(), cx5Var.n - cx5Var.F(), i);
    }

    public int c(View view, int i) {
        cx5 cx5Var = this.c;
        if (cx5Var == null || !cx5Var.e()) {
            return 0;
        }
        dx5 dx5Var = (dx5) view.getLayoutParams();
        return a((view.getTop() - ((dx5) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) dx5Var).topMargin, view.getBottom() + ((dx5) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) dx5Var).bottomMargin, cx5Var.G(), cx5Var.o - cx5Var.D(), i);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i) {
        float fAbs = Math.abs(i);
        if (!this.m) {
            this.n = d(this.l);
            this.m = true;
        }
        return (int) Math.ceil(fAbs * this.n);
    }

    public PointF f(int i) {
        Object obj = this.c;
        if (obj instanceof mx5) {
            return ((mx5) obj).a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + mx5.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8 */
    public final void g(int i, int i2) {
        PointF pointFF;
        RecyclerView recyclerView = this.b;
        if (this.a == -1 || recyclerView == null) {
            i();
        }
        if (this.d && this.f == null && this.c != null && (pointFF = f(this.a)) != null) {
            float f = pointFF.x;
            if (f != 0.0f || pointFF.y != 0.0f) {
                recyclerView.b0((int) Math.signum(f), (int) Math.signum(pointFF.y), null);
            }
        }
        this.d = false;
        View view = this.f;
        lx5 lx5Var = this.g;
        if (view != null) {
            this.b.getClass();
            rx5 rx5VarJ = RecyclerView.J(view);
            if ((rx5VarJ != null ? rx5VarJ.b() : -1) == this.a) {
                View view2 = this.f;
                nx5 nx5Var = recyclerView.D0;
                h(view2, lx5Var);
                lx5Var.a(recyclerView);
                i();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            nx5 nx5Var2 = recyclerView.D0;
            if (this.b.K.v() == 0) {
                i();
            } else {
                int i3 = this.o;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.o = i4;
                int i5 = this.p;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.p = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF pointFF2 = f(this.a);
                    if (pointFF2 != null) {
                        float f2 = pointFF2.x;
                        if (f2 == 0.0f && pointFF2.y == 0.0f) {
                            lx5Var.d = this.a;
                            i();
                        } else {
                            float f3 = pointFF2.y;
                            float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
                            float f4 = pointFF2.x / fSqrt;
                            pointFF2.x = f4;
                            float f5 = pointFF2.y / fSqrt;
                            pointFF2.y = f5;
                            this.k = pointFF2;
                            this.o = (int) (f4 * 10000.0f);
                            this.p = (int) (f5 * 10000.0f);
                            int iE = e(10000);
                            int i7 = (int) (this.o * 1.2f);
                            int i8 = (int) (this.p * 1.2f);
                            lx5Var.a = i7;
                            lx5Var.b = i8;
                            lx5Var.c = (int) (iE * 1.2f);
                            lx5Var.e = this.i;
                            lx5Var.f = true;
                        }
                    } else {
                        lx5Var.d = this.a;
                        i();
                    }
                }
            }
            boolean z = lx5Var.d >= 0;
            lx5Var.a(recyclerView);
            if (z && this.e) {
                this.d = true;
                recyclerView.A0.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015 */
    public void h(View view, lx5 lx5Var) {
        int i;
        PointF pointF = this.k;
        int i2 = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f == 0.0f) {
                i = 0;
            } else {
                i = f > 0.0f ? 1 : -1;
            }
        } else {
            i = 0;
        }
        int iB = b(view, i);
        PointF pointF2 = this.k;
        if (pointF2 != null) {
            float f2 = pointF2.y;
            if (f2 != 0.0f) {
                i2 = f2 > 0.0f ? 1 : -1;
            }
        }
        int iC = c(view, i2);
        int iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((iC * iC) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            lx5Var.a = -iB;
            lx5Var.b = -iC;
            lx5Var.c = iCeil;
            lx5Var.e = this.j;
            lx5Var.f = true;
        }
    }

    public final void i() {
        if (this.e) {
            this.e = false;
            this.p = 0;
            this.o = 0;
            this.k = null;
            this.b.D0.a = -1;
            this.f = null;
            this.a = -1;
            this.d = false;
            cx5 cx5Var = this.c;
            if (cx5Var.e == this) {
                cx5Var.e = null;
            }
            this.c = null;
            this.b = null;
        }
    }
}
