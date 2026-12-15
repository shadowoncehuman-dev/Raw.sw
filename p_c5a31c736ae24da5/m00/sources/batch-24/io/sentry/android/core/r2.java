package io.sentry.android.core;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r2 implements Comparable {
    public final long A;
    public final boolean B;
    public final boolean C;
    public final long D;
    public final long x;
    public final long y;
    public final long z;

    public r2(long j, long j2, long j3, long j4, boolean z, boolean z2, long j5) {
        this.x = j;
        this.y = j2;
        this.z = j3;
        this.A = j4;
        this.B = z;
        this.C = z2;
        this.D = j5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.y, ((r2) obj).y);
    }

    public r2(long j) {
        this(j, j, 0L, 0L, false, false, 0L);
    }
}
