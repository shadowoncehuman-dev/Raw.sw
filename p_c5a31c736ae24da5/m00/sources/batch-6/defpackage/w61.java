package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class w61 implements mt3, t84, v84, bs0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ Object z;

    public /* synthetic */ w61(long j, Object obj, int i) {
        this.z = obj;
        this.x = i;
        this.y = j;
    }

    public void accept(Object obj) {
        y27 y27Var = (y27) this.z;
        oy0 oy0Var = (oy0) obj;
        y27Var.h.getClass();
        byte[] bArrR = to4.r(oy0Var.a, oy0Var.c);
        y05 y05Var = y27Var.c;
        y05Var.getClass();
        y05Var.L(bArrR, bArrR.length);
        y27Var.a.e(bArrR.length, y05Var);
        long j = oy0Var.b;
        ue2 ue2Var = y27Var.h;
        long j2 = this.y;
        if (j == -9223372036854775807L) {
            t78.s(ue2Var.s == Long.MAX_VALUE);
        } else {
            long j3 = ue2Var.s;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        y27Var.a.a(j2, this.x | 1, bArrR.length, 0, null);
    }

    public void b(p75 p75Var, r64 r64Var) {
        x84 x84Var = (x84) this.z;
        p75Var.j(x84Var.J(r64Var, p75Var, this.x), this.y);
    }

    public void invoke(Object obj) {
        ((z9) obj).f((y9) this.z, this.x, this.y);
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        List list = (List) this.z;
        int i2 = this.x;
        return l74Var.q(r64Var, list, i2 == -1 ? l74Var.t.l0() : i2, i2 == -1 ? l74Var.t.Q0() : this.y);
    }

    public /* synthetic */ w61(y9 y9Var, int i, long j, long j2) {
        this.z = y9Var;
        this.x = i;
        this.y = j;
    }

    public /* synthetic */ w61(y27 y27Var, long j, int i) {
        this.z = y27Var;
        this.y = j;
        this.x = i;
    }
}
