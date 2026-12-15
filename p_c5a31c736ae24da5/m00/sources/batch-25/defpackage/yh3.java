package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yh3 extends pq0 {
    public yh3(uh0 uh0Var, int i) {
        super(new wh3(new xh0(uh0Var, i)));
    }

    public final vn3 a(nf4 nf4Var) {
        vn3 vn3VarC;
        nf4Var.getClass();
        zg7.y.getClass();
        zg7 zg7Var = zg7.z;
        gn3 gn3VarG = nf4Var.g();
        gn3VarG.getClass();
        if4 if4VarJ = gn3VarG.j(uy6.Q.g());
        Object obj = ((pq0) this).a;
        xh3 xh3Var = (xh3) obj;
        if (xh3Var instanceof vh3) {
            vn3VarC = ((vh3) obj).a;
        } else {
            if (!(xh3Var instanceof wh3)) {
                c82.b();
                return null;
            }
            xh0 xh0Var = ((wh3) obj).a;
            uh0 uh0Var = xh0Var.a;
            int i = xh0Var.b;
            if4 if4VarS = qx4.s(nf4Var, uh0Var);
            if (if4VarS == null) {
                vn3VarC = au1.c(zt1.A, new String[]{uh0Var.toString(), String.valueOf(i)});
            } else {
                bq6 bq6VarZ = if4VarS.Z();
                bq6VarZ.getClass();
                ln7 ln7VarJ = ml6.J(bq6VarZ);
                for (int i2 = 0; i2 < i; i2++) {
                    ln7VarJ = nf4Var.g().h(ln7VarJ);
                }
                vn3VarC = ln7VarJ;
            }
        }
        return l70.F(zg7Var, if4VarJ, hl0.S(new xy6(vn3VarC)));
    }
}
