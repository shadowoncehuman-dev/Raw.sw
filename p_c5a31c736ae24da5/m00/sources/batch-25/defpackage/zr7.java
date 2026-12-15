package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zr7 extends ha4 {
    public static final zr7 d = new zr7("must have no value parameters", 0);
    public static final zr7 e = new zr7("must have a single value parameter", 1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zr7(String str, int i) {
        super(str, 1);
        this.c = i;
    }

    public final boolean a(qa3 qa3Var) {
        switch (this.c) {
            case 0:
                return qa3Var.K().isEmpty();
            default:
                return qa3Var.K().size() == 1;
        }
    }
}
