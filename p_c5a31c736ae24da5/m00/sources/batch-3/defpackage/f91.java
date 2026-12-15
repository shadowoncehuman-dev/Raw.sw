package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f91 implements iz2 {
    public final /* synthetic */ g91 a;

    public f91(g91 g91Var) {
        this.a = g91Var;
    }

    public final bk0 a(or1 or1Var, int i, q33 q33Var, hz2 hz2Var) {
        or1Var.m0();
        sz2 sz2Var = or1Var.y;
        Boolean bool = Boolean.FALSE;
        hz2Var.getClass();
        sz2 sz2Var2 = i91.a;
        g91 g91Var = this.a;
        if (sz2Var == sz2Var2) {
            s71 s71VarD = g91Var.b.d(or1Var, hz2Var.a, i, null);
            try {
                s71VarD.getClass();
                or1Var.m0();
                int i2 = or1Var.z;
                or1Var.m0();
                int i3 = or1Var.A;
                int i4 = t71.F;
                t71 t71Var = new t71(s71VarD, q33Var, i2, i3);
                if (zw.z.contains("is_rounded")) {
                    ((zw) t71Var).x.put("is_rounded", bool);
                }
                s71VarD.close();
                return t71Var;
            } catch (Throwable th) {
                s71.w(s71VarD);
                throw th;
            }
        }
        if (sz2Var == i91.c || sz2Var == i91.j) {
            or1Var.m0();
            if (or1Var.B != -1) {
                or1Var.m0();
                if (or1Var.C != -1) {
                    iz2 iz2Var = (iz2) g91Var.d.get(sz2Var);
                    hz2Var.getClass();
                    return iz2Var != null ? iz2Var.a(or1Var, i, q33Var, hz2Var) : g91Var.b(or1Var, hz2Var);
                }
            }
            throw new o51(sz2Var.a.concat(" image width or height is incorrect"), or1Var);
        }
        if (sz2Var != i91.m) {
            if (sz2Var != sz2.c) {
                return g91Var.b(or1Var, hz2Var);
            }
            throw new o51("unknown image format", or1Var);
        }
        iz2 iz2Var2 = g91Var.a;
        if (iz2Var2 != null) {
            return iz2Var2.a(or1Var, i, q33Var, hz2Var);
        }
        return null;
    }
}
