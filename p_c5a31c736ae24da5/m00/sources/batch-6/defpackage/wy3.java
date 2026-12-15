package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wy3 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean x;
    public final /* synthetic */ ry3 y;

    public wy3(ry3 ry3Var, boolean z) {
        this.x = z;
        this.y = ry3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        ry3 ry3Var = (ry3) view;
        boolean z = this.x;
        ry3 ry3Var2 = this.y;
        if (z) {
            ry3Var2.e();
        } else {
            ry3Var2.K.add(py3.C);
            ry3Var2.E.o();
        }
        ry3Var.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        ((ry3) view).removeOnAttachStateChangeListener(this);
    }
}
