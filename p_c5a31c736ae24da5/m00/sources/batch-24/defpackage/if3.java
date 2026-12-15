package defpackage;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class if3 implements ph0 {
    public static final vi4 g;
    public static final uh0 h;
    public final of4 a;
    public final Function1 b;
    public final gw3 c;
    public static final /* synthetic */ wj3[] e = {iz5.a.f(new vd5(if3.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};
    public static final wo4 d = new wo4(27);
    public static final nf2 f = vy6.l;

    static {
        of2 of2Var = uy6.c;
        g = of2Var.f();
        nf2 nf2VarG = of2Var.g();
        h = new uh0(nf2VarG.b(), nf2VarG.a.f());
    }

    public if3(iw3 iw3Var, of4 of4Var) {
        qc qcVar = qc.Z;
        this.a = of4Var;
        this.b = qcVar;
        this.c = new gw3(iw3Var, new t4(this, iw3Var, 11, false));
    }

    @Override // defpackage.ph0
    public final if4 a(uh0 uh0Var) {
        uh0Var.getClass();
        if (!uh0Var.equals(h)) {
            return null;
        }
        return (qh0) qj8.n(this.c, e[0]);
    }

    @Override // defpackage.ph0
    public final Collection b(nf2 nf2Var) {
        nf2Var.getClass();
        if (!nf2Var.equals(f)) {
            return ir1.x;
        }
        return ml6.O((qh0) qj8.n(this.c, e[0]));
    }

    @Override // defpackage.ph0
    public final boolean c(nf2 nf2Var, vi4 vi4Var) {
        nf2Var.getClass();
        vi4Var.getClass();
        return vi4Var.equals(g) && nf2Var.equals(f);
    }
}
