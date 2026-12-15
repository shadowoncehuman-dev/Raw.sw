package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nm8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ bg8 y;
    public final /* synthetic */ wm8 z;

    public /* synthetic */ nm8(wm8 wm8Var, bg8 bg8Var, int i) {
        this.x = i;
        this.y = bg8Var;
        this.z = wm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                wm8 wm8Var = this.z;
                synchronized (wm8Var) {
                    try {
                        wm8Var.x = false;
                        bn8 bn8Var = wm8Var.z;
                        if (!bn8Var.x1()) {
                            yg8 yg8Var = ((ni8) ((ko8) bn8Var).y).C;
                            ni8.g(yg8Var);
                            yg8Var.L.b("Connected to service");
                            bg8 bg8Var = this.y;
                            bn8Var.f1();
                            bn8Var.B = bg8Var;
                            bn8Var.t1();
                            bn8Var.v1();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                wm8 wm8Var2 = this.z;
                synchronized (wm8Var2) {
                    try {
                        wm8Var2.x = false;
                        bn8 bn8Var2 = wm8Var2.z;
                        if (!bn8Var2.x1()) {
                            yg8 yg8Var2 = ((ni8) ((ko8) bn8Var2).y).C;
                            ni8.g(yg8Var2);
                            yg8Var2.K.b("Connected to remote service");
                            bg8 bg8Var2 = this.y;
                            bn8Var2.f1();
                            bn8Var2.B = bg8Var2;
                            bn8Var2.t1();
                            bn8Var2.v1();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                bn8 bn8Var3 = this.z.z;
                ScheduledExecutorService scheduledExecutorService = bn8Var3.E;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    bn8Var3.E = null;
                    return;
                }
                return;
        }
    }
}
