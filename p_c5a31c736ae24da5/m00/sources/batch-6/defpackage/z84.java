package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z84 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public z84(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final z84 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new z84(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z84)) {
            return false;
        }
        z84 z84Var = (z84) obj;
        return this.a.equals(z84Var.a) && this.b == z84Var.b && this.c == z84Var.c && this.d == z84Var.d && this.e == z84Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public z84(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public z84(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public z84(Object obj) {
        this(-1L, obj);
    }
}
