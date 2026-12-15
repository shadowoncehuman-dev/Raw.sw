package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x53 implements y53 {
    public final int x;
    public final long y;

    public x53(int i, long j) {
        t78.g(j >= 0);
        this.x = i;
        this.y = j;
    }

    public static x53 b(int i, int i2, String str) {
        if (i >= i2) {
            return null;
        }
        long j = 0;
        int i3 = i;
        while (i3 < i2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j = (j * 10) + ((long) (cCharAt - '0'));
            if (j > 2147483647L) {
                return null;
            }
            i3++;
        }
        if (i3 == i) {
            return null;
        }
        return new x53(j, i3);
    }

    public static x53 c(b12 b12Var, y05 y05Var) {
        b12Var.x(y05Var.a, 0, 8);
        y05Var.N(0);
        return new x53(y05Var.m(), y05Var.r(), false);
    }

    public boolean a() {
        int i = this.x;
        return i == 0 || i == 1;
    }

    @Override // defpackage.y53
    public t53 toInstant() {
        t53 t53Var = t53.z;
        t53 t53Var2 = t53.z;
        long j = t53Var2.x;
        long j2 = this.y;
        if (j2 >= j) {
            t53 t53Var3 = t53.A;
            if (j2 <= t53Var3.x) {
                long j3 = this.x;
                long j4 = j3 / 1000000000;
                if ((j3 ^ 1000000000) < 0 && j4 * 1000000000 != j3) {
                    j4--;
                }
                long j5 = j2 + j4;
                if ((j2 ^ j5) < 0 && (j4 ^ j2) >= 0) {
                    if (j2 > 0) {
                        return t53Var3;
                    }
                    return t53Var2;
                }
                if (j5 >= -31557014167219200L) {
                    if (j5 <= 31556889864403199L) {
                        long j6 = j3 % 1000000000;
                        return new t53(j5, (int) (j6 + ((((j6 ^ 1000000000) & ((-j6) | j6)) >> 63) & 1000000000)));
                    }
                    return t53Var3;
                }
                return t53Var2;
            }
        }
        throw new v53("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }

    public /* synthetic */ x53(long j, int i) {
        this.y = j;
        this.x = i;
    }

    public /* synthetic */ x53(int i, long j, boolean z) {
        this.x = i;
        this.y = j;
    }
}
