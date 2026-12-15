package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n53 {
    public static final n53 e = new n53(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public n53(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static n53 a(n53 n53Var, n53 n53Var2) {
        return c(Math.max(n53Var.a, n53Var2.a), Math.max(n53Var.b, n53Var2.b), Math.max(n53Var.c, n53Var2.c), Math.max(n53Var.d, n53Var2.d));
    }

    public static n53 b(n53 n53Var, n53 n53Var2) {
        return c(Math.min(n53Var.a, n53Var2.a), Math.min(n53Var.b, n53Var2.b), Math.min(n53Var.c, n53Var2.c), Math.min(n53Var.d, n53Var2.d));
    }

    public static n53 c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new n53(i, i2, i3, i4);
    }

    public static n53 d(Insets insets) {
        return c(e20.a(insets), insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return yi.j(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n53.class != obj.getClass()) {
            return false;
        }
        n53 n53Var = (n53) obj;
        return this.d == n53Var.d && this.a == n53Var.a && this.c == n53Var.c && this.b == n53Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
