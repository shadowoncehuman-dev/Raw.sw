package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f70 extends pz4 implements oz4 {
    public final a70 E;
    public final ba5 F;
    public final fk6 G;
    public gf5 H;
    public yf1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f70(nf2 nf2Var, iw3 iw3Var, nf4 nf4Var, gf5 gf5Var, a70 a70Var) {
        super(nf4Var, nf2Var);
        nf2Var.getClass();
        nf4Var.getClass();
        this.E = a70Var;
        nf5 nf5Var = gf5Var.A;
        nf5Var.getClass();
        mf5 mf5Var = gf5Var.B;
        mf5Var.getClass();
        nf5Var.getClass();
        mf5Var.getClass();
        ba5 ba5Var = new ba5();
        ba5Var.x = nf5Var;
        ba5Var.y = mf5Var;
        this.F = ba5Var;
        zp zpVar = new zp(this);
        fk6 fk6Var = new fk6();
        fk6Var.x = ba5Var;
        fk6Var.y = a70Var;
        fk6Var.z = zpVar;
        List list = gf5Var.D;
        list.getClass();
        int iQ = y14.Q(il0.j0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        for (Object obj : list) {
            linkedHashMap.put(yh7.n((ba5) fk6Var.x, ((ke5) obj).B), obj);
        }
        fk6Var.A = linkedHashMap;
        this.G = fk6Var;
        this.H = gf5Var;
    }

    @Override // defpackage.oz4
    public final ja4 I() {
        yf1 yf1Var = this.I;
        if (yf1Var != null) {
            return yf1Var;
        }
        t73.J("_memberScope");
        throw null;
    }

    public final void k1(df1 df1Var) {
        df1Var.getClass();
        gf5 gf5Var = this.H;
        if (gf5Var == null) {
            a66.m("Repeated call to DeserializedPackageFragmentImpl::initialize");
            return;
        }
        this.H = null;
        ef5 ef5Var = gf5Var.C;
        ef5Var.getClass();
        this.I = new yf1(this, ef5Var, this.F, this.E, null, df1Var, "scope of " + this, new o4(10, this));
    }

    @Override // defpackage.pz4, defpackage.g51
    public final String toString() {
        StringBuilder sb = new StringBuilder("builtins package fragment for ");
        sb.append(this.C);
        sb.append(" from ");
        int i = af1.a;
        nf4 nf4VarD = ye1.d(this);
        nf4VarD.getClass();
        sb.append(nf4VarD);
        return sb.toString();
    }
}
