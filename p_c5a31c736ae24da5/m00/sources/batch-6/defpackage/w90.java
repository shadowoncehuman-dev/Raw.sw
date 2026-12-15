package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w90 extends if2 {
    public final /* synthetic */ x90 x;
    public final /* synthetic */ hb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w90(x90 x90Var, hb hbVar, yq6 yq6Var) {
        super(yq6Var);
        this.x = x90Var;
        this.y = hbVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        x90 x90Var = this.x;
        hb hbVar = this.y;
        synchronized (x90Var) {
            if (hbVar.x) {
                return;
            }
            hbVar.x = true;
            super.close();
            ((cj2) this.y.y).b();
        }
    }
}
