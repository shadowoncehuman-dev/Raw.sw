package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g38 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ m38 a;
    public final /* synthetic */ h48 b;
    public final /* synthetic */ h48 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public g38(m38 m38Var, h48 h48Var, h48 h48Var2, int i, View view) {
        this.a = m38Var;
        this.b = h48Var;
        this.c = h48Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        v38 o38Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        m38 m38Var = this.a;
        l38 l38Var = m38Var.a;
        l38Var.e(animatedFraction);
        float fC = l38Var.c();
        PathInterpolator pathInterpolator = i38.e;
        int i = Build.VERSION.SDK_INT;
        h48 h48Var = this.b;
        if (i >= 36) {
            o38Var = new u38(h48Var);
        } else if (i >= 35) {
            o38Var = new t38(h48Var);
        } else if (i >= 34) {
            o38Var = new s38(h48Var);
        } else if (i >= 31) {
            o38Var = new r38(h48Var);
        } else if (i >= 30) {
            o38Var = new q38(h48Var);
        } else {
            o38Var = i >= 29 ? new o38(h48Var) : new n38(h48Var);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            e48 e48Var = h48Var.a;
            if (i3 == 0) {
                o38Var.d(i2, e48Var.h(i2));
            } else {
                n53 n53VarH = e48Var.h(i2);
                n53 n53VarH2 = this.c.a.h(i2);
                float f = 1.0f - fC;
                o38Var.d(i2, h48.e(n53VarH, (int) (((double) ((n53VarH.a - n53VarH2.a) * f)) + 0.5d), (int) (((double) ((n53VarH.b - n53VarH2.b) * f)) + 0.5d), (int) (((double) ((n53VarH.c - n53VarH2.c) * f)) + 0.5d), (int) (((double) ((n53VarH.d - n53VarH2.d) * f)) + 0.5d)));
            }
        }
        i38.h(this.e, o38Var.b(), Collections.singletonList(m38Var));
    }
}
