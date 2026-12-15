package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class li6 extends ji6 {
    public final zu4 j;
    public final zu4 k;
    public final long l;

    public li6(rl5 rl5Var, long j, long j2, long j3, long j4, long j5, List list, long j6, zu4 zu4Var, zu4 zu4Var2, long j7, long j8) {
        super(rl5Var, j, j2, j3, j5, list, j6, j7, j8);
        this.j = zu4Var;
        this.k = zu4Var2;
        this.l = j4;
    }

    @Override // defpackage.oi6
    public final rl5 a(g26 g26Var) {
        zu4 zu4Var = this.j;
        if (zu4Var == null) {
            return this.a;
        }
        ue2 ue2Var = g26Var.x;
        return new rl5(0L, zu4Var.b(0L, ue2Var.a, 0L, ue2Var.j), -1L);
    }

    @Override // defpackage.ji6
    public final long d(long j) {
        List list = this.f;
        if (list != null) {
            return list.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == -9223372036854775807L) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i = wz.a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // defpackage.ji6
    public final rl5 h(e26 e26Var, long j) {
        List list = this.f;
        long j2 = this.d;
        long j3 = list != null ? ((mi6) list.get((int) (j - j2))).a : (j - j2) * this.e;
        ue2 ue2Var = ((g26) e26Var).x;
        return new rl5(0L, this.k.b(j, ue2Var.a, j3, ue2Var.j), -1L);
    }
}
