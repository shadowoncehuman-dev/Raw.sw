package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m extends xw {
    public static final int j = xw.a("ANMF");
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public byte h;
    public k i;

    @Override // defpackage.xw
    public final void b(n18 n18Var) {
        int iAvailable = n18Var.available();
        this.c = n18Var.b();
        this.d = n18Var.b();
        this.e = n18Var.b() + 1;
        this.f = n18Var.b() + 1;
        this.g = n18Var.b();
        this.h = n18Var.peek();
        long j2 = iAvailable - this.a;
        while (n18Var.available() > j2) {
            xw xwVarA = q40.A(n18Var);
            if (xwVarA instanceof k) {
                this.i = (k) xwVarA;
            }
        }
    }
}
