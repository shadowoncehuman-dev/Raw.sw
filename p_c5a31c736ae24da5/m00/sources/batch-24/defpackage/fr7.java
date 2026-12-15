package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fr7 implements ek3 {
    public static final fr7 a = new fr7();
    public static final bb5 b = new bb5("kotlin.uuid.Uuid", ab5.z);

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        er7 er7Var = (er7) obj;
        er7Var.getClass();
        sr1Var.C(er7Var.toString());
    }

    @Override // defpackage.ek3
    public final Object c(d61 d61Var) {
        String strS = d61Var.s();
        strS.getClass();
        int length = strS.length();
        if (length == 32) {
            long jD = es2.d(0, 16, strS);
            long jD2 = es2.d(16, 32, strS);
            if (jD != 0 || jD2 != 0) {
                return new er7(jD, jD2);
            }
        } else {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(strS.length() <= 64 ? strS : strS.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(strS.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long jD3 = es2.d(0, 8, strS);
            vv.f(8, strS);
            long jD4 = es2.d(9, 13, strS);
            vv.f(13, strS);
            long jD5 = es2.d(14, 18, strS);
            vv.f(18, strS);
            long jD6 = es2.d(19, 23, strS);
            vv.f(23, strS);
            long j = (jD4 << 16) | (jD3 << 32) | jD5;
            long jD7 = es2.d(24, 36, strS) | (jD6 << 48);
            if (j != 0 || jD7 != 0) {
                return new er7(j, jD7);
            }
        }
        return er7.z;
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return b;
    }
}
