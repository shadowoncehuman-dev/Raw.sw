package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class wx implements e44 {
    public final long x;
    public final long y;
    public long z;

    public wx(long j, long j2) {
        this.x = j;
        this.y = j2;
        this.z = j - 1;
    }

    public final void a() {
        long j = this.z;
        if (j < this.x || j > this.y) {
            of7.c();
        }
    }

    public final boolean next() {
        long j = this.z + 1;
        this.z = j;
        return !(j > this.y);
    }
}
