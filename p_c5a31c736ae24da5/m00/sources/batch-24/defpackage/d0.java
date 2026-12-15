package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import io.sentry.a2;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 extends FilterInputStream {
    public final int x;
    public final boolean y;
    public final byte[][] z;

    public d0(InputStream inputStream, int i, boolean z, byte[][] bArr) {
        super(inputStream);
        this.x = i;
        this.y = z;
        this.z = bArr;
    }

    public static int G(InputStream inputStream, int i) throws IOException {
        String str;
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int i3 = inputStream.read();
        if (i3 >= 31) {
            int i4 = i3 & 127;
            if (i4 != 0) {
                while (true) {
                    if ((i3 & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 0) {
                        return i4;
                    }
                    if ((i4 >>> 24) != 0) {
                        str = "Tag number more than 31 bits";
                        break;
                    }
                    int i5 = i4 << 7;
                    int i6 = inputStream.read();
                    if (i6 < 0) {
                        throw new EOFException("EOF found inside tag value.");
                    }
                    i4 = i5 | (i6 & 127);
                    i3 = i6;
                }
            } else {
                str = "corrupted stream - invalid high tag number found";
            }
        } else {
            if (i3 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            str = "corrupted stream - high tag number < 31 found";
        }
        c82.l(str);
        return 0;
    }

    public static l0 i(int i, rc1 rc1Var, byte[][] bArr) throws IOException {
        try {
            switch (i) {
                case 1:
                    return x.o(q(rc1Var, bArr));
                case BinaryTag.INT /* 2 */:
                    return new e0(rc1Var.i());
                case BinaryTag.LONG /* 3 */:
                    return v.o(rc1Var.i());
                case BinaryTag.FLOAT /* 4 */:
                    return new t01(rc1Var.i());
                case BinaryTag.DOUBLE /* 5 */:
                    if (rc1Var.i().length == 0) {
                        return r01.x;
                    }
                    throw new IllegalStateException("malformed NULL encoding encountered");
                case BinaryTag.LIST /* 6 */:
                    h0.o(rc1Var.A);
                    return h0.r(q(rc1Var, bArr), true);
                case BinaryTag.MAP /* 7 */:
                    return new f0(new p01(rc1Var.i()));
                case 8:
                case BinaryTag.BYTE_ARRAY /* 9 */:
                case 11:
                case 15:
                case 16:
                case 17:
                case 29:
                default:
                    throw new IOException("unknown tag " + i + " encountered");
                case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                    return a0.o(q(rc1Var, bArr), true);
                case 12:
                    return new z01(rc1Var.i());
                case 13:
                    int i2 = rc1Var.A;
                    ConcurrentHashMap concurrentHashMap = m0.z;
                    if (i2 <= 4096) {
                        return m0.o(q(rc1Var, bArr), true);
                    }
                    throw new IllegalArgumentException("exceeded relative OID contents length limit");
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i + " encountered");
                case 18:
                    return new s01(rc1Var.i());
                case 19:
                    return new v01(rc1Var.i());
                case 20:
                    return new y01(rc1Var.i());
                case 21:
                    return new b11(rc1Var.i());
                case 22:
                    return new q01(rc1Var.i());
                case 23:
                    return new p0(rc1Var.i());
                case 24:
                    return new c0(rc1Var.i());
                case 25:
                    return new p01(rc1Var.i());
                case 26:
                    return new c11(rc1Var.i());
                case 27:
                    return new n01(rc1Var.i());
                case 28:
                    return new a11(rc1Var.i());
                case 30:
                    return new k01(p(rc1Var));
            }
        } catch (IllegalArgumentException e) {
            throw new b0(e, e.getMessage());
        } catch (IllegalStateException e2) {
            throw new b0(e2, e2.getMessage());
        }
    }

    public static char[] p(rc1 rc1Var) throws EOFException {
        int i = rc1Var.A;
        if ((i & 1) != 0) {
            c82.l("malformed BMPString encoding encountered");
            return null;
        }
        int i2 = i / 2;
        char[] cArr = new char[i2];
        byte[] bArr = new byte[8];
        int i3 = 0;
        int i4 = 0;
        while (i >= 8) {
            if (ek8.E(rc1Var, bArr, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i4] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i4 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i4 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i4 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i4 += 4;
            i -= 8;
        }
        if (i > 0) {
            if (ek8.E(rc1Var, bArr, i) != i) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i5 = i3 + 1;
                int i6 = bArr[i3] << 8;
                i3 += 2;
                cArr[i4] = (char) ((bArr[i5] & 255) | i6);
                i4++;
            } while (i3 < i);
        }
        if (rc1Var.A == 0 && i2 == i4) {
            return cArr;
        }
        a2.f();
        return null;
    }

    public static byte[] q(rc1 rc1Var, byte[][] bArr) throws IOException {
        int i = rc1Var.A;
        if (i >= bArr.length) {
            return rc1Var.i();
        }
        byte[] bArr2 = bArr[i];
        if (bArr2 == null) {
            bArr2 = new byte[i];
            bArr[i] = bArr2;
        }
        if (i != bArr2.length) {
            p70.s("buffer length not right for data");
            return null;
        }
        if (i == 0) {
            return bArr2;
        }
        int i2 = ((or3) rc1Var).y;
        if (i >= i2) {
            throw new IOException("corrupted stream - out of bounds length found: " + rc1Var.A + " >= " + i2);
        }
        int iE = i - ek8.E(((or3) rc1Var).x, bArr2, bArr2.length);
        rc1Var.A = iE;
        if (iE == 0) {
            rc1Var.e();
            return bArr2;
        }
        p70.c(rc1Var.z, rc1Var.A);
        return null;
    }

    public static int w(InputStream inputStream, int i, boolean z) throws IOException {
        String strF;
        int i2 = inputStream.read();
        if ((i2 >>> 7) == 0) {
            return i2;
        }
        if (128 == i2) {
            return -1;
        }
        if (i2 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 != i2) {
            int i3 = i2 & 127;
            int i4 = 0;
            int i5 = 0;
            do {
                int i6 = inputStream.read();
                if (i6 < 0) {
                    throw new EOFException("EOF found reading length");
                }
                if ((i4 >>> 23) == 0) {
                    i4 = (i4 << 8) + i6;
                    i5++;
                } else {
                    strF = "long form definite-length more than 31 bits";
                }
            } while (i5 < i3);
            if (i4 < i || z) {
                return i4;
            }
            strF = bv0.f("corrupted stream - out of bounds length found: ", i4, i, " >= ");
        } else {
            strF = "invalid long form definite-length 0xFF";
        }
        c82.l(strF);
        return 0;
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [byte[][], java.io.Serializable] */
    public final l0 B() {
        int i = read();
        if (i <= 0) {
            if (i != 0) {
                return null;
            }
            c82.l("unexpected end-of-contents marker");
            return null;
        }
        int iG = G(this, i);
        int i2 = this.x;
        int iW = w(this, i2, false);
        if (iW >= 0) {
            try {
                return e(i, iG, iW);
            } catch (IllegalArgumentException e) {
                throw new b0(e, "corrupted stream detected");
            }
        }
        if ((i & 32) == 0) {
            c82.l("indefinite-length primitive encoding encountered");
            return null;
        }
        qi2 qi2Var = new qi2(new j43(this, i2), i2, this.z, 1);
        int i3 = i & 192;
        if (i3 != 0) {
            return qi2Var.N(i3, iG);
        }
        if (iG == 3) {
            return ev.e(qi2Var);
        }
        if (iG == 4) {
            return hv.e(qi2Var);
        }
        if (iG == 8) {
            return jv.e(qi2Var);
        }
        if (iG == 16) {
            return new iv(qi2Var.U());
        }
        if (iG == 17) {
            return new kv(qi2Var.U());
        }
        c82.l("unknown BER object encountered");
        return null;
    }

    public final z J(rc1 rc1Var) {
        int i = rc1Var.A;
        if (i < 1) {
            return new z(0);
        }
        d0 d0Var = new d0(rc1Var, i, this.y, this.z);
        l0 l0VarB = d0Var.B();
        if (l0VarB == null) {
            return new z(0);
        }
        z zVar = new z(0, false);
        do {
            zVar.d(l0VarB);
            l0VarB = d0Var.B();
        } while (l0VarB != null);
        return zVar;
    }

    public final l0 e(int i, int i2, int i3) {
        rc1 rc1Var = new rc1(this, i3, this.x);
        if ((i & 224) == 0) {
            return i(i2, rc1Var, this.z);
        }
        int i4 = i & 192;
        int i5 = 0;
        if (i4 != 0) {
            if ((i & 32) == 0) {
                return new lv(4, i4, i2, new t01(rc1Var.i()), 2);
            }
            z zVarJ = J(rc1Var);
            return zVarJ.a == 1 ? new lv(3, i4, i2, zVarJ.e(0), 2) : new lv(4, i4, i2, g11.a(zVarJ), 2);
        }
        if (i2 == 3) {
            z zVarJ2 = J(rc1Var);
            int i6 = zVarJ2.a;
            v[] vVarArr = new v[i6];
            while (i5 != i6) {
                y yVarE = zVarJ2.e(i5);
                if (!(yVarE instanceof v)) {
                    p70.l(yVarE.getClass(), "unknown object encountered in constructed BIT STRING: ");
                    return null;
                }
                vVarArr[i5] = (v) yVarE;
                i5++;
            }
            return new dv(vVarArr);
        }
        if (i2 == 4) {
            z zVarJ3 = J(rc1Var);
            int i7 = zVarJ3.a;
            i0[] i0VarArr = new i0[i7];
            while (i5 != i7) {
                y yVarE2 = zVarJ3.e(i5);
                if (!(yVarE2 instanceof i0)) {
                    p70.l(yVarE2.getClass(), "unknown object encountered in constructed OCTET STRING: ");
                    return null;
                }
                i0VarArr[i5] = (i0) yVarE2;
                i5++;
            }
            return new gv(gv.o(i0VarArr), i0VarArr);
        }
        if (i2 == 8) {
            w01 w01VarA = g11.a(J(rc1Var));
            w01VarA.getClass();
            return new m01(w01VarA);
        }
        if (i2 != 16) {
            if (i2 == 17) {
                return g11.b(J(rc1Var));
            }
            c82.l(bv0.g("unknown tag ", i2, " encountered"));
            return null;
        }
        if (rc1Var.A < 1) {
            return g11.a;
        }
        if (!this.y) {
            return g11.a(J(rc1Var));
        }
        byte[] bArrI = rc1Var.i();
        to3 to3Var = new to3();
        to3Var.y = bArrI;
        return to3Var;
    }

    public d0(ByteArrayInputStream byteArrayInputStream, int i, boolean z) {
        this(byteArrayInputStream, i, z, new byte[11][]);
    }
}
