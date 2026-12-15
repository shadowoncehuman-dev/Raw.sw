package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hg3 implements pf1 {
    public final tf3 x;
    public final tf3 y;
    public final dz5 z;

    public hg3(dz5 dz5Var, ef5 ef5Var, gg3 gg3Var, boolean z, of1 of1Var) {
        dz5Var.getClass();
        ef5Var.getClass();
        gg3Var.getClass();
        tf3 tf3Var = new tf3(tf3.e(by5.a(dz5Var.a)));
        fu2 fu2Var = dz5Var.b;
        tf3 tf3VarC = null;
        String str = ((hn3) fu2Var.c) != hn3.MULTIFILE_CLASS_PART ? null : (String) fu2Var.h;
        if (str != null && str.length() > 0) {
            tf3VarC = tf3.c(str);
        }
        this.x = tf3Var;
        this.y = tf3VarC;
        this.z = dz5Var;
        wl2 wl2Var = ah3.m;
        wl2Var.getClass();
        Integer num = (Integer) x78.o(ef5Var, wl2Var);
        if (num != null) {
            gg3Var.getString(num.intValue());
        }
    }

    public final uh0 a() {
        nf2 nf2Var;
        tf3 tf3Var = this.x;
        String str = tf3Var.a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            nf2Var = nf2.c;
            if (nf2Var == null) {
                tf3.a(9);
                throw null;
            }
        } else {
            nf2Var = new nf2(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strD = tf3Var.d();
        strD.getClass();
        return new uh0(nf2Var, vi4.e(m17.H0(strD, '/')));
    }

    public final String k() {
        return d37.k(new StringBuilder("Class '"), a().a().a.a, '\'');
    }

    public final String toString() {
        return hg3.class.getSimpleName() + ": " + this.x;
    }
}
