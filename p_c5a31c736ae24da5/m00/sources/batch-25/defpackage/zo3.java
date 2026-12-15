package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zo3 implements cd {
    public final t52 A;
    public final fk6 x;
    public final aa3 y;
    public final boolean z;

    public zo3(fk6 fk6Var, aa3 aa3Var, boolean z) {
        fk6Var.getClass();
        aa3Var.getClass();
        this.x = fk6Var;
        this.y = aa3Var;
        this.z = z;
        this.A = ((ua3) fk6Var.x).a.c(new c1(22, this));
    }

    public final boolean isEmpty() {
        return this.y.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        aa3 aa3Var = this.y;
        cl clVarU0 = gl0.u0(aa3Var.getAnnotations());
        t52 t52Var = this.A;
        t52Var.getClass();
        se7 se7Var = new se7(clVarU0, t52Var);
        vi4 vi4Var = z93.a;
        return new on1(new a92(ij6.R(zk.Q(new dj6[]{se7Var, new cl(5, z93.a(uy6.m, aa3Var, this.x))})), false, new kj6(2)));
    }

    public final boolean p(nf2 nf2Var) {
        return vv.u(this, nf2Var);
    }

    public final rc w(nf2 nf2Var) {
        rc rcVar;
        nf2Var.getClass();
        aa3 aa3Var = this.y;
        cy5 cy5VarA = aa3Var.a(nf2Var);
        if (cy5VarA != null && (rcVar = (rc) this.A.invoke(cy5VarA)) != null) {
            return rcVar;
        }
        vi4 vi4Var = z93.a;
        return z93.a(nf2Var, aa3Var, this.x);
    }
}
