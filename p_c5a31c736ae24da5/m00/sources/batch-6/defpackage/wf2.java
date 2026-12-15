package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wf2 extends ek8 implements zx7, uw4, fd6, pg2 {
    public final xf2 H;
    public final xf2 I;
    public final Handler J;
    public final lg2 K;
    public final /* synthetic */ xf2 L;

    public wf2(xf2 xf2Var) {
        this.L = xf2Var;
        Handler handler = new Handler();
        this.H = xf2Var;
        this.I = xf2Var;
        this.J = handler;
        this.K = new lg2();
    }

    public final tw4 a() {
        return this.L.a();
    }

    public final yx7 e() {
        return this.L.e();
    }

    public final d74 h() {
        return (d74) ((un0) this.L).A.y;
    }

    public final ir3 j() {
        return this.L.R;
    }

    public final View t(int i) {
        return this.L.findViewById(i);
    }

    public final boolean u() {
        Window window = this.L.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    public final void b() {
    }
}
