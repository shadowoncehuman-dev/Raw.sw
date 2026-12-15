package defpackage;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m0 extends l0 {
    public static final ConcurrentHashMap z = new ConcurrentHashMap();
    public final byte[] x;
    public String y = null;

    public m0(byte[] bArr) {
        this.x = bArr;
    }

    public static m0 o(byte[] bArr, boolean z2) {
        if (bArr.length > 4096) {
            p70.s("exceeded relative OID contents length limit");
            return null;
        }
        m0 m0Var = (m0) z.get(new g0(bArr));
        if (m0Var != null) {
            return m0Var;
        }
        if (!r(bArr)) {
            p70.s("invalid relative OID contents");
            return null;
        }
        if (z2) {
            bArr = bj2.f(bArr);
        }
        return new m0(bArr);
    }

    public static boolean r(byte[] bArr) {
        if (kd5.a("org.bouncycastle.asn1.allow_wrong_oid_enc")) {
            return true;
        }
        if (bArr.length < 1) {
            return false;
        }
        boolean z2 = true;
        for (int i = 0; i < bArr.length; i++) {
            if (z2 && (bArr[i] & 255) == 128) {
                return false;
            }
            z2 = (bArr[i] & 128) == 0;
        }
        return z2;
    }

    public final boolean g(l0 l0Var) {
        if (this == l0Var) {
            return true;
        }
        if (l0Var instanceof m0) {
            return Arrays.equals(this.x, ((m0) l0Var).x);
        }
        return false;
    }

    public final void h(no2 no2Var, boolean z2) {
        no2Var.j0(13, z2, this.x);
    }

    public final int hashCode() {
        return bj2.j(this.x);
    }

    public final boolean i() {
        return false;
    }

    public final int j(boolean z2) {
        return no2.X(this.x.length, z2);
    }

    public final String toString() {
        String str;
        synchronized (this) {
            try {
                if (this.y == null) {
                    byte[] bArr = this.x;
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
                                    z2 = false;
                                } else {
                                    sb.append('.');
                                }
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
                                    z2 = false;
                                } else {
                                    sb.append('.');
                                }
                                sb.append(bigIntegerOr);
                                bigIntegerShiftLeft = null;
                                j = 0;
                            } else {
                                bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                            }
                        }
                    }
                    this.y = sb.toString();
                }
                str = this.y;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
