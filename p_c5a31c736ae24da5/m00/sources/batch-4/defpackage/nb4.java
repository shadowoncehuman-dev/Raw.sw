package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nb4 implements ActionProvider.VisibilityListener {
    public jm4 a;
    public final ActionProvider b;

    public nb4(qb4 qb4Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        jm4 jm4Var = this.a;
        if (jm4Var != null) {
            jb4 jb4Var = ((mb4) jm4Var.y).n;
            jb4Var.h = true;
            jb4Var.p(true);
        }
    }
}
