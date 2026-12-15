package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s12 extends zz7 {
    public s12(int i) {
        ((zz7) this).c0 = i;
    }

    public static float V(hf7 hf7Var, float f) {
        Float f2;
        return (hf7Var == null || (f2 = (Float) hf7Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    public final ObjectAnimator S(ViewGroup viewGroup, View view, hf7 hf7Var, hf7 hf7Var2) {
        ty7.a.getClass();
        return U(view, V(hf7Var, 0.0f), 1.0f);
    }

    public final ObjectAnimator T(ViewGroup viewGroup, View view, hf7 hf7Var, hf7 hf7Var2) {
        wy7 wy7Var = ty7.a;
        wy7Var.getClass();
        ObjectAnimator objectAnimatorU = U(view, V(hf7Var, 1.0f), 0.0f);
        if (objectAnimatorU == null) {
            wy7Var.A(view, V(hf7Var2, 1.0f));
        }
        return objectAnimatorU;
    }

    public final ObjectAnimator U(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ty7.a.A(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, ty7.b, f2);
        r12 r12Var = new r12(view);
        objectAnimatorOfFloat.addListener(r12Var);
        q().a(r12Var);
        return objectAnimatorOfFloat;
    }

    public final void g(hf7 hf7Var) {
        zz7.Q(hf7Var);
        View view = hf7Var.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(ty7.a.p(view)) : Float.valueOf(0.0f);
        }
        hf7Var.a.put("android:fade:transitionAlpha", fValueOf);
    }

    public final boolean v() {
        return true;
    }
}
