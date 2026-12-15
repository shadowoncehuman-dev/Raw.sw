package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pw4 implements OnBackAnimationCallback {
    public final /* synthetic */ nw4 a;
    public final /* synthetic */ nw4 b;
    public final /* synthetic */ ow4 c;
    public final /* synthetic */ ow4 d;

    public pw4(nw4 nw4Var, nw4 nw4Var2, ow4 ow4Var, ow4 ow4Var2) {
        this.a = nw4Var;
        this.b = nw4Var2;
        this.c = ow4Var;
        this.d = ow4Var2;
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        this.d.invoke();
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.c.invoke();
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new nv(backEvent));
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new nv(backEvent));
    }
}
