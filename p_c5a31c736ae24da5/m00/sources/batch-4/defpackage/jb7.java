package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jb7 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final Object p = new Object();
    public static final y54 q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public Object a = p;
    public y54 b = q;
    public Object c;
    public long d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public t54 i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        u54 u54Var;
        o54 o54Var = new o54();
        jj2 jj2Var = new jj2();
        List list = Collections.EMPTY_LIST;
        g06 g06Var = g06.B;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        Uri uri = Uri.EMPTY;
        t78.s(((Uri) jj2Var.e) == null || ((UUID) jj2Var.d) != null);
        r54 r54Var = null;
        if (uri != null) {
            if (((UUID) jj2Var.d) != null) {
                r54Var = new r54(jj2Var);
            }
            u54Var = new u54(uri, null, r54Var, null, list, null, g06Var, -9223372036854775807L);
        } else {
            u54Var = null;
        }
        q = new y54("androidx.media3.common.Timeline", new q54(o54Var), u54Var, new t54(s54Var), d64.K, v54Var);
        r = Integer.toString(1, 36);
        s = Integer.toString(2, 36);
        t = Integer.toString(3, 36);
        u = Integer.toString(4, 36);
        v = Integer.toString(5, 36);
        w = Integer.toString(6, 36);
        x = Integer.toString(7, 36);
        y = Integer.toString(8, 36);
        z = Integer.toString(9, 36);
        A = Integer.toString(10, 36);
        B = Integer.toString(11, 36);
        C = Integer.toString(12, 36);
        D = Integer.toString(13, 36);
    }

    public final boolean a() {
        return this.i != null;
    }

    public final void b(Object obj, y54 y54Var, Object obj2, long j, long j2, long j3, boolean z2, boolean z3, t54 t54Var, long j4, long j5, int i, int i2, long j6) {
        this.a = obj;
        this.b = y54Var != null ? y54Var : q;
        if (y54Var != null) {
            u54 u54Var = y54Var.b;
        }
        this.c = obj2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z2;
        this.h = z3;
        this.i = t54Var;
        this.k = j4;
        this.l = j5;
        this.m = i;
        this.n = i2;
        this.o = j6;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !jb7.class.equals(obj.getClass())) {
            return false;
        }
        jb7 jb7Var = (jb7) obj;
        return Objects.equals(this.a, jb7Var.a) && Objects.equals(this.b, jb7Var.b) && Objects.equals(this.c, jb7Var.c) && Objects.equals(this.i, jb7Var.i) && this.d == jb7Var.d && this.e == jb7Var.e && this.f == jb7Var.f && this.g == jb7Var.g && this.h == jb7Var.h && this.j == jb7Var.j && this.k == jb7Var.k && this.l == jb7Var.l && this.m == jb7Var.m && this.n == jb7Var.n && this.o == jb7Var.o;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        t54 t54Var = this.i;
        int iHashCode3 = (iHashCode2 + (t54Var != null ? t54Var.hashCode() : 0)) * 31;
        long j = this.d;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
