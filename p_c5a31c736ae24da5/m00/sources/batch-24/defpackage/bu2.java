package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bu2 implements yq6 {
    public final lf2 x;
    public boolean y;
    public final /* synthetic */ fu2 z;

    public bu2(fu2 fu2Var) {
        this.z = fu2Var;
        this.x = new lf2(((p60) fu2Var.f).timeout());
    }

    @Override // defpackage.yq6, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((p60) this.z.f).T("0\r\n\r\n");
        lf2 lf2Var = this.x;
        nb7 nb7Var = lf2Var.e;
        lf2Var.e = nb7.d;
        nb7Var.a();
        nb7Var.b();
        this.z.b = 3;
    }

    @Override // defpackage.yq6, java.io.Flushable
    public final synchronized void flush() {
        if (this.y) {
            return;
        }
        ((p60) this.z.f).flush();
    }

    @Override // defpackage.yq6
    public final nb7 timeout() {
        return this.x;
    }

    @Override // defpackage.yq6
    public final void write(v50 v50Var, long j) {
        p60 p60Var = (p60) this.z.f;
        v50Var.getClass();
        if (this.y) {
            a66.m("closed");
        } else {
            if (j == 0) {
                return;
            }
            p60Var.c0(j);
            p60Var.T("\r\n");
            p60Var.write(v50Var, j);
            p60Var.T("\r\n");
        }
    }
}
