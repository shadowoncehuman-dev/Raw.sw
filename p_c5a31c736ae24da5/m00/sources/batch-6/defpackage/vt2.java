package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vt2 extends mm2 {
    public final boolean R = true;
    public final Handler S = new Handler(Looper.getMainLooper());
    public final lt1 T = new lt1(11, this);
    public e27 U = new e27();

    public static Boolean N(View view, View view2, View view3) {
        if (view3.equals(view2)) {
            return Boolean.TRUE;
        }
        if (view3.equals(view)) {
            return Boolean.FALSE;
        }
        if (!(view3 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view3;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.getClass();
            Boolean boolN = N(view, view2, childAt);
            if (boolN != null) {
                return boolN;
            }
        }
        return null;
    }

    public final boolean F(mm2 mm2Var) {
        mm2Var.getClass();
        if (!(mm2Var instanceof vt2) || ((vt2) mm2Var).M(this)) {
            return super.F(mm2Var);
        }
        View view = mm2Var.f;
        view.getClass();
        View view2 = ((mm2) this).f;
        view2.getClass();
        View rootView = view.getRootView();
        rootView.getClass();
        Boolean boolN = N(view, view2, rootView);
        boolN.getClass();
        return boolN.booleanValue();
    }

    public final boolean H(mm2 mm2Var) {
        mm2Var.getClass();
        if (((mm2Var instanceof vt2) && (M(mm2Var) || ((vt2) mm2Var).M(this))) || (mm2Var instanceof uj5)) {
            return true;
        }
        return super.H(mm2Var);
    }

    public final boolean I(mm2 mm2Var) {
        mm2Var.getClass();
        if ((mm2Var instanceof vt2) && !M(mm2Var) && !((vt2) mm2Var).M(this)) {
            View view = ((mm2) this).f;
            view.getClass();
            View view2 = mm2Var.f;
            view2.getClass();
            View rootView = view.getRootView();
            rootView.getClass();
            Boolean boolN = N(view, view2, rootView);
            if (boolN != null) {
                return boolN.booleanValue();
            }
        }
        return super.I(mm2Var);
    }

    public final void L() {
        int i = ((mm2) this).h;
        if (i == 0) {
            e();
        } else if (i == 2) {
            m();
        } else {
            if (i != 4) {
                return;
            }
            k();
        }
    }

    public final boolean M(mm2 mm2Var) {
        View view = mm2Var.f;
        while (view != null) {
            if (view.equals(((mm2) this).f)) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    public final boolean r() {
        return this.R;
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (motionEvent.getAction() == 0) {
            this.S.removeCallbacksAndMessages(null);
        } else {
            if (motionEvent.getAction() != 1 || ((mm2) this).k) {
                return;
            }
            L();
        }
    }

    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        if (motionEvent.getAction() == 10) {
            this.S.postDelayed(this.T, 4L);
            return;
        }
        if (!((mm2) this).k) {
            L();
            return;
        }
        if (((mm2) this).h == 4 && motionEvent.getToolType(0) == 2) {
            this.U = x78.m(motionEvent);
            return;
        }
        if (((mm2) this).h == 0) {
            if (motionEvent.getAction() == 7 || motionEvent.getAction() == 9) {
                d();
                a(false);
            }
        }
    }

    public final void z() {
        this.U = new e27();
    }
}
