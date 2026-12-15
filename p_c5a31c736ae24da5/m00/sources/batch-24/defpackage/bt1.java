package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bt1 implements w02 {
    @Override // defpackage.w02
    public final int a() {
        return 2;
    }

    @Override // defpackage.w02
    public final int b(db0 db0Var, db0 db0Var2, if4 if4Var) {
        db0Var.getClass();
        db0Var2.getClass();
        if (!(db0Var2 instanceof qa3)) {
            return 3;
        }
        qa3 qa3Var = (qa3) db0Var2;
        if (!qa3Var.getTypeParameters().isEmpty()) {
            return 3;
        }
        wy4 wy4VarI = xy4.i(db0Var, db0Var2);
        if ((wy4VarI != null ? wy4VarI.b() : 0) != 0) {
            return 3;
        }
        List listK = qa3Var.K();
        listK.getClass();
        se7 se7Var = new se7(new cl(1, listK), qc.S);
        vn3 vn3Var = qa3Var.E;
        vn3Var.getClass();
        b82 b82VarR = ij6.R(zk.Q(new dj6[]{se7Var, new cl(5, vn3Var)}));
        so3 so3Var = qa3Var.G;
        on1 on1Var = new on1(ij6.R(zk.Q(new dj6[]{b82VarR, new cl(1, hl0.U(so3Var != null ? so3Var.getType() : null))})));
        while (on1Var.hasNext()) {
            vn3 vn3Var2 = (vn3) on1Var.next();
            if (!vn3Var2.z().isEmpty() && !(vn3Var2.d0() instanceof fm5)) {
                return 3;
            }
        }
        db0 db0VarBuild = (db0) db0Var.d(new ji7(new am5()));
        if (db0VarBuild == null) {
            return 3;
        }
        if (db0VarBuild instanceof wp6) {
            wp6 wp6Var = (wp6) db0VarBuild;
            if (!wp6Var.getTypeParameters().isEmpty()) {
                db0VarBuild = wp6Var.l0().D().build();
                db0VarBuild.getClass();
            }
        }
        int iB = xy4.c.n(db0VarBuild, db0Var2, false).b();
        if (iB != 0) {
            return at1.a[bv0.y(iB)] == 1 ? 1 : 3;
        }
        throw null;
    }
}
