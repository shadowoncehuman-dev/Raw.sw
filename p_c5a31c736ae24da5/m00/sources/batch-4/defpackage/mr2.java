package defpackage;

import com.facebook.react.runtime.ReactHostImpl;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mr2 implements vp5 {
    public final /* synthetic */ nr2 a;
    public final /* synthetic */ ir2 b;
    public final /* synthetic */ so5 c;

    public mr2(nr2 nr2Var, ir2 ir2Var, so5 so5Var) {
        this.a = nr2Var;
        this.b = ir2Var;
        this.c = so5Var;
    }

    public final void a(k50 k50Var) {
        this.a.d(k50Var, this.b);
        ((ReactHostImpl) this.c).r.remove(this);
    }
}
