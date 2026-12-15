package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sy2 extends u53 {
    public static final c82 q = new c82(21);
    public final qy2 p;

    public sy2(qy2 qy2Var) {
        this.p = qy2Var;
    }

    public static fe K(y05 y05Var, int i, int i2) {
        int iC0;
        String strConcat;
        int iA = y05Var.A();
        Charset charsetZ = Z(iA);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        y05Var.k(bArr, 0, i3);
        if (i2 == 2) {
            strConcat = "image/" + ml6.Q(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iC0 = 2;
        } else {
            iC0 = c0(bArr, 0);
            String strQ = ml6.Q(new String(bArr, 0, iC0, StandardCharsets.ISO_8859_1));
            strConcat = strQ.indexOf(47) == -1 ? "image/".concat(strQ) : strQ;
        }
        int i4 = bArr[iC0 + 1] & 255;
        int i5 = iC0 + 2;
        int iB0 = b0(bArr, i5, iA);
        String str = new String(bArr, i5, iB0 - i5, charsetZ);
        int iY = Y(iA) + iB0;
        return new fe(strConcat, str, i4, i3 <= iY ? sq7.b : Arrays.copyOfRange(bArr, iY, i3));
    }

    public static ze0 L(y05 y05Var, int i, int i2, boolean z, int i3, qy2 qy2Var) throws Throwable {
        int i4 = y05Var.b;
        int iC0 = c0(y05Var.a, i4);
        String str = new String(y05Var.a, i4, iC0 - i4, StandardCharsets.ISO_8859_1);
        y05Var.N(iC0 + 1);
        int iM = y05Var.m();
        int iM2 = y05Var.m();
        long jC = y05Var.C();
        if (jC == 4294967295L) {
            jC = -1;
        }
        long jC2 = y05Var.C();
        long j = jC2 == 4294967295L ? -1L : jC2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (y05Var.b < i5) {
            ty2 ty2VarO = O(i2, y05Var, z, i3, qy2Var);
            if (ty2VarO != null) {
                arrayList.add(ty2VarO);
            }
        }
        return new ze0(str, iM, iM2, jC, j, (ty2[]) arrayList.toArray(new ty2[0]));
    }

    public static af0 M(y05 y05Var, int i, int i2, boolean z, int i3, qy2 qy2Var) throws Throwable {
        int i4 = y05Var.b;
        int iC0 = c0(y05Var.a, i4);
        String str = new String(y05Var.a, i4, iC0 - i4, StandardCharsets.ISO_8859_1);
        y05Var.N(iC0 + 1);
        int iA = y05Var.A();
        boolean z2 = (iA & 2) != 0;
        boolean z3 = (iA & 1) != 0;
        int iA2 = y05Var.A();
        String[] strArr = new String[iA2];
        for (int i5 = 0; i5 < iA2; i5++) {
            int i6 = y05Var.b;
            int iC1 = c0(y05Var.a, i6);
            strArr[i5] = new String(y05Var.a, i6, iC1 - i6, StandardCharsets.ISO_8859_1);
            y05Var.N(iC1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (y05Var.b < i7) {
            ty2 ty2VarO = O(i2, y05Var, z, i3, qy2Var);
            if (ty2VarO != null) {
                arrayList.add(ty2VarO);
            }
        }
        return new af0(str, z2, z3, strArr, (ty2[]) arrayList.toArray(new ty2[0]));
    }

    public static om0 N(int i, y05 y05Var) {
        if (i < 4) {
            return null;
        }
        int iA = y05Var.A();
        Charset charsetZ = Z(iA);
        byte[] bArr = new byte[3];
        y05Var.k(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        y05Var.k(bArr2, 0, i2);
        int iB0 = b0(bArr2, 0, iA);
        String str2 = new String(bArr2, 0, iB0, charsetZ);
        int iY = Y(iA) + iB0;
        return new om0(str, str2, S(bArr2, iY, b0(bArr2, iY, iA), charsetZ));
    }

    /* JADX WARN: Code duplicated, block: B:143:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:151:0x01ca */
    /* JADX WARN: Code duplicated, block: B:152:0x01cc */
    /* JADX WARN: Code duplicated, block: B:165:0x01f9 */
    /* JADX WARN: Code duplicated, block: B:167:0x0201 */
    /* JADX WARN: Code duplicated, block: B:178:0x021c */
    /* JADX WARN: Code duplicated, block: B:180:0x0222 */
    /* JADX WARN: Code duplicated, block: B:185:0x022f */
    /* JADX WARN: Code duplicated, block: B:192:0x0251 */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0251, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [ty2] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v10, types: [y05] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [y05] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [y05] */
    /* JADX WARN: Type inference failed for: r23v0, types: [qy2] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static ty2 O(int i, y05 y05Var, boolean z, int i2, qy2 qy2Var) throws Throwable {
        int iE;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Throwable e;
        ?? r9;
        int i3;
        int i4;
        ?? r1;
        Throwable th;
        Throwable th2;
        ?? r2;
        ?? r12;
        ?? r10;
        ?? r11;
        y05 y05Var2;
        Object a00Var;
        int i5 = i;
        ?? A = y05Var.A();
        int iA = y05Var.A();
        int iA2 = y05Var.A();
        int iA3 = i5 >= 3 ? y05Var.A() : 0;
        if (i5 == 4) {
            iE = y05Var.E();
            if (!z) {
                iE = (((iE >> 24) & 255) << 21) | (iE & 255) | (((iE >> 8) & 255) << 7) | (((iE >> 16) & 255) << 14);
            }
        } else {
            iE = i5 == 3 ? y05Var.E() : y05Var.D();
        }
        int iD0 = iE;
        int iH = i5 >= 3 ? y05Var.H() : 0;
        if (A == 0 && iA == 0 && iA2 == 0 && iA3 == 0 && iD0 == 0 && iH == 0) {
            y05Var.N(y05Var.c);
            return null;
        }
        int i6 = y05Var.b + iD0;
        if (i6 > y05Var.c) {
            q40.I("Id3Decoder", "Frame size exceeds remaining tag data");
            y05Var.N(y05Var.c);
            return null;
        }
        if (qy2Var != 0) {
            boolean zA = qy2Var.a(i5, A, iA, iA2, iA3);
            i5 = i5;
            if (!zA) {
                y05Var.N(i6);
                return null;
            }
        }
        if (i5 == 3) {
            z2 = (iH & 128) != 0;
            z5 = (iH & 64) != 0;
            z6 = false;
            z4 = (iH & 32) != 0;
            z3 = z2;
        } else if (i5 == 4) {
            boolean z7 = (iH & 64) != 0;
            boolean z8 = (iH & 8) != 0;
            z5 = (iH & 4) != 0;
            z6 = (iH & 2) != 0;
            z3 = (iH & 1) != 0;
            boolean z9 = z8;
            z4 = z7;
            z2 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z5) {
            q40.I("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            y05Var.N(i6);
            return null;
        }
        if (z4) {
            iD0--;
            y05Var.O(1);
        }
        if (z3) {
            iD0 -= 4;
            y05Var.O(4);
        }
        if (z6) {
            iD0 = d0(iD0, y05Var);
        }
        try {
            try {
                if (A == 84 && iA == 88 && iA2 == 88 && (i5 == 2 || iA3 == 88)) {
                    a00Var = V(iD0, y05Var);
                    int i7 = iD0;
                    iD0 = iA;
                    iA = i7;
                    r11 = A;
                    i3 = iA2;
                    i4 = iA3;
                    A = y05Var;
                    th = null;
                } else if (A == 84) {
                    a00Var = T(iD0, y05Var, a0(i5, A, iA, iA2, iA3));
                    int i8 = iD0;
                    iD0 = iA;
                    iA = i8;
                    r11 = A;
                    i3 = iA2;
                    i4 = iA3;
                    A = y05Var;
                    th = null;
                } else if (A == 87 && iA == 88 && iA2 == 88 && (i5 == 2 || iA3 == 88)) {
                    a00Var = X(iD0, y05Var);
                    int i9 = iD0;
                    iD0 = iA;
                    iA = i9;
                    r11 = A;
                    i3 = iA2;
                    i4 = iA3;
                    A = y05Var;
                    th = null;
                } else if (A == 87) {
                    a00Var = W(iD0, y05Var, a0(i5, A, iA, iA2, iA3));
                    int i10 = iD0;
                    iD0 = iA;
                    iA = i10;
                    r11 = A;
                    i3 = iA2;
                    i4 = iA3;
                    A = y05Var;
                    th = null;
                } else if (A == 80 && iA == 82 && iA2 == 73 && iA3 == 86) {
                    a00Var = R(iD0, y05Var);
                    int i11 = iD0;
                    iD0 = iA;
                    iA = i11;
                    r11 = A;
                    i3 = iA2;
                    i4 = iA3;
                    A = y05Var;
                    th = null;
                } else {
                    th = null;
                    try {
                        if (A == 71 && iA == 69 && iA2 == 79 && (iA3 == 66 || i5 == 2)) {
                            a00Var = P(iD0, y05Var);
                            int i12 = iD0;
                            iD0 = iA;
                            iA = i12;
                            r11 = A;
                            i3 = iA2;
                            i4 = iA3;
                            A = y05Var;
                        } else if (i5 == 2) {
                            if (A == 80 && iA == 73 && iA2 == 67) {
                                a00Var = K(y05Var, iD0, i5);
                                int i13 = iD0;
                                iD0 = iA;
                                iA = i13;
                                r11 = A;
                                i3 = iA2;
                                i4 = iA3;
                                A = y05Var;
                            } else if (A != 67 && iA == 79 && iA2 == 77 && (iA3 == 77 || i5 == 2)) {
                                a00Var = N(iD0, y05Var);
                                int i14 = iD0;
                                iD0 = iA;
                                iA = i14;
                                r11 = A;
                                i3 = iA2;
                                i4 = iA3;
                                A = y05Var;
                            } else if (A != 67 && iA == 72 && iA2 == 65 && iA3 == 80) {
                                int i15 = iD0;
                                iD0 = iA;
                                iA = i15;
                                r11 = A;
                                i3 = iA2;
                                i4 = iA3;
                                try {
                                    a00Var = L(y05Var, iA, i5, z, i2, qy2Var);
                                    i5 = i;
                                    A = y05Var;
                                } catch (Exception e2) {
                                    e = e2;
                                    i5 = i;
                                    r1 = y05Var;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (OutOfMemoryError e3) {
                                    e = e3;
                                    i5 = i;
                                    r1 = y05Var;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    r2 = y05Var;
                                    r2.N(i6);
                                    throw th2;
                                }
                            } else {
                                int i16 = iD0;
                                iD0 = iA;
                                iA = i16;
                                r11 = A;
                                i3 = iA2;
                                i4 = iA3;
                                try {
                                    if (r11 != 67 && iD0 == 84 && i3 == 79 && i4 == 67) {
                                        i5 = i;
                                        y05 y05Var3 = y05Var;
                                        a00Var = M(y05Var3, iA, i5, z, i2, qy2Var);
                                        A = y05Var3;
                                    } else {
                                        i5 = i;
                                        y05Var2 = y05Var;
                                        if (r11 != 77 && iD0 == 76 && i3 == 76 && i4 == 84) {
                                            a00Var = Q(iA, y05Var2);
                                            A = y05Var2;
                                        } else {
                                            String strA0 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr = new byte[iA];
                                            y05Var2.k(bArr, 0, iA);
                                            a00Var = new a00(strA0, bArr);
                                            A = y05Var2;
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    r1 = A;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (OutOfMemoryError e5) {
                                    e = e5;
                                    r1 = A;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    r2 = A;
                                    r2.N(i6);
                                    throw th2;
                                }
                            }
                        } else if (A == 65 && iA == 80 && iA2 == 73 && iA3 == 67) {
                            a00Var = K(y05Var, iD0, i5);
                            int i17 = iD0;
                            iD0 = iA;
                            iA = i17;
                            r11 = A;
                            i3 = iA2;
                            i4 = iA3;
                            A = y05Var;
                        } else if (A != 67) {
                            if (A != 67) {
                                int i18 = iD0;
                                iD0 = iA;
                                iA = i18;
                                r11 = A;
                                i3 = iA2;
                                i4 = iA3;
                                try {
                                    if (r11 != 67) {
                                        i5 = i;
                                        y05Var2 = y05Var;
                                        if (r11 != 77) {
                                            String strA1 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr2 = new byte[iA];
                                            y05Var2.k(bArr2, 0, iA);
                                            a00Var = new a00(strA1, bArr2);
                                            A = y05Var2;
                                        } else {
                                            String strA2 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr3 = new byte[iA];
                                            y05Var2.k(bArr3, 0, iA);
                                            a00Var = new a00(strA2, bArr3);
                                            A = y05Var2;
                                        }
                                    } else {
                                        i5 = i;
                                        y05Var2 = y05Var;
                                        if (r11 != 77) {
                                            String strA3 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr4 = new byte[iA];
                                            y05Var2.k(bArr4, 0, iA);
                                            a00Var = new a00(strA3, bArr4);
                                            A = y05Var2;
                                        } else {
                                            String strA4 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr5 = new byte[iA];
                                            y05Var2.k(bArr5, 0, iA);
                                            a00Var = new a00(strA4, bArr5);
                                            A = y05Var2;
                                        }
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    r1 = A;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (OutOfMemoryError e7) {
                                    e = e7;
                                    r1 = A;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    r2 = A;
                                    r2.N(i6);
                                    throw th2;
                                }
                            } else {
                                int i19 = iD0;
                                iD0 = iA;
                                iA = i19;
                                r11 = A;
                                i3 = iA2;
                                i4 = iA3;
                                try {
                                    if (r11 != 67) {
                                        i5 = i;
                                        y05Var2 = y05Var;
                                        if (r11 != 77) {
                                            String strA5 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr6 = new byte[iA];
                                            y05Var2.k(bArr6, 0, iA);
                                            a00Var = new a00(strA5, bArr6);
                                            A = y05Var2;
                                        } else {
                                            String strA6 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr7 = new byte[iA];
                                            y05Var2.k(bArr7, 0, iA);
                                            a00Var = new a00(strA6, bArr7);
                                            A = y05Var2;
                                        }
                                    } else {
                                        i5 = i;
                                        y05Var2 = y05Var;
                                        if (r11 != 77) {
                                            String strA7 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr8 = new byte[iA];
                                            y05Var2.k(bArr8, 0, iA);
                                            a00Var = new a00(strA7, bArr8);
                                            A = y05Var2;
                                        } else {
                                            String strA8 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                            byte[] bArr9 = new byte[iA];
                                            y05Var2.k(bArr9, 0, iA);
                                            a00Var = new a00(strA8, bArr9);
                                            A = y05Var2;
                                        }
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    r1 = A;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (OutOfMemoryError e9) {
                                    e = e9;
                                    r1 = A;
                                    r9 = r11;
                                    r1.N(i6);
                                    r12 = th;
                                    r10 = r9;
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    r2 = A;
                                    r2.N(i6);
                                    throw th2;
                                }
                            }
                        } else if (A != 67) {
                            int i110 = iD0;
                            iD0 = iA;
                            iA = i110;
                            r11 = A;
                            i3 = iA2;
                            i4 = iA3;
                            try {
                                if (r11 != 67) {
                                    i5 = i;
                                    y05Var2 = y05Var;
                                    if (r11 != 77) {
                                        String strA9 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr10 = new byte[iA];
                                        y05Var2.k(bArr10, 0, iA);
                                        a00Var = new a00(strA9, bArr10);
                                        A = y05Var2;
                                    } else {
                                        String strA10 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr11 = new byte[iA];
                                        y05Var2.k(bArr11, 0, iA);
                                        a00Var = new a00(strA10, bArr11);
                                        A = y05Var2;
                                    }
                                } else {
                                    i5 = i;
                                    y05Var2 = y05Var;
                                    if (r11 != 77) {
                                        String strA11 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr12 = new byte[iA];
                                        y05Var2.k(bArr12, 0, iA);
                                        a00Var = new a00(strA11, bArr12);
                                        A = y05Var2;
                                    } else {
                                        String strA12 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr13 = new byte[iA];
                                        y05Var2.k(bArr13, 0, iA);
                                        a00Var = new a00(strA12, bArr13);
                                        A = y05Var2;
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                r1 = A;
                                r9 = r11;
                                r1.N(i6);
                                r12 = th;
                                r10 = r9;
                            } catch (OutOfMemoryError e11) {
                                e = e11;
                                r1 = A;
                                r9 = r11;
                                r1.N(i6);
                                r12 = th;
                                r10 = r9;
                            } catch (Throwable th7) {
                                th2 = th7;
                                r2 = A;
                                r2.N(i6);
                                throw th2;
                            }
                        } else {
                            int i111 = iD0;
                            iD0 = iA;
                            iA = i111;
                            r11 = A;
                            i3 = iA2;
                            i4 = iA3;
                            try {
                                if (r11 != 67) {
                                    i5 = i;
                                    y05Var2 = y05Var;
                                    if (r11 != 77) {
                                        String strA13 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr14 = new byte[iA];
                                        y05Var2.k(bArr14, 0, iA);
                                        a00Var = new a00(strA13, bArr14);
                                        A = y05Var2;
                                    } else {
                                        String strA14 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr15 = new byte[iA];
                                        y05Var2.k(bArr15, 0, iA);
                                        a00Var = new a00(strA14, bArr15);
                                        A = y05Var2;
                                    }
                                } else {
                                    i5 = i;
                                    y05Var2 = y05Var;
                                    if (r11 != 77) {
                                        String strA15 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr16 = new byte[iA];
                                        y05Var2.k(bArr16, 0, iA);
                                        a00Var = new a00(strA15, bArr16);
                                        A = y05Var2;
                                    } else {
                                        String strA16 = a0(i5, r11 == true ? 1 : 0, iD0, i3, i4);
                                        byte[] bArr17 = new byte[iA];
                                        y05Var2.k(bArr17, 0, iA);
                                        a00Var = new a00(strA16, bArr17);
                                        A = y05Var2;
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                r1 = A;
                                r9 = r11;
                                r1.N(i6);
                                r12 = th;
                                r10 = r9;
                            } catch (OutOfMemoryError e13) {
                                e = e13;
                                r1 = A;
                                r9 = r11;
                                r1.N(i6);
                                r12 = th;
                                r10 = r9;
                            } catch (Throwable th8) {
                                th2 = th8;
                                r2 = A;
                                r2.N(i6);
                                throw th2;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        int i20 = iD0;
                        iD0 = iA;
                        iA = i20;
                        r9 = A;
                        i3 = iA2;
                        i4 = iA3;
                        r1 = y05Var;
                        r1.N(i6);
                        r12 = th;
                        r10 = r9;
                        if (r12 == 0) {
                            q40.J("Id3Decoder", "Failed to decode frame: id=" + a0(i5, r10, iD0, i3, i4) + ", frameSize=" + iA, e);
                        }
                        return r12;
                    } catch (OutOfMemoryError e15) {
                        e = e15;
                        int i21 = iD0;
                        iD0 = iA;
                        iA = i21;
                        r9 = A;
                        i3 = iA2;
                        i4 = iA3;
                        r1 = y05Var;
                        r1.N(i6);
                        r12 = th;
                        r10 = r9;
                        if (r12 == 0) {
                            q40.J("Id3Decoder", "Failed to decode frame: id=" + a0(i5, r10, iD0, i3, i4) + ", frameSize=" + iA, e);
                        }
                        return r12;
                    }
                }
                A.N(i6);
                r12 = a00Var;
                e = th;
                r10 = r11;
            } catch (Throwable th9) {
                th2 = th9;
                r2 = y05Var;
            }
        } catch (Exception e16) {
            e = e16;
            int i22 = iD0;
            iD0 = iA;
            iA = i22;
            r9 = A;
            i3 = iA2;
            i4 = iA3;
            r1 = y05Var;
            th = null;
            r1.N(i6);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                q40.J("Id3Decoder", "Failed to decode frame: id=" + a0(i5, r10, iD0, i3, i4) + ", frameSize=" + iA, e);
            }
            return r12;
        } catch (OutOfMemoryError e17) {
            e = e17;
            int i23 = iD0;
            iD0 = iA;
            iA = i23;
            r9 = A;
            i3 = iA2;
            i4 = iA3;
            r1 = y05Var;
            th = null;
            r1.N(i6);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                q40.J("Id3Decoder", "Failed to decode frame: id=" + a0(i5, r10, iD0, i3, i4) + ", frameSize=" + iA, e);
            }
            return r12;
        }
        if (r12 == 0) {
            q40.J("Id3Decoder", "Failed to decode frame: id=" + a0(i5, r10, iD0, i3, i4) + ", frameSize=" + iA, e);
        }
        return r12;
    }

    public static im2 P(int i, y05 y05Var) {
        int iA = y05Var.A();
        Charset charsetZ = Z(iA);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        y05Var.k(bArr, 0, i2);
        int iC0 = c0(bArr, 0);
        String strP = je4.p(new String(bArr, 0, iC0, StandardCharsets.ISO_8859_1));
        int i3 = iC0 + 1;
        int iB0 = b0(bArr, i3, iA);
        String strS = S(bArr, i3, iB0, charsetZ);
        int iY = Y(iA) + iB0;
        int iB1 = b0(bArr, iY, iA);
        String strS2 = S(bArr, iY, iB1, charsetZ);
        int iY2 = Y(iA) + iB1;
        return new im2(strP, strS, strS2, i2 <= iY2 ? sq7.b : Arrays.copyOfRange(bArr, iY2, i2));
    }

    public static ue4 Q(int i, y05 y05Var) {
        int iH = y05Var.H();
        int iD = y05Var.D();
        int iD2 = y05Var.D();
        int iA = y05Var.A();
        int iA2 = y05Var.A();
        be0 be0Var = new be0();
        be0Var.o(y05Var);
        int i2 = ((i - 10) * 8) / (iA + iA2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = be0Var.i(iA);
            int i5 = be0Var.i(iA2);
            iArr[i3] = i4;
            iArr2[i3] = i5;
        }
        return new ue4(iH, iD, iD2, iArr, iArr2);
    }

    public static lb5 R(int i, y05 y05Var) {
        byte[] bArr = new byte[i];
        y05Var.k(bArr, 0, i);
        int iC0 = c0(bArr, 0);
        String str = new String(bArr, 0, iC0, StandardCharsets.ISO_8859_1);
        int i2 = iC0 + 1;
        return new lb5(str, i <= i2 ? sq7.b : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String S(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static a97 T(int i, y05 y05Var, String str) {
        if (i < 1) {
            return null;
        }
        int iA = y05Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        y05Var.k(bArr, 0, i2);
        return new a97(str, null, U(bArr, iA, 0));
    }

    public static g06 U(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return e33.o("");
        }
        b33 b33VarJ = e33.j();
        int iB0 = b0(bArr, i2, i);
        while (i2 < iB0) {
            b33VarJ.c(new String(bArr, i2, iB0 - i2, Z(i)));
            i2 = Y(i) + iB0;
            iB0 = b0(bArr, i2, i);
        }
        g06 g06VarG = b33VarJ.g();
        return g06VarG.isEmpty() ? e33.o("") : g06VarG;
    }

    public static a97 V(int i, y05 y05Var) {
        if (i < 1) {
            return null;
        }
        int iA = y05Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        y05Var.k(bArr, 0, i2);
        int iB0 = b0(bArr, 0, iA);
        return new a97("TXXX", new String(bArr, 0, iB0, Z(iA)), U(bArr, iA, Y(iA) + iB0));
    }

    public static fq7 W(int i, y05 y05Var, String str) {
        byte[] bArr = new byte[i];
        y05Var.k(bArr, 0, i);
        return new fq7(str, null, new String(bArr, 0, c0(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    public static fq7 X(int i, y05 y05Var) {
        if (i < 1) {
            return null;
        }
        int iA = y05Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        y05Var.k(bArr, 0, i2);
        int iB0 = b0(bArr, 0, iA);
        String str = new String(bArr, 0, iB0, Z(iA));
        int iY = Y(iA) + iB0;
        return new fq7("WXXX", str, S(bArr, iY, c0(bArr, iY), StandardCharsets.ISO_8859_1));
    }

    public static int Y(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset Z(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static String a0(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int b0(byte[] bArr, int i, int i2) {
        int iC0 = c0(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iC0;
        }
        while (iC0 < bArr.length - 1) {
            if ((iC0 - i) % 2 == 0 && bArr[iC0 + 1] == 0) {
                return iC0;
            }
            iC0 = c0(bArr, iC0 + 1);
        }
        return bArr.length;
    }

    public static int c0(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int d0(int i, y05 y05Var) {
        byte[] bArr = y05Var.a;
        int i2 = y05Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a */
    public static boolean e0(y05 y05Var, int i, int i2, boolean z) {
        int iD;
        long jD;
        int iH;
        int i3;
        int i4 = y05Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (y05Var.a() < i2) {
                    y05Var.N(i4);
                    return true;
                }
                if (i >= 3) {
                    iD = y05Var.m();
                    jD = y05Var.C();
                    iH = y05Var.H();
                } else {
                    iD = y05Var.D();
                    jD = y05Var.D();
                    iH = 0;
                }
                if (iD == 0 && jD == 0 && iH == 0) {
                    y05Var.N(i4);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jD) != 0) {
                        y05Var.N(i4);
                        return false;
                    }
                    jD = (((jD >> 24) & 255) << 21) | (jD & 255) | (((jD >> 8) & 255) << 7) | (((jD >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iH & 64) != 0 ? 1 : 0;
                    if ((iH & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iH & 32) != 0 ? 1 : 0;
                    if ((iH & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jD < i3) {
                    y05Var.N(i4);
                    return false;
                }
                if (y05Var.a() < jD) {
                    y05Var.N(i4);
                    return false;
                }
                y05Var.O((int) jD);
            } catch (Throwable th) {
                y05Var.N(i4);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c */
    /* JADX WARN: Code duplicated, block: B:34:0x009b */
    /* JADX WARN: Code duplicated, block: B:35:0x009c */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7 */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:59:0x00c7 */
    public final jd4 J(byte[] bArr, int i) {
        boolean z;
        ry2 ry2Var;
        int i2;
        int i3;
        int iD0;
        ty2 ty2VarO;
        ArrayList arrayList = new ArrayList();
        y05 y05Var = new y05(bArr, i);
        boolean z2 = false;
        if (y05Var.a() < 10) {
            q40.I("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iD = y05Var.D();
            if (iD == 4801587) {
                int iA = y05Var.A();
                y05Var.O(1);
                int iA2 = y05Var.A();
                int iZ = y05Var.z();
                if (iA != 2) {
                    if (iA == 3) {
                        if ((iA2 & 64) != 0) {
                            int iM = y05Var.m();
                            y05Var.O(iM);
                            iZ -= iM + 4;
                        }
                    } else if (iA == 4) {
                        if ((iA2 & 64) != 0) {
                            int iZ2 = y05Var.z();
                            y05Var.O(iZ2 - 4);
                            iZ -= iZ2;
                        }
                        if ((iA2 & 16) != 0) {
                            iZ -= 10;
                        }
                    } else {
                        bv0.t("Skipped ID3 tag with unsupported majorVersion=", iA, "Id3Decoder");
                    }
                    if (iA < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    ry2Var = new ry2(iA, iZ, z);
                } else if ((iA2 & 64) != 0) {
                    q40.I("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iA < 4 || (iA2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ry2Var = new ry2(iA, iZ, z);
                }
                if (ry2Var == null) {
                    return null;
                }
                i2 = ry2Var.a;
                int i4 = y05Var.b;
                i3 = i2 == 2 ? 6 : 10;
                iD0 = ry2Var.c;
                if (ry2Var.b) {
                    iD0 = d0(iD0, y05Var);
                }
                y05Var.M(i4 + iD0);
                if (!e0(y05Var, i2, i3, false)) {
                    if (i2 == 4 || !e0(y05Var, 4, i3, true)) {
                        bv0.t("Failed to validate ID3 tag with majorVersion=", i2, "Id3Decoder");
                        return null;
                    }
                    z2 = true;
                }
                while (y05Var.a() >= i3) {
                    ty2VarO = O(i2, y05Var, z2, i3, this.p);
                    if (ty2VarO != null) {
                        arrayList.add(ty2VarO);
                    }
                }
                return new jd4(arrayList);
            }
            q40.I("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iD))));
        }
        ry2Var = null;
        if (ry2Var == null) {
            return null;
        }
        i2 = ry2Var.a;
        int i5 = y05Var.b;
        if (i2 == 2) {
        }
        iD0 = ry2Var.c;
        if (ry2Var.b) {
            iD0 = d0(iD0, y05Var);
        }
        y05Var.M(i5 + iD0);
        if (!e0(y05Var, i2, i3, false)) {
            if (i2 == 4) {
            }
            bv0.t("Failed to validate ID3 tag with majorVersion=", i2, "Id3Decoder");
            return null;
        }
        while (y05Var.a() >= i3) {
            ty2VarO = O(i2, y05Var, z2, i3, this.p);
            if (ty2VarO != null) {
                arrayList.add(ty2VarO);
            }
        }
        return new jd4(arrayList);
    }

    public final jd4 m(od4 od4Var, ByteBuffer byteBuffer) {
        return J(byteBuffer.array(), byteBuffer.limit());
    }
}
