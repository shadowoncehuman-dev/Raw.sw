package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z53 implements ek3 {
    public static final z53 a = new z53();
    public static final bb5 b = new bb5("kotlin.time.Instant", ab5.z);

    public final void a(sr1 sr1Var, Object obj) {
        t53 t53Var = (t53) obj;
        t53Var.getClass();
        sr1Var.C(t53Var.toString());
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0467 */
    /* JADX WARN: Code duplicated, block: B:198:0x047d */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x047d, please report this as an issue */
    public final Object c(d61 d61Var) {
        int i;
        int i2;
        int i3;
        y53 y53VarA;
        int i4;
        int i5;
        char cCharAt;
        char cCharAt2;
        t53 t53Var = t53.z;
        String strS = d61Var.s();
        strS.getClass();
        if (strS.length() == 0) {
            y53VarA = new s58("An empty string is not a valid Instant", 1, strS);
        } else {
            char cCharAt3 = strS.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i6 = i;
            while (i6 < strS.length() && '0' <= (cCharAt2 = strS.charAt(i6)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strS.charAt(i6) - '0');
                i6++;
            }
            int i7 = i6 - i;
            if (i7 > 10) {
                y53VarA = ek8.A(strS, "Expected at most 10 digits for the year number, got " + i7 + " digits");
            } else if (i7 == 10 && t73.g(strS.charAt(i), 50) >= 0) {
                y53VarA = ek8.A(strS, "Expected at most 9 digits for the year number or year 1000000000, got " + i7 + " digits");
            } else if (i7 < 4) {
                y53VarA = ek8.A(strS, "The year number must be padded to 4 digits, got " + i7 + " digits");
            } else if (cCharAt3 == '+' && i7 == 4) {
                y53VarA = ek8.A(strS, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i7 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i8 = i6 + 16;
                if (strS.length() < i8) {
                    y53VarA = ek8.A(strS, "The input string is too short");
                } else {
                    s58 s58VarZ = ek8.z(strS, "'-'", i6, new ul(28));
                    if (s58VarZ == null && (s58VarZ = ek8.z(strS, "'-'", i6 + 3, new ul(29))) == null && (s58VarZ = ek8.z(strS, "'T' or 't'", i6 + 6, new w53(0))) == null && (s58VarZ = ek8.z(strS, "':'", i6 + 9, new w53(1))) == null && (s58VarZ = ek8.z(strS, "':'", i6 + 12, new w53(2))) == null) {
                        int[] iArr = ek8.z;
                        for (int i9 = 0; i9 < 10; i9++) {
                            y53VarA = ek8.z(strS, "an ASCII digit", i6 + iArr[i9], new w53(3));
                            if (y53VarA == null) {
                            }
                        }
                        int iB = ek8.B(i6 + 1, strS);
                        int iB2 = ek8.B(i6 + 4, strS);
                        int iB3 = ek8.B(i6 + 7, strS);
                        int iB4 = ek8.B(i6 + 10, strS);
                        int iB5 = ek8.B(i6 + 13, strS);
                        int i10 = i6 + 15;
                        if (strS.charAt(i10) == '.') {
                            i10 = i8;
                            int iCharAt2 = 0;
                            while (i10 < strS.length() && '0' <= (cCharAt = strS.charAt(i10)) && cCharAt < ':') {
                                iCharAt2 = (iCharAt2 * 10) + (strS.charAt(i10) - '0');
                                i10++;
                            }
                            int i11 = i10 - i8;
                            if (1 > i11 || i11 >= 10) {
                                y53VarA = ek8.A(strS, "1..9 digits are supported for the fraction of the second, got " + i11 + " digits");
                            } else {
                                i2 = iCharAt2 * ek8.y[9 - i11];
                            }
                        } else {
                            i2 = 0;
                        }
                        if (i10 >= strS.length()) {
                            y53VarA = ek8.A(strS, "The UTC offset at the end of the string is missing");
                        } else {
                            char cCharAt4 = strS.charAt(i10);
                            if (cCharAt4 == '+' || cCharAt4 == '-') {
                                int length = strS.length() - i10;
                                if (length > 9) {
                                    y53VarA = ek8.A(strS, "The UTC offset string \"" + ek8.M(16, strS.subSequence(i10, strS.length()).toString()) + "\" is too long");
                                } else if (length % 3 != 0) {
                                    y53VarA = ek8.A(strS, "Invalid UTC offset string \"" + strS.subSequence(i10, strS.length()).toString() + '\"');
                                } else {
                                    int[] iArr2 = ek8.A;
                                    for (int i12 = 0; i12 < 2 && (i5 = iArr2[i12] + i10) < strS.length(); i12++) {
                                        if (strS.charAt(i5) != ':') {
                                            StringBuilder sbL = d37.l("Expected ':' at index ", i5, ", got '");
                                            sbL.append(strS.charAt(i5));
                                            sbL.append('\'');
                                            y53VarA = ek8.A(strS, sbL.toString());
                                        }
                                    }
                                    int[] iArr3 = ek8.B;
                                    int i13 = 0;
                                    while (i13 < 6 && (i4 = iArr3[i13] + i10) < strS.length()) {
                                        char cCharAt5 = strS.charAt(i4);
                                        int[] iArr4 = iArr3;
                                        if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                            StringBuilder sbL2 = d37.l("Expected an ASCII digit at index ", i4, ", got '");
                                            sbL2.append(strS.charAt(i4));
                                            sbL2.append('\'');
                                            y53VarA = ek8.A(strS, sbL2.toString());
                                        } else {
                                            i13++;
                                            iArr3 = iArr4;
                                        }
                                    }
                                    int iB6 = ek8.B(i10 + 1, strS);
                                    int iB7 = length > 3 ? ek8.B(i10 + 4, strS) : 0;
                                    int iB8 = length > 6 ? ek8.B(i10 + 7, strS) : 0;
                                    if (iB7 > 59) {
                                        y53VarA = ek8.A(strS, "Expected offset-minute-of-hour in 0..59, got " + iB7);
                                    } else if (iB8 > 59) {
                                        y53VarA = ek8.A(strS, "Expected offset-second-of-minute in 0..59, got " + iB8);
                                    } else if (iB6 <= 17 || (iB6 == 18 && iB7 == 0 && iB8 == 0)) {
                                        i3 = ((iB7 * 60) + (iB6 * 3600) + iB8) * (cCharAt4 == '-' ? -1 : 1);
                                        if (1 <= iB || iB >= 13) {
                                            y53VarA = ek8.A(strS, "Expected a month number in 1..12, got " + iB);
                                        } else if (1 > iB2) {
                                            StringBuilder sbN = dr0.n(iB, "Expected a valid day-of-month for month ", iCharAt, " of year ", ", got ");
                                            sbN.append(iB2);
                                            y53VarA = ek8.A(strS, sbN.toString());
                                        } else {
                                            int i14 = iCharAt & 3;
                                            boolean z = i14 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0);
                                            if (iB2 > (iB != 2 ? (iB == 4 || iB == 6 || iB == 9 || iB == 11) ? 30 : 31 : z ? 29 : 28)) {
                                                StringBuilder sbN2 = dr0.n(iB, "Expected a valid day-of-month for month ", iCharAt, " of year ", ", got ");
                                                sbN2.append(iB2);
                                                y53VarA = ek8.A(strS, sbN2.toString());
                                            } else if (iB3 > 23) {
                                                y53VarA = ek8.A(strS, "Expected hour in 0..23, got " + iB3);
                                            } else if (iB4 > 59) {
                                                y53VarA = ek8.A(strS, "Expected minute-of-hour in 0..59, got " + iB4);
                                            } else if (iB5 > 59) {
                                                y53VarA = ek8.A(strS, "Expected second-of-minute in 0..59, got " + iB5);
                                            } else {
                                                long j = iCharAt;
                                                long j2 = 365 * j;
                                                long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iB * 367) - 362) / 12)) + ((long) (iB2 - 1));
                                                if (iB > 2) {
                                                    j3 = (i14 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                }
                                                y53VarA = new x53((((j3 - 719528) * 86400) + ((long) (((iB4 * 60) + (iB3 * 3600)) + iB5))) - ((long) i3), i2);
                                            }
                                        }
                                    } else {
                                        y53VarA = ek8.A(strS, "Expected an offset in -18:00..+18:00, got " + strS.subSequence(i10, strS.length()).toString());
                                    }
                                }
                            } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                int i15 = i10 + 1;
                                if (strS.length() == i15) {
                                    i3 = 0;
                                    if (1 <= iB) {
                                        y53VarA = ek8.A(strS, "Expected a month number in 1..12, got " + iB);
                                    } else {
                                        y53VarA = ek8.A(strS, "Expected a month number in 1..12, got " + iB);
                                    }
                                } else {
                                    y53VarA = ek8.A(strS, "Extra text after the instant at position " + i15);
                                }
                            } else {
                                y53VarA = ek8.A(strS, "Expected the UTC offset at position " + i10 + ", got '" + cCharAt4 + '\'');
                            }
                        }
                    } else {
                        y53VarA = s58VarZ;
                    }
                }
            } else {
                y53VarA = ek8.A(strS, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return y53VarA.toInstant();
    }

    public final pj6 d() {
        return b;
    }
}
