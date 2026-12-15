package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class au2 implements at6 {
    public final lf2 x;
    public boolean y;
    public final /* synthetic */ fu2 z;

    public au2(fu2 fu2Var) {
        this.z = fu2Var;
        this.x = new lf2(((q60) fu2Var.e).timeout());
    }

    public final void e() {
        fu2 fu2Var = this.z;
        int i = fu2Var.b;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            du3.b(fu2Var.b, "state: ");
            return;
        }
        lf2 lf2Var = this.x;
        nb7 nb7Var = lf2Var.e;
        lf2Var.e = nb7.d;
        nb7Var.a();
        nb7Var.b();
        fu2Var.b = 6;
    }

    @Override // defpackage.at6
    public long read(v50 v50Var, long j) throws IOException {
        fu2 fu2Var = this.z;
        v50Var.getClass();
        try {
            return ((q60) fu2Var.e).read(v50Var, j);
        } catch (IOException e) {
            ((uv5) fu2Var.d).k();
            e();
            throw e;
        }
    }

    @Override // defpackage.at6
    public final nb7 timeout() {
        return this.x;
    }
}
