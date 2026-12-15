package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e84 implements bs0 {
    public final /* synthetic */ int A;
    public final /* synthetic */ x84 x;
    public final /* synthetic */ Surface y;
    public final /* synthetic */ int z;

    public /* synthetic */ e84(x84 x84Var, Surface surface, int i, int i2) {
        this.x = x84Var;
        this.y = surface;
        this.z = i;
        this.A = i2;
    }

    public final void accept(Object obj) {
        p75 p75Var = (p75) obj;
        x84 x84Var = this.x;
        ((l74) x84Var.g.get()).getClass();
        Surface surface = this.y;
        if (surface == null) {
            p75Var.O(null);
            x84Var.l = null;
        } else {
            w84 w84Var = new w84(surface, this.z, this.A);
            x84Var.l = w84Var;
            p75Var.O(w84Var);
        }
    }
}
