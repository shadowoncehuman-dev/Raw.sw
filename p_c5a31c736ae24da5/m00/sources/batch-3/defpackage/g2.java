package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g2 implements Runnable {
    public final ol6 x;
    public final et3 y;

    public g2(ol6 ol6Var, et3 et3Var) {
        this.x = ol6Var;
        this.y = et3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((t2) this.x).x != this) {
            return;
        }
        if (t2.C.g(this.x, this, t2.e(this.y))) {
            t2.b(this.x);
        }
    }
}
