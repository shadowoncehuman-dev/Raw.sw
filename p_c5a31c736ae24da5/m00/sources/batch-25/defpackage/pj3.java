package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pj3 implements pj2 {
    public final /* synthetic */ int x;
    public final rj3 y;

    public /* synthetic */ pj3(rj3 rj3Var, int i) {
        this.x = i;
        this.y = rj3Var;
    }

    public final Object invoke() {
        int i = this.x;
        rj3 rj3Var = this.y;
        switch (i) {
            case 0:
                return new qj3(rj3Var);
            default:
                return rj3Var.v();
        }
    }
}
