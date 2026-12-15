package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zs1 extends pq0 {
    public final uh0 b;
    public final vi4 c;

    public zs1(uh0 uh0Var, vi4 vi4Var) {
        super(new Pair(uh0Var, vi4Var));
        this.b = uh0Var;
        this.c = vi4Var;
    }

    public final vn3 a(nf4 nf4Var) {
        bq6 bq6VarZ;
        nf4Var.getClass();
        uh0 uh0Var = this.b;
        if4 if4VarS = qx4.s(nf4Var, uh0Var);
        if (if4VarS != null) {
            int i = ye1.a;
            if (!ye1.m(if4VarS, wh0.z)) {
                if4VarS = null;
            }
            if (if4VarS != null && (bq6VarZ = if4VarS.Z()) != null) {
                return bq6VarZ;
            }
        }
        return au1.c(zt1.X, new String[]{uh0Var.toString(), this.c.x});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.f());
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
