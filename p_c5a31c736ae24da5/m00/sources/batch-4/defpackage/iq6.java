package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iq6 extends kb7 {
    public static final Object q = new Object();
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final Object n;
    public final y54 o;
    public final t54 p;

    static {
        o54 o54Var = new o54();
        jj2 jj2Var = new jj2();
        List list = Collections.EMPTY_LIST;
        g06 g06Var = g06.B;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        Uri uri = Uri.EMPTY;
        t78.s(((Uri) jj2Var.e) == null || ((UUID) jj2Var.d) != null);
        if (uri != null) {
            new u54(uri, null, ((UUID) jj2Var.d) != null ? new r54(jj2Var) : null, null, list, null, g06Var, -9223372036854775807L);
        }
        new q54(o54Var);
        new t54(s54Var);
        d64 d64Var = d64.K;
    }

    public iq6(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, y54 y54Var) {
        this(-9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, y54Var, z3 ? y54Var.c : null);
    }

    public final int b(Object obj) {
        return q != obj ? -1 : 0;
    }

    public final hb7 f(int i, hb7 hb7Var, boolean z) {
        t78.l(i, 1);
        Object obj = z ? q : null;
        long j = -this.i;
        hb7Var.getClass();
        hb7Var.h(null, obj, 0, this.g, j, f8.c, false);
        return hb7Var;
    }

    public final int h() {
        return 1;
    }

    public final Object l(int i) {
        t78.l(i, 1);
        return q;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d */
    public final jb7 m(int i, jb7 jb7Var, long j) {
        long j2;
        t78.l(i, 1);
        long j3 = this.j;
        boolean z = this.l;
        if (!z || this.m || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.h;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        jb7Var.b(jb7.p, this.o, this.n, this.e, this.f, -9223372036854775807L, this.k, z, this.p, j2, this.h, 0, 0, this.i);
        return jb7Var;
    }

    public final int o() {
        return 1;
    }

    public iq6(long j, boolean z, boolean z2, y54 y54Var) {
        this(j, j, 0L, 0L, z, false, z2, null, y54Var);
    }

    public iq6(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, Object obj, y54 y54Var, t54 t54Var) {
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = j5;
        this.j = j6;
        this.k = z;
        this.l = z2;
        this.m = z3;
        this.n = obj;
        y54Var.getClass();
        this.o = y54Var;
        this.p = t54Var;
    }
}
