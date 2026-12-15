package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vn4 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ wn4 c;

    public vn4(wn4 wn4Var, g71 g71Var, Executor executor) {
        this.c = wn4Var;
        this.a = new WeakReference(g71Var);
        this.b = executor;
    }
}
