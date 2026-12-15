package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yd7 {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final md7 b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = sq7.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
        h = Integer.toString(3, 36);
        i = Integer.toString(4, 36);
    }

    public yd7(md7 md7Var, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = md7Var.a;
        this.a = i2;
        boolean z2 = false;
        t78.g(i2 == iArr.length && i2 == zArr.length);
        this.b = md7Var;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean a(int i2) {
        return this.d[i2] == 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yd7.class == obj.getClass()) {
            yd7 yd7Var = (yd7) obj;
            if (this.c == yd7Var.c && this.b.equals(yd7Var.b) && Arrays.equals(this.d, yd7Var.d) && Arrays.equals(this.e, yd7Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
