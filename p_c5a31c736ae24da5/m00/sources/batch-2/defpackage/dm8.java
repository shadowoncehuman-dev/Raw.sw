package defpackage;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dm8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ uq8 y;
    public final /* synthetic */ bn8 z;

    public dm8(bn8 bn8Var, uq8 uq8Var) {
        this.x = 4;
        this.y = uq8Var;
        Objects.requireNonNull(bn8Var);
        this.z = bn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        uq8 uq8Var = this.y;
        bn8 bn8Var = this.z;
        switch (i) {
            case 0:
                bg8 bg8Var = bn8Var.B;
                ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
                if (bg8Var != null) {
                    try {
                        bg8Var.B(uq8Var);
                    } catch (RemoteException e) {
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        yg8Var.D.c(e, "Failed to reset data on the service: remote exception");
                    }
                    bn8Var.t1();
                } else {
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.b("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                bg8 bg8Var2 = bn8Var.B;
                ni8 ni8Var2 = (ni8) ((ko8) bn8Var).y;
                if (bg8Var2 == null) {
                    yg8 yg8Var3 = ni8Var2.C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.b("Discarding data. Failed to send app launch");
                } else {
                    try {
                        qb8 qb8Var = ni8Var2.A;
                        wf8 wf8Var = xf8.b1;
                        if (qb8Var.q1(null, wf8Var)) {
                            bn8Var.y1(bg8Var2, null, uq8Var);
                        }
                        bg8Var2.o(uq8Var);
                        ni8Var2.i().l1();
                        ni8Var2.A.q1(null, wf8Var);
                        bn8Var.y1(bg8Var2, null, uq8Var);
                        bn8Var.t1();
                    } catch (RemoteException e2) {
                        yg8 yg8Var4 = ni8Var2.C;
                        ni8.g(yg8Var4);
                        yg8Var4.D.c(e2, "Failed to send app launch to the service");
                        return;
                    }
                }
                break;
            case 2:
                bg8 bg8Var3 = bn8Var.B;
                ni8 ni8Var3 = (ni8) ((ko8) bn8Var).y;
                if (bg8Var3 == null) {
                    yg8 yg8Var5 = ni8Var3.C;
                    ni8.g(yg8Var5);
                    yg8Var5.G.b("Failed to send app backgrounded");
                } else {
                    try {
                        bg8Var3.H(uq8Var);
                        bn8Var.t1();
                    } catch (RemoteException e3) {
                        yg8 yg8Var6 = ni8Var3.C;
                        ni8.g(yg8Var6);
                        yg8Var6.D.c(e3, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
                break;
            case 3:
                bg8 bg8Var4 = bn8Var.B;
                ni8 ni8Var4 = (ni8) ((ko8) bn8Var).y;
                if (bg8Var4 == null) {
                    yg8 yg8Var7 = ni8Var4.C;
                    ni8.g(yg8Var7);
                    yg8Var7.D.b("Failed to send measurementEnabled to service");
                } else {
                    try {
                        bg8Var4.c(uq8Var);
                        bn8Var.t1();
                    } catch (RemoteException e4) {
                        yg8 yg8Var8 = ni8Var4.C;
                        ni8.g(yg8Var8);
                        yg8Var8.D.c(e4, "Failed to send measurementEnabled to the service");
                        return;
                    }
                }
                break;
            default:
                bg8 bg8Var5 = bn8Var.B;
                ni8 ni8Var5 = (ni8) ((ko8) bn8Var).y;
                if (bg8Var5 == null) {
                    yg8 yg8Var9 = ni8Var5.C;
                    ni8.g(yg8Var9);
                    yg8Var9.D.b("Failed to send consent settings to service");
                } else {
                    try {
                        bg8Var5.u(uq8Var);
                        bn8Var.t1();
                    } catch (RemoteException e5) {
                        yg8 yg8Var10 = ni8Var5.C;
                        ni8.g(yg8Var10);
                        yg8Var10.D.c(e5, "Failed to send consent settings to the service");
                    }
                }
                break;
        }
    }

    public /* synthetic */ dm8(bn8 bn8Var, uq8 uq8Var, int i) {
        this.x = i;
        this.y = uq8Var;
        this.z = bn8Var;
    }
}
