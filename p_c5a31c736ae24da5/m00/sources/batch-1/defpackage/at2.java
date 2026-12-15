package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class at2 extends ft2 {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final rm1 q;
    public final e33 r;
    public final e33 s;
    public final i33 t;
    public final long u;
    public final zs2 v;
    public final e33 w;

    public at2(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, rm1 rm1Var, List list2, List list3, zs2 zs2Var, Map map, List list4) {
        super(str, list, z3);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = rm1Var;
        this.r = e33.k(list2);
        this.s = e33.k(list3);
        this.t = i33.a(map);
        this.w = e33.k(list4);
        if (!list3.isEmpty()) {
            vs2 vs2Var = (vs2) sn2.m(list3);
            this.u = ((ys2) vs2Var).B + ((ys2) vs2Var).z;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            xs2 xs2Var = (xs2) sn2.m(list2);
            this.u = ((ys2) xs2Var).B + ((ys2) xs2Var).z;
        }
        long jMin = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            long j6 = this.u;
            jMin = j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j);
        }
        this.e = jMin;
        this.f = j >= 0;
        this.v = zs2Var;
    }

    @Override // defpackage.v82
    public final Object a(List list) {
        return this;
    }
}
