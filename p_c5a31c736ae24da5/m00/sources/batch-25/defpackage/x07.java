package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x07 extends v05 implements id3 {
    public final sc3 g;
    public final r68 h;
    public final wd7 i;
    public int j;
    public final pd3 k;

    public x07(sc3 sc3Var, r68 r68Var, wd7 wd7Var, pj6 pj6Var) {
        pj6Var.getClass();
        this.g = sc3Var;
        this.h = r68Var;
        this.i = wd7Var;
        this.j = -1;
        this.k = sc3Var.a.c ? null : new pd3(pj6Var);
    }

    public final float A() {
        wd7 wd7Var = this.i;
        String strO = wd7Var.o();
        try {
            float f = Float.parseFloat(strO);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            pb6.S(wd7Var, Float.valueOf(f));
            throw null;
        } catch (IllegalArgumentException unused) {
            wd7.q(wd7Var, d37.i('\'', "Failed to parse type 'float' for input '", strO), 0, 6);
            throw null;
        }
    }

    public final double C() {
        wd7 wd7Var = this.i;
        String strO = wd7Var.o();
        try {
            double d = Double.parseDouble(strO);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            pb6.S(wd7Var, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            wd7.q(wd7Var, d37.i('\'', "Failed to parse type 'double' for input '", strO), 0, 6);
            throw null;
        }
    }

    public final void a(pj6 pj6Var) {
        pj6Var.getClass();
        if (pj6Var.d() == 0 && vv.v(this.g, pj6Var)) {
            while (h(pj6Var) != -1) {
            }
        }
        wd7 wd7Var = this.i;
        if (wd7Var.y()) {
            pb6.D(wd7Var, "");
            throw null;
        }
        wd7Var.k(this.h.y);
        qi2 qi2Var = (qi2) wd7Var.z;
        int i = qi2Var.y;
        int[] iArr = (int[]) qi2Var.A;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            qi2Var.y = i - 1;
        }
        int i2 = qi2Var.y;
        if (i2 != -1) {
            qi2Var.y = i2 - 1;
        }
    }

    public final ho0 b(pj6 pj6Var) {
        pj6Var.getClass();
        sc3 sc3Var = this.g;
        r68 r68VarB = f66.B(sc3Var, pj6Var);
        wd7 wd7Var = this.i;
        qi2 qi2Var = (qi2) wd7Var.z;
        int i = qi2Var.y + 1;
        qi2Var.y = i;
        if (i == ((Object[]) qi2Var.z).length) {
            qi2Var.X();
        }
        ((Object[]) qi2Var.z)[i] = pj6Var;
        wd7Var.k(r68VarB.x);
        if (wd7Var.v() == 4) {
            wd7.q(wd7Var, "Unexpected leading comma", 0, 6);
            throw null;
        }
        int iOrdinal = r68VarB.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new x07(sc3Var, r68VarB, wd7Var, pj6Var);
        }
        return (this.h == r68VarB && sc3Var.a.c) ? this : new x07(sc3Var, r68VarB, wd7Var, pj6Var);
    }

    public final sc3 c() {
        return this.g;
    }

    public final Object d(ek3 ek3Var) {
        ek3Var.getClass();
        try {
            if (!(ek3Var instanceof tg6)) {
                return ek3Var.c(this);
            }
            dr0.q(ek3Var);
            throw null;
        } catch (pe4 e) {
            String message = e.getMessage();
            message.getClass();
            if (m17.j0(message, "at path", false)) {
                throw e;
            }
            throw new pe4(e.x, e.getMessage() + " at path: " + ((qi2) this.i.z).z(), e);
        }
    }

    public final boolean f() {
        boolean z;
        boolean z2;
        wd7 wd7Var = this.i;
        int iX = wd7Var.x();
        String str = (String) wd7Var.C;
        if (iX == str.length()) {
            wd7.q(wd7Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(iX) == '\"') {
            iX++;
            z = true;
        } else {
            z = false;
        }
        int iW = wd7Var.w(iX);
        if (iW >= str.length() || iW == -1) {
            wd7.q(wd7Var, "EOF", 0, 6);
            throw null;
        }
        int i = iW + 1;
        int iCharAt = str.charAt(iW) | ' ';
        if (iCharAt == 102) {
            wd7Var.g(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                wd7.q(wd7Var, "Expected valid boolean literal prefix, but had '" + wd7Var.o() + '\'', 0, 6);
                throw null;
            }
            wd7Var.g(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (wd7Var.y == str.length()) {
            wd7.q(wd7Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(wd7Var.y) == '\"') {
            wd7Var.y++;
            return z2;
        }
        wd7.q(wd7Var, "Expected closing quotation mark", 0, 6);
        throw null;
    }

    public final char g() {
        wd7 wd7Var = this.i;
        String strO = wd7Var.o();
        if (strO.length() == 1) {
            return strO.charAt(0);
        }
        wd7.q(wd7Var, d37.i('\'', "Expected single char, but got '", strO), 0, 6);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int h(pj6 pj6Var) throws Throwable {
        byte b;
        wd7 wd7Var = this.i;
        qi2 qi2Var = (qi2) wd7Var.z;
        String str = (String) wd7Var.C;
        pj6Var.getClass();
        r68 r68Var = this.h;
        int iOrdinal = r68Var.ordinal();
        Throwable th = null;
        char c = ':';
        int i = 0;
        zY = false;
        boolean zY = false;
        byte b2 = 1;
        int i2 = -1;
        if (iOrdinal == 0) {
            boolean zY2 = wd7Var.y();
            while (true) {
                boolean zF = wd7Var.f();
                Throwable th2 = th;
                pd3 pd3Var = this.k;
                if (zF) {
                    String strH = wd7Var.h();
                    wd7Var.k(c);
                    sc3 sc3Var = this.g;
                    int iT = vv.t(pj6Var, sc3Var, strH);
                    byte b3 = b2;
                    if (iT != -3) {
                        if (pd3Var != null) {
                            qp1 qp1Var = pd3Var.a;
                            if (iT < 64) {
                                qp1Var.b |= 1 << iT;
                            } else {
                                int i3 = (iT >>> 6) - 1;
                                long[] jArr = (long[]) qp1Var.e;
                                jArr[i3] = jArr[i3] | (1 << (iT & 63));
                            }
                        }
                        i2 = iT;
                        break;
                    }
                    if (!vv.v(sc3Var, pj6Var)) {
                        int i4 = qi2Var.y;
                        int[] iArr = (int[]) qi2Var.A;
                        if (iArr[i4] == -2) {
                            iArr[i4] = -1;
                            qi2Var.y = i4 - 1;
                        }
                        int i5 = qi2Var.y;
                        if (i5 != -1) {
                            qi2Var.y = i5 - 1;
                        }
                        int iV0 = m17.v0(str.subSequence(0, wd7Var.y).toString(), 0, 6, strH);
                        throw new kd3("Encountered an unknown key '" + strH + "' at offset " + iV0 + " at path: " + qi2Var.z() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) pb6.K(iV0, str)));
                    }
                    ArrayList arrayList = new ArrayList();
                    byte bV = wd7Var.v();
                    if (bV == 8 || bV == 6) {
                        while (true) {
                            byte bV2 = wd7Var.v();
                            b = b3;
                            if (bV2 == b) {
                                wd7Var.h();
                            } else {
                                if (bV2 == 8 || bV2 == 6) {
                                    arrayList.add(Byte.valueOf(bV2));
                                } else if (bV2 == 9) {
                                    if (((Number) gl0.J0(arrayList)).byteValue() != 8) {
                                        throw pb6.c(wd7Var.y, str, "found ] instead of } at path: " + qi2Var);
                                    }
                                    ml0.q0(arrayList);
                                } else if (bV2 == 7) {
                                    if (((Number) gl0.J0(arrayList)).byteValue() != 6) {
                                        throw pb6.c(wd7Var.y, str, "found } instead of ] at path: " + qi2Var);
                                    }
                                    ml0.q0(arrayList);
                                } else if (bV2 == 10) {
                                    wd7.q(wd7Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, 6);
                                    throw th2;
                                }
                                wd7Var.i();
                                if (arrayList.size() == 0) {
                                    break;
                                }
                            }
                            b3 = b;
                        }
                    } else {
                        wd7Var.o();
                        b = b3;
                    }
                    zY2 = wd7Var.y();
                    b2 = b;
                    th = th2;
                    c = ':';
                } else if (!zY2) {
                    if (pd3Var == null) {
                        break;
                    }
                    qp1 qp1Var2 = pd3Var.a;
                    x73 x73Var = (x73) qp1Var2.d;
                    pj6 pj6Var2 = (pj6) qp1Var2.c;
                    int iD = pj6Var2.d();
                    while (true) {
                        long j = qp1Var2.b;
                        long j2 = -1;
                        if (j == -1) {
                            if (iD <= 64) {
                                break;
                            }
                            long[] jArr2 = (long[]) qp1Var2.e;
                            int length = jArr2.length;
                            loop3: while (i < length) {
                                int i6 = i + 1;
                                int i7 = i6 * 64;
                                long j3 = jArr2[i];
                                while (true) {
                                    if (j3 != j2) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j3);
                                        j3 |= 1 << iNumberOfTrailingZeros;
                                        int i8 = iNumberOfTrailingZeros + i7;
                                        if (((Boolean) x73Var.invoke(pj6Var2, Integer.valueOf(i8))).booleanValue()) {
                                            jArr2[i] = j3;
                                            i2 = i8;
                                            break;
                                        }
                                        j2 = -1;
                                    } else {
                                        jArr2[i] = j3;
                                        i = i6;
                                        j2 = -1;
                                    }
                                }
                            }
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        qp1Var2.b |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) x73Var.invoke(pj6Var2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i2 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    pb6.D(wd7Var, "object");
                    throw th2;
                }
            }
        } else if (iOrdinal != 2) {
            boolean zY3 = wd7Var.y();
            if (wd7Var.f()) {
                int i9 = this.j;
                if (i9 != -1 && !zY3) {
                    wd7.q(wd7Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i2 = i9 + 1;
                this.j = i2;
            } else if (zY3) {
                pb6.D(wd7Var, "array");
                throw null;
            }
        } else {
            int i10 = this.j;
            Object[] objArr = i10 % 2 != 0;
            if (objArr != true) {
                wd7Var.k(':');
            } else if (i10 != -1) {
                zY = wd7Var.y();
            }
            if (wd7Var.f()) {
                if (objArr != false) {
                    int i11 = this.j;
                    int i12 = wd7Var.y;
                    if (i11 == -1) {
                        if (zY) {
                            wd7.q(wd7Var, "Unexpected leading comma", i12, 4);
                            throw null;
                        }
                    } else if (!zY) {
                        wd7.q(wd7Var, "Expected comma after the key-value pair", i12, 4);
                        throw null;
                    }
                }
                i2 = this.j + 1;
                this.j = i2;
            } else if (zY) {
                pb6.D(wd7Var, "object");
                throw null;
            }
        }
        if (r68Var != r68.MAP) {
            ((int[]) qi2Var.A)[qi2Var.y] = i2;
        }
        return i2;
    }

    public final md3 k() {
        return new sw(this.g.a, this.i).x();
    }

    public final int n() {
        wd7 wd7Var = this.i;
        long jL = wd7Var.l();
        int i = (int) jL;
        if (jL == i) {
            return i;
        }
        wd7.q(wd7Var, "Failed to parse int for input '" + jL + '\'', 0, 6);
        throw null;
    }

    public final d61 p(pj6 pj6Var) {
        pj6Var.getClass();
        return z07.a(pj6Var) ? new jd3(this.i, this.g) : this;
    }

    public final Object q(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        qi2 qi2Var = (qi2) this.i.z;
        pj6Var.getClass();
        ek3Var.getClass();
        boolean z = this.h == r68.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) qi2Var.A;
            int i2 = qi2Var.y;
            if (iArr[i2] == -2) {
                ((Object[]) qi2Var.z)[i2] = to4.F;
            }
        }
        Object objD = d(ek3Var);
        if (z) {
            int[] iArr2 = (int[]) qi2Var.A;
            int i3 = qi2Var.y;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                qi2Var.y = i4;
                if (i4 == ((Object[]) qi2Var.z).length) {
                    qi2Var.X();
                }
            }
            Object[] objArr = (Object[]) qi2Var.z;
            int i5 = qi2Var.y;
            objArr[i5] = objD;
            ((int[]) qi2Var.A)[i5] = -2;
        }
        return objD;
    }

    public final String s() {
        return this.i.n();
    }

    public final long t() {
        return this.i.l();
    }

    public final boolean u() {
        boolean z;
        pd3 pd3Var = this.k;
        if (!(pd3Var != null ? pd3Var.b : false)) {
            wd7 wd7Var = this.i;
            int iW = wd7Var.w(wd7Var.x());
            String str = (String) wd7Var.C;
            int length = str.length() - iW;
            if (length >= 4 && iW != -1) {
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        if (length <= 4 || pb6.h(str.charAt(iW + 4)) != 0) {
                            wd7Var.y = iW + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i) == str.charAt(iW + i)) {
                        i++;
                        continue;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    public final byte x() {
        wd7 wd7Var = this.i;
        long jL = wd7Var.l();
        byte b = (byte) jL;
        if (jL == b) {
            return b;
        }
        wd7.q(wd7Var, "Failed to parse byte for input '" + jL + '\'', 0, 6);
        throw null;
    }

    public final short z() {
        wd7 wd7Var = this.i;
        long jL = wd7Var.l();
        short s = (short) jL;
        if (jL == s) {
            return s;
        }
        wd7.q(wd7Var, "Failed to parse short for input '" + jL + '\'', 0, 6);
        throw null;
    }
}
