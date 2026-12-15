package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mi4 implements vc0, g08 {
    public final xc0 x;
    public final /* synthetic */ ni4 y;

    public mi4(ni4 ni4Var, xc0 xc0Var) {
        this.y = ni4Var;
        this.x = xc0Var;
    }

    public final void a(ii6 ii6Var, int i) {
        this.x.a(ii6Var, i);
    }

    public final ic3 f(Object obj, dk2 dk2Var) {
        ni4 ni4Var = this.y;
        wc0 wc0Var = new wc0(ni4Var, this);
        ic3 ic3VarG = this.x.G((Unit) obj, wc0Var);
        if (ic3VarG != null) {
            ni4.G.set(ni4Var, null);
        }
        return ic3VarG;
    }

    public final fv0 getContext() {
        return this.x.B;
    }

    public final void h(Object obj, dk2 dk2Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ni4.G;
        ni4 ni4Var = this.y;
        atomicReferenceFieldUpdater.set(ni4Var, null);
        i1 i1Var = new i1(ni4Var, this);
        xc0 xc0Var = this.x;
        xc0Var.D((Unit) obj, ((vj1) xc0Var).z, new wc0(0, i1Var));
    }

    public final void l(Object obj) {
        this.x.l(obj);
    }

    public final void resumeWith(Object obj) {
        this.x.resumeWith(obj);
    }
}
