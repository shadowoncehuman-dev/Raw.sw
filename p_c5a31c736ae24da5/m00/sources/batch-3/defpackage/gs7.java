package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gs7 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public int a;
    public int b;
    public final byte[] c;

    public gs7(byte[] bArr) {
        int length = bArr.length;
        this.c = bArr;
        this.a = 0;
        this.b = length;
    }

    public static long a(int i, boolean z, byte[] bArr) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public static void b(int i, int i2, int i3) throws IOException {
        String str;
        if (i2 == i3) {
            return;
        }
        StringBuilder sbL = d37.l("Field ", i, ": expected ");
        String str2 = "varint";
        if (i2 == 0) {
            str = "varint";
        } else if (i2 == 1) {
            str = "fixed64";
        } else if (i2 != 2) {
            str = i2 != 5 ? "unknown" : "fixed32";
        } else {
            str = "length-delimited";
        }
        sbL.append(str);
        sbL.append(" (wire type ");
        sbL.append(i2);
        sbL.append(") but got ");
        if (i3 != 0) {
            if (i3 == 1) {
                str2 = "fixed64";
            } else if (i3 != 2) {
                str2 = i3 != 5 ? "unknown" : "fixed32";
            } else {
                str2 = "length-delimited";
            }
        }
        sbL.append(str2);
        sbL.append(" (wire type ");
        sbL.append(i3);
        sbL.append(")");
        throw new IOException(sbL.toString());
    }

    public boolean c() {
        return i() != 0;
    }

    public byte[] d() throws EOFException {
        int i = (int) i();
        if (i < 0) {
            c82.l(pa3.g(i, "Negative length: "));
            return null;
        }
        int i2 = this.b;
        int i3 = this.a;
        if (i2 - i3 < i) {
            throw new EOFException("Not enough bytes for length-delimited field");
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.c, i3, bArr, 0, i);
        this.a += i;
        return bArr;
    }

    public gs7 e() {
        return new gs7(d());
    }

    public String f() {
        return new String(d(), StandardCharsets.UTF_8);
    }

    public int g() {
        if (this.a < this.b) {
            return (int) i();
        }
        return 0;
    }

    public long h(b12 b12Var, boolean z, boolean z2, int i) {
        int i2;
        int i3 = this.a;
        byte[] bArr = this.c;
        if (i3 == 0) {
            if (!b12Var.d(bArr, 0, 1, z)) {
                return -1L;
            }
            int i4 = bArr[0] & 255;
            int i5 = 0;
            while (true) {
                if (i5 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i5] & ((long) i4)) != 0) {
                    i2 = i5 + 1;
                    break;
                }
                i5++;
            }
            this.b = i2;
            if (i2 == -1) {
                a66.m("No valid varint length mask found");
                return 0L;
            }
            this.a = 1;
        }
        int i6 = this.b;
        if (i6 > i) {
            this.a = 0;
            return -2L;
        }
        if (i6 != 1) {
            b12Var.readFully(bArr, 1, i6 - 1);
        }
        this.a = 0;
        return a(this.b, z2, bArr);
    }

    public long i() throws EOFException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.a;
            if (i2 >= this.b) {
                throw new EOFException("Truncated varint");
            }
            this.a = i2 + 1;
            byte b = this.c[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        c82.l("Malformed varint");
        return 0L;
    }

    public void j(int i) throws EOFException {
        int i2 = this.b;
        if (i == 0) {
            i();
            return;
        }
        if (i == 1) {
            int i3 = this.a;
            if (i2 - i3 < 8) {
                throw new EOFException("Not enough bytes to skip fixed64");
            }
            this.a = i3 + 8;
            return;
        }
        if (i == 2) {
            int i4 = (int) i();
            int i5 = this.a;
            if (i2 - i5 < i4) {
                throw new EOFException("Not enough bytes to skip length-delimited");
            }
            this.a = i5 + i4;
            return;
        }
        if (i != 5) {
            c82.l(pa3.g(i, "Unknown wire type: "));
            return;
        }
        int i6 = this.a;
        if (i2 - i6 < 4) {
            throw new EOFException("Not enough bytes to skip fixed32");
        }
        this.a = i6 + 4;
    }

    public gs7() {
        this.c = new byte[8];
    }

    public gs7(byte[] bArr, int i, int i2) {
        this.c = bArr;
        this.a = i;
        this.b = i2;
    }
}
