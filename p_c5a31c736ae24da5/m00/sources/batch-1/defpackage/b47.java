package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b47 implements j86 {
    public final ti2 x;
    public final String y;
    public boolean z;

    public b47(ti2 ti2Var, String str) {
        this.x = ti2Var;
        this.y = str;
    }

    public final void e() {
        if (this.z) {
            v05.b0(21, "statement is closed");
            throw null;
        }
    }

    @Override // defpackage.j86
    public void reset() {
        e();
    }
}
