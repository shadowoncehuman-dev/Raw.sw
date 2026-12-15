package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zq5 {
    public long a = 0L;
    public int b = 0;
    public final int c;
    public final int d;

    public zq5(int i, int i2) {
        this.d = i;
        this.c = i2;
    }

    public final boolean a(float f) {
        boolean z = false;
        int i = this.c;
        boolean z2 = i <= 0 || f <= 0.0f || Math.floor((double) (f * ((float) i))) > ((double) this.b);
        if (System.currentTimeMillis() - this.a > this.d && z2) {
            z = true;
        }
        if (z) {
            this.b++;
            this.a = System.currentTimeMillis();
        }
        return z;
    }
}
