package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ha1 implements zh6 {
    public final /* synthetic */ ia1 a;

    public ha1(ia1 ia1Var) {
        this.a = ia1Var;
    }

    public final boolean b() {
        return true;
    }

    public final yh6 d(long j) {
        ia1 ia1Var = this.a;
        long j2 = (((long) ia1Var.A.i) * j) / 1000000;
        long j3 = ia1Var.y;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
        long j4 = ia1Var.z;
        bi6 bi6Var = new bi6(j, sq7.k((bigIntegerValueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(ia1Var.C)).longValue() + j3) - 30000, ia1Var.y, j4 - 1));
        return new yh6(bi6Var, bi6Var);
    }

    public final long f() {
        ia1 ia1Var = this.a;
        return (ia1Var.C * 1000000) / ((long) ia1Var.A.i);
    }
}
