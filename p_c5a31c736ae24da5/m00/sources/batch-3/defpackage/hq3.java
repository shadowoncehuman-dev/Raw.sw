package defpackage;

import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hq3 {
    public final long a;
    public final TreeSet b = new TreeSet(new uy(13));
    public long c;

    public hq3(long j) {
        this.a = j;
    }

    public final void a(pp6 pp6Var, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            rp6 rp6Var = (rp6) this.b.first();
            synchronized (pp6Var) {
                t78.s(!pp6Var.i);
                pp6Var.m(rp6Var);
            }
        }
    }

    public final void b(pp6 pp6Var, rp6 rp6Var) {
        this.b.add(rp6Var);
        this.c += rp6Var.z;
        a(pp6Var, 0L);
    }
}
