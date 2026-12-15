package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.testranker.android.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ie implements lw4 {
    public final /* synthetic */ int x;
    public final Object y;

    public ie() {
        this.x = 3;
        this.y = new ArrayList();
    }

    public final h48 c(View view, h48 h48Var) {
        h48 h48Var2;
        int i;
        int i2;
        boolean z;
        h48 h48VarB;
        v38 o38Var;
        boolean z2;
        int i3 = this.x;
        boolean z3 = true;
        Object obj = this.y;
        switch (i3) {
            case 0:
                boolean z4 = false;
                oe oeVar = (oe) obj;
                h48Var2 = oeVar.getFitsSystemWindows() ? h48Var : null;
                if (!Objects.equals(oeVar.D, h48Var2)) {
                    oeVar.D = h48Var2;
                    if (oeVar.U != null && oeVar.getTopInset() > 0) {
                        z4 = true;
                    }
                    oeVar.setWillNotDraw(!z4);
                    oeVar.requestLayout();
                }
                return h48Var;
            case 1:
                int iD = h48Var.d();
                qf qfVar = (qf) obj;
                Context context = qfVar.H;
                int iD2 = h48Var.d();
                ActionBarContextView actionBarContextView = qfVar.R;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    i = 0;
                    i2 = 8;
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qfVar.R.getLayoutParams();
                    if (qfVar.R.isShown()) {
                        if (qfVar.z0 == null) {
                            qfVar.z0 = new Rect();
                            qfVar.A0 = new Rect();
                        }
                        Rect rect = qfVar.z0;
                        Rect rect2 = qfVar.A0;
                        rect.set(h48Var.b(), h48Var.d(), h48Var.c(), h48Var.a());
                        ViewGroup viewGroup = qfVar.X;
                        if (Build.VERSION.SDK_INT >= 29) {
                            boolean z5 = uy7.a;
                            ry7.a(viewGroup, rect, rect2);
                        } else {
                            if (!uy7.a) {
                                uy7.a = true;
                                try {
                                    Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                                    uy7.b = declaredMethod;
                                    if (!declaredMethod.isAccessible()) {
                                        uy7.b.setAccessible(true);
                                    }
                                } catch (NoSuchMethodException unused) {
                                    Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                                }
                            }
                            Method method = uy7.b;
                            if (method != null) {
                                try {
                                    method.invoke(viewGroup, rect, rect2);
                                } catch (Exception e) {
                                    Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                                }
                            }
                        }
                        int i4 = rect.top;
                        int i5 = rect.left;
                        int i6 = rect.right;
                        ViewGroup viewGroup2 = qfVar.X;
                        WeakHashMap weakHashMap = nw7.a;
                        h48 h48VarA = gw7.a(viewGroup2);
                        int iB = h48VarA == null ? 0 : h48VarA.b();
                        int iC = h48VarA == null ? 0 : h48VarA.c();
                        if (marginLayoutParams.topMargin == i4 && marginLayoutParams.leftMargin == i5 && marginLayoutParams.rightMargin == i6) {
                            z2 = false;
                        } else {
                            marginLayoutParams.topMargin = i4;
                            marginLayoutParams.leftMargin = i5;
                            marginLayoutParams.rightMargin = i6;
                            z2 = true;
                        }
                        if (i4 <= 0 || qfVar.Z != null) {
                            i2 = 8;
                            View view2 = qfVar.Z;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i7 = marginLayoutParams2.height;
                                int i8 = marginLayoutParams.topMargin;
                                if (i7 != i8 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                                    marginLayoutParams2.height = i8;
                                    marginLayoutParams2.leftMargin = iB;
                                    marginLayoutParams2.rightMargin = iC;
                                    qfVar.Z.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context);
                            qfVar.Z = view3;
                            i2 = 8;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = iB;
                            layoutParams.rightMargin = iC;
                            qfVar.X.addView(qfVar.Z, -1, layoutParams);
                        }
                        View view4 = qfVar.Z;
                        z3 = view4 != null;
                        if (z3 && view4.getVisibility() != 0) {
                            View view5 = qfVar.Z;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                        }
                        if (!qfVar.e0 && z3) {
                            iD2 = 0;
                        }
                        z = z3;
                        z3 = z2;
                        i = 0;
                        break;
                    } else {
                        i2 = 8;
                        i = 0;
                        if (marginLayoutParams.topMargin != 0) {
                            marginLayoutParams.topMargin = 0;
                            z = false;
                        } else {
                            z = false;
                            z3 = false;
                        }
                    }
                    if (z3) {
                        qfVar.R.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = qfVar.Z;
                if (view6 != null) {
                    if (!z) {
                        i = i2;
                    }
                    view6.setVisibility(i);
                }
                if (iD != iD2) {
                    int iB2 = h48Var.b();
                    int iC2 = h48Var.c();
                    int iA = h48Var.a();
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 36) {
                        o38Var = new u38(h48Var);
                    } else if (i9 >= 35) {
                        o38Var = new t38(h48Var);
                    } else if (i9 >= 34) {
                        o38Var = new s38(h48Var);
                    } else if (i9 >= 31) {
                        o38Var = new r38(h48Var);
                    } else if (i9 >= 30) {
                        o38Var = new q38(h48Var);
                    } else {
                        o38Var = i9 >= 29 ? new o38(h48Var) : new n38(h48Var);
                    }
                    o38Var.h(n53.c(iB2, iD2, iC2, iA));
                    h48VarB = o38Var.b();
                } else {
                    h48VarB = h48Var;
                }
                return nw7.k(view, h48VarB);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ie2 ie2Var = (ie2) obj;
                h40 h40Var = ie2Var.J;
                if (h40Var != null) {
                    ie2Var.C.L(h40Var);
                }
                h40 h40Var2 = new h40(ie2Var.F, h48Var);
                ie2Var.J = h40Var2;
                h40Var2.e(ie2Var.getWindow());
                ie2Var.C.x(ie2Var.J);
                return h48Var;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                view.getClass();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((lw4) it.next()).c(view, h48Var);
                }
                return h48Var;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                cl0 cl0Var = (cl0) obj;
                h48Var2 = cl0Var.getFitsSystemWindows() ? h48Var : null;
                if (!Objects.equals(cl0Var.e0, h48Var2)) {
                    cl0Var.e0 = h48Var2;
                    cl0Var.requestLayout();
                }
                return h48Var.a.c();
            default:
                e48 e48Var = h48Var.a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                if (!Objects.equals(coordinatorLayout.J, h48Var)) {
                    coordinatorLayout.J = h48Var;
                    boolean z6 = h48Var.d() > 0;
                    coordinatorLayout.K = z6;
                    coordinatorLayout.setWillNotDraw(!z6 && coordinatorLayout.getBackground() == null);
                    if (!e48Var.r()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i10 = 0; i10 < childCount; i10++) {
                            View childAt = coordinatorLayout.getChildAt(i10);
                            WeakHashMap weakHashMap2 = nw7.a;
                            if (!childAt.getFitsSystemWindows() || ((iu0) childAt.getLayoutParams()).a == null || !e48Var.r()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                return h48Var;
        }
    }

    public /* synthetic */ ie(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
