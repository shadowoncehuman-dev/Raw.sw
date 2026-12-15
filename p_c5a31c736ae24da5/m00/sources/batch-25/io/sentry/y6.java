package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class y6 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ b7 y;

    public /* synthetic */ y6(b7 b7Var, int i) {
        this.x = i;
        this.y = b7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        b7 b7Var = this.y;
        switch (i) {
            case 0:
                j7 j7VarA = b7Var.a();
                if (j7VarA == null) {
                    j7VarA = j7.OK;
                }
                b7Var.u(j7VarA, null);
                b7Var.l.set(false);
                break;
            default:
                j7 j7VarA2 = b7Var.a();
                if (j7VarA2 == null) {
                    j7VarA2 = j7.DEADLINE_EXCEEDED;
                }
                b7Var.g(j7VarA2, b7Var.r.g != null, null);
                b7Var.m.set(false);
                break;
        }
    }
}
