package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ao1 implements ek3 {
    public static final ao1 a = new ao1();
    public static final bb5 b = new bb5("kotlin.time.Duration", ab5.z);

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        long j = ((yn1) obj).x;
        int i = yn1.A;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long jK = j < 0 ? yn1.k(j) : j;
        long jI = yn1.i(jK, bo1.D);
        boolean z = false;
        int i2 = yn1.f(jK) ? 0 : (int) (yn1.i(jK, bo1.C) % 60);
        int i3 = yn1.f(jK) ? 0 : (int) (yn1.i(jK, bo1.B) % 60);
        int iE = yn1.e(jK);
        if (yn1.f(j)) {
            jI = 9999999999999L;
        }
        boolean z2 = jI != 0;
        boolean z3 = (i3 == 0 && iE == 0) ? false : true;
        if (i2 != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jI);
            sb.append('H');
        }
        if (z) {
            sb.append(i2);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            yn1.b(sb, i3, iE, 9, "S", true);
        }
        sr1Var.C(sb.toString());
    }

    @Override // defpackage.ek3
    public final Object c(d61 d61Var) {
        int i = yn1.A;
        String strS = d61Var.s();
        strS.getClass();
        try {
            return new yn1(ak4.c(strS));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(dr0.j("Invalid ISO duration string format: '", strS, "'."), e);
        }
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return b;
    }
}
