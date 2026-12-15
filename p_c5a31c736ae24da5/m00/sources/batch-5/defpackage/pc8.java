package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pc8 extends Thread {
    public final WeakReference x;
    public final long y;
    public final CountDownLatch z = new CountDownLatch(1);
    public boolean A = false;

    public pc8(z8 z8Var, long j) {
        this.x = new WeakReference(z8Var);
        this.y = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        z8 z8Var;
        WeakReference weakReference = this.x;
        try {
            if (this.z.await(this.y, TimeUnit.MILLISECONDS) || (z8Var = (z8) weakReference.get()) == null) {
                return;
            }
            z8Var.b();
            this.A = true;
        } catch (InterruptedException unused) {
            z8 z8Var2 = (z8) weakReference.get();
            if (z8Var2 != null) {
                z8Var2.b();
                this.A = true;
            }
        }
    }
}
