package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yr7 extends ha4 {
    public final /* synthetic */ int c = 1;
    public final int d;

    /* JADX WARN: Illegal instructions before constructor call */
    public yr7(int i) {
        StringBuilder sbL = d37.l("must have at least ", i, " value parameter");
        sbL.append(i > 1 ? "s" : "");
        super(sbL.toString(), 1);
        this.d = i;
    }

    public final boolean a(qa3 qa3Var) {
        int i = this.c;
        int i2 = this.d;
        switch (i) {
            case 0:
                return qa3Var.K().size() >= i2;
            default:
                return qa3Var.K().size() == i2;
        }
    }

    public yr7() {
        super("must have exactly 2 value parameters", 1);
        this.d = 2;
    }
}
