package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class y4 implements Comparable {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compareTo(y4 y4Var) {
        return Long.compare(d(), y4Var.d());
    }

    public long b(y4 y4Var) {
        return d() - y4Var.d();
    }

    public long c(y4 y4Var) {
        return (y4Var == null || compareTo(y4Var) >= 0) ? d() : y4Var.d();
    }

    public abstract long d();
}
