package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class id1 extends h4 implements ScheduledFuture {
    public final ScheduledFuture E;

    public id1(hd1 hd1Var) {
        this.E = hd1Var.a(new r21(this));
    }

    public final void b() {
        ScheduledFuture scheduledFuture = this.E;
        Object obj = ((h4) this).x;
        scheduledFuture.cancel((obj instanceof a4) && ((a4) obj).a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.E.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.E.getDelay(timeUnit);
    }
}
