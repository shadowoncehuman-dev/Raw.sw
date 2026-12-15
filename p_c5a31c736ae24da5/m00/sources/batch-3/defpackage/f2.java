package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f2 implements Runnable {
    public final s2 x;
    public final et3 y;

    public f2(s2 s2Var, et3 et3Var) {
        this.x = s2Var;
        this.y = et3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.x.x != this) {
            return;
        }
        if (s2.C.g(this.x, this, s2.g(this.y))) {
            s2.d(this.x, false);
        }
    }
}
