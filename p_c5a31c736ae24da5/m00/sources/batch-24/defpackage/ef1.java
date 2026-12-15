package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ef1 implements cd {
    public static final /* synthetic */ wj3[] y = {iz5.a.f(new vd5(ef1.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};
    public final gw3 x;

    public ef1(iw3 iw3Var, pj2 pj2Var) {
        iw3Var.getClass();
        this.x = new gw3(iw3Var, pj2Var);
    }

    @Override // defpackage.cd
    public boolean isEmpty() {
        return ((List) qj8.n(this.x, y[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) qj8.n(this.x, y[0])).iterator();
    }

    @Override // defpackage.cd
    public final boolean p(nf2 nf2Var) {
        return vv.u(this, nf2Var);
    }

    @Override // defpackage.cd
    public final rc w(nf2 nf2Var) {
        return vv.o(this, nf2Var);
    }
}
