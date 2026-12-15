package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dr3 implements wq3, fr3 {
    public final HashSet x = new HashSet();
    public final ir3 y;

    public dr3(ir3 ir3Var) {
        this.y = ir3Var;
        ir3Var.a(this);
    }

    @Override // defpackage.wq3
    public final void a(er3 er3Var) {
        this.x.remove(er3Var);
    }

    @Override // defpackage.wq3
    public final void b(er3 er3Var) {
        this.x.add(er3Var);
        vq3 vq3Var = this.y.d;
        if (vq3Var == vq3.x) {
            er3Var.a();
        } else if (vq3Var.compareTo(vq3.A) >= 0) {
            er3Var.l();
        } else {
            er3Var.b();
        }
    }

    @dx4(uq3.ON_DESTROY)
    public void onDestroy(gr3 gr3Var) {
        Iterator it = hl0.M(this.x).iterator();
        while (it.hasNext()) {
            ((er3) it.next()).a();
        }
        gr3Var.j().f(this);
    }

    @dx4(uq3.ON_START)
    public void onStart(gr3 gr3Var) {
        Iterator it = hl0.M(this.x).iterator();
        while (it.hasNext()) {
            ((er3) it.next()).l();
        }
    }

    @dx4(uq3.ON_STOP)
    public void onStop(gr3 gr3Var) {
        Iterator it = hl0.M(this.x).iterator();
        while (it.hasNext()) {
            ((er3) it.next()).b();
        }
    }
}
