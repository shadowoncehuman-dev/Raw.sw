package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class w38 extends e48 {
    public static boolean m = false;
    public static Method n;
    public static Class o;
    public static Field p;
    public static Field q;
    public final WindowInsets c;
    public n53[] d;
    public n53 e;
    public h48 f;
    public n53 g;
    public int h;
    public int i;
    public int j;
    public Rect[][] k;
    public Rect[][] l;

    public w38(h48 h48Var, WindowInsets windowInsets) {
        super(h48Var);
        this.e = null;
        this.k = new Rect[10][];
        this.l = new Rect[10][];
        this.c = windowInsets;
    }

    private ak1 B(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.s()) {
            return ak1.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        z66 z66VarW = ml6.w(display, 0);
        z66 z66VarW2 = ml6.w(display, 1);
        z66 z66VarW3 = ml6.w(display, 2);
        z66 z66VarW4 = ml6.w(display, 3);
        return ak1.a(point.x, point.y, false, z66VarW != null ? z66VarW.b : 0, z66VarW2 != null ? z66VarW2.b : 0, z66VarW3 != null ? z66VarW3.b : 0, z66VarW4 != null ? z66VarW4.b : 0);
    }

    private static List<Rect> C(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[ak4.p(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] D(n53 n53Var) {
        ArrayList arrayList = new ArrayList();
        int i = n53Var.a;
        int i2 = n53Var.d;
        int i3 = n53Var.c;
        int i4 = n53Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, n53Var.a, this.i));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.j, i4));
        }
        if (i3 != 0) {
            int i5 = this.j;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.i));
        }
        if (i2 != 0) {
            int i6 = this.i;
            arrayList.add(new Rect(0, i6 - i2, this.j, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private n53 E(int i, boolean z) {
        n53 n53VarA = n53.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                n53VarA = n53.a(n53VarA, F(i2, z));
            }
        }
        return n53VarA;
    }

    private n53 G() {
        h48 h48Var = this.f;
        return h48Var != null ? h48Var.a.k() : n53.e;
    }

    private n53 H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            c82.r("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!m) {
            J();
        }
        Method method = n;
        if (method != null && o != null && p != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) p.get(q.get(objInvoke));
                if (rect != null) {
                    return n53.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void J() {
        try {
            n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            o = cls;
            p = cls.getDeclaredField("mVisibleInsets");
            q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            p.setAccessible(true);
            q.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        m = true;
    }

    public static boolean L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.e48
    public void A(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    public n53 F(int i, boolean z) {
        n53 n53VarK;
        int i2;
        n53 n53Var = n53.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    n53[] n53VarArr = this.d;
                    n53VarK = n53VarArr != null ? n53VarArr[ak4.p(8)] : null;
                    if (n53VarK != null) {
                        return n53VarK;
                    }
                    n53 n53VarM = m();
                    n53 n53VarG = G();
                    int i3 = n53VarM.d;
                    if (i3 > n53VarG.d) {
                        return n53.c(0, 0, 0, i3);
                    }
                    n53 n53Var2 = this.g;
                    if (n53Var2 != null && !n53Var2.equals(n53Var) && (i2 = this.g.d) > n53VarG.d) {
                        return n53.c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return l();
                    }
                    if (i == 32) {
                        return j();
                    }
                    if (i == 64) {
                        return n();
                    }
                    if (i == 128) {
                        h48 h48Var = this.f;
                        yj1 yj1VarG = h48Var != null ? h48Var.a.g() : g();
                        if (yj1VarG != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return n53.c(i4 >= 28 ? lt0.k(yj1VarG.a) : 0, i4 >= 28 ? lt0.m(yj1VarG.a) : 0, i4 >= 28 ? lt0.l(yj1VarG.a) : 0, i4 >= 28 ? lt0.j(yj1VarG.a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    n53 n53VarG2 = G();
                    n53 n53VarK2 = k();
                    return n53.c(Math.max(n53VarG2.a, n53VarK2.a), 0, Math.max(n53VarG2.c, n53VarK2.c), Math.max(n53VarG2.d, n53VarK2.d));
                }
                if ((this.h & 2) == 0) {
                    n53 n53VarM2 = m();
                    h48 h48Var2 = this.f;
                    n53VarK = h48Var2 != null ? h48Var2.a.k() : null;
                    int iMin = n53VarM2.d;
                    if (n53VarK != null) {
                        iMin = Math.min(iMin, n53VarK.d);
                    }
                    return n53.c(n53VarM2.a, 0, n53VarM2.c, iMin);
                }
            }
        } else {
            if (z) {
                return n53.c(0, Math.max(G().b, m().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return n53.c(0, m().b, 0, 0);
            }
        }
        return n53Var;
    }

    public boolean I(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !F(i, false).equals(n53.e);
    }

    public void K(n53 n53Var) {
        this.g = n53Var;
    }

    @Override // defpackage.e48
    public void d(View view) {
        this.j = view.getWidth();
        this.i = view.getHeight();
        n53 n53VarH = H(view);
        if (n53VarH == null) {
            n53VarH = n53.e;
        }
        K(n53VarH);
    }

    @Override // defpackage.e48
    public List<Rect> e(int i) {
        return C(this.k, i);
    }

    @Override // defpackage.e48
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        w38 w38Var = (w38) obj;
        return Objects.equals(this.g, w38Var.g) && L(this.h, w38Var.h);
    }

    @Override // defpackage.e48
    public List<Rect> f(int i) {
        return C(this.l, i);
    }

    @Override // defpackage.e48
    public n53 h(int i) {
        return E(i, false);
    }

    @Override // defpackage.e48
    public n53 i(int i) {
        return E(i, true);
    }

    @Override // defpackage.e48
    public final n53 m() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = n53.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.e48
    public void o(View view) {
        B(view);
    }

    @Override // defpackage.e48
    public void p() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iP = ak4.p(i);
            this.k[iP] = D(h(i));
            if (i != 8) {
                this.l[iP] = D(i(i));
            }
        }
    }

    @Override // defpackage.e48
    public h48 q(int i, int i2, int i3, int i4) {
        v38 o38Var;
        h48 h48VarG = h48.g(null, this.c);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            o38Var = new u38(h48VarG);
        } else if (i5 >= 35) {
            o38Var = new t38(h48VarG);
        } else if (i5 >= 34) {
            o38Var = new s38(h48VarG);
        } else if (i5 >= 31) {
            o38Var = new r38(h48VarG);
        } else if (i5 >= 30) {
            o38Var = new q38(h48VarG);
        } else {
            o38Var = i5 >= 29 ? new o38(h48VarG) : new n38(h48VarG);
        }
        o38Var.h(h48.e(m(), i, i2, i3, i4));
        o38Var.f(h48.e(k(), i, i2, i3, i4));
        return o38Var.b();
    }

    @Override // defpackage.e48
    public boolean s() {
        return this.c.isRound();
    }

    @Override // defpackage.e48
    public boolean t(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !I(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.e48
    public void v(n53[] n53VarArr) {
        this.d = n53VarArr;
    }

    @Override // defpackage.e48
    public void w(h48 h48Var) {
        this.f = h48Var;
    }

    @Override // defpackage.e48
    public void y(int i) {
        this.h = i;
    }

    @Override // defpackage.e48
    public void z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.k = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.e48
    public void u(ak1 ak1Var) {
    }
}
