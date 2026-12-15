package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bx1 {
    public final int a;
    public final int b;
    public final String c;
    public final long d;
    public final int e;

    public bx1(int i, int i2, int i3, long j, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = j;
        this.e = i3;
    }

    public final String a() {
        return this.d + ":" + this.e + ":" + this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx1)) {
            return false;
        }
        bx1 bx1Var = (bx1) obj;
        return this.a == bx1Var.a && this.b == bx1Var.b && t73.d(this.c, bx1Var.c) && this.d == bx1Var.d && this.e == bx1Var.e;
    }

    public final int hashCode() {
        int iD = d37.d(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        return Integer.hashCode(this.e) + d37.f((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbN = dr0.n(this.a, "ExitRecord(reason=", this.b, ", status=", ", description=");
        sbN.append(this.c);
        sbN.append(", timestampMillis=");
        sbN.append(this.d);
        sbN.append(", pid=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
