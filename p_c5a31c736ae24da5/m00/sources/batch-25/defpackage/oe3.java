package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oe3 extends w2 {
    public final md3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe3(sc3 sc3Var, md3 md3Var, String str) {
        super(sc3Var, str);
        sc3Var.getClass();
        md3Var.getClass();
        this.f = md3Var;
        this.a.add("primitive");
    }

    @Override // defpackage.w2
    public final md3 D(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f;
        }
        p70.s("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.w2
    public final md3 R() {
        return this.f;
    }

    public final int h(pj6 pj6Var) {
        pj6Var.getClass();
        return 0;
    }
}
