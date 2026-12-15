package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ng3 extends xq7 {
    public final rd5 i;
    public final if5 j;
    public final ug3 k;
    public final wi4 l;
    public final ki7 m;
    public final String n;

    /* JADX WARN: Code duplicated, block: B:25:0x00d8 */
    public ng3(rd5 rd5Var, if5 if5Var, ug3 ug3Var, wi4 wi4Var, ki7 ki7Var) {
        String string;
        String strN;
        if5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        this.i = rd5Var;
        this.j = if5Var;
        this.k = ug3Var;
        this.l = wi4Var;
        this.m = ki7Var;
        if (ug3Var.i()) {
            strN = wi4Var.getString(ug3Var.B.z).concat(wi4Var.getString(ug3Var.B.A));
        } else {
            q02 q02Var = bh3.a;
            dg3 dg3VarB = bh3.b(if5Var, wi4Var, ki7Var, true);
            if (dg3VarB == null) {
                c82.t(rd5Var, "No field signature for property: ");
                throw null;
            }
            String str = dg3VarB.e;
            String str2 = dg3VarB.f;
            StringBuilder sb = new StringBuilder();
            sb.append(ff3.a(str));
            f51 f51VarH = rd5Var.h();
            f51VarH.getClass();
            if (t73.d(rd5Var.getVisibility(), cf1.d) && (f51VarH instanceof nf1)) {
                ke5 ke5Var = ((nf1) f51VarH).B;
                wl2 wl2Var = ah3.i;
                wl2Var.getClass();
                Integer num = (Integer) x78.o(ke5Var, wl2Var);
                String strReplaceAll = xi4.a.x.matcher(num != null ? wi4Var.getString(num.intValue()) : "main").replaceAll("_");
                strReplaceAll.getClass();
                string = "$".concat(strReplaceAll);
            } else if (t73.d(rd5Var.getVisibility(), cf1.a) && (f51VarH instanceof oz4)) {
                pf1 pf1Var = ((zf1) rd5Var).c0;
                if (pf1Var instanceof hg3) {
                    hg3 hg3Var = (hg3) pf1Var;
                    if (hg3Var.y != null) {
                        StringBuilder sb2 = new StringBuilder("$");
                        String strD = hg3Var.x.d();
                        strD.getClass();
                        sb2.append(vi4.e(m17.H0(strD, '/')).b());
                        string = sb2.toString();
                    } else {
                        string = "";
                    }
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
            strN = pa3.n(sb, string, "()", str2);
        }
        this.n = strN;
    }

    public final String b() {
        return this.n;
    }
}
