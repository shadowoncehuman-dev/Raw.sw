package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class es implements mt3, bs0 {
    public final /* synthetic */ long x;

    public /* synthetic */ es(long j) {
        this.x = j;
    }

    public void accept(Object obj) {
        ((p75) obj).M(this.x);
    }

    @Override // defpackage.mt3
    public void invoke(Object obj) {
        pm4 pm4Var;
        b71 b71Var = (b71) obj;
        f71 f71Var = b71Var.b;
        if (b71Var == f71Var.j && (pm4Var = f71Var.n) != null) {
            i44 i44Var = (i44) pm4Var.y;
            i44Var.r1 = true;
            d74 d74Var = i44Var.g1;
            Handler handler = (Handler) d74Var.y;
            if (handler != null) {
                handler.post(new hr(d74Var, this.x));
            }
        }
    }
}
