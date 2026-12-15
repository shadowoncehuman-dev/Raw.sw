package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vf1 implements pj2 {
    public final /* synthetic */ int x;
    public final wf1 y;
    public final xf1 z;

    public /* synthetic */ vf1(wf1 wf1Var, xf1 xf1Var, int i) {
        this.x = i;
        this.y = wf1Var;
        this.z = xf1Var;
    }

    public final Object invoke() {
        int i = this.x;
        xf1 xf1Var = this.z;
        wf1 wf1Var = this.y;
        switch (i) {
            case 0:
                return ml6.G(wf1Var.a.keySet(), xf1Var.o());
            default:
                return ml6.G(wf1Var.b.keySet(), xf1Var.p());
        }
    }
}
