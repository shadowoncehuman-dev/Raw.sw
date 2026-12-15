package io.sentry.android.core.internal.util;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q implements Comparable {
    public final long x;
    public final long y;
    public final long z;

    public q(long j, long j2, long j3) {
        this.x = j;
        this.y = j2;
        this.z = j3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        int iCompare = Long.compare(this.y, qVar.y);
        return iCompare != 0 ? iCompare : Long.compare(this.x, qVar.x);
    }

    public q(long j) {
        this(j, j, 0L);
    }
}
