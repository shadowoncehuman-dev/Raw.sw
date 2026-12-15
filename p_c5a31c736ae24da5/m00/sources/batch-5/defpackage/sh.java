package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class sh implements Runnable {
    public final /* synthetic */ oh A;
    public final /* synthetic */ ph B;
    public final /* synthetic */ yx5 C;
    public final /* synthetic */ CountDownLatch D;
    public final /* synthetic */ yh x;
    public final /* synthetic */ String y;
    public final /* synthetic */ re z;

    public /* synthetic */ sh(yh yhVar, String str, re reVar, oh ohVar, ph phVar, yx5 yx5Var, CountDownLatch countDownLatch) {
        this.x = yhVar;
        this.y = str;
        this.z = reVar;
        this.A = ohVar;
        this.B = phVar;
        this.C = yx5Var;
        this.D = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh yhVar = this.x;
        String str = this.y;
        re reVar = this.z;
        oh ohVar = this.A;
        ph phVar = this.B;
        yx5 yx5Var = this.C;
        CountDownLatch countDownLatch = this.D;
        try {
            yhVar.g(str, reVar, ohVar, phVar);
            countDownLatch.countDown();
        } catch (Throwable th) {
            try {
                yx5Var.x = th;
            } finally {
                countDownLatch.countDown();
            }
        }
    }
}
