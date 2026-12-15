package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import expo.modules.notifications.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i38 extends l38 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final h22 f = new h22(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(View view, m38 m38Var) {
        f38 f38VarJ = j(view);
        if (f38VarJ != null) {
            f38VarJ.onEnd(m38Var);
            if (f38VarJ.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), m38Var);
            }
        }
    }

    public static void g(View view, m38 m38Var, h48 h48Var, boolean z) {
        f38 f38VarJ = j(view);
        if (f38VarJ != null) {
            f38VarJ.mDispachedInsets = h48Var;
            if (!z) {
                f38VarJ.onPrepare(m38Var);
                z = f38VarJ.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), m38Var, h48Var, z);
            }
        }
    }

    public static void h(View view, h48 h48Var, List list) {
        f38 f38VarJ = j(view);
        if (f38VarJ != null) {
            h48Var = f38VarJ.onProgress(h48Var, list);
            if (f38VarJ.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), h48Var, list);
            }
        }
    }

    public static void i(View view, m38 m38Var, e38 e38Var) {
        f38 f38VarJ = j(view);
        if (f38VarJ != null) {
            f38VarJ.onStart(m38Var, e38Var);
            if (f38VarJ.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), m38Var, e38Var);
            }
        }
    }

    public static f38 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof h38) {
            return ((h38) tag).a;
        }
        return null;
    }
}
