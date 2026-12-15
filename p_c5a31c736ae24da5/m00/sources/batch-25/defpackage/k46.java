package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k46 {
    public sa6 a;
    public vg5 b;
    public String d;
    public sq2 e;
    public o46 g;
    public m46 h;
    public m46 i;
    public m46 j;
    public long k;
    public long l;
    public ew1 m;
    public int c = -1;
    public rr5 f = new rr5(18);

    public static void b(String str, m46 m46Var) {
        if (m46Var != null) {
            if (m46Var.D != null) {
                p70.q(str.concat(".body != null"));
                return;
            }
            if (m46Var.E != null) {
                p70.q(str.concat(".networkResponse != null"));
            } else if (m46Var.F != null) {
                p70.q(str.concat(".cacheResponse != null"));
            } else {
                if (m46Var.G == null) {
                    return;
                }
                p70.q(str.concat(".priorResponse != null"));
            }
        }
    }

    public final m46 a() {
        int i = this.c;
        if (i < 0) {
            jf4.d(this.c, "code < 0: ");
            return null;
        }
        sa6 sa6Var = this.a;
        if (sa6Var == null) {
            a66.m("request == null");
            return null;
        }
        vg5 vg5Var = this.b;
        if (vg5Var == null) {
            a66.m("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new m46(sa6Var, vg5Var, str, i, this.e, this.f.K(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        a66.m("message == null");
        return null;
    }
}
