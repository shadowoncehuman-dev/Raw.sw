package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class su6 implements View.OnLayoutChangeListener {
    public final /* synthetic */ u9 x;
    public final /* synthetic */ hq6 y;

    public su6(u9 u9Var, hq6 hq6Var) {
        this.x = u9Var;
        this.y = hq6Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        if (view.isAttachedToWindow()) {
            view.removeOnLayoutChangeListener(this);
            u9 u9Var = this.x;
            a66 a66Var = (a66) u9Var.C;
            if (a66Var == null) {
                return;
            }
            u9Var.C = null;
            hq6 hq6Var = this.y;
            ((ba5) hq6Var.x).I0().postOnAnimation(new wp5(hq6Var, 9, a66Var));
        }
    }
}
