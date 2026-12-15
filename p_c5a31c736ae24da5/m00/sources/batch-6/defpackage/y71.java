package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y71 extends wx {
    public final /* synthetic */ int A = 1;
    public final Object B;

    public y71(tv6 tv6Var, int i) {
        super(i, tv6Var.k - 1);
        this.B = tv6Var;
    }

    public final long b() {
        int i = this.A;
        Object obj = this.B;
        switch (i) {
            case 0:
                a();
                return ((x71) obj).e(((wx) this).z);
            default:
                a();
                return ((tv6) obj).o[(int) ((wx) this).z];
        }
    }

    public final long e() {
        int i = this.A;
        Object obj = this.B;
        switch (i) {
            case 0:
                a();
                return ((x71) obj).d(((wx) this).z);
            default:
                return ((tv6) obj).b((int) ((wx) this).z) + b();
        }
    }

    public y71(x71 x71Var, long j, long j2) {
        super(j, j2);
        this.B = x71Var;
    }
}
