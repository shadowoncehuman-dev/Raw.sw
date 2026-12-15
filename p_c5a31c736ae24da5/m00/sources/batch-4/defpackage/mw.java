package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mw implements Runnable {
    public final /* synthetic */ long A;
    public final /* synthetic */ nw x;
    public final /* synthetic */ int y;
    public final /* synthetic */ long z;

    public /* synthetic */ mw(nw nwVar, int i, long j, long j2) {
        this.x = nwVar;
        this.y = i;
        this.z = j;
        this.A = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y61 y61Var = this.x.b;
        sa6 sa6Var = y61Var.A;
        y9 y9VarS = y61Var.S(((e33) sa6Var.z).isEmpty() ? null : (z84) sn2.m((e33) sa6Var.z));
        y61Var.W(y9VarS, 1006, new w61(y9VarS, this.y, this.z, this.A));
    }
}
