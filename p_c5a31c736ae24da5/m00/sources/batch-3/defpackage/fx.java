package defpackage;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fx {
    public final String a;
    public final char[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean[] h;
    public final boolean i;

    public fx(String str, char[] cArr, byte[] bArr, boolean z) {
        this.a = str;
        cArr.getClass();
        this.b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iQ = ua1.q(length);
            this.d = iQ;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iQ);
            int i = 1 << (3 - iNumberOfTrailingZeros);
            this.e = i;
            this.f = iQ >> iNumberOfTrailingZeros;
            this.c = cArr.length - 1;
            this.g = bArr;
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < this.f; i2++) {
                int i3 = this.d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[ua1.h(i2 * 8, i3)] = true;
            }
            this.h = zArr;
            this.i = z;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }

    public final int a(char c) throws ix {
        if (c > 127) {
            throw new ix("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b = this.g[c];
        if (b != -1) {
            return b;
        }
        if (c > ' ' && c != 127) {
            throw new ix("Unrecognized character: " + c);
        }
        throw new ix("Unrecognized character: 0x" + Integer.toHexString(c));
    }

    public final fx b() {
        if (this.i) {
            return this;
        }
        byte[] bArr = this.g;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i = 65;
        while (true) {
            if (i > 90) {
                return new fx(bv0.j(new StringBuilder(), this.a, ".ignoreCase()"), this.b, bArrCopyOf, true);
            }
            int i2 = i | 32;
            byte b = bArr[i];
            byte b2 = bArr[i2];
            if (b == -1) {
                bArrCopyOf[i] = b2;
            } else {
                boolean z = b2 == -1;
                char c = (char) i;
                char c2 = (char) i2;
                if (!z) {
                    a66.m(to.y("Can't ignoreCase() since '%s' and '%s' encode different values", new Object[]{Character.valueOf(c), Character.valueOf(c2)}));
                    return null;
                }
                bArrCopyOf[i2] = b;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fx)) {
            return false;
        }
        fx fxVar = (fx) obj;
        return this.i == fxVar.i && Arrays.equals(this.b, fxVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.i ? 1231 : 1237);
    }

    public final String toString() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fx(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    p70.s(to.y("Duplicate character: %s", new Object[]{Character.valueOf(c)}));
                    throw null;
                }
            } else {
                p70.s(to.y("Non-ASCII character: %s", new Object[]{Character.valueOf(c)}));
                throw null;
            }
        }
        this(str, cArr, bArr, false);
    }
}
