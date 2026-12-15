package defpackage;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lm1 extends ua1 {
    public final int h;
    public qw7 i;
    public final c7 j = new c7(12, this);
    public final /* synthetic */ mm1 k;

    public lm1(mm1 mm1Var, int i) {
        this.k = mm1Var;
        this.h = i;
    }

    public final void A(View view, float f, float f2) {
        int i;
        float f3 = ((jm1) view.getLayoutParams()).b;
        int width = view.getWidth();
        mm1 mm1Var = this.k;
        if (mm1Var.a(view, 3)) {
            i = (f > 0.0f || (f == 0.0f && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = mm1Var.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.i.p(i, view.getTop());
        mm1Var.invalidate();
    }

    public final boolean H(View view, int i) {
        if (!mm1.k(view)) {
            return false;
        }
        int i2 = this.h;
        mm1 mm1Var = this.k;
        return mm1Var.a(view, i2) && mm1Var.f(view) == 0;
    }

    public final int e(View view, int i) {
        mm1 mm1Var = this.k;
        if (mm1Var.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = mm1Var.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    public final int f(View view, int i) {
        return view.getTop();
    }

    public final int l(View view) {
        if (mm1.k(view)) {
            return view.getWidth();
        }
        return 0;
    }

    public final void v(int i, int i2) {
        int i3 = i & 1;
        mm1 mm1Var = this.k;
        View viewD = i3 == 1 ? mm1Var.d(3) : mm1Var.d(5);
        if (viewD == null || mm1Var.f(viewD) != 0) {
            return;
        }
        this.i.b(viewD, i2);
    }

    public final void w() {
        this.k.postDelayed(this.j, 160L);
    }

    public final void x(View view, int i) {
        ((jm1) view.getLayoutParams()).c = false;
        int i2 = this.h == 3 ? 5 : 3;
        mm1 mm1Var = this.k;
        View viewD = mm1Var.d(i2);
        if (viewD != null) {
            mm1Var.b(viewD);
        }
    }

    public final void y(int i) {
        View rootView;
        View view = this.i.t;
        mm1 mm1Var = this.k;
        int i2 = mm1Var.C.a;
        int i3 = mm1Var.D.a;
        int i4 = (i2 == 1 || i3 == 1) ? 1 : (i2 == 2 || i3 == 2) ? 2 : 0;
        if (view != null && i == 0) {
            float f = ((jm1) view.getLayoutParams()).b;
            if (f == 0.0f) {
                jm1 jm1Var = (jm1) view.getLayoutParams();
                if ((jm1Var.d & 1) == 1) {
                    jm1Var.d = 0;
                    ArrayList arrayList = mm1Var.P;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ao5 ao5Var = (ao5) ((im1) mm1Var.P.get(size));
                            ao5Var.getClass();
                            EventDispatcher eventDispatcher = ao5Var.b;
                            mm1 mm1Var2 = ao5Var.a;
                            eventDispatcher.e(new r20(t73.s(mm1Var2), mm1Var2.getId(), 1));
                        }
                    }
                    mm1Var.p(view, false);
                    mm1Var.o(view);
                    if (mm1Var.hasWindowFocus() && (rootView = mm1Var.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                jm1 jm1Var2 = (jm1) view.getLayoutParams();
                if ((jm1Var2.d & 1) == 0) {
                    jm1Var2.d = 1;
                    ArrayList arrayList2 = mm1Var.P;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            ao5 ao5Var2 = (ao5) ((im1) mm1Var.P.get(size2));
                            ao5Var2.getClass();
                            EventDispatcher eventDispatcher2 = ao5Var2.b;
                            mm1 mm1Var3 = ao5Var2.a;
                            eventDispatcher2.e(new r20(t73.s(mm1Var3), mm1Var3.getId(), 2));
                        }
                    }
                    mm1Var.p(view, true);
                    mm1Var.o(view);
                    if (mm1Var.hasWindowFocus()) {
                        mm1Var.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i4 != mm1Var.G) {
            mm1Var.G = i4;
            ArrayList arrayList3 = mm1Var.P;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    ao5 ao5Var3 = (ao5) ((im1) mm1Var.P.get(size3));
                    EventDispatcher eventDispatcher3 = ao5Var3.b;
                    mm1 mm1Var4 = ao5Var3.a;
                    eventDispatcher3.e(new om1(t73.s(mm1Var4), mm1Var4.getId(), i4, 0));
                }
            }
        }
    }

    public final void z(View view, int i, int i2) {
        int width = view.getWidth();
        mm1 mm1Var = this.k;
        float width2 = (mm1Var.a(view, 3) ? i + width : mm1Var.getWidth() - i) / width;
        mm1Var.n(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        mm1Var.invalidate();
    }
}
