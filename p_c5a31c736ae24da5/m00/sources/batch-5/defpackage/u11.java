package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class u11 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ y11 y;

    public /* synthetic */ u11(y11 y11Var, int i) {
        this.x = i;
        this.y = y11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        y11 y11Var = this.y;
        switch (i) {
            case 0:
                y11Var.E();
                break;
            default:
                try {
                    y11Var.C(false);
                } catch (Exception e) {
                    y11Var.Z = new IOException(e);
                }
                break;
        }
    }
}
