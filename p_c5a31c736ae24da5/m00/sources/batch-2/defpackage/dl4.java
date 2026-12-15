package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dl4 implements cl4 {
    public final fl4 x;
    public final st5 y;
    public Float z;

    public dl4(fl4 fl4Var, st5 st5Var) {
        st5Var.getClass();
        this.x = fl4Var;
        this.y = st5Var;
    }

    public final boolean a() {
        return false;
    }

    public final boolean b(List list, fl4 fl4Var) {
        list.getClass();
        return true;
    }

    public final boolean c(MotionEvent motionEvent) {
        return true;
    }

    public final boolean d() {
        return true;
    }

    public final boolean g() {
        return false;
    }

    public final void i(MotionEvent motionEvent) {
        ArrayList arrayListG;
        mm2 mm2Var;
        View childAt = this.y.getChildAt(0);
        mm2 mm2Var2 = null;
        ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
        if (scrollView == null) {
            return;
        }
        fl4 fl4Var = this.x;
        om2 om2Var = ((mm2) fl4Var).F;
        if (om2Var != null && (arrayListG = om2Var.b.g(scrollView)) != null) {
            Iterator it = arrayListG.iterator();
            do {
                if (!it.hasNext()) {
                    a66.k("Collection contains no element matching the predicate.");
                    return;
                }
                mm2Var = (mm2) it.next();
            } while (!(mm2Var instanceof fl4));
            mm2Var2 = mm2Var;
        }
        Float f = this.z;
        wk4 wk4Var = wk4.z;
        wk4 wk4Var2 = wk4.y;
        if (f != null) {
            float fFloatValue = f.floatValue() - motionEvent.getY();
            if (fFloatValue < 0.0f) {
                wk4Var = wk4.x;
            } else if (fFloatValue > 0.0f) {
                wk4Var = wk4Var2;
            }
        }
        if (mm2Var2 != null && mm2Var2.h == 4 && (wk4Var == wk4Var2 || scrollView.canScrollVertically(-1))) {
            fl4Var.m();
        }
        this.z = Float.valueOf(motionEvent.getY());
    }

    public final Boolean j(mm2 mm2Var) {
        mm2Var.getClass();
        return null;
    }

    public final boolean k(boolean z) {
        return false;
    }

    public final Boolean l(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    public final void f(fl4 fl4Var) {
    }

    public final void m(MotionEvent motionEvent) {
    }

    public final void e(fl4 fl4Var, int i) {
    }
}
