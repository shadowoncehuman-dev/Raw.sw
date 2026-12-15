package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class um8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ bn8 y;

    public /* synthetic */ um8(bn8 bn8Var, int i) {
        this.x = i;
        this.y = bn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        bn8 bn8Var = this.y;
        switch (i) {
            case 0:
                bn8Var.m1();
                break;
            case 1:
                ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
                bg8 bg8Var = bn8Var.B;
                if (bg8Var == null) {
                    yg8 yg8Var = ni8Var.C;
                    ni8.g(yg8Var);
                    yg8Var.D.b("Failed to send Dma consent settings to service");
                } else {
                    try {
                        bg8Var.h(bn8Var.w1(false));
                        bn8Var.t1();
                    } catch (RemoteException e) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.c(e, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
                break;
            default:
                ni8 ni8Var2 = (ni8) ((ko8) bn8Var).y;
                bg8 bg8Var2 = bn8Var.B;
                if (bg8Var2 == null) {
                    yg8 yg8Var3 = ni8Var2.C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.b("Failed to send storage consent settings to service");
                } else {
                    try {
                        bg8Var2.s(bn8Var.w1(false));
                        bn8Var.t1();
                    } catch (RemoteException e2) {
                        yg8 yg8Var4 = ni8Var2.C;
                        ni8.g(yg8Var4);
                        yg8Var4.D.c(e2, "Failed to send storage consent settings to the service");
                    }
                }
                break;
        }
    }
}
