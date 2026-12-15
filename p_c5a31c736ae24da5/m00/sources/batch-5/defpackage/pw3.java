package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pw3 implements p36, p12 {
    public static final t58 B = lq7.M(20, new s9(29));
    public boolean A;
    public final yz6 x = new yz6();
    public p36 y;
    public boolean z;

    public final Class a() {
        return this.y.a();
    }

    public final yz6 b() {
        return this.x;
    }

    public final synchronized void c() {
        this.x.a();
        if (!this.z) {
            throw new IllegalStateException("Already unlocked");
        }
        this.z = false;
        if (this.A) {
            recycle();
        }
    }

    public final int e() {
        return this.y.e();
    }

    public final Object get() {
        return this.y.get();
    }

    public final synchronized void recycle() {
        this.x.a();
        this.A = true;
        if (!this.z) {
            this.y.recycle();
            this.y = null;
            B.c(this);
        }
    }
}
