package defpackage;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 extends l0 {
    public static final ConcurrentHashMap z;
    public final byte[] x;
    public String y;

    static {
        new u(3, h0.class);
        z = new ConcurrentHashMap();
    }

    public h0(String str, byte[] bArr) {
        this.x = bArr;
        this.y = str;
    }

    public static void o(int i) {
        if (i <= 4096) {
            return;
        }
        p70.s("exceeded OID contents length limit");
    }

    public static h0 r(byte[] bArr, boolean z2) {
        o(bArr.length);
        h0 h0Var = (h0) z.get(new g0(bArr));
        if (h0Var != null) {
            return h0Var;
        }
        if (!m0.r(bArr)) {
            p70.s("invalid OID contents");
            return null;
        }
        if (z2) {
            bArr = bj2.f(bArr);
        }
        return new h0(null, bArr);
    }

    public static String s(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        boolean z2 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j = 0;
        for (int i = 0; i != bArr.length; i++) {
            byte b = bArr[i];
            if (j <= 72057594037927808L) {
                long j2 = j + ((long) (b & 127));
                if ((b & 128) == 0) {
                    if (z2) {
                        if (j2 < 40) {
                            sb.append('0');
                        } else if (j2 < 80) {
                            sb.append('1');
                            j2 -= 40;
                        } else {
                            sb.append('2');
                            j2 -= 80;
                        }
                        z2 = false;
                    }
                    sb.append('.');
                    sb.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b & 127));
                if ((b & 128) == 0) {
                    if (z2) {
                        sb.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z2 = false;
                    }
                    sb.append('.');
                    sb.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb.toString();
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (this == l0Var) {
            return true;
        }
        if (l0Var instanceof h0) {
            return Arrays.equals(this.x, ((h0) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z2) throws IOException {
        no2Var.j0(6, z2, this.x);
    }

    @Override // defpackage.l0
    public final int hashCode() {
        return bj2.j(this.x);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.l0
    public final int j(boolean z2) {
        return no2.X(this.x.length, z2);
    }

    public final String toString() {
        String str;
        synchronized (this) {
            try {
                if (this.y == null) {
                    this.y = s(this.x);
                }
                str = this.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
