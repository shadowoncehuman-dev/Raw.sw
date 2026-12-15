package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hb7 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public f8 g = f8.c;

    static {
        String str = sq7.a;
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
    }

    public final long a(int i2, int i3) {
        d8 d8VarA = this.g.a(i2);
        if (d8VarA.a != -1) {
            return d8VarA.f[i3];
        }
        return -9223372036854775807L;
    }

    public final int b(long j2) {
        d8 d8VarA;
        int i2;
        f8 f8Var = this.g;
        long j3 = this.d;
        int i3 = f8Var.a;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = 0;
            while (i4 < i3) {
                f8Var.a(i4).getClass();
                f8Var.a(i4).getClass();
                if (0 > j2 && ((i2 = (d8VarA = f8Var.a(i4)).a) == -1 || d8VarA.a(-1) < i2)) {
                    break;
                }
                i4++;
            }
            if (i4 < i3) {
                if (j3 != -9223372036854775807L) {
                    f8Var.a(i4).getClass();
                    if (0 > j3) {
                        return -1;
                    }
                }
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j2) {
        f8 f8Var = this.g;
        int i2 = f8Var.a;
        int i3 = i2 - 1;
        if (i3 == i2 - 1) {
            f8Var.a(i3).getClass();
        }
        while (i3 >= 0 && j2 != Long.MIN_VALUE) {
            f8Var.a(i3).getClass();
            if (j2 >= 0) {
                break;
            }
            i3--;
        }
        if (i3 >= 0) {
            d8 d8VarA = f8Var.a(i3);
            int i4 = d8VarA.a;
            if (i4 != -1) {
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = d8VarA.e[i5];
                    if (i6 != 0 && i6 != 1) {
                    }
                }
            }
            return i3;
        }
        return -1;
    }

    public final long d(int i2) {
        this.g.a(i2).getClass();
        return 0L;
    }

    public final int e(int i2) {
        return this.g.a(i2).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !hb7.class.equals(obj.getClass())) {
            return false;
        }
        hb7 hb7Var = (hb7) obj;
        return Objects.equals(this.a, hb7Var.a) && Objects.equals(this.b, hb7Var.b) && this.c == hb7Var.c && this.d == hb7Var.d && this.e == hb7Var.e && this.f == hb7Var.f && Objects.equals(this.g, hb7Var.g);
    }

    public final boolean f(int i2) {
        f8 f8Var = this.g;
        int i3 = f8Var.a;
        if (i2 != i3 - 1 || i2 != i3 - 1) {
            return false;
        }
        f8Var.a(i2).getClass();
        return false;
    }

    public final boolean g(int i2) {
        this.g.a(i2).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i2, long j2, long j3, f8 f8Var, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j2;
        this.e = j3;
        this.g = f8Var;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j2 = this.d;
        int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        return this.g.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
