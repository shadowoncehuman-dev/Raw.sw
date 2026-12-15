package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v62 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ d72 y;

    public /* synthetic */ v62(d72 d72Var, int i) {
        this.x = i;
        this.y = d72Var;
    }

    public final Object invoke() {
        int i = this.x;
        d72 d72Var = this.y;
        switch (i) {
            case 0:
                return Uri.fromFile(d72Var.getAppContext().h()) + "/";
            default:
                return Uri.fromFile(d72Var.getAppContext().c()) + "/";
        }
    }
}
