package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z5 extends y4 {
    public final long x;
    public final long y;

    public z5() {
        this(System.currentTimeMillis(), System.nanoTime());
    }

    @Override // io.sentry.y4, java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public final int compareTo(y4 y4Var) {
        if (!(y4Var instanceof z5)) {
            return super.compareTo(y4Var);
        }
        z5 z5Var = (z5) y4Var;
        long j = z5Var.x;
        long j2 = this.x;
        return j2 == j ? Long.compare(this.y, z5Var.y) : Long.compare(j2, j);
    }

    @Override // io.sentry.y4
    public final long b(y4 y4Var) {
        return y4Var instanceof z5 ? this.y - ((z5) y4Var).y : super.b(y4Var);
    }

    @Override // io.sentry.y4
    public final long c(y4 y4Var) {
        if (!(y4Var instanceof z5)) {
            return super.c(y4Var);
        }
        z5 z5Var = (z5) y4Var;
        long j = z5Var.y;
        int iCompareTo = compareTo(y4Var);
        long j2 = this.y;
        if (iCompareTo < 0) {
            return d() + (j - j2);
        }
        return z5Var.d() + (j2 - j);
    }

    @Override // io.sentry.y4
    public final long d() {
        return this.x * 1000000;
    }

    public z5(long j, long j2) {
        this.x = j;
        this.y = j2;
    }
}
