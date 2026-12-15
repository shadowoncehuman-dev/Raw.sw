package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bk1 implements ck1 {
    public final ScheduledFuture x;

    public bk1(ScheduledFuture scheduledFuture) {
        this.x = scheduledFuture;
    }

    @Override // defpackage.ck1
    public final void c() {
        this.x.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.x + ']';
    }
}
