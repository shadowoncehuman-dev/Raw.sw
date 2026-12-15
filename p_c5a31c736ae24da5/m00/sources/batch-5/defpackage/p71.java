package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p71 implements xa0 {
    public final Executor x;
    public final xa0 y;

    public p71(Executor executor, xa0 xa0Var) {
        this.x = executor;
        this.y = xa0Var;
    }

    @Override // defpackage.xa0
    public final boolean G() {
        return this.y.G();
    }

    @Override // defpackage.xa0
    public final void cancel() {
        this.y.cancel();
    }

    @Override // defpackage.xa0
    public final xa0 clone() {
        return new p71(this.x, this.y.clone());
    }

    @Override // defpackage.xa0
    public final void i(ib0 ib0Var) {
        ba5 ba5Var = new ba5();
        ba5Var.y = this;
        ba5Var.x = ib0Var;
        this.y.i(ba5Var);
    }

    @Override // defpackage.xa0
    public final sa6 q0() {
        return this.y.q0();
    }
}
