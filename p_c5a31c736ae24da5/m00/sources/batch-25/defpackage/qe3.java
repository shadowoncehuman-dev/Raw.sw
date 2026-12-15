package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qe3 implements ek3 {
    public static final qe3 a = new qe3();
    public static final rj6 b;

    static {
        ab5 ab5Var = ab5.z;
        pj6[] pj6VarArr = new pj6[0];
        if (m17.s0("kotlinx.serialization.json.JsonPrimitive")) {
            p70.s("Blank serial names are prohibited");
        } else if (ab5Var == w17.r) {
            p70.s("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        } else {
            ci0 ci0Var = new ci0("kotlinx.serialization.json.JsonPrimitive");
            b = new rj6("kotlinx.serialization.json.JsonPrimitive", ab5Var, ci0Var.b.size(), zk.x0(pj6VarArr), ci0Var);
        }
    }

    public final void a(sr1 sr1Var, Object obj) {
        me3 me3Var = (me3) obj;
        me3Var.getClass();
        f66.b(sr1Var);
        if (me3Var instanceof ce3) {
            sr1Var.f(ee3.a, ce3.INSTANCE);
        } else {
            sr1Var.f(ae3.a, (zd3) me3Var);
        }
    }

    public final Object c(d61 d61Var) {
        md3 md3VarK = f66.c(d61Var).k();
        if (md3VarK instanceof me3) {
            return (me3) md3VarK;
        }
        StringBuilder sb = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw pb6.c(-1, md3VarK.toString(), bv0.e(iz5.a, md3VarK.getClass(), sb));
    }

    public final pj6 d() {
        return b;
    }
}
