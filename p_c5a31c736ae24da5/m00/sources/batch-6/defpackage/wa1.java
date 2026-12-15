package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wa1 implements Animation.AnimationListener {
    public final /* synthetic */ xa1 A;
    public final /* synthetic */ ut6 x;
    public final /* synthetic */ ViewGroup y;
    public final /* synthetic */ View z;

    public wa1(ut6 ut6Var, ViewGroup viewGroup, View view, xa1 xa1Var) {
        this.x = ut6Var;
        this.y = viewGroup;
        this.z = view;
        this.A = xa1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        ViewGroup viewGroup = this.y;
        viewGroup.post(new cs(viewGroup, this.z, this.A, 5));
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.x + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.x + " has reached onAnimationStart.");
        }
    }
}
