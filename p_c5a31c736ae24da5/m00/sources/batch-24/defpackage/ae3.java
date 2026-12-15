package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ae3 implements ek3 {
    public static final ae3 a = new ae3();
    public static final bb5 b;

    static {
        ab5 ab5Var = ab5.z;
        if (m17.s0("kotlinx.serialization.json.JsonLiteral")) {
            p70.s("Blank serial names are prohibited");
            return;
        }
        Object it = ((m14) eb5.a.values()).iterator();
        while (((j14) it).hasNext()) {
            ek3 ek3Var = (ek3) ((h14) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(ek3Var.d().a())) {
                p70.s(n17.T("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + iz5.a.b(ek3Var.getClass()).j() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
                return;
            }
        }
        b = new bb5("kotlinx.serialization.json.JsonLiteral", ab5Var);
    }

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        zd3 zd3Var = (zd3) obj;
        zd3Var.getClass();
        String str = zd3Var.z;
        f66.b(sr1Var);
        if (zd3Var.x) {
            sr1Var.C(str);
            return;
        }
        pj6 pj6Var = zd3Var.y;
        if (pj6Var != null) {
            sr1Var.l(pj6Var).C(str);
            return;
        }
        Long lZ = t17.Z(str);
        if (lZ != null) {
            sr1Var.z(lZ.longValue());
            return;
        }
        ak7 ak7VarD = e74.D(str);
        if (ak7VarD != null) {
            sr1Var.l(ek7.b).z(ak7VarD.x);
            return;
        }
        Double dW = s17.W(str);
        if (dW != null) {
            sr1Var.g(dW.doubleValue());
            return;
        }
        Boolean boolN0 = m17.N0(str);
        if (boolN0 != null) {
            sr1Var.k(boolN0.booleanValue());
        } else {
            sr1Var.C(str);
        }
    }

    @Override // defpackage.ek3
    public final Object c(d61 d61Var) {
        md3 md3VarK = f66.c(d61Var).k();
        if (md3VarK instanceof zd3) {
            return (zd3) md3VarK;
        }
        StringBuilder sb = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
        throw pb6.c(-1, md3VarK.toString(), bv0.e(iz5.a, md3VarK.getClass(), sb));
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return b;
    }
}
