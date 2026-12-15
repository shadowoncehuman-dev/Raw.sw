package defpackage;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fl4 extends mm2 {
    public static final z47 Z = new z47(new uk3(6));
    public static final xk4 a0 = new xk4(0);
    public boolean S;
    public boolean T;
    public boolean U;
    public Boolean V;
    public View W;
    public vk4 Y;
    public final boolean R = true;
    public cl4 X = a0;

    public fl4() {
        ((mm2) this).E = true;
    }

    public final void B() {
        super.B();
        this.S = false;
        this.T = false;
        this.U = false;
        ((mm2) this).E = true;
        this.V = Boolean.TRUE;
    }

    public final boolean F(mm2 mm2Var) {
        mm2Var.getClass();
        return L(mm2Var);
    }

    public final boolean G(ArrayList arrayList) {
        arrayList.getClass();
        return this.X.b(arrayList, this);
    }

    public final boolean H(mm2 mm2Var) {
        mm2Var.getClass();
        Boolean boolJ = this.X.j(mm2Var);
        if (boolJ != null) {
            return boolJ.booleanValue();
        }
        if (super.H(mm2Var)) {
            return true;
        }
        if ((mm2Var instanceof fl4) && mm2Var.h == 4) {
            fl4 fl4Var = (fl4) mm2Var;
            if (fl4Var.T && !fl4Var.U) {
                return false;
            }
        }
        boolean zL = L(mm2Var);
        int i = mm2Var.h;
        int i2 = ((mm2) this).h;
        if (!(i2 == 4 && i == 4 && zL) && i2 == 4 && zL) {
            return !this.X.a() || mm2Var.d > 0;
        }
        return false;
    }

    public final boolean L(mm2 mm2Var) {
        mm2Var.getClass();
        if (this.T) {
            return this.U && mm2Var.r();
        }
        return true;
    }

    public final void M() {
        View view;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setAction(3);
        this.X.l(((mm2) this).f, motionEventObtain);
        if (((mm2) this).h == 4 && this.X.g() && (view = ((mm2) this).f) != null) {
            view.stopNestedScroll();
        }
        motionEventObtain.recycle();
    }

    public final void g(MotionEvent motionEvent) {
        vk4 vk4Var = new vk4(((mm2) this).D, ((mm2) this).I, ((mm2) this).k);
        if (vk4Var.equals(this.Y)) {
            return;
        }
        this.Y = vk4Var;
        super.g(motionEvent);
        this.X.f(this);
    }

    public final void h(int i, int i2) {
        this.Y = null;
        super.h(i, i2);
        this.X.e(this, i);
    }

    public final boolean r() {
        return this.R;
    }

    public final void u() {
        M();
    }

    public final void v() {
        M();
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        View view = ((mm2) this).f;
        view.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int i = ((mm2) this).h;
        if (actionMasked == 1) {
            if (i != 0 || this.X.c(motionEvent)) {
                this.X.l(view, motionEvent);
                if (((mm2) this).h == 4 && this.X.g()) {
                    view.stopNestedScroll();
                }
                int i2 = ((mm2) this).h;
                if ((i2 == 0 || i2 == 2) && this.X.h(view)) {
                    a(false);
                }
                if (((mm2) this).h == 0) {
                    e();
                } else {
                    k();
                }
            } else {
                e();
            }
            this.X.m(motionEvent);
            return;
        }
        if (i != 0 && i != 2) {
            if (i == 4) {
                this.X.l(view, motionEvent);
                return;
            }
            return;
        }
        if (i != 2 && this.X.c(motionEvent)) {
            d();
        }
        if (this.S) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
            }
            this.X.l(view, motionEvent);
            a(false);
            return;
        }
        boolean z = (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
        cl4 cl4Var = this.X;
        if (z) {
            cl4Var.l(view, motionEvent);
            a(false);
        } else if (cl4Var.d()) {
            this.X.i(motionEvent);
        }
    }

    public final void y() {
        View view;
        KeyEvent.Callback callback = ((mm2) this).f;
        if (callback instanceof cl4) {
            this.X = (cl4) callback;
        } else if (callback instanceof fo5) {
            this.X = new al4(this, (fo5) callback);
        } else if (callback instanceof st5) {
            this.X = new dl4(this, (st5) callback);
        } else if ((callback instanceof us5) || (callback instanceof po5)) {
            this.X = new xk4(2);
        } else if (callback instanceof hu5) {
            this.X = new el4();
        } else if (callback instanceof uu5) {
            this.X = new xk4(1);
        }
        Boolean bool = this.V;
        if (bool == null || (view = ((mm2) this).f) == null || !yk4.c(view, bool)) {
            return;
        }
        this.W = view;
    }

    public final void z() {
        this.X = a0;
        this.Y = null;
        View view = this.W;
        if (view != null) {
            yk4.c(view, null);
        }
        this.W = null;
    }
}
