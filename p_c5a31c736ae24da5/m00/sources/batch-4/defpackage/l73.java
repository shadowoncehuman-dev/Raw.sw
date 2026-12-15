package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l73 extends AbstractOwnableSynchronizer implements Runnable {
    public final fg7 x;

    public l73(fg7 fg7Var) {
        this.x = fg7Var;
    }

    public static void a(l73 l73Var, Thread thread) {
        l73Var.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.x.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
