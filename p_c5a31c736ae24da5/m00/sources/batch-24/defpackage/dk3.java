package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class dk3 extends mh3 implements wj3 {
    public static final Object J = new Object();
    public final hi3 D;
    public final String E;
    public final String F;
    public final Object G;
    public final Lazy H;
    public final gz5 I;

    public dk3(hi3 hi3Var, String str, String str2, rd5 rd5Var, Object obj) {
        this.D = hi3Var;
        this.E = str;
        this.F = str2;
        this.G = obj;
        this.H = ej2.A(fq3.y, new xj3(this, 0));
        this.I = vj8.t(rd5Var, new xj3(this, 1));
    }

    public final boolean equals(Object obj) {
        dk3 dk3VarC = uq7.c(obj);
        return dk3VarC != null && t73.d(this.D, dk3VarC.D) && t73.d(this.E, dk3VarC.E) && t73.d(this.F, dk3VarC.F) && t73.d(this.G, dk3VarC.G);
    }

    @Override // defpackage.jh3
    public final String getName() {
        return this.E;
    }

    public final int hashCode() {
        return this.F.hashCode() + dr0.c(this.D.hashCode() * 31, 31, this.E);
    }

    @Override // defpackage.jh3
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.mh3
    public final sb0 o() {
        return y().o();
    }

    @Override // defpackage.mh3
    public final hi3 p() {
        return this.D;
    }

    @Override // defpackage.mh3
    public final sb0 q() {
        y().getClass();
        return null;
    }

    public final String toString() {
        se1 se1Var = oz5.a;
        return oz5.c(r());
    }

    @Override // defpackage.mh3
    public final boolean u() {
        return this.G != hb0.NO_RECEIVER;
    }

    public final Member v() {
        if (!r().D()) {
            return null;
        }
        uh0 uh0Var = t76.a;
        xq7 xq7VarB = t76.b(r());
        if (xq7VarB instanceof ng3) {
            ng3 ng3Var = (ng3) xq7VarB;
            wi4 wi4Var = ng3Var.l;
            ug3 ug3Var = ng3Var.k;
            if ((ug3Var.y & 16) == 16) {
                sg3 sg3Var = ug3Var.D;
                int i = sg3Var.y;
                if ((i & 1) != 1 || (i & 2) != 2) {
                    return null;
                }
                return this.D.o(wi4Var.getString(sg3Var.z), wi4Var.getString(sg3Var.A));
            }
        }
        return (Field) this.H.getValue();
    }

    public final Object w() {
        return x78.g(this.G, r());
    }

    @Override // defpackage.mh3
    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public final rd5 r() {
        Object objInvoke = this.I.invoke();
        objInvoke.getClass();
        return (rd5) objInvoke;
    }

    public abstract ak3 y();

    /* JADX WARN: Illegal instructions before constructor call */
    public dk3(hi3 hi3Var, rd5 rd5Var) {
        rd5Var.getClass();
        String strB = rd5Var.getName().b();
        strB.getClass();
        this(hi3Var, strB, t76.b(rd5Var).b(), rd5Var, hb0.NO_RECEIVER);
    }
}
