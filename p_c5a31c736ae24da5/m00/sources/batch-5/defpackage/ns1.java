package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ns1 implements p36 {
    public final hs1 A;
    public final rk3 B;
    public int C;
    public boolean D;
    public final boolean x;
    public final boolean y;
    public final p36 z;

    public ns1(p36 p36Var, boolean z, boolean z2, rk3 rk3Var, hs1 hs1Var) {
        xq7.j(p36Var, "Argument must not be null");
        this.z = p36Var;
        this.x = z;
        this.y = z2;
        this.B = rk3Var;
        xq7.j(hs1Var, "Argument must not be null");
        this.A = hs1Var;
    }

    public final Class a() {
        return this.z.a();
    }

    public final synchronized void b() {
        if (this.D) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.C++;
    }

    public final void c() {
        boolean z;
        synchronized (this) {
            int i = this.C;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.C = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.A.e(this.B, this);
        }
    }

    public final int e() {
        return this.z.e();
    }

    public final Object get() {
        return this.z.get();
    }

    public final synchronized void recycle() {
        if (this.C > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.D) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.D = true;
        if (this.y) {
            this.z.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.x + ", listener=" + this.A + ", key=" + this.B + ", acquired=" + this.C + ", isRecycled=" + this.D + ", resource=" + this.z + '}';
    }
}
