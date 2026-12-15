package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ed8 implements Runnable {
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ long y;
    public final /* synthetic */ gf8 z;

    public ed8(fe8 fe8Var, long j) {
        this.y = j;
        Objects.requireNonNull(fe8Var);
        this.z = fe8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        long j = this.y;
        gf8 gf8Var = this.z;
        switch (i) {
            case 0:
                ((fe8) gf8Var).m1(j);
                break;
            default:
                wl8 wl8Var = (wl8) gf8Var;
                fe8 fe8Var = ((ni8) ((ko8) wl8Var).y).K;
                ni8.d(fe8Var);
                fe8Var.j1(j);
                wl8Var.C = null;
                break;
        }
    }

    public ed8(wl8 wl8Var, long j) {
        this.y = j;
        Objects.requireNonNull(wl8Var);
        this.z = wl8Var;
    }
}
