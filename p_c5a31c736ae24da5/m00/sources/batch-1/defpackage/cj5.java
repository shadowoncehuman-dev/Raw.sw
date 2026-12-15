package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cj5 implements Choreographer.FrameCallback {
    public final /* synthetic */ hj5 x;
    public final /* synthetic */ gj5 y;

    public /* synthetic */ cj5(hj5 hj5Var, gj5 gj5Var) {
        this.x = hj5Var;
        this.y = gj5Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        hj5 hj5Var = this.x;
        hj5Var.o0 = null;
        hj5Var.q0 = false;
        hj5Var.s0 = this.y;
        hj5Var.t();
        hj5Var.o();
    }
}
