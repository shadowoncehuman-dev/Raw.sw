package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class yb3 extends hc3 {
    public final boolean B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb3(wb3 wb3Var) {
        super(true);
        boolean z = true;
        J(wb3Var);
        cg0 cg0VarE = E();
        dg0 dg0Var = cg0VarE instanceof dg0 ? (dg0) cg0VarE : null;
        if (dg0Var == null) {
            z = false;
            break;
        }
        hc3 hc3VarQ = dg0Var.q();
        while (!hc3VarQ.A()) {
            cg0 cg0VarE2 = hc3VarQ.E();
            dg0 dg0Var2 = cg0VarE2 instanceof dg0 ? (dg0) cg0VarE2 : null;
            if (dg0Var2 == null) {
                z = false;
                break;
            }
            hc3VarQ = dg0Var2.q();
        }
        this.B = z;
    }

    @Override // defpackage.hc3
    public final boolean A() {
        return this.B;
    }

    @Override // defpackage.hc3
    public final boolean C() {
        return true;
    }
}
