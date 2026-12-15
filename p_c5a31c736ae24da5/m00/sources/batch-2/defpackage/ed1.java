package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ed1 implements hd1 {
    public final /* synthetic */ long A;
    public final /* synthetic */ long B;
    public final /* synthetic */ TimeUnit C;
    public final /* synthetic */ int x;
    public final /* synthetic */ gd1 y;
    public final /* synthetic */ Runnable z;

    public /* synthetic */ ed1(gd1 gd1Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.x = i;
        this.y = gd1Var;
        this.z = runnable;
        this.A = j;
        this.B = j2;
        this.C = timeUnit;
    }

    public final ScheduledFuture a(r21 r21Var) {
        int i = this.x;
        Runnable runnable = this.z;
        gd1 gd1Var = this.y;
        switch (i) {
            case 0:
                return gd1Var.y.scheduleAtFixedRate(new fd1(gd1Var, runnable, r21Var, 0), this.A, this.B, this.C);
            default:
                return gd1Var.y.scheduleWithFixedDelay(new fd1(gd1Var, runnable, r21Var, 2), this.A, this.B, this.C);
        }
    }
}
