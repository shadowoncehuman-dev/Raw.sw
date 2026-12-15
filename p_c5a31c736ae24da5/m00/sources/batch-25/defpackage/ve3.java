package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ve3 extends w2 {
    public final vc3 f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve3(sc3 sc3Var, vc3 vc3Var) {
        super(sc3Var, null);
        sc3Var.getClass();
        vc3Var.getClass();
        this.f = vc3Var;
        this.g = vc3Var.x.size();
        this.h = -1;
    }

    @Override // defpackage.w2
    public final md3 D(String str) {
        str.getClass();
        return (md3) this.f.x.get(Integer.parseInt(str));
    }

    @Override // defpackage.w2
    public final String P(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.w2
    public final md3 R() {
        return this.f;
    }

    public final int h(pj6 pj6Var) {
        pj6Var.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }
}
