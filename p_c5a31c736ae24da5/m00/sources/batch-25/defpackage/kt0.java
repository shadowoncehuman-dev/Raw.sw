package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kt0 extends ko8 implements dw5 {
    public final vi4 A;
    public final Object B;
    public final /* synthetic */ int z = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt0(db0 db0Var, vn3 vn3Var, vi4 vi4Var) {
        super(vn3Var);
        vn3Var.getClass();
        this.B = db0Var;
        this.A = vi4Var;
    }

    public final vi4 h1() {
        switch (this.z) {
            case 0:
                break;
        }
        return this.A;
    }

    public final String toString() {
        int i = this.z;
        Object obj = this.B;
        switch (i) {
            case 0:
                return getType() + ": Ctx { " + ((if4) obj) + " }";
            default:
                return "Cxt { " + ((db0) obj) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt0(if4 if4Var, vn3 vn3Var, vi4 vi4Var) {
        super(vn3Var);
        vn3Var.getClass();
        this.B = if4Var;
        this.A = vi4Var;
    }
}
