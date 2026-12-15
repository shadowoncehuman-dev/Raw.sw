package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fh6 implements View.OnFocusChangeListener {
    public final /* synthetic */ gz0 a;

    public fh6(gz0 gz0Var) {
        this.a = gz0Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        gz0 gz0Var = this.a;
        View.OnFocusChangeListener onFocusChangeListener = gz0Var.m0;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(gz0Var, z);
        }
    }
}
