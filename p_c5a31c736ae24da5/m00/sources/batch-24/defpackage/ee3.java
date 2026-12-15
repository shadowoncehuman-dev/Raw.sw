package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ee3 implements ek3 {
    public static final ee3 a = new ee3();
    public static final rj6 b;

    static {
        vj6 vj6Var = vj6.s;
        pj6[] pj6VarArr = new pj6[0];
        if (m17.s0("kotlinx.serialization.json.JsonNull")) {
            p70.s("Blank serial names are prohibited");
        } else if (vj6Var == w17.r) {
            p70.s("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        } else {
            ci0 ci0Var = new ci0("kotlinx.serialization.json.JsonNull");
            b = new rj6("kotlinx.serialization.json.JsonNull", vj6Var, ci0Var.b.size(), zk.x0(pj6VarArr), ci0Var);
        }
    }

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        ((ce3) obj).getClass();
        f66.b(sr1Var);
        sr1Var.d();
    }

    @Override // defpackage.ek3
    public final Object c(d61 d61Var) {
        f66.c(d61Var);
        if (d61Var.u()) {
            throw new kd3("Expected 'null' literal");
        }
        return ce3.INSTANCE;
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return b;
    }
}
