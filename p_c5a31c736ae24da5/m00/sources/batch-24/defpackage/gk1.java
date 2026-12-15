package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gk1 implements sb2 {
    public final q31 x;

    public gk1(q31 q31Var) {
        this.x = q31Var;
    }

    @Override // defpackage.sb2
    public final Object b(ub2 ub2Var, rt0 rt0Var) {
        yx5 yx5Var = new yx5();
        yx5Var.x = sn2.b;
        Object objB = this.x.b(new fk1(this, yx5Var, ub2Var), rt0Var);
        return objB == ov0.x ? objB : Unit.INSTANCE;
    }
}
