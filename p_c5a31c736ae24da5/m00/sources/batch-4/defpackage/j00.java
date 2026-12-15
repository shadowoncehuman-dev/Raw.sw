package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j00 implements Runnable {
    public final /* synthetic */ p00 A;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ CharSequence z;

    public /* synthetic */ j00(p00 p00Var, int i, CharSequence charSequence, int i2) {
        this.x = i2;
        this.A = p00Var;
        this.y = i;
        this.z = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        CharSequence charSequence = this.z;
        int i2 = this.y;
        p00 p00Var = this.A;
        switch (i) {
            case 0:
                x00 x00Var = p00Var.u0;
                if (x00Var.c == null) {
                    x00Var.c = new u00();
                }
                x00Var.c.w(i2, charSequence);
                break;
            default:
                p00Var.g0(i2, charSequence);
                break;
        }
    }
}
