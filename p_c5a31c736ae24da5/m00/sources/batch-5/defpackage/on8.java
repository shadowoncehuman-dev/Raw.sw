package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class on8 implements Runnable {
    public final long x;
    public final long y;
    public final /* synthetic */ dz6 z;

    public on8(dz6 dz6Var, long j, long j2) {
        Objects.requireNonNull(dz6Var);
        this.z = dz6Var;
        this.x = j;
        this.y = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ii8 ii8Var = ((ni8) ((ko8) ((wn8) this.z.y)).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new d97(15, this));
    }
}
