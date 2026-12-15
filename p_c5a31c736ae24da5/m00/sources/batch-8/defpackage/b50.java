package defpackage;

import android.util.Pair;
import io.sentry.a2;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b50 {
    public static final byte[] a;

    static {
        String str = sq7.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(y05 y05Var) {
        int i = y05Var.b;
        y05Var.O(4);
        if (y05Var.m() != 1751411826) {
            i += 4;
        }
        y05Var.N(i);
    }

    /* JADX WARN: Code duplicated, block: B:202:0x03f4 */
    /* JADX WARN: Code duplicated, block: B:273:0x0596 */
    /* JADX WARN: Code duplicated, block: B:285:0x05bd */
    /* JADX WARN: Code duplicated, block: B:291:0x05ca */
    /* JADX WARN: Code duplicated, block: B:365:0x06ce */
    /* JADX WARN: Code duplicated, block: B:38:0x009d */
    /* JADX WARN: Code duplicated, block: B:95:0x0176 */
    public static void b(y05 y05Var, int i, int i2, int i3, int i4, String str, boolean z, rm1 rm1Var, z40 z40Var, int i5) throws b15 {
        int iH;
        int i6;
        int i7;
        int iH2;
        int iM;
        int i8;
        int i9;
        int i10;
        rm1 rm1VarA;
        String str2;
        int i11;
        int i12;
        int i13;
        int iB;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zH;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z2;
        boolean zH2;
        int i26;
        int i27;
        String str3;
        y05 y05Var2 = y05Var;
        int iIntValue = i;
        int i28 = i3;
        int[] iArr = a51.e;
        int[] iArr2 = a51.c;
        y05Var2.N(i2 + 16);
        if (z) {
            iH = y05Var2.H();
            y05Var2.O(6);
        } else {
            y05Var2.O(8);
            iH = 0;
        }
        if (iH == 0 || iH == 1) {
            i6 = 2;
            i7 = 4;
            iH2 = y05Var2.H();
            y05Var2.O(6);
            int iB2 = y05Var2.B();
            y05Var2.N(y05Var2.b - 4);
            iM = y05Var2.m();
            if (iH == 1) {
                y05Var2.O(16);
            }
            i8 = iB2;
            i9 = -1;
        } else {
            if (iH != 2) {
                return;
            }
            y05Var2.O(16);
            i6 = 2;
            int iRound = (int) Math.round(Double.longBitsToDouble(y05Var2.u()));
            int iE = y05Var2.E();
            y05Var2.O(4);
            i7 = 4;
            int iE2 = y05Var2.E();
            int iE3 = y05Var2.E();
            boolean z3 = (iE3 & 1) != 0;
            boolean z4 = (iE3 & 2) != 0;
            if (z3) {
                if (iE2 == 32) {
                    i9 = 4;
                } else {
                    i9 = -1;
                }
            } else if (iE2 == 8) {
                i9 = 3;
            } else if (iE2 == 16) {
                i9 = z4 ? 268435456 : 2;
            } else if (iE2 == 24) {
                i9 = z4 ? 1342177280 : 21;
            } else if (iE2 == 32) {
                i9 = z4 ? 1610612736 : 22;
            } else {
                i9 = -1;
            }
            y05Var2.O(8);
            i8 = iRound;
            iH2 = iE;
            iM = 0;
        }
        if (iIntValue == 1767992678) {
            iH2 = -1;
            i8 = -1;
        } else {
            if (iIntValue != 1935764850) {
                i10 = iIntValue == 1935767394 ? 16000 : 8000;
            }
            i8 = i10;
            iH2 = 1;
        }
        int i29 = y05Var2.b;
        if (iIntValue == 1701733217) {
            Pair pairH = h(y05Var2, i2, i28);
            if (pairH != null) {
                iIntValue = ((Integer) pairH.first).intValue();
                rm1VarA = rm1Var == null ? null : rm1Var.a(((kd7) pairH.second).b);
                ((kd7[]) z40Var.c)[i5] = (kd7) pairH.second;
            } else {
                rm1VarA = rm1Var;
            }
            y05Var2.N(i29);
        } else {
            rm1VarA = rm1Var;
        }
        String str4 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else if (iIntValue == 1935767394) {
            str2 = "audio/amr-wb";
        } else if (iIntValue == 1936684916) {
            i9 = i6;
            str2 = "audio/raw";
        } else if (iIntValue == 1953984371) {
            str2 = "audio/raw";
            i9 = 268435456;
        } else if (iIntValue == 1819304813) {
            if (i9 == -1) {
                i9 = i6;
            }
            str2 = "audio/raw";
        } else if (iIntValue == 778924082 || iIntValue == 778924083) {
            str2 = "audio/mpeg";
        } else if (iIntValue == 1835557169) {
            str2 = "audio/mha1";
        } else if (iIntValue == 1835560241) {
            str2 = "audio/mhm1";
        } else if (iIntValue == 1634492771) {
            str2 = "audio/alac";
        } else if (iIntValue == 1634492791) {
            str2 = "audio/g711-alaw";
        } else if (iIntValue == 1970037111) {
            str2 = "audio/g711-mlaw";
        } else if (iIntValue == 1332770163) {
            str2 = "audio/opus";
        } else if (iIntValue == 1716281667) {
            str2 = "audio/flac";
        } else if (iIntValue == 1835823201) {
            str2 = "audio/true-hd";
        } else {
            str2 = iIntValue == 1767992678 ? "audio/iamf" : null;
        }
        x40 x40VarC = null;
        String strI = null;
        List listO = null;
        v40 v40Var = null;
        while (i29 - i2 < i28) {
            y05Var2.N(i29);
            int iM2 = y05Var2.m();
            int i30 = i9;
            ej2.e("childAtomSize must be positive", iM2 > 0);
            int iM3 = y05Var2.m();
            String str5 = strI;
            if (iM3 == 1835557187) {
                y05Var2.N(i29 + 8);
                y05Var2.O(1);
                int iA = y05Var2.A();
                y05Var2.O(1);
                String str6 = Objects.equals(str2, str4) ? String.format("mhm1.%02X", Integer.valueOf(iA)) : String.format("mha1.%02X", Integer.valueOf(iA));
                int iH3 = y05Var2.H();
                byte[] bArr = new byte[iH3];
                String str7 = str6;
                y05Var2.k(bArr, 0, iH3);
                strI = str7;
                listO = listO == null ? e33.o(bArr) : e33.r(bArr, (byte[]) listO.get(0));
            } else if (iM3 == 1835557200) {
                y05Var2.N(i29 + 8);
                int iA2 = y05Var2.A();
                if (iA2 > 0) {
                    byte[] bArr2 = new byte[iA2];
                    y05Var2.k(bArr2, 0, iA2);
                    listO = listO == null ? e33.o(bArr2) : e33.r((byte[]) listO.get(0), bArr2);
                }
                listO = listO;
                strI = str5;
            } else {
                if (iM3 == 1702061171 || (z && iM3 == 2002876005)) {
                    String str8 = str2;
                    listO = listO;
                    int i31 = iM2;
                    int i32 = i29;
                    int i33 = iH2;
                    str4 = str4;
                    iIntValue = iIntValue;
                    if (iM3 == 1702061171) {
                        i12 = i31;
                        i11 = i32;
                        i29 = i11;
                    } else {
                        i11 = y05Var2.b;
                        i29 = i32;
                        ej2.e(null, i11 >= i29);
                        while (true) {
                            i12 = i31;
                            if (i11 - i29 < i12) {
                                y05Var2.N(i11);
                                int iM4 = y05Var2.m();
                                ej2.e("childAtomSize must be positive", iM4 > 0);
                                if (y05Var2.m() != 1702061171) {
                                    i11 += iM4;
                                    i31 = i12;
                                }
                            } else {
                                i11 = -1;
                            }
                        }
                    }
                    if (i11 != -1) {
                        x40VarC = c(i11, y05Var2);
                        String str9 = (String) x40VarC.z;
                        byte[] bArr3 = (byte[]) x40VarC.A;
                        if (bArr3 == null) {
                            iM2 = i12;
                        } else if ("audio/vorbis".equals(str9)) {
                            y05 y05Var3 = new y05(bArr3);
                            y05Var3.O(1);
                            int i34 = 0;
                            while (y05Var3.a() > 0 && y05Var3.j() == 255) {
                                i34 += 255;
                                y05Var3.O(1);
                            }
                            int iA3 = y05Var3.A() + i34;
                            int i35 = 0;
                            while (true) {
                                if (y05Var3.a() > 0) {
                                    iM2 = i12;
                                    if (y05Var3.j() == 255) {
                                        i35 += 255;
                                        y05Var3.O(1);
                                        i12 = iM2;
                                    }
                                } else {
                                    iM2 = i12;
                                }
                            }
                            int iA4 = y05Var3.A() + i35;
                            byte[] bArr4 = new byte[iA3];
                            int i36 = y05Var3.b;
                            System.arraycopy(bArr3, i36, bArr4, 0, iA3);
                            int i37 = i36 + iA3 + iA4;
                            int length = bArr3.length - i37;
                            byte[] bArr5 = new byte[length];
                            System.arraycopy(bArr3, i37, bArr5, 0, length);
                            listO = e33.r(bArr4, bArr5);
                        } else {
                            iM2 = i12;
                            if ("audio/mp4a-latm".equals(str9)) {
                                u0 u0VarZ = q40.z(new be0(bArr3, bArr3.length), false);
                                i8 = u0VarZ.b;
                                iH2 = u0VarZ.c;
                                strI = u0VarZ.a;
                            } else {
                                iH2 = i33;
                                strI = str5;
                            }
                            listO = e33.o(bArr3);
                            str2 = str9;
                        }
                        str2 = str9;
                        iH2 = i33;
                        strI = str5;
                    } else {
                        iM2 = i12;
                        x40VarC = x40VarC;
                        iH2 = i33;
                        strI = str5;
                        str2 = str8;
                    }
                } else if (iM3 == 1651798644) {
                    y05Var2.N(i29 + 8);
                    y05Var2.O(i7);
                    v40Var = new v40(y05Var2.C(), y05Var2.C());
                    listO = listO;
                    strI = str5;
                    str2 = str2;
                } else {
                    String str10 = str2;
                    str4 = str4;
                    if (iM3 == 1684103987) {
                        y05Var2.N(i29 + 8);
                        String string = Integer.toString(i4);
                        be0 be0Var = new be0();
                        be0Var.o(y05Var2);
                        int i38 = iArr2[be0Var.i(i6)];
                        be0Var.t(8);
                        int i39 = iArr[be0Var.i(3)];
                        if (be0Var.i(1) != 0) {
                            i39++;
                        }
                        int i40 = a51.f[be0Var.i(5)] * 1000;
                        be0Var.c();
                        y05Var2.N(be0Var.f());
                        te2 te2Var = new te2();
                        te2Var.a = string;
                        te2Var.m = je4.p("audio/ac3");
                        te2Var.E = i39;
                        te2Var.F = i38;
                        te2Var.q = rm1VarA;
                        te2Var.d = str;
                        te2Var.h = i40;
                        te2Var.i = i40;
                        z40Var.d = new ue2(te2Var);
                        listO = listO;
                        iM2 = iM2;
                        i29 = i29;
                        i13 = iH2;
                        iIntValue = iIntValue;
                    } else if (iM3 == 1684366131) {
                        y05Var2.N(i29 + 8);
                        String string2 = Integer.toString(i4);
                        be0 be0Var2 = new be0();
                        be0Var2.o(y05Var2);
                        int i41 = be0Var2.i(13) * 1000;
                        be0Var2.t(3);
                        int i42 = iArr2[be0Var2.i(2)];
                        be0Var2.t(10);
                        int i43 = iArr[be0Var2.i(3)];
                        if (be0Var2.i(1) != 0) {
                            i43++;
                        }
                        int i44 = i43;
                        be0Var2.t(3);
                        int i45 = be0Var2.i(4);
                        be0Var2.t(1);
                        if (i45 > 0) {
                            be0Var2.t(6);
                            if (be0Var2.i(1) != 0) {
                                i44 += 2;
                            }
                            be0Var2.t(1);
                        }
                        int i46 = i44;
                        iM2 = iM2;
                        if (be0Var2.b() > 7) {
                            be0Var2.t(7);
                            if (be0Var2.i(1) != 0) {
                                str3 = "audio/eac3-joc";
                            } else {
                                str3 = "audio/eac3";
                            }
                        } else {
                            str3 = "audio/eac3";
                        }
                        be0Var2.c();
                        y05Var2.N(be0Var2.f());
                        te2 te2Var2 = new te2();
                        te2Var2.a = string2;
                        te2Var2.m = je4.p(str3);
                        te2Var2.E = i46;
                        te2Var2.F = i42;
                        te2Var2.q = rm1VarA;
                        te2Var2.d = str;
                        te2Var2.i = i41;
                        z40Var.d = new ue2(te2Var2);
                        iIntValue = iIntValue;
                        i13 = iH2;
                    } else {
                        listO = listO;
                        iM2 = iM2;
                        if (iM3 == 1684103988) {
                            y05Var2.N(i29 + 8);
                            String string3 = Integer.toString(i4);
                            be0 be0Var3 = new be0();
                            be0Var3.o(y05Var2);
                            int iB3 = be0Var3.b();
                            int i47 = be0Var3.i(3);
                            if (i47 > 1) {
                                throw b15.c("Unsupported AC-4 DSI version: " + i47);
                            }
                            int i48 = be0Var3.i(7);
                            int i49 = be0Var3.h() ? 48000 : 44100;
                            be0Var3.t(4);
                            int i50 = be0Var3.i(9);
                            if (i48 > 1) {
                                if (i47 == 0) {
                                    throw b15.c("Invalid AC-4 DSI version: " + i47);
                                }
                                if (be0Var3.h()) {
                                    be0Var3.t(16);
                                    if (be0Var3.h()) {
                                        be0Var3.t(128);
                                    }
                                }
                            }
                            if (i47 == 1) {
                                if (be0Var3.b() < 66) {
                                    throw b15.c("Invalid AC-4 DSI bitrate.");
                                }
                                be0Var3.t(66);
                                be0Var3.c();
                            }
                            z4 z4Var = new z4();
                            z4Var.a = true;
                            z4Var.b = -1;
                            z4Var.c = -1;
                            z4Var.d = true;
                            z4Var.e = 2;
                            z4Var.f = 1;
                            z4Var.g = 0;
                            int i51 = 0;
                            while (true) {
                                if (i51 < i50) {
                                    if (i47 == 0) {
                                        i17 = i8;
                                        zH = be0Var3.h();
                                        i22 = be0Var3.i(5);
                                        i23 = be0Var3.i(5);
                                        i24 = 0;
                                        i25 = 0;
                                        z2 = false;
                                    } else {
                                        int i52 = i50;
                                        int i53 = be0Var3.i(8);
                                        i17 = i8;
                                        int i54 = be0Var3.i(8);
                                        int i55 = i54 == 255 ? be0Var3.i(16) + i54 : i54;
                                        if (i53 > 2) {
                                            be0Var3.t(i55 * 8);
                                            i51++;
                                            i50 = i52;
                                            i8 = i17;
                                        } else {
                                            int iB4 = (iB3 - be0Var3.b()) / 8;
                                            int i56 = be0Var3.i(5);
                                            i25 = iB4;
                                            z2 = i56 == 31;
                                            zH = false;
                                            i23 = i53;
                                            i22 = i56;
                                            i24 = i55;
                                        }
                                    }
                                    z4Var.f = i23;
                                    i16 = iH2;
                                    if (zH || z2 || i22 != 6) {
                                        z4Var.g = be0Var3.i(3);
                                        if (be0Var3.h()) {
                                            be0Var3.t(5);
                                        }
                                        be0Var3.t(2);
                                        int i57 = 1;
                                        if (i47 == 1 && (i23 == 1 || i23 == 2)) {
                                            be0Var3.t(2);
                                        }
                                        be0Var3.t(5);
                                        be0Var3.t(10);
                                        if (i47 == 1) {
                                            if (i23 > 0) {
                                                z4Var.a = be0Var3.h();
                                            }
                                            if (z4Var.a) {
                                                if (i23 != 1) {
                                                    i26 = 2;
                                                    if (i23 == 2) {
                                                        i27 = be0Var3.i(5);
                                                        if (i27 >= 0 && i27 <= 15) {
                                                            z4Var.b = i27;
                                                        }
                                                        if (i27 >= 11 || i27 > 14) {
                                                            i26 = 2;
                                                        } else {
                                                            z4Var.d = be0Var3.h();
                                                            i26 = 2;
                                                            z4Var.e = be0Var3.i(2);
                                                        }
                                                    }
                                                } else {
                                                    i27 = be0Var3.i(5);
                                                    if (i27 >= 0) {
                                                        z4Var.b = i27;
                                                    }
                                                    if (i27 >= 11) {
                                                        i26 = 2;
                                                    } else {
                                                        i26 = 2;
                                                    }
                                                }
                                                be0Var3.t(24);
                                                i57 = 1;
                                            } else {
                                                i26 = 2;
                                            }
                                            if (i23 == i57 || i23 == i26) {
                                                if (be0Var3.h() && be0Var3.h()) {
                                                    be0Var3.t(i26);
                                                }
                                                if (be0Var3.h()) {
                                                    be0Var3.s();
                                                    int i58 = 8;
                                                    int i59 = be0Var3.i(8);
                                                    int i60 = 0;
                                                    while (i60 < i59) {
                                                        be0Var3.t(i58);
                                                        i60++;
                                                        i58 = 8;
                                                    }
                                                }
                                            }
                                        }
                                        if (!zH && !z2) {
                                            be0Var3.s();
                                            if (i22 == 0 || i22 == 1 || i22 == 2) {
                                                if (i23 == 0) {
                                                    for (int i61 = 0; i61 < 2; i61++) {
                                                        ua1.D(be0Var3, z4Var);
                                                    }
                                                } else {
                                                    for (int i62 = 0; i62 < 2; i62++) {
                                                        ua1.E(be0Var3, z4Var);
                                                    }
                                                }
                                            } else if (i22 == 3 || i22 == 4) {
                                                if (i23 == 0) {
                                                    for (int i63 = 0; i63 < 3; i63++) {
                                                        ua1.D(be0Var3, z4Var);
                                                    }
                                                } else {
                                                    for (int i64 = 0; i64 < 3; i64++) {
                                                        ua1.E(be0Var3, z4Var);
                                                    }
                                                }
                                            } else if (i22 != 5) {
                                                int i65 = be0Var3.i(7);
                                                for (int i66 = 0; i66 < i65; i66++) {
                                                    be0Var3.t(8);
                                                }
                                            } else if (i23 == 0) {
                                                ua1.D(be0Var3, z4Var);
                                            } else {
                                                int i67 = be0Var3.i(3);
                                                for (int i68 = 0; i68 < i67 + 2; i68++) {
                                                    ua1.E(be0Var3, z4Var);
                                                }
                                            }
                                        } else if (i23 == 0) {
                                            ua1.D(be0Var3, z4Var);
                                        } else {
                                            ua1.E(be0Var3, z4Var);
                                        }
                                        be0Var3.s();
                                        zH2 = be0Var3.h();
                                    } else {
                                        i23 = i23;
                                        zH2 = true;
                                    }
                                    if (zH2) {
                                        int i69 = be0Var3.i(7);
                                        for (int i70 = 0; i70 < i69; i70++) {
                                            be0Var3.t(15);
                                        }
                                    }
                                    if (i23 <= 0) {
                                        i18 = 8;
                                    } else {
                                        if (be0Var3.h()) {
                                            if (be0Var3.b() < 66) {
                                                throw b15.c("Can't parse bitrate DSI.");
                                            }
                                            be0Var3.t(66);
                                        }
                                        if (be0Var3.h()) {
                                            be0Var3.c();
                                            be0Var3.u(be0Var3.i(16));
                                            int i71 = be0Var3.i(5);
                                            for (int i72 = 0; i72 < i71; i72++) {
                                                be0Var3.t(3);
                                                be0Var3.t(8);
                                            }
                                            i18 = 8;
                                        } else {
                                            i18 = 8;
                                        }
                                    }
                                    be0Var3.c();
                                    if (i47 == 1) {
                                        int iB5 = ((iB3 - be0Var3.b()) / 8) - i25;
                                        if (i24 < iB5) {
                                            throw b15.c("pres_bytes is smaller than presentation bytes read.");
                                        }
                                        be0Var3.u(i24 - iB5);
                                    }
                                    if (z4Var.a && z4Var.b == -1) {
                                        throw b15.c("Can't determine channel mode of presentation " + i51);
                                    }
                                } else {
                                    iIntValue = iIntValue;
                                    i16 = iH2;
                                    i17 = i8;
                                    i18 = 8;
                                }
                                if (z4Var.a) {
                                    int i73 = z4Var.b;
                                    boolean z5 = z4Var.d;
                                    int i74 = z4Var.e;
                                    switch (i73) {
                                        case 0:
                                            i20 = 11;
                                            i21 = 1;
                                            break;
                                        case 1:
                                            i20 = 11;
                                            i21 = 2;
                                            break;
                                        case 2:
                                            i20 = 11;
                                            i21 = 3;
                                            break;
                                        case 3:
                                            i20 = 11;
                                            i21 = 5;
                                            break;
                                        case 4:
                                            i20 = 11;
                                            i21 = 6;
                                            break;
                                        case 5:
                                        case 7:
                                        case 9:
                                            i20 = 11;
                                            i21 = 7;
                                            break;
                                        case 6:
                                        case 8:
                                        case 10:
                                            i21 = i18;
                                            i20 = 11;
                                            break;
                                        case 11:
                                            i20 = 11;
                                            i21 = 11;
                                            break;
                                        case 12:
                                            i21 = 12;
                                            i20 = 11;
                                            break;
                                        case 13:
                                            i20 = 11;
                                            i21 = 13;
                                            break;
                                        case 14:
                                            i20 = 11;
                                            i21 = 14;
                                            break;
                                        case 15:
                                            i20 = 11;
                                            i21 = 24;
                                            break;
                                        default:
                                            i20 = 11;
                                            i21 = -1;
                                            break;
                                    }
                                    if (i73 == i20 || i73 == 12 || i73 == 13 || i73 == 14) {
                                        if (!z5) {
                                            i21 -= 2;
                                        }
                                        if (i74 == 0) {
                                            i21 -= 4;
                                        } else if (i74 == 1) {
                                            i21 -= 2;
                                        }
                                    }
                                    i19 = i21;
                                } else {
                                    int i75 = z4Var.c;
                                    int i76 = z4Var.g;
                                    if (i75 > 0) {
                                        i19 = i75 + 1;
                                        if (i76 == 4 && i19 == 17) {
                                            i19 = 21;
                                        }
                                    } else if (i76 == 0) {
                                        i19 = 2;
                                    } else if (i76 == 1) {
                                        i19 = 6;
                                    } else if (i76 == 2) {
                                        i19 = i18;
                                    } else if (i76 == 3) {
                                        i19 = 10;
                                    } else if (i76 != 4) {
                                        q40.I("Ac4Util", "AC-4 level " + z4Var.g + " has not been defined.");
                                        i19 = 2;
                                    } else {
                                        i19 = 12;
                                    }
                                }
                                if (i19 <= 0) {
                                    throw b15.c("Cannot determine channel count of presentation.");
                                }
                                Object[] objArr = {Integer.valueOf(i48), Integer.valueOf(z4Var.f), Integer.valueOf(z4Var.g)};
                                String str11 = sq7.a;
                                String str12 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                te2 te2Var3 = new te2();
                                te2Var3.a = string3;
                                te2Var3.m = je4.p("audio/ac4");
                                te2Var3.E = i19;
                                te2Var3.F = i49;
                                te2Var3.q = rm1VarA;
                                te2Var3.d = str;
                                te2Var3.j = str12;
                                z40Var.d = new ue2(te2Var3);
                                i8 = i17;
                                i13 = i16;
                                iIntValue = iIntValue;
                            }
                        } else {
                            int i77 = iIntValue;
                            i29 = i29;
                            int i78 = iH2;
                            int i79 = i8;
                            if (iM3 == 1684892784) {
                                if (iM <= 0) {
                                    throw b15.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + iM);
                                }
                                i8 = iM;
                                iH2 = 2;
                            } else if (iM3 == 1684305011 || iM3 == 1969517683) {
                                iIntValue = i77;
                                te2 te2Var4 = new te2();
                                te2Var4.a = Integer.toString(i4);
                                te2Var4.m = je4.p(str10);
                                i13 = i78;
                                te2Var4.E = i13;
                                i8 = i79;
                                te2Var4.F = i8;
                                te2Var4.q = rm1VarA;
                                te2Var4.d = str;
                                z40Var.d = new ue2(te2Var4);
                            } else if (iM3 == 1682927731) {
                                int i80 = iM2 - 8;
                                byte[] bArr6 = a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length + i80);
                                y05Var2.N(i29 + 8);
                                y05Var2.k(bArrCopyOf, bArr6.length, i80);
                                listO = ej2.d(bArrCopyOf);
                                i8 = i79;
                                iH2 = i78;
                            } else {
                                if (iM3 == 1684425825) {
                                    byte[] bArr7 = new byte[iM2 - 8];
                                    bArr7[0] = 102;
                                    bArr7[1] = 76;
                                    bArr7[2] = 97;
                                    bArr7[3] = 67;
                                    y05Var2.N(i29 + 12);
                                    y05Var2.k(bArr7, 4, iM2 - 12);
                                    listO = e33.o(bArr7);
                                    strI = str5;
                                } else if (iM3 == 1634492771) {
                                    int i81 = iM2 - 12;
                                    byte[] bArr8 = new byte[i81];
                                    y05Var2.N(i29 + 12);
                                    y05Var2.k(bArr8, 0, i81);
                                    byte[] bArr9 = mk0.a;
                                    y05 y05Var4 = new y05(bArr8);
                                    y05Var4.N(5);
                                    int iA5 = y05Var4.A();
                                    y05Var4.N(9);
                                    int iA6 = y05Var4.A();
                                    y05Var4.N(20);
                                    int[] iArr3 = {y05Var4.E(), iA6, iA5};
                                    int i82 = iArr3[0];
                                    int i83 = iArr3[1];
                                    int i84 = iArr3[2];
                                    String str13 = sq7.a;
                                    int iB6 = sq7.B(i84, ByteOrder.LITTLE_ENDIAN);
                                    listO = e33.o(bArr8);
                                    i30 = iB6;
                                    i8 = i82;
                                    iH2 = i83;
                                    strI = str5;
                                    str2 = str10;
                                    i29 = i29;
                                    iIntValue = i77;
                                    x40VarC = x40VarC;
                                } else if (iM3 == 1767990114) {
                                    y05Var2.N(i29 + 9);
                                    int iF = y05Var2.F();
                                    byte[] bArr10 = new byte[iF];
                                    y05Var2.k(bArr10, 0, iF);
                                    byte[] bArr11 = mk0.a;
                                    y05 y05Var5 = new y05(bArr10);
                                    String str14 = null;
                                    String strY = null;
                                    while (y05Var5.a() > 0 && (str14 == null || strY == null)) {
                                        int iA7 = y05Var5.A();
                                        int i85 = iA7 >> 3;
                                        boolean z6 = (iA7 & 2) != 0;
                                        boolean z7 = (iA7 & 1) != 0;
                                        int iF2 = y05Var5.F();
                                        if (i85 > 4 && i85 < 24 && z6) {
                                            do {
                                            } while ((y05Var5.A() & 128) != 0);
                                            for (i15 = 128; (y05Var5.A() & i15) != 0; i15 = 128) {
                                            }
                                        }
                                        if (z7) {
                                            y05Var5.O(y05Var5.F());
                                        }
                                        int i86 = y05Var5.b + iF2;
                                        if (i85 == 31) {
                                            y05Var5.O(4);
                                            Object[] objArr2 = {Integer.valueOf(y05Var5.A()), Integer.valueOf(y05Var5.A())};
                                            String str15 = sq7.a;
                                            str14 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                        } else {
                                            if (i85 == 0) {
                                                while ((y05Var5.A() & 128) != 0) {
                                                }
                                                strY = y05Var5.y(4, StandardCharsets.UTF_8);
                                                if (strY.equals("mp4a")) {
                                                    while ((y05Var5.A() & 128) != 0) {
                                                    }
                                                    y05Var5.O(2);
                                                    be0 be0Var4 = new be0();
                                                    be0Var4.o(y05Var5);
                                                    int i87 = be0Var4.i(5);
                                                    if (i87 == 31) {
                                                        i87 = be0Var4.i(6) + 32;
                                                    }
                                                    strY = strY + ".40." + i87;
                                                }
                                            }
                                            y05Var5.N(i86);
                                        }
                                        y05Var5.N(i86);
                                    }
                                    strI = (str14 == null || strY == null) ? null : bv0.i(str14, ".", strY);
                                    listO = e33.o(bArr10);
                                } else if (iM3 == 1885564227) {
                                    y05Var2.N(i29 + 12);
                                    ByteOrder byteOrder = (y05Var2.A() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                    int iA8 = y05Var2.A();
                                    iIntValue = i77;
                                    if (iIntValue == 1768973165) {
                                        iB = sq7.B(iA8, byteOrder);
                                        i14 = -1;
                                    } else {
                                        iB = (iIntValue == 1718641517 && iA8 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : i30;
                                        i14 = -1;
                                    }
                                    x40VarC = x40VarC;
                                    i30 = iB;
                                    strI = str5;
                                    str2 = iB != i14 ? "audio/raw" : str10;
                                    i29 = i29;
                                    i8 = i79;
                                    iH2 = i78;
                                } else {
                                    iIntValue = i77;
                                    i8 = i79;
                                    i13 = i78;
                                }
                                str2 = str10;
                                i29 = i29;
                                i8 = i79;
                                iH2 = i78;
                                iIntValue = i77;
                            }
                        }
                    }
                    x40VarC = x40VarC;
                    iH2 = i13;
                    strI = str5;
                    str2 = str10;
                    i29 = i29;
                }
                i29 += iM2;
                i7 = 4;
                i6 = 2;
                y05Var2 = y05Var;
                i28 = i3;
                iIntValue = iIntValue;
                x40VarC = x40VarC;
                i9 = i30;
                str4 = str4;
                listO = listO;
            }
            x40VarC = x40VarC;
            iIntValue = iIntValue;
            i29 += iM2;
            i7 = 4;
            i6 = 2;
            y05Var2 = y05Var;
            i28 = i3;
            iIntValue = iIntValue;
            x40VarC = x40VarC;
            i9 = i30;
            str4 = str4;
            listO = listO;
        }
        String str16 = strI;
        String str17 = str2;
        List list = listO;
        int i88 = iH2;
        int i89 = i9;
        if (((ue2) z40Var.d) != null || str17 == null) {
            return;
        }
        te2 te2Var5 = new te2();
        te2Var5.a = Integer.toString(i4);
        te2Var5.m = je4.p(str17);
        te2Var5.j = str16;
        te2Var5.E = i88;
        te2Var5.F = i8;
        te2Var5.G = i89;
        te2Var5.p = list;
        te2Var5.q = rm1VarA;
        te2Var5.d = str;
        if (x40VarC != null) {
            x40 x40Var = x40VarC;
            te2Var5.h = ml6.K(x40Var.x);
            te2Var5.i = ml6.K(x40Var.y);
        } else {
            v40 v40Var2 = v40Var;
            if (v40Var2 != null) {
                te2Var5.h = ml6.K(v40Var2.a);
                te2Var5.i = ml6.K(v40Var2.b);
            }
        }
        z40Var.d = new ue2(te2Var5);
    }

    public static x40 c(int i, y05 y05Var) {
        y05Var.N(i + 12);
        y05Var.O(1);
        d(y05Var);
        y05Var.O(2);
        int iA = y05Var.A();
        if ((iA & 128) != 0) {
            y05Var.O(2);
        }
        if ((iA & 64) != 0) {
            y05Var.O(y05Var.A());
        }
        if ((iA & 32) != 0) {
            y05Var.O(2);
        }
        y05Var.O(1);
        d(y05Var);
        String strF = je4.f(y05Var.A());
        if ("audio/mpeg".equals(strF) || "audio/vnd.dts".equals(strF) || "audio/vnd.dts.hd".equals(strF)) {
            return new x40(strF, null, -1L, -1L);
        }
        y05Var.O(4);
        long jC = y05Var.C();
        long jC2 = y05Var.C();
        y05Var.O(1);
        int iD = d(y05Var);
        long j = jC2;
        byte[] bArr = new byte[iD];
        y05Var.k(bArr, 0, iD);
        if (j <= 0) {
            j = -1;
        }
        return new x40(strF, bArr, j, jC > 0 ? jC : -1L);
    }

    public static int d(y05 y05Var) {
        int iA = y05Var.A();
        int i = iA & 127;
        while ((iA & 128) == 128) {
            iA = y05Var.A();
            i = (i << 7) | (iA & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static jd4 f(ug4 ug4Var) {
        w34 w34Var;
        vg4 vg4VarY = ug4Var.y(1751411826);
        vg4 vg4VarY2 = ug4Var.y(1801812339);
        vg4 vg4VarY3 = ug4Var.y(1768715124);
        if (vg4VarY != null && vg4VarY2 != null && vg4VarY3 != null) {
            y05 y05Var = vg4VarY.z;
            y05Var.N(16);
            if (y05Var.m() == 1835299937) {
                y05 y05Var2 = vg4VarY2.z;
                y05Var2.N(12);
                int iM = y05Var2.m();
                String[] strArr = new String[iM];
                for (int i = 0; i < iM; i++) {
                    int iM2 = y05Var2.m();
                    y05Var2.O(4);
                    strArr[i] = y05Var2.y(iM2 - 8, StandardCharsets.UTF_8);
                }
                y05 y05Var3 = vg4VarY3.z;
                y05Var3.N(8);
                ArrayList arrayList = new ArrayList();
                while (y05Var3.a() > 8) {
                    int i2 = y05Var3.b;
                    int iM3 = y05Var3.m();
                    int iM4 = y05Var3.m() - 1;
                    if (iM4 < 0 || iM4 >= iM) {
                        bv0.t("Skipped metadata with unknown key index: ", iM4, "BoxParsers");
                    } else {
                        String str = strArr[iM4];
                        int i3 = i2 + iM3;
                        while (true) {
                            int i4 = y05Var3.b;
                            if (i4 >= i3) {
                                w34Var = null;
                                break;
                            }
                            int iM5 = y05Var3.m();
                            if (y05Var3.m() == 1684108385) {
                                int iM6 = y05Var3.m();
                                int iM7 = y05Var3.m();
                                int i5 = iM5 - 16;
                                byte[] bArr = new byte[i5];
                                y05Var3.k(bArr, 0, i5);
                                w34Var = new w34(str, bArr, iM7, iM6);
                                break;
                            }
                            y05Var3.N(i4 + iM5);
                        }
                        if (w34Var != null) {
                            arrayList.add(w34Var);
                        }
                    }
                    y05Var3.N(i2 + iM3);
                }
                if (!arrayList.isEmpty()) {
                    return new jd4(arrayList);
                }
            }
        }
        return null;
    }

    public static ah4 g(y05 y05Var) {
        long jU;
        long jU2;
        y05Var.N(8);
        if (e(y05Var.m()) == 0) {
            jU = y05Var.C();
            jU2 = y05Var.C();
        } else {
            jU = y05Var.u();
            jU2 = y05Var.u();
        }
        return new ah4(jU, jU2, y05Var.C());
    }

    public static Pair h(y05 y05Var, int i, int i2) {
        kd7 kd7Var;
        Pair pairCreate;
        int i3;
        int i4;
        int i5 = y05Var.b;
        while (i5 - i < i2) {
            y05Var.N(i5);
            int iM = y05Var.m();
            ej2.e("childAtomSize must be positive", iM > 0);
            if (y05Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer numValueOf = null;
                String strY = null;
                while (i6 - i5 < iM) {
                    y05Var.N(i6);
                    int iM2 = y05Var.m();
                    int iM3 = y05Var.m();
                    if (iM3 == 1718775137) {
                        numValueOf = Integer.valueOf(y05Var.m());
                    } else if (iM3 == 1935894637) {
                        y05Var.O(4);
                        strY = y05Var.y(4, StandardCharsets.UTF_8);
                    } else if (iM3 == 1935894633) {
                        i8 = i6;
                        i7 = iM2;
                    }
                    i6 += iM2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strY) || "cbc1".equals(strY) || "cens".equals(strY) || "cbcs".equals(strY)) {
                    ej2.e("frma atom is mandatory", numValueOf != null);
                    ej2.e("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            kd7Var = null;
                            break;
                        }
                        y05Var.N(i9);
                        int iM4 = y05Var.m();
                        if (y05Var.m() == 1952804451) {
                            int iE = e(y05Var.m());
                            y05Var.O(1);
                            if (iE == 0) {
                                y05Var.O(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iA = y05Var.A();
                                i3 = iA & 15;
                                i4 = (iA & 240) >> 4;
                            }
                            boolean z = y05Var.A() == 1;
                            int iA2 = y05Var.A();
                            byte[] bArr2 = new byte[16];
                            y05Var.k(bArr2, 0, 16);
                            if (z && iA2 == 0) {
                                int iA3 = y05Var.A();
                                byte[] bArr3 = new byte[iA3];
                                y05Var.k(bArr3, 0, iA3);
                                bArr = bArr3;
                            }
                            kd7Var = new kd7(z, strY, iA2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i9 += iM4;
                    }
                    ej2.e("tenc atom is mandatory", kd7Var != null);
                    String str = sq7.a;
                    pairCreate = Pair.create(numValueOf, kd7Var);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iM;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02cb */
    /* JADX WARN: Code duplicated, block: B:371:0x07f5 */
    /* JADX WARN: Code duplicated, block: B:373:0x0815 */
    /* JADX WARN: Code duplicated, block: B:375:0x081b */
    /* JADX WARN: Code duplicated, block: B:376:0x082a */
    /* JADX WARN: Code duplicated, block: B:381:0x084c */
    /* JADX WARN: Code duplicated, block: B:383:0x085a */
    /* JADX WARN: Code duplicated, block: B:384:0x0869 */
    /* JADX WARN: Code duplicated, block: B:386:0x086f */
    /* JADX WARN: Code duplicated, block: B:387:0x087e */
    /* JADX WARN: Code duplicated, block: B:389:0x0884 */
    /* JADX WARN: Code duplicated, block: B:390:0x0894 */
    /* JADX WARN: Code duplicated, block: B:392:0x089d */
    /* JADX WARN: Code duplicated, block: B:394:0x08aa */
    /* JADX WARN: Code duplicated, block: B:398:0x08d0 */
    /* JADX WARN: Code duplicated, block: B:399:0x08d5 */
    /* JADX WARN: Code duplicated, block: B:402:0x08df */
    /* JADX WARN: Code duplicated, block: B:405:0x08e9 */
    /* JADX WARN: Code duplicated, block: B:406:0x08ec */
    /* JADX WARN: Code duplicated, block: B:408:0x08f3 */
    /* JADX WARN: Code duplicated, block: B:413:0x08ff */
    /* JADX WARN: Code duplicated, block: B:416:0x090c */
    /* JADX WARN: Code duplicated, block: B:420:0x0914 */
    /* JADX WARN: Code duplicated, block: B:423:0x091c */
    /* JADX WARN: Code duplicated, block: B:426:0x0923 */
    /* JADX WARN: Code duplicated, block: B:428:0x0934 */
    /* JADX WARN: Code duplicated, block: B:432:0x093c */
    /* JADX WARN: Code duplicated, block: B:435:0x0948 */
    /* JADX WARN: Code duplicated, block: B:436:0x094b */
    /* JADX WARN: Code duplicated, block: B:438:0x095a */
    /* JADX WARN: Code duplicated, block: B:601:0x08ad */
    /* JADX WARN: Instruction removed from duplicated block: B:371:0x07f5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static z40 i(y05 y05Var, kb kbVar, String str, rm1 rm1Var, boolean z) throws b15 {
        int i;
        rm1 rm1Var2;
        String str2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        char c;
        String str3;
        int i5;
        int i6;
        int i7;
        byte[] bArr;
        byte[] bArrCopyOfRange;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean zH;
        int i12;
        int i13;
        int i14;
        int i15;
        char c2;
        int i16;
        boolean zH2;
        int i17;
        int i18;
        boolean z3;
        int i19;
        int iG;
        sl0 sl0Var;
        int i20;
        int i21;
        sl0 sl0Var2;
        int i22;
        int i23;
        r21 r21Var;
        rm1 rm1VarA;
        int i24;
        String str4;
        g06 g06VarO;
        long j;
        y05 y05Var2 = y05Var;
        kb kbVar2 = kbVar;
        String str5 = str;
        int i25 = kbVar2.a;
        y05Var2.N(12);
        int iM = y05Var2.m();
        z40 z40Var = new z40();
        z40Var.c = new kd7[iM];
        boolean z4 = false;
        z40Var.b = 0;
        int i26 = 0;
        while (i26 < iM) {
            int i27 = y05Var2.b;
            int iM2 = y05Var2.m();
            String str6 = "childAtomSize must be positive";
            ej2.e("childAtomSize must be positive", iM2 > 0 ? true : z4);
            int iM3 = y05Var2.m();
            byte b = 3;
            int i28 = 8;
            byte[] bArr2 = null;
            if (iM3 == 1635148593 || iM3 == 1635148595 || iM3 == 1701733238 || iM3 == 1831958048 || iM3 == 1836070006 || iM3 == 1752589105 || iM3 == 1751479857 || iM3 == 1932670515 || iM3 == 1211250227 || iM3 == 1748121139 || iM3 == 1987063864 || iM3 == 1987063865 || iM3 == 1635135537 || iM3 == 1685479798 || iM3 == 1685479729 || iM3 == 1685481573 || iM3 == 1685481521 || iM3 == 1634760241) {
                int i29 = kbVar2.c;
                y05Var2.N(i27 + 16);
                y05Var2.O(16);
                int iH = y05Var2.H();
                int iH2 = y05Var2.H();
                y05Var2.O(50);
                int i30 = y05Var2.b;
                i = i26;
                if (iM3 == 1701733238) {
                    Pair pairH = h(y05Var2, i27, iM2);
                    if (pairH != null) {
                        iM3 = ((Integer) pairH.first).intValue();
                        rm1VarA = rm1Var == null ? null : rm1Var.a(((kd7) pairH.second).b);
                        ((kd7[]) z40Var.c)[i] = (kd7) pairH.second;
                    } else {
                        i27 = i27;
                        rm1VarA = rm1Var;
                    }
                    y05Var2.N(i30);
                    rm1Var2 = rm1VarA;
                } else {
                    i27 = i27;
                    rm1Var2 = rm1Var;
                }
                if (iM3 == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    str2 = iM3 == 1211250227 ? "video/3gpp" : null;
                }
                rm1 rm1Var3 = rm1Var2;
                i2 = i25;
                i3 = iM;
                int i31 = 8;
                int i32 = 8;
                List listO = null;
                fk6 fk6Var = null;
                ByteBuffer byteBuffer = null;
                String string = null;
                byte[] bArr3 = null;
                no2 no2VarB0 = null;
                v40 v40Var = null;
                x40 x40Var = null;
                String str7 = str2;
                float fE = 1.0f;
                int i33 = -1;
                int i34 = -1;
                int iF = -1;
                boolean z5 = false;
                int i35 = -1;
                int i36 = -1;
                int i37 = -1;
                int i38 = -1;
                int i39 = i30;
                int iG2 = -1;
                while (i39 - i27 < iM2) {
                    y05Var2.N(i39);
                    int i40 = y05Var2.b;
                    int i41 = i39;
                    int iM4 = y05Var2.m();
                    if (iM4 == 0 && y05Var2.b - i27 == iM2) {
                        break;
                    }
                    ej2.e(str6, iM4 > 0);
                    int iM5 = y05Var2.m();
                    int i42 = iM2;
                    if (iM5 == 1635148611) {
                        ej2.e(bArr2, str7 == null);
                        y05Var2.N(i40 + 8);
                        ru ruVarA = ru.a(y05Var2);
                        listO = ruVarA.a;
                        z40Var.a = ruVarA.b;
                        float f = !z5 ? ruVarA.k : fE;
                        String str8 = ruVarA.l;
                        int i43 = ruVarA.j;
                        iF = ruVarA.g;
                        int i44 = ruVarA.h;
                        iG2 = ruVarA.i;
                        int i45 = ruVarA.e;
                        i31 = ruVarA.f;
                        i36 = i43;
                        i5 = iM3;
                        i33 = i33;
                        fE = f;
                        i6 = i45;
                        fk6Var = fk6Var;
                        str7 = "video/avc";
                        string = str8;
                        i34 = i44;
                    } else {
                        i5 = iM3;
                        if (iM5 == 1752589123) {
                            ej2.e(null, str7 == null);
                            y05Var2.N(i40 + 8);
                            bs2 bs2VarA = bs2.a(y05Var2, false, null);
                            listO = bs2VarA.a;
                            z40Var.a = bs2VarA.b;
                            float f2 = !z5 ? bs2VarA.l : fE;
                            int i46 = bs2VarA.m;
                            int i47 = bs2VarA.c;
                            String str9 = bs2VarA.n;
                            int i48 = bs2VarA.k;
                            if (i48 != -1) {
                                i33 = i48;
                            }
                            int i49 = bs2VarA.d;
                            int i50 = bs2VarA.e;
                            iF = bs2VarA.h;
                            int i51 = bs2VarA.i;
                            int i52 = bs2VarA.j;
                            int i53 = bs2VarA.f;
                            int i54 = bs2VarA.g;
                            fk6Var = bs2VarA.o;
                            i31 = i54;
                            str7 = "video/hevc";
                            fE = f2;
                            i38 = i49;
                            i37 = i50;
                            i34 = i51;
                            iG2 = i52;
                            i6 = i53;
                            i35 = i47;
                            i33 = i33;
                            i36 = i46;
                            string = str9;
                        } else {
                            int i55 = i33;
                            if (iM5 == 1818785347) {
                                ej2.e("lhvC must follow hvcC atom", "video/hevc".equals(str7));
                                ej2.e("must have at least two layers", fk6Var != null && ((e33) fk6Var.x).size() >= 2);
                                y05Var2.N(i40 + 8);
                                fk6Var.getClass();
                                bs2 bs2VarA2 = bs2.a(y05Var2, true, fk6Var);
                                ej2.e("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", z40Var.a == bs2VarA2.b);
                                int i56 = bs2VarA2.h;
                                if (i56 != -1) {
                                    ej2.e("colorSpace must be the same for both views", iF == i56);
                                }
                                int i57 = bs2VarA2.i;
                                if (i57 != -1) {
                                    ej2.e("colorRange must be the same for both views", i34 == i57);
                                }
                                int i58 = bs2VarA2.j;
                                if (i58 != -1) {
                                    ej2.e("colorTransfer must be the same for both views", iG2 == i58);
                                }
                                ej2.e("bitdepthLuma must be the same for both views", i32 == bs2VarA2.f);
                                ej2.e("bitdepthChroma must be the same for both views", i31 == bs2VarA2.g);
                                if (listO != null) {
                                    b33 b33VarJ = e33.j();
                                    b33VarJ.e(listO);
                                    b33VarJ.e(bs2VarA2.a);
                                    listO = b33VarJ.g();
                                } else {
                                    ej2.e("initializationData must be already set from hvcC atom", false);
                                }
                                i6 = i32;
                                string = bs2VarA2.n;
                                str7 = "video/mv-hevc";
                                z40Var = z40Var;
                                fk6Var = fk6Var;
                                i28 = i28;
                                i33 = i55;
                                bArr = null;
                                str6 = str6;
                            } else {
                                if (iM5 == 1986361461) {
                                    y05Var2.N(i40 + 8);
                                    int i59 = y05Var2.b;
                                    r21 r21Var2 = null;
                                    while (i59 - i40 < iM4) {
                                        y05Var2.N(i59);
                                        int iM6 = y05Var2.m();
                                        ej2.e(str6, iM6 > 0);
                                        int i60 = i31;
                                        if (y05Var2.m() == 1702454643) {
                                            y05Var2.N(i59 + 8);
                                            int i61 = y05Var2.b;
                                            while (true) {
                                                if (i61 - i59 >= iM6) {
                                                    r21Var = null;
                                                    break;
                                                }
                                                y05Var2.N(i61);
                                                int iM7 = y05Var2.m();
                                                ej2.e(str6, iM7 > 0);
                                                int i62 = i61;
                                                if (y05Var2.m() == 1937011305) {
                                                    y05Var2.O(4);
                                                    int iA = y05Var2.A();
                                                    boolean z6 = (iA & 1) == 1;
                                                    boolean z7 = (iA & 2) == 2;
                                                    boolean z8 = (iA & 8) == i28;
                                                    cq cqVar = new cq();
                                                    cqVar.a = z6;
                                                    cqVar.b = z7;
                                                    cqVar.c = z8;
                                                    r21Var = new r21(cqVar);
                                                    break;
                                                }
                                                i61 = i62 + iM7;
                                                i28 = 8;
                                            }
                                            r21Var2 = r21Var;
                                        } else {
                                            i32 = i32;
                                            i59 = i59;
                                            iM6 = iM6;
                                        }
                                        i59 += iM6;
                                        i31 = i60;
                                        i32 = i32;
                                        i28 = 8;
                                    }
                                    int i63 = i31;
                                    i6 = i32;
                                    no2 no2Var = r21Var2 == null ? null : new no2(r21Var2);
                                    if (no2Var != null) {
                                        cq cqVar2 = (cq) ((r21) no2Var.x).x;
                                        boolean z9 = cqVar2.c;
                                        if (fk6Var == null || ((e33) fk6Var.x).size() < 2) {
                                            i22 = i55;
                                            if (i22 == -1) {
                                                i23 = z9 ? 5 : 4;
                                            } else {
                                                i23 = i22;
                                            }
                                        } else {
                                            ej2.e("both eye views must be marked as available", cqVar2.a && cqVar2.b);
                                            ej2.e("for MV-HEVC, eye_views_reversed must be set to false", !z9);
                                            i22 = i55;
                                            i23 = i22;
                                        }
                                    } else {
                                        i22 = i55;
                                        i23 = i22;
                                    }
                                    i33 = i23;
                                    str7 = str7;
                                    i31 = i63;
                                } else {
                                    int i64 = i31;
                                    i6 = i32;
                                    int i65 = i55;
                                    if (iM5 == 1685480259 || iM5 == 1685485123 || iM5 == 1685485379) {
                                        str6 = str6;
                                        str7 = str7;
                                        z40Var = z40Var;
                                        i7 = i34;
                                        fk6Var = fk6Var;
                                        bArr = null;
                                        i28 = 8;
                                        no2VarB0 = no2.b0(y05Var2);
                                    } else {
                                        int i66 = 6;
                                        if (iM5 == 1987076931) {
                                            ej2.e(null, str7 == null);
                                            String str10 = i5 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                            y05Var2.N(i40 + 12);
                                            byte bA = (byte) y05Var2.A();
                                            byte bA2 = (byte) y05Var2.A();
                                            int iA2 = y05Var2.A();
                                            int i67 = iA2 >> 4;
                                            byte b2 = (byte) ((iA2 >> 1) & 7);
                                            if (str10.equals("video/x-vnd.on2.vp9")) {
                                                byte[] bArr4 = mk0.a;
                                                byte[] bArr5 = new byte[12];
                                                bArr5[0] = 1;
                                                bArr5[1] = 1;
                                                bArr5[2] = bA;
                                                bArr5[b] = 2;
                                                bArr5[4] = 1;
                                                bArr5[5] = bA2;
                                                bArr5[6] = b;
                                                bArr5[7] = 1;
                                                bArr5[8] = (byte) i67;
                                                bArr5[9] = 4;
                                                bArr5[10] = 1;
                                                bArr5[11] = b2;
                                                listO = e33.o(bArr5);
                                            }
                                            boolean z10 = (iA2 & 1) != 0;
                                            int iA3 = y05Var2.A();
                                            int iA4 = y05Var2.A();
                                            iF = sl0.f(iA3);
                                            int i68 = z10 ? 1 : 2;
                                            iG2 = sl0.g(iA4);
                                            i33 = i65;
                                            i5 = i5;
                                            i31 = i67;
                                            i6 = i31;
                                            str7 = str10;
                                            i34 = i68;
                                        } else {
                                            int i69 = 7;
                                            int i70 = 11;
                                            if (iM5 == 1635135811) {
                                                int i71 = iM4 - 8;
                                                byte[] bArr6 = new byte[i71];
                                                y05Var2.k(bArr6, 0, i71);
                                                listO = e33.o(bArr6);
                                                y05Var2.N(i40 + 8);
                                                byte[] bArr7 = y05Var2.a;
                                                be0 be0Var = new be0(bArr7, bArr7.length);
                                                be0Var.q(y05Var2.b * 8);
                                                be0Var.u(1);
                                                int i72 = be0Var.i(b);
                                                be0Var.t(6);
                                                boolean zH3 = be0Var.h();
                                                boolean zH4 = be0Var.h();
                                                int i73 = -1;
                                                if (i72 == 2 && zH3) {
                                                    int i74 = zH4 ? 12 : 10;
                                                    i10 = zH4 ? 12 : 10;
                                                    i8 = i74;
                                                } else {
                                                    if (i72 <= 2) {
                                                        int i75 = zH3 ? 10 : 8;
                                                        i10 = zH3 ? 10 : 8;
                                                        i8 = i75;
                                                    } else {
                                                        i8 = -1;
                                                        i9 = -1;
                                                    }
                                                    be0Var.t(13);
                                                    be0Var.s();
                                                    i11 = be0Var.i(4);
                                                    if (i11 != 1) {
                                                        q40.u("BoxParsers", "Unsupported obu_type: " + i11);
                                                        sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                    } else if (be0Var.h()) {
                                                        q40.u("BoxParsers", "Unsupported obu_extension_flag");
                                                        sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                    } else {
                                                        zH = be0Var.h();
                                                        be0Var.s();
                                                        if (zH || be0Var.i(8) <= 127) {
                                                            i12 = be0Var.i(3);
                                                            be0Var.s();
                                                            if (be0Var.h()) {
                                                                q40.u("BoxParsers", "Unsupported reduced_still_picture_header");
                                                                sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                            } else if (be0Var.h()) {
                                                                q40.u("BoxParsers", "Unsupported timing_info_present_flag");
                                                                sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                            } else {
                                                                if (be0Var.h()) {
                                                                    q40.u("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                                    sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                                } else {
                                                                    i13 = 5;
                                                                    i14 = be0Var.i(5);
                                                                    i15 = 0;
                                                                    while (i15 <= i14) {
                                                                        be0Var.t(12);
                                                                        if (be0Var.i(i13) > i69) {
                                                                            be0Var.s();
                                                                        }
                                                                        i15++;
                                                                        i13 = 5;
                                                                        i69 = 7;
                                                                    }
                                                                    c2 = '\f';
                                                                    int i76 = be0Var.i(4);
                                                                    int i77 = be0Var.i(4);
                                                                    be0Var.t(i76 + 1);
                                                                    be0Var.t(i77 + 1);
                                                                    if (be0Var.h()) {
                                                                        i16 = 7;
                                                                        be0Var.t(7);
                                                                    } else {
                                                                        i16 = 7;
                                                                    }
                                                                    be0Var.t(i16);
                                                                    zH2 = be0Var.h();
                                                                    if (zH2) {
                                                                        be0Var.t(2);
                                                                    }
                                                                    if (be0Var.h()) {
                                                                        i17 = 1;
                                                                        i18 = 2;
                                                                    } else {
                                                                        i17 = 1;
                                                                        i18 = be0Var.i(1);
                                                                    }
                                                                    if (i18 > 0 && !be0Var.h()) {
                                                                        be0Var.t(i17);
                                                                    }
                                                                    if (zH2) {
                                                                        be0Var.t(3);
                                                                    }
                                                                    be0Var.t(3);
                                                                    boolean zH5 = be0Var.h();
                                                                    if (i12 == 2 && zH5) {
                                                                        be0Var.s();
                                                                    }
                                                                    if (i12 == 1 && be0Var.h()) {
                                                                        z3 = true;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    if (be0Var.h()) {
                                                                        int i78 = be0Var.i(8);
                                                                        int i79 = be0Var.i(8);
                                                                        int i80 = be0Var.i(8);
                                                                        if (z3 && i78 == 1 && i79 == 13 && i80 == 0) {
                                                                            i20 = 1;
                                                                        } else {
                                                                            i20 = be0Var.i(1);
                                                                        }
                                                                        int iF2 = sl0.f(i78);
                                                                        if (i20 == 1) {
                                                                            i21 = 1;
                                                                        } else {
                                                                            i21 = 2;
                                                                        }
                                                                        i19 = iF2;
                                                                        iG = sl0.g(i79);
                                                                        i73 = i21;
                                                                    } else {
                                                                        i19 = -1;
                                                                        iG = -1;
                                                                    }
                                                                    sl0Var = new sl0(i19, i73, iG, null, i8, i9);
                                                                }
                                                                int i81 = sl0Var.e;
                                                                int i82 = sl0Var.f;
                                                                iF = sl0Var.a;
                                                                i34 = sl0Var.b;
                                                                iG2 = sl0Var.c;
                                                                str7 = "video/av01";
                                                                i6 = i81;
                                                                str6 = str6;
                                                                z40Var = z40Var;
                                                                fk6Var = fk6Var;
                                                                bArr = null;
                                                                i28 = 8;
                                                                i33 = i65;
                                                                i31 = i82;
                                                            }
                                                        } else {
                                                            q40.u("BoxParsers", "Excessive obu_size");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        }
                                                    }
                                                    sl0Var = sl0Var2;
                                                    c2 = '\f';
                                                    int i83 = sl0Var.e;
                                                    int i84 = sl0Var.f;
                                                    iF = sl0Var.a;
                                                    i34 = sl0Var.b;
                                                    iG2 = sl0Var.c;
                                                    str7 = "video/av01";
                                                    i6 = i83;
                                                    str6 = str6;
                                                    z40Var = z40Var;
                                                    fk6Var = fk6Var;
                                                    bArr = null;
                                                    i28 = 8;
                                                    i33 = i65;
                                                    i31 = i84;
                                                }
                                                i9 = i10;
                                                be0Var.t(13);
                                                be0Var.s();
                                                i11 = be0Var.i(4);
                                                if (i11 != 1) {
                                                    q40.u("BoxParsers", "Unsupported obu_type: " + i11);
                                                    sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                } else if (be0Var.h()) {
                                                    q40.u("BoxParsers", "Unsupported obu_extension_flag");
                                                    sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                } else {
                                                    zH = be0Var.h();
                                                    be0Var.s();
                                                    if (zH) {
                                                        i12 = be0Var.i(3);
                                                        be0Var.s();
                                                        if (be0Var.h()) {
                                                            q40.u("BoxParsers", "Unsupported reduced_still_picture_header");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        } else if (be0Var.h()) {
                                                            q40.u("BoxParsers", "Unsupported timing_info_present_flag");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        } else if (be0Var.h()) {
                                                            q40.u("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        } else {
                                                            i13 = 5;
                                                            i14 = be0Var.i(5);
                                                            i15 = 0;
                                                            while (i15 <= i14) {
                                                                be0Var.t(12);
                                                                if (be0Var.i(i13) > i69) {
                                                                    be0Var.s();
                                                                }
                                                                i15++;
                                                                i13 = 5;
                                                                i69 = 7;
                                                            }
                                                            c2 = '\f';
                                                            int i710 = be0Var.i(4);
                                                            int i711 = be0Var.i(4);
                                                            be0Var.t(i710 + 1);
                                                            be0Var.t(i711 + 1);
                                                            if (be0Var.h()) {
                                                                i16 = 7;
                                                                be0Var.t(7);
                                                            } else {
                                                                i16 = 7;
                                                            }
                                                            be0Var.t(i16);
                                                            zH2 = be0Var.h();
                                                            if (zH2) {
                                                                be0Var.t(2);
                                                            }
                                                            if (be0Var.h()) {
                                                                i17 = 1;
                                                                i18 = 2;
                                                            } else {
                                                                i17 = 1;
                                                                i18 = be0Var.i(1);
                                                            }
                                                            if (i18 > 0) {
                                                                be0Var.t(i17);
                                                            }
                                                            if (zH2) {
                                                                be0Var.t(3);
                                                            }
                                                            be0Var.t(3);
                                                            boolean zH6 = be0Var.h();
                                                            if (i12 == 2) {
                                                                be0Var.s();
                                                            }
                                                            if (i12 == 1) {
                                                                z3 = false;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (be0Var.h()) {
                                                                int i712 = be0Var.i(8);
                                                                int i713 = be0Var.i(8);
                                                                int i85 = be0Var.i(8);
                                                                if (z3) {
                                                                    i20 = be0Var.i(1);
                                                                } else {
                                                                    i20 = be0Var.i(1);
                                                                }
                                                                int iF3 = sl0.f(i712);
                                                                if (i20 == 1) {
                                                                    i21 = 1;
                                                                } else {
                                                                    i21 = 2;
                                                                }
                                                                i19 = iF3;
                                                                iG = sl0.g(i713);
                                                                i73 = i21;
                                                            } else {
                                                                i19 = -1;
                                                                iG = -1;
                                                            }
                                                            sl0Var = new sl0(i19, i73, iG, null, i8, i9);
                                                        }
                                                    } else {
                                                        i12 = be0Var.i(3);
                                                        be0Var.s();
                                                        if (be0Var.h()) {
                                                            q40.u("BoxParsers", "Unsupported reduced_still_picture_header");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        } else if (be0Var.h()) {
                                                            q40.u("BoxParsers", "Unsupported timing_info_present_flag");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        } else if (be0Var.h()) {
                                                            q40.u("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                            sl0Var2 = new sl0(-1, -1, -1, null, i8, i9);
                                                        } else {
                                                            i13 = 5;
                                                            i14 = be0Var.i(5);
                                                            i15 = 0;
                                                            while (i15 <= i14) {
                                                                be0Var.t(12);
                                                                if (be0Var.i(i13) > i69) {
                                                                    be0Var.s();
                                                                }
                                                                i15++;
                                                                i13 = 5;
                                                                i69 = 7;
                                                            }
                                                            c2 = '\f';
                                                            int i714 = be0Var.i(4);
                                                            int i715 = be0Var.i(4);
                                                            be0Var.t(i714 + 1);
                                                            be0Var.t(i715 + 1);
                                                            if (be0Var.h()) {
                                                                i16 = 7;
                                                                be0Var.t(7);
                                                            } else {
                                                                i16 = 7;
                                                            }
                                                            be0Var.t(i16);
                                                            zH2 = be0Var.h();
                                                            if (zH2) {
                                                                be0Var.t(2);
                                                            }
                                                            if (be0Var.h()) {
                                                                i17 = 1;
                                                                i18 = 2;
                                                            } else {
                                                                i17 = 1;
                                                                i18 = be0Var.i(1);
                                                            }
                                                            if (i18 > 0) {
                                                                be0Var.t(i17);
                                                            }
                                                            if (zH2) {
                                                                be0Var.t(3);
                                                            }
                                                            be0Var.t(3);
                                                            boolean zH7 = be0Var.h();
                                                            if (i12 == 2) {
                                                                be0Var.s();
                                                            }
                                                            if (i12 == 1) {
                                                                z3 = false;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (be0Var.h()) {
                                                                int i716 = be0Var.i(8);
                                                                int i717 = be0Var.i(8);
                                                                int i86 = be0Var.i(8);
                                                                if (z3) {
                                                                    i20 = be0Var.i(1);
                                                                } else {
                                                                    i20 = be0Var.i(1);
                                                                }
                                                                int iF4 = sl0.f(i716);
                                                                if (i20 == 1) {
                                                                    i21 = 1;
                                                                } else {
                                                                    i21 = 2;
                                                                }
                                                                i19 = iF4;
                                                                iG = sl0.g(i717);
                                                                i73 = i21;
                                                            } else {
                                                                i19 = -1;
                                                                iG = -1;
                                                            }
                                                            sl0Var = new sl0(i19, i73, iG, null, i8, i9);
                                                        }
                                                    }
                                                    int i87 = sl0Var.e;
                                                    int i88 = sl0Var.f;
                                                    iF = sl0Var.a;
                                                    i34 = sl0Var.b;
                                                    iG2 = sl0Var.c;
                                                    str7 = "video/av01";
                                                    i6 = i87;
                                                    str6 = str6;
                                                    z40Var = z40Var;
                                                    fk6Var = fk6Var;
                                                    bArr = null;
                                                    i28 = 8;
                                                    i33 = i65;
                                                    i31 = i88;
                                                }
                                                sl0Var = sl0Var2;
                                                c2 = '\f';
                                                int i89 = sl0Var.e;
                                                int i810 = sl0Var.f;
                                                iF = sl0Var.a;
                                                i34 = sl0Var.b;
                                                iG2 = sl0Var.c;
                                                str7 = "video/av01";
                                                i6 = i89;
                                                str6 = str6;
                                                z40Var = z40Var;
                                                fk6Var = fk6Var;
                                                bArr = null;
                                                i28 = 8;
                                                i33 = i65;
                                                i31 = i810;
                                            } else {
                                                if (iM5 == 1668050025) {
                                                    ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    byteBufferOrder.position(21);
                                                    byteBufferOrder.putShort(y05Var2.x());
                                                    byteBufferOrder.putShort(y05Var2.x());
                                                    byteBuffer = byteBufferOrder;
                                                } else if (iM5 == 1835295606) {
                                                    ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    short sX = y05Var2.x();
                                                    short sX2 = y05Var2.x();
                                                    short sX3 = y05Var2.x();
                                                    short sX4 = y05Var2.x();
                                                    short sX5 = y05Var2.x();
                                                    short sX6 = y05Var2.x();
                                                    int i90 = i34;
                                                    short sX7 = y05Var2.x();
                                                    short sX8 = y05Var2.x();
                                                    long jC = y05Var2.C();
                                                    long jC2 = y05Var2.C();
                                                    byteBufferOrder2.position(1);
                                                    byteBufferOrder2.putShort(sX5);
                                                    byteBufferOrder2.putShort(sX6);
                                                    byteBufferOrder2.putShort(sX);
                                                    byteBufferOrder2.putShort(sX2);
                                                    byteBufferOrder2.putShort(sX3);
                                                    byteBufferOrder2.putShort(sX4);
                                                    byteBufferOrder2.putShort(sX7);
                                                    byteBufferOrder2.putShort(sX8);
                                                    byteBufferOrder2.putShort((short) (jC / 10000));
                                                    byteBufferOrder2.putShort((short) (jC2 / 10000));
                                                    byteBuffer = byteBufferOrder2;
                                                    i34 = i90;
                                                } else {
                                                    str6 = str6;
                                                    str7 = str7;
                                                    z40Var = z40Var;
                                                    i7 = i34;
                                                    fk6Var = fk6Var;
                                                    if (iM5 == 1681012275) {
                                                        bArr = null;
                                                        ej2.e(null, str7 == null);
                                                        i33 = i65;
                                                        str7 = "video/3gpp";
                                                        i31 = i64;
                                                        i34 = i7;
                                                    } else {
                                                        bArr = null;
                                                        if (iM5 == 1702061171) {
                                                            ej2.e(null, str7 == null);
                                                            x40 x40VarC = c(i40, y05Var2);
                                                            String str11 = (String) x40VarC.z;
                                                            byte[] bArr8 = (byte[]) x40VarC.A;
                                                            if (bArr8 != null) {
                                                                listO = e33.o(bArr8);
                                                            }
                                                            x40Var = x40VarC;
                                                            str7 = str11;
                                                            i34 = i7;
                                                            i28 = 8;
                                                        } else {
                                                            if (iM5 == 1651798644) {
                                                                y05Var2.N(i40 + 8);
                                                                y05Var2.O(4);
                                                                i33 = i65;
                                                                v40Var = new v40(y05Var2.C(), y05Var2.C());
                                                            } else if (iM5 == 1885434736) {
                                                                y05Var2.N(i40 + 8);
                                                                i33 = i65;
                                                                fE = y05Var2.E() / y05Var2.E();
                                                                i31 = i64;
                                                                i34 = i7;
                                                                i28 = 8;
                                                                z5 = true;
                                                            } else if (iM5 == 1937126244) {
                                                                int i91 = i40 + 8;
                                                                while (true) {
                                                                    if (i91 - i40 >= iM4) {
                                                                        bArrCopyOfRange = null;
                                                                        break;
                                                                    }
                                                                    y05Var2.N(i91);
                                                                    int iM8 = y05Var2.m();
                                                                    if (y05Var2.m() == 1886547818) {
                                                                        bArrCopyOfRange = Arrays.copyOfRange(y05Var2.a, i91, iM8 + i91);
                                                                        break;
                                                                    }
                                                                    i91 += iM8;
                                                                }
                                                                i33 = i65;
                                                                bArr3 = bArrCopyOfRange;
                                                            } else if (iM5 == 1936995172) {
                                                                int iA5 = y05Var2.A();
                                                                y05Var2.O(3);
                                                                if (iA5 == 0) {
                                                                    int iA6 = y05Var2.A();
                                                                    if (iA6 == 0) {
                                                                        i65 = 0;
                                                                    } else if (iA6 == 1) {
                                                                        i65 = 1;
                                                                    } else if (iA6 == 2) {
                                                                        i65 = 2;
                                                                    } else if (iA6 == 3) {
                                                                        i65 = 3;
                                                                    }
                                                                }
                                                                i33 = i65;
                                                            } else if (iM5 == 1634760259) {
                                                                int i92 = iM4 - 12;
                                                                byte[] bArr9 = new byte[i92];
                                                                y05Var2.N(i40 + 12);
                                                                y05Var2.k(bArr9, 0, i92);
                                                                byte[] bArr10 = mk0.a;
                                                                t78.e("Invalid APV CSD length: %s", i92, i92 >= 17);
                                                                byte b3 = bArr9[0];
                                                                t78.e("Invalid APV CSD version: %s", b3, b3 == 1);
                                                                byte b4 = bArr9[5];
                                                                byte b5 = bArr9[6];
                                                                byte b6 = bArr9[7];
                                                                String str12 = sq7.a;
                                                                Locale locale = Locale.US;
                                                                StringBuilder sbN = dr0.n(b4, "apv1.apvf", b5, ".apvl", ".apvb");
                                                                sbN.append((int) b6);
                                                                string = sbN.toString();
                                                                listO = e33.o(bArr9);
                                                                y05 y05Var3 = new y05(bArr9);
                                                                be0 be0Var2 = new be0(bArr9, i92);
                                                                i28 = 8;
                                                                be0Var2.q(y05Var3.b * 8);
                                                                be0Var2.u(1);
                                                                int i93 = be0Var2.i(8);
                                                                int i94 = 0;
                                                                int i95 = -1;
                                                                int i96 = -1;
                                                                int i97 = -1;
                                                                int i98 = -1;
                                                                int i99 = -1;
                                                                while (i94 < i93) {
                                                                    be0Var2.u(1);
                                                                    int i100 = be0Var2.i(8);
                                                                    int iG3 = i99;
                                                                    int i101 = i98;
                                                                    int i102 = i97;
                                                                    int i103 = i96;
                                                                    int i104 = i95;
                                                                    int i105 = 0;
                                                                    while (i105 < i100) {
                                                                        be0Var2.t(i66);
                                                                        boolean zH8 = be0Var2.h();
                                                                        be0Var2.s();
                                                                        be0Var2.u(i70);
                                                                        be0Var2.t(4);
                                                                        i103 = be0Var2.i(4) + 8;
                                                                        be0Var2.u(1);
                                                                        if (zH8) {
                                                                            int i106 = be0Var2.i(8);
                                                                            int i107 = be0Var2.i(8);
                                                                            be0Var2.u(1);
                                                                            boolean zH9 = be0Var2.h();
                                                                            int iF5 = sl0.f(i106);
                                                                            int i108 = zH9 ? 1 : 2;
                                                                            iG3 = sl0.g(i107);
                                                                            i102 = i108;
                                                                            i101 = iF5;
                                                                        }
                                                                        i105++;
                                                                        i104 = i103;
                                                                        i66 = 6;
                                                                        i70 = 11;
                                                                    }
                                                                    i94++;
                                                                    i95 = i104;
                                                                    i96 = i103;
                                                                    i97 = i102;
                                                                    i98 = i101;
                                                                    i99 = iG3;
                                                                    i66 = 6;
                                                                    i70 = 11;
                                                                }
                                                                str7 = "video/apv";
                                                                i6 = i96;
                                                                i34 = i97;
                                                                iF = i98;
                                                                iG2 = i99;
                                                                i33 = i65;
                                                                i31 = i95;
                                                            } else {
                                                                i28 = 8;
                                                                if (iM5 == 1668246642 && iF == -1 && iG2 == -1) {
                                                                    int iM9 = y05Var2.m();
                                                                    if (iM9 == 1852009592 || iM9 == 1852009571) {
                                                                        int iH3 = y05Var2.H();
                                                                        int iH4 = y05Var2.H();
                                                                        y05Var2.O(2);
                                                                        boolean z11 = iM4 == 19 && (y05Var2.A() & 128) != 0;
                                                                        int iF6 = sl0.f(iH3);
                                                                        int i109 = z11 ? 1 : 2;
                                                                        iG2 = sl0.g(iH4);
                                                                        iF = iF6;
                                                                        i34 = i109;
                                                                    } else {
                                                                        q40.I("BoxParsers", "Unsupported color type: ".concat(w50.g(iM9)));
                                                                    }
                                                                }
                                                            }
                                                            i31 = i64;
                                                            i34 = i7;
                                                        }
                                                        i33 = i65;
                                                        i31 = i64;
                                                    }
                                                    i28 = 8;
                                                }
                                                bArr = null;
                                                i28 = 8;
                                            }
                                        }
                                    }
                                    i31 = i64;
                                    i34 = i7;
                                }
                                bArr = null;
                                i28 = 8;
                            }
                        }
                        i39 = i41 + iM4;
                        i33 = i33;
                        bArr2 = bArr;
                        i28 = i28;
                        iM2 = i42;
                        iM3 = i5;
                        str6 = str6;
                        i32 = i6;
                        str7 = str7;
                        fk6Var = fk6Var;
                        z40Var = z40Var;
                        b = 3;
                    }
                    bArr = null;
                    i39 = i41 + iM4;
                    i33 = i33;
                    bArr2 = bArr;
                    i28 = i28;
                    iM2 = i42;
                    iM3 = i5;
                    str6 = str6;
                    i32 = i6;
                    str7 = str7;
                    fk6Var = fk6Var;
                    z40Var = z40Var;
                    b = 3;
                }
                int i110 = i31;
                int i111 = i32;
                i4 = iM2;
                int i112 = i33;
                String str13 = str7;
                z40 z40Var2 = z40Var;
                int i113 = i34;
                byte[] bArr11 = bArr2;
                z2 = false;
                c = '\f';
                if (no2VarB0 != null) {
                    string = (String) no2VarB0.x;
                    str3 = "video/dolby-vision";
                } else {
                    str3 = str13;
                }
                String str14 = string;
                if (str3 == null) {
                    str5 = str;
                    z40Var = z40Var2;
                } else {
                    te2 te2Var = new te2();
                    te2Var.a = Integer.toString(i2);
                    te2Var.m = je4.p(str3);
                    te2Var.j = str14;
                    te2Var.t = iH;
                    te2Var.u = iH2;
                    te2Var.v = i38;
                    te2Var.w = i37;
                    te2Var.z = fE;
                    te2Var.y = i29;
                    te2Var.A = bArr3;
                    te2Var.B = i112;
                    te2Var.p = listO;
                    te2Var.o = i36;
                    te2Var.D = i35;
                    te2Var.q = rm1Var3;
                    str5 = str;
                    te2Var.d = str5;
                    te2Var.C = new sl0(iF, i113, iG2, byteBuffer != null ? byteBuffer.array() : bArr11, i111, i110);
                    v40 v40Var2 = v40Var;
                    if (v40Var2 != null) {
                        te2Var.h = ml6.K(v40Var2.a);
                        te2Var.i = ml6.K(v40Var2.b);
                    } else {
                        x40 x40Var2 = x40Var;
                        if (x40Var2 != null) {
                            te2Var.h = ml6.K(x40Var2.x);
                            te2Var.i = ml6.K(x40Var2.y);
                        }
                    }
                    z40Var = z40Var2;
                    z40Var.d = new ue2(te2Var);
                }
            } else {
                if (iM3 == 1836069985 || iM3 == 1701733217 || iM3 == 1633889587 || iM3 == 1700998451 || iM3 == 1633889588 || iM3 == 1835823201 || iM3 == 1685353315 || iM3 == 1685353317 || iM3 == 1685353320 || iM3 == 1685353324 || iM3 == 1685353336 || iM3 == 1935764850 || iM3 == 1935767394 || iM3 == 1819304813 || iM3 == 1936684916 || iM3 == 1953984371 || iM3 == 778924082 || iM3 == 778924083 || iM3 == 1835557169 || iM3 == 1835560241 || iM3 == 1634492771 || iM3 == 1634492791 || iM3 == 1970037111 || iM3 == 1332770163 || iM3 == 1716281667 || iM3 == 1767992678 || iM3 == 1768973165 || iM3 == 1718641517) {
                    y05Var2 = y05Var;
                    i27 = i27;
                    b(y05Var2, iM3, i27, iM2, kbVar2.a, str5, z, rm1Var, z40Var, i26);
                    str5 = str;
                } else if (iM3 == 1414810956 || iM3 == 1954034535 || iM3 == 2004251764 || iM3 == 1937010800 || iM3 == 1664495672 || iM3 == 1836070003) {
                    y05Var2.N(i27 + 16);
                    String str15 = "application/ttml+xml";
                    long j2 = Long.MAX_VALUE;
                    if (iM3 != 1414810956) {
                        if (iM3 == 1954034535) {
                            int i114 = iM2 - 16;
                            byte[] bArr12 = new byte[i114];
                            y05Var2.k(bArr12, 0, i114);
                            g06VarO = e33.o(bArr12);
                            str15 = "application/x-quicktime-tx3g";
                            i24 = i27;
                        } else {
                            if (iM3 == 2004251764) {
                                str15 = "application/x-mp4-vtt";
                            } else if (iM3 == 1937010800) {
                                j2 = 0;
                            } else if (iM3 == 1664495672) {
                                z40Var.b = 1;
                                str15 = "application/x-mp4-cea-608";
                            } else {
                                if (iM3 != 1836070003) {
                                    a2.f();
                                    return null;
                                }
                                int i115 = y05Var2.b;
                                y05Var2.O(4);
                                if (y05Var2.m() == 1702061171) {
                                    byte[] bArr13 = (byte[]) c(i115, y05Var2).A;
                                    if (bArr13 == null || bArr13.length != 64) {
                                        i24 = i27;
                                    } else {
                                        int i116 = kbVar2.d;
                                        int i117 = kbVar2.e;
                                        t78.s(bArr13.length == 64);
                                        ArrayList arrayList = new ArrayList(16);
                                        int i118 = 0;
                                        while (i118 < bArr13.length - 3) {
                                            byte[] bArr14 = bArr13;
                                            int iP = ml6.p(bArr13[i118], bArr13[i118 + 1], bArr13[i118 + 2], bArr14[i118 + 3]);
                                            int i119 = (iP >> 16) & 255;
                                            int i120 = ((iP >> 8) & 255) - 128;
                                            int i121 = (iP & 255) - 128;
                                            arrayList.add(String.format("%06x", Integer.valueOf(sq7.j(((i121 * 17790) / 10000) + i119, 0, 255) | (sq7.j((i119 - ((i121 * 3455) / 10000)) - ((i120 * 7169) / 10000), 0, 255) << 8) | (sq7.j(((i120 * 14075) / 10000) + i119, 0, 255) << 16))));
                                            i118 += 4;
                                            bArr13 = bArr14;
                                            i27 = i27;
                                        }
                                        i24 = i27;
                                        StringBuilder sbN2 = dr0.n(i116, "size: ", i117, "x", "\npalette: ");
                                        sbN2.append(new ic3(", ", 0).b(arrayList));
                                        sbN2.append("\n");
                                        String string2 = sbN2.toString();
                                        String str16 = sq7.a;
                                        g06VarO = e33.o(string2.getBytes(StandardCharsets.UTF_8));
                                        str4 = "application/vobsub";
                                    }
                                } else {
                                    i24 = i27;
                                    str4 = null;
                                    g06VarO = null;
                                }
                                str15 = str4;
                            }
                            i24 = i27;
                            g06VarO = null;
                        }
                        j = j2;
                        if (str15 != null) {
                            te2 te2Var2 = new te2();
                            te2Var2.a = Integer.toString(i25);
                            te2Var2.m = je4.p(str15);
                            te2Var2.d = str5;
                            te2Var2.r = j;
                            te2Var2.p = g06VarO;
                            z40Var.d = new ue2(te2Var2);
                        }
                    } else {
                        i24 = i27;
                        g06VarO = null;
                        j = j2;
                        if (str15 != null) {
                            te2 te2Var3 = new te2();
                            te2Var3.a = Integer.toString(i25);
                            te2Var3.m = je4.p(str15);
                            te2Var3.d = str5;
                            te2Var3.r = j;
                            te2Var3.p = g06VarO;
                            z40Var.d = new ue2(te2Var3);
                        }
                    }
                    z2 = false;
                    c = '\f';
                    y05Var2 = y05Var;
                    i4 = iM2;
                    i = i26;
                    i2 = i25;
                    i3 = iM;
                    i27 = i24;
                } else if (iM3 == 1835365492) {
                    y05Var2.N(i27 + 16);
                    if (iM3 == 1835365492) {
                        y05Var2.v();
                        String strV = y05Var2.v();
                        if (strV != null) {
                            te2 te2Var4 = new te2();
                            te2Var4.a = Integer.toString(i25);
                            te2Var4.m = je4.p(strV);
                            z40Var.d = new ue2(te2Var4);
                        }
                    }
                } else if (iM3 == 1667329389) {
                    te2 te2Var5 = new te2();
                    te2Var5.a = Integer.toString(i25);
                    te2Var5.m = je4.p("application/x-camera-motion");
                    z40Var.d = new ue2(te2Var5);
                }
                i27 = i27;
                i4 = iM2;
                i = i26;
                i2 = i25;
                i3 = iM;
                z2 = false;
                c = '\f';
            }
            y05Var2.N(i27 + i4);
            i26 = i + 1;
            kbVar2 = kbVar;
            z4 = z2;
            i25 = i2;
            iM = i3;
        }
        return z40Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e4 */
    /* JADX WARN: Code duplicated, block: B:102:0x01eb */
    /* JADX WARN: Code duplicated, block: B:106:0x01f7 */
    /* JADX WARN: Code duplicated, block: B:107:0x0203 */
    /* JADX WARN: Code duplicated, block: B:111:0x0230 */
    /* JADX WARN: Code duplicated, block: B:121:0x024f */
    /* JADX WARN: Code duplicated, block: B:123:0x025a */
    /* JADX WARN: Code duplicated, block: B:148:0x02e2 */
    /* JADX WARN: Code duplicated, block: B:152:0x02ee */
    /* JADX WARN: Code duplicated, block: B:154:0x02f2 */
    /* JADX WARN: Code duplicated, block: B:156:0x0303 */
    /* JADX WARN: Code duplicated, block: B:157:0x030d */
    /* JADX WARN: Code duplicated, block: B:159:0x0321 */
    /* JADX WARN: Code duplicated, block: B:221:0x04fd */
    /* JADX WARN: Code duplicated, block: B:224:0x0505 */
    /* JADX WARN: Code duplicated, block: B:225:0x0508 */
    /* JADX WARN: Code duplicated, block: B:227:0x050c */
    /* JADX WARN: Code duplicated, block: B:230:0x0518 */
    /* JADX WARN: Code duplicated, block: B:233:0x052b */
    /* JADX WARN: Code duplicated, block: B:236:0x054c */
    /* JADX WARN: Code duplicated, block: B:238:0x0560 */
    /* JADX WARN: Code duplicated, block: B:242:0x05a1 */
    /* JADX WARN: Code duplicated, block: B:243:0x05a4 */
    /* JADX WARN: Code duplicated, block: B:245:0x05a8 */
    /* JADX WARN: Code duplicated, block: B:247:0x05ac */
    /* JADX WARN: Code duplicated, block: B:249:0x05b0 */
    /* JADX WARN: Code duplicated, block: B:252:0x05c3 */
    /* JADX WARN: Code duplicated, block: B:254:0x05c6 */
    /* JADX WARN: Code duplicated, block: B:255:0x05c9 */
    /* JADX WARN: Code duplicated, block: B:257:0x05cd */
    /* JADX WARN: Code duplicated, block: B:258:0x05d0 */
    /* JADX WARN: Code duplicated, block: B:261:0x05d6 */
    /* JADX WARN: Code duplicated, block: B:262:0x05d9 */
    /* JADX WARN: Code duplicated, block: B:265:0x05df */
    /* JADX WARN: Code duplicated, block: B:266:0x05e2 */
    /* JADX WARN: Code duplicated, block: B:269:0x0604 */
    /* JADX WARN: Code duplicated, block: B:271:0x0608 */
    /* JADX WARN: Code duplicated, block: B:273:0x060e */
    /* JADX WARN: Code duplicated, block: B:278:0x062c */
    /* JADX WARN: Code duplicated, block: B:279:0x0645 */
    /* JADX WARN: Code duplicated, block: B:280:0x064d */
    /* JADX WARN: Code duplicated, block: B:281:0x064f */
    /* JADX WARN: Code duplicated, block: B:287:0x066c */
    /* JADX WARN: Code duplicated, block: B:289:0x066f */
    /* JADX WARN: Code duplicated, block: B:291:0x067d */
    /* JADX WARN: Code duplicated, block: B:292:0x067f */
    /* JADX WARN: Code duplicated, block: B:295:0x0684 */
    /* JADX WARN: Code duplicated, block: B:297:0x0695 */
    /* JADX WARN: Code duplicated, block: B:299:0x069b */
    /* JADX WARN: Code duplicated, block: B:305:0x06b3 */
    /* JADX WARN: Code duplicated, block: B:311:0x06e8 */
    /* JADX WARN: Code duplicated, block: B:312:0x06ea */
    /* JADX WARN: Code duplicated, block: B:315:0x06f2 */
    /* JADX WARN: Code duplicated, block: B:316:0x06f8 */
    /* JADX WARN: Code duplicated, block: B:325:0x070b */
    /* JADX WARN: Code duplicated, block: B:327:0x0737 */
    /* JADX WARN: Code duplicated, block: B:328:0x073a */
    /* JADX WARN: Code duplicated, block: B:333:0x075a */
    /* JADX WARN: Code duplicated, block: B:340:0x079c */
    /* JADX WARN: Code duplicated, block: B:341:0x079e */
    /* JADX WARN: Code duplicated, block: B:344:0x07b0 */
    /* JADX WARN: Code duplicated, block: B:346:0x07b6 */
    /* JADX WARN: Code duplicated, block: B:352:0x07d7 */
    /* JADX WARN: Code duplicated, block: B:355:0x07db */
    /* JADX WARN: Code duplicated, block: B:357:0x07e1 */
    /* JADX WARN: Code duplicated, block: B:361:0x07fe */
    /* JADX WARN: Code duplicated, block: B:385:0x08b1 */
    /* JADX WARN: Code duplicated, block: B:388:0x08ba */
    /* JADX WARN: Code duplicated, block: B:397:0x0908 */
    /* JADX WARN: Code duplicated, block: B:398:0x090a */
    /* JADX WARN: Code duplicated, block: B:402:0x091f */
    /* JADX WARN: Code duplicated, block: B:404:0x0927 */
    /* JADX WARN: Code duplicated, block: B:407:0x0951 */
    /* JADX WARN: Code duplicated, block: B:409:0x0957 */
    /* JADX WARN: Code duplicated, block: B:410:0x0959 */
    /* JADX WARN: Code duplicated, block: B:417:0x096d */
    /* JADX WARN: Code duplicated, block: B:423:0x0980 */
    /* JADX WARN: Code duplicated, block: B:428:0x098e */
    /* JADX WARN: Code duplicated, block: B:433:0x09a4 */
    /* JADX WARN: Code duplicated, block: B:434:0x09a6 */
    /* JADX WARN: Code duplicated, block: B:436:0x09ae */
    /* JADX WARN: Code duplicated, block: B:440:0x09c8 */
    /* JADX WARN: Code duplicated, block: B:441:0x09ca */
    /* JADX WARN: Code duplicated, block: B:444:0x09d0 */
    /* JADX WARN: Code duplicated, block: B:445:0x09d3 */
    /* JADX WARN: Code duplicated, block: B:447:0x09d6 */
    /* JADX WARN: Code duplicated, block: B:448:0x09d9 */
    /* JADX WARN: Code duplicated, block: B:450:0x09dc */
    /* JADX WARN: Code duplicated, block: B:452:0x09e0 */
    /* JADX WARN: Code duplicated, block: B:453:0x09e3 */
    /* JADX WARN: Code duplicated, block: B:455:0x09e6 */
    /* JADX WARN: Code duplicated, block: B:456:0x09ec */
    /* JADX WARN: Code duplicated, block: B:460:0x09fd */
    /* JADX WARN: Code duplicated, block: B:462:0x0a09 */
    /* JADX WARN: Code duplicated, block: B:465:0x0a18 */
    /* JADX WARN: Code duplicated, block: B:467:0x0a42 */
    /* JADX WARN: Code duplicated, block: B:470:0x0a49 */
    /* JADX WARN: Code duplicated, block: B:474:0x0a51 */
    /* JADX WARN: Code duplicated, block: B:482:0x0a89 */
    /* JADX WARN: Code duplicated, block: B:502:0x07e5 */
    /* JADX WARN: Code duplicated, block: B:508:0x0963 */
    /* JADX WARN: Code duplicated, block: B:510:0x0960 */
    /* JADX WARN: Code duplicated, block: B:511:0x097a */
    /* JADX WARN: Code duplicated, block: B:513:0x099b */
    /* JADX WARN: Code duplicated, block: B:518:0x0a62 */
    /* JADX WARN: Code duplicated, block: B:521:0x06d3 */
    /* JADX WARN: Code duplicated, block: B:522:0x0625 */
    /* JADX WARN: Code duplicated, block: B:524:0x06c1 */
    /* JADX WARN: Code duplicated, block: B:526:0x061f */
    /* JADX WARN: Code duplicated, block: B:530:0x06f8 */
    /* JADX WARN: Code duplicated, block: B:531:0x06f0 */
    /* JADX WARN: Code duplicated, block: B:534:0x0206 */
    /* JADX WARN: Code duplicated, block: B:535:0x01e2 */
    /* JADX WARN: Code duplicated, block: B:538:0x0241 */
    /* JADX WARN: Code duplicated, block: B:80:0x016d */
    /* JADX WARN: Code duplicated, block: B:81:0x0170 */
    /* JADX WARN: Code duplicated, block: B:84:0x017e */
    /* JADX WARN: Code duplicated, block: B:86:0x0186 */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:93:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:97:0x01d9 */
    public static ArrayList j(ug4 ug4Var, nl2 nl2Var, long j, rm1 rm1Var, boolean z, boolean z2, kk2 kk2Var, boolean z3) throws b15 {
        int i;
        int i2;
        long j2;
        long jW;
        long jC;
        ArrayList arrayList;
        int i3;
        kb kbVar;
        long j3;
        long j4;
        long j5;
        long jW2;
        y05 y05Var;
        int iE;
        int i4;
        long jC2;
        int i5;
        int i6;
        int i7;
        long j6;
        char[] cArr;
        int i8;
        String str;
        vg4 vg4VarY;
        z40 z40VarI;
        long[] jArr;
        long[] jArr2;
        ue2 ue2Var;
        int i9;
        ue2 ue2Var2;
        jd7 jd7Var;
        tg4 tg4Var;
        jd4 jd4Var;
        jd4 jd4Var2;
        ug4 ug4VarX;
        Pair pairCreate;
        char c;
        long jG;
        long j7;
        y40 y40Var;
        boolean z4;
        int iE2;
        int iE3;
        int iE4;
        int iA;
        y40 y40Var2;
        boolean z5;
        ArrayList arrayList2;
        boolean z6;
        long[] jArr3;
        int[] iArr;
        long[] jArrCopyOf;
        int[] iArr2;
        int i10;
        int i11;
        int i12;
        int i13;
        long j8;
        long j9;
        long j10;
        int i14;
        int iM;
        int i15;
        int iE5;
        int i16;
        int iE6;
        y05 y05Var2;
        int i17;
        ArrayList arrayList3;
        long[] jArr4;
        int[] iArrCopyOf;
        int i18;
        int[] iArr3;
        int i19;
        boolean z7;
        String str2;
        int i20;
        long j11;
        int i21;
        long[] jArr5;
        long j12;
        boolean zA;
        int i22;
        int iC;
        long[] jArr6;
        int[] iArr4;
        int i23;
        long[] jArr7;
        ArrayList arrayList4;
        int i24;
        long[] jArr8;
        int[] iArr5;
        int[] iArr6;
        long j13;
        int i25;
        long j14;
        ue2 ue2Var3;
        long[] jArr9;
        long[] jArr10;
        long jW3;
        int[] iArrP;
        long[] jArr11;
        long j15;
        long j16;
        int i26;
        boolean z8;
        int[] iArr7;
        int[] iArr8;
        int i27;
        int i28;
        boolean z9;
        int i29;
        int[] iArr9;
        boolean z10;
        boolean z11;
        long[] jArr12;
        int[] iArr10;
        int[] iArr11;
        ArrayList arrayList5;
        long[] jArr13;
        int i30;
        boolean z12;
        int i31;
        int i32;
        long j17;
        ue2 ue2Var4;
        qd7 qd7Var;
        long j18;
        int i33;
        int i34;
        int i35;
        int i36;
        long jW4;
        int[] iArr12;
        long j19;
        int i37;
        long jW5;
        int iB;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        boolean z13;
        int i43;
        qd7 qd7Var2;
        int i44;
        long jW6;
        long jW7;
        int i45;
        long[] jArr14;
        int[] iArr13;
        long j20;
        int i46;
        int i47;
        int iG;
        long[] jArr15;
        int i48;
        int i49;
        int i50;
        int i51;
        int i52;
        long j21;
        int i53;
        int i54;
        int i55;
        ug4 ug4Var2 = ug4Var;
        ArrayList arrayList6 = new ArrayList();
        int i56 = 0;
        for (ArrayList arrayList7 = ug4Var2.B; i56 < arrayList7.size(); arrayList7 = arrayList) {
            ug4 ug4Var3 = (ug4) arrayList7.get(i56);
            if (((w50) ug4Var3).y != 1953653099) {
                arrayList = arrayList7;
                arrayList6 = arrayList6;
                i2 = i56;
            } else {
                vg4 vg4VarY2 = ug4Var2.y(1836476516);
                vg4VarY2.getClass();
                ug4 ug4VarX2 = ug4Var3.x(1835297121);
                ug4VarX2.getClass();
                vg4 vg4VarY3 = ug4VarX2.y(1751411826);
                vg4VarY3.getClass();
                y05 y05Var3 = vg4VarY3.z;
                y05Var3.N(16);
                int iM2 = y05Var3.m();
                if (iM2 == 1936684398) {
                    i = 1;
                } else if (iM2 == 1986618469) {
                    i = 2;
                } else if (iM2 == 1952807028 || iM2 == 1935832172 || iM2 == 1937072756 || iM2 == 1668047728 || iM2 == 1937072752) {
                    i = 3;
                } else {
                    i = iM2 == 1835365473 ? 5 : -1;
                }
                int i57 = 1;
                i2 = i56;
                if (i == -1) {
                    arrayList = arrayList7;
                    jd7Var = null;
                    j2 = 0;
                } else {
                    j2 = 0;
                    vg4 vg4VarY4 = ug4Var3.y(1953196132);
                    vg4VarY4.getClass();
                    y05 y05Var4 = vg4VarY4.z;
                    y05Var4.N(8);
                    int iE7 = e(y05Var4.m());
                    y05Var4.O(iE7 != 0 ? 16 : 8);
                    int iM3 = y05Var4.m();
                    y05Var4.O(4);
                    int i58 = y05Var4.b;
                    int i59 = iE7 == 0 ? 4 : 8;
                    int i60 = 0;
                    while (true) {
                        jW = -9223372036854775807L;
                        if (i60 >= i59) {
                            y05Var4.O(i59);
                        } else {
                            if (y05Var4.a[i58 + i60] != -1) {
                                jC = iE7 == 0 ? y05Var4.C() : y05Var4.G();
                                if (jC != 0) {
                                    break;
                                }
                                break;
                            }
                            i60++;
                        }
                        jC = -9223372036854775807L;
                        break;
                    }
                    y05Var4.O(10);
                    int iH = y05Var4.H();
                    y05Var4.O(4);
                    int iM4 = y05Var4.m();
                    int iM5 = y05Var4.m();
                    y05Var4.O(4);
                    int iM6 = y05Var4.m();
                    int iM7 = y05Var4.m();
                    if (iM4 == 0 && iM5 == 65536) {
                        arrayList = arrayList7;
                        if ((iM6 == -65536 || iM6 == 65536) && iM7 == 0) {
                            i3 = 90;
                        }
                        y05Var4.O(16);
                        short sX = y05Var4.x();
                        y05Var4.O(2);
                        short sX2 = y05Var4.x();
                        kbVar = new kb();
                        kbVar.a = iM3;
                        kbVar.b = iH;
                        kbVar.c = i3;
                        kbVar.d = sX;
                        kbVar.e = sX2;
                        if (j == -9223372036854775807L) {
                            j3 = jC;
                        } else {
                            j3 = j;
                        }
                        j4 = g(vg4VarY2.z).c;
                        if (j3 == -9223372036854775807L) {
                            j5 = j4;
                            jW2 = -9223372036854775807L;
                        } else {
                            String str3 = sq7.a;
                            j5 = j4;
                            jW2 = sq7.W(j3, 1000000L, j5, RoundingMode.DOWN);
                        }
                        ug4 ug4VarX3 = ug4VarX2.x(1835626086);
                        ug4VarX3.getClass();
                        ug4 ug4VarX4 = ug4VarX3.x(1937007212);
                        ug4VarX4.getClass();
                        vg4 vg4VarY5 = ug4VarX2.y(1835296868);
                        vg4VarY5.getClass();
                        y05Var = vg4VarY5.z;
                        y05Var.N(8);
                        iE = e(y05Var.m());
                        if (iE == 0) {
                            i4 = 8;
                        } else {
                            i4 = 16;
                        }
                        y05Var.O(i4);
                        jC2 = y05Var.C();
                        i5 = y05Var.b;
                        if (iE == 0) {
                            i6 = 4;
                        } else {
                            i6 = 8;
                        }
                        i7 = 0;
                        while (true) {
                            if (i7 < i6) {
                                y05Var.O(i6);
                                break;
                            }
                            if (y05Var.a[i5 + i7] != -1) {
                                if (iE == 0) {
                                    jG = y05Var.C();
                                } else {
                                    jG = y05Var.G();
                                }
                                j7 = jG;
                                if (j7 != 0) {
                                    break;
                                }
                                String str4 = sq7.a;
                                jW = sq7.W(j7, 1000000L, jC2, RoundingMode.DOWN);
                                break;
                            }
                            i7++;
                        }
                        j6 = jW;
                        int iH2 = y05Var.H();
                        cArr = new char[]{(char) (((iH2 >> 10) & 31) + 96), (char) (((iH2 >> 5) & 31) + 96), (char) ((iH2 & 31) + 96)};
                        i8 = 0;
                        while (true) {
                            if (i8 < 3) {
                                str = new String(cArr);
                                break;
                            }
                            c = cArr[i8];
                            if (c >= 'a' || c > 'z') {
                                str = null;
                                break;
                            }
                            i8++;
                        }
                        vg4VarY = ug4VarX4.y(1937011556);
                        if (vg4VarY == null) {
                            q40.I("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        } else {
                            z40VarI = i(vg4VarY.z, kbVar, str, rm1Var, z2);
                            if (!z || (ug4VarX = ug4Var3.x(1701082227)) == null) {
                                jArr = null;
                                jArr2 = null;
                            } else {
                                vg4 vg4VarY6 = ug4VarX.y(1701606260);
                                if (vg4VarY6 == null) {
                                    pairCreate = null;
                                } else {
                                    y05 y05Var5 = vg4VarY6.z;
                                    y05Var5.N(8);
                                    int iE8 = e(y05Var5.m());
                                    int iE9 = y05Var5.E();
                                    long[] jArr16 = new long[iE9];
                                    long[] jArr17 = new long[iE9];
                                    int i61 = 0;
                                    while (i61 < iE9) {
                                        int i62 = i57;
                                        jArr16[i61] = iE8 == i62 ? y05Var5.G() : y05Var5.C();
                                        jArr17[i61] = iE8 == i62 ? y05Var5.u() : y05Var5.m();
                                        if (y05Var5.x() != 1) {
                                            p70.s("Unsupported media rate.");
                                            return null;
                                        }
                                        y05Var5.O(2);
                                        i61++;
                                        i57 = 1;
                                    }
                                    pairCreate = Pair.create(jArr16, jArr17);
                                }
                                if (pairCreate != null) {
                                    long[] jArr18 = (long[]) pairCreate.first;
                                    jArr2 = (long[]) pairCreate.second;
                                    jArr = jArr18;
                                } else {
                                    jArr = null;
                                    jArr2 = null;
                                }
                            }
                            ue2Var = (ue2) z40VarI.d;
                            if (ue2Var == null) {
                                i9 = kbVar.b;
                                if (i9 != 0) {
                                    tg4Var = new tg4(i9);
                                    te2 te2VarA = ue2Var.a();
                                    jd4Var = ((ue2) z40VarI.d).l;
                                    if (jd4Var != null) {
                                        jd4Var2 = jd4Var.a(new fd4[]{tg4Var});
                                    } else {
                                        jd4Var2 = new jd4(new fd4[]{tg4Var});
                                    }
                                    te2VarA.k = jd4Var2;
                                    ue2Var2 = new ue2(te2VarA);
                                } else {
                                    ue2Var2 = ue2Var;
                                }
                                jd7Var = new jd7(kbVar.a, i, jC2, j5, jW2, j6, ue2Var2, z40VarI.b, (kd7[]) z40VarI.c, z40VarI.a, jArr, jArr2);
                            }
                        }
                        jd7Var = null;
                    } else {
                        arrayList = arrayList7;
                    }
                    i3 = (iM4 == 0 && iM5 == -65536 && (iM6 == 65536 || iM6 == -65536) && iM7 == 0) ? 270 : ((iM4 == -65536 || iM4 == 65536) && iM5 == 0 && iM6 == 0 && iM7 == -65536) ? 180 : 0;
                    y05Var4.O(16);
                    short sX3 = y05Var4.x();
                    y05Var4.O(2);
                    short sX4 = y05Var4.x();
                    kbVar = new kb();
                    kbVar.a = iM3;
                    kbVar.b = iH;
                    kbVar.c = i3;
                    kbVar.d = sX3;
                    kbVar.e = sX4;
                    if (j == -9223372036854775807L) {
                        j3 = jC;
                    } else {
                        j3 = j;
                    }
                    j4 = g(vg4VarY2.z).c;
                    if (j3 == -9223372036854775807L) {
                        j5 = j4;
                        jW2 = -9223372036854775807L;
                    } else {
                        String str5 = sq7.a;
                        j5 = j4;
                        jW2 = sq7.W(j3, 1000000L, j5, RoundingMode.DOWN);
                    }
                    ug4 ug4VarX5 = ug4VarX2.x(1835626086);
                    ug4VarX5.getClass();
                    ug4 ug4VarX6 = ug4VarX5.x(1937007212);
                    ug4VarX6.getClass();
                    vg4 vg4VarY7 = ug4VarX2.y(1835296868);
                    vg4VarY7.getClass();
                    y05Var = vg4VarY7.z;
                    y05Var.N(8);
                    iE = e(y05Var.m());
                    if (iE == 0) {
                        i4 = 8;
                    } else {
                        i4 = 16;
                    }
                    y05Var.O(i4);
                    jC2 = y05Var.C();
                    i5 = y05Var.b;
                    if (iE == 0) {
                        i6 = 4;
                    } else {
                        i6 = 8;
                    }
                    i7 = 0;
                    while (true) {
                        if (i7 < i6) {
                            y05Var.O(i6);
                            break;
                        }
                        if (y05Var.a[i5 + i7] != -1) {
                            if (iE == 0) {
                                jG = y05Var.C();
                            } else {
                                jG = y05Var.G();
                            }
                            j7 = jG;
                            if (j7 != 0) {
                                break;
                            }
                            String str6 = sq7.a;
                            jW = sq7.W(j7, 1000000L, jC2, RoundingMode.DOWN);
                            break;
                        }
                        i7++;
                    }
                    j6 = jW;
                    int iH3 = y05Var.H();
                    cArr = new char[]{(char) (((iH3 >> 10) & 31) + 96), (char) (((iH3 >> 5) & 31) + 96), (char) ((iH3 & 31) + 96)};
                    i8 = 0;
                    while (true) {
                        if (i8 < 3) {
                            c = cArr[i8];
                            if (c >= 'a') {
                            }
                            str = null;
                            break;
                        }
                        str = new String(cArr);
                        break;
                        i8++;
                    }
                    vg4VarY = ug4VarX6.y(1937011556);
                    if (vg4VarY == null) {
                        q40.I("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                    } else {
                        z40VarI = i(vg4VarY.z, kbVar, str, rm1Var, z2);
                        if (z) {
                            jArr = null;
                            jArr2 = null;
                        } else {
                            jArr = null;
                            jArr2 = null;
                        }
                        ue2Var = (ue2) z40VarI.d;
                        if (ue2Var == null) {
                            i9 = kbVar.b;
                            if (i9 != 0) {
                                tg4Var = new tg4(i9);
                                te2 te2VarA2 = ue2Var.a();
                                jd4Var = ((ue2) z40VarI.d).l;
                                if (jd4Var != null) {
                                    jd4Var2 = jd4Var.a(new fd4[]{tg4Var});
                                } else {
                                    jd4Var2 = new jd4(new fd4[]{tg4Var});
                                }
                                te2VarA2.k = jd4Var2;
                                ue2Var2 = new ue2(te2VarA2);
                            } else {
                                ue2Var2 = ue2Var;
                            }
                            jd7Var = new jd7(kbVar.a, i, jC2, j5, jW2, j6, ue2Var2, z40VarI.b, (kd7[]) z40VarI.c, z40VarI.a, jArr, jArr2);
                        }
                    }
                    jd7Var = null;
                }
                jd7 jd7VarA = (jd7) kk2Var.apply(jd7Var);
                if (jd7VarA == null) {
                    arrayList6 = arrayList6;
                } else {
                    ue2 ue2Var5 = jd7VarA.g;
                    ug4 ug4VarX7 = ug4Var3.x(1835297121);
                    ug4VarX7.getClass();
                    ug4 ug4VarX8 = ug4VarX7.x(1835626086);
                    ug4VarX8.getClass();
                    ug4 ug4VarX9 = ug4VarX8.x(1937007212);
                    ug4VarX9.getClass();
                    vg4 vg4VarY8 = ug4VarX9.y(1937011578);
                    if (vg4VarY8 != null) {
                        qv4 qv4Var = new qv4();
                        y05 y05Var6 = vg4VarY8.z;
                        qv4Var.z = y05Var6;
                        y05Var6.N(12);
                        int iE10 = y05Var6.E();
                        if ("audio/raw".equals(ue2Var5.n)) {
                            int iT = sq7.t(ue2Var5.H) * ue2Var5.F;
                            if (iE10 % iT != 0) {
                                q40.I("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iT + ", stsz sample size: " + iE10);
                                iE10 = iT;
                            }
                        }
                        if (iE10 == 0) {
                            iE10 = -1;
                        }
                        qv4Var.x = iE10;
                        qv4Var.y = y05Var6.E();
                        y40Var = qv4Var;
                    } else {
                        vg4 vg4VarY9 = ug4VarX9.y(1937013298);
                        if (vg4VarY9 == null) {
                            throw b15.a(null, "Track has no sample table size information");
                        }
                        a50 a50Var = new a50();
                        y05 y05Var7 = vg4VarY9.z;
                        a50Var.B = y05Var7;
                        y05Var7.N(12);
                        a50Var.y = y05Var7.E() & 255;
                        a50Var.x = y05Var7.E();
                        y40Var = a50Var;
                    }
                    int iB2 = y40Var.b();
                    if (iB2 == 0) {
                        qd7Var = new qd7(jd7VarA, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                    } else {
                        if (jd7VarA.b == 2) {
                            long j22 = jd7VarA.f;
                            if (j22 > j2) {
                                te2 te2VarA3 = ue2Var5.a();
                                te2VarA3.x = iB2 / (j22 / 1000000.0f);
                                jd7VarA = jd7VarA.a(new ue2(te2VarA3));
                            }
                        }
                        ue2 ue2Var6 = jd7VarA.g;
                        vg4 vg4VarY10 = ug4VarX9.y(1937007471);
                        if (vg4VarY10 == null) {
                            vg4VarY10 = ug4VarX9.y(1668232756);
                            vg4VarY10.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        y05 y05Var8 = vg4VarY10.z;
                        vg4 vg4VarY11 = ug4VarX9.y(1937011555);
                        vg4VarY11.getClass();
                        y05 y05Var9 = vg4VarY11.z;
                        vg4 vg4VarY12 = ug4VarX9.y(1937011827);
                        vg4VarY12.getClass();
                        y05 y05Var10 = vg4VarY12.z;
                        vg4 vg4VarY13 = ug4VarX9.y(1937011571);
                        y05 y05Var11 = vg4VarY13 != null ? vg4VarY13.z : null;
                        vg4 vg4VarY14 = ug4VarX9.y(1668576371);
                        y05 y05Var12 = vg4VarY14 != null ? vg4VarY14.z : null;
                        w40 w40Var = new w40(y05Var9, y05Var8, z4);
                        y05Var10.N(12);
                        int iE11 = y05Var10.E() - 1;
                        int iE12 = y05Var10.E();
                        int iE13 = y05Var10.E();
                        if (y05Var12 != null) {
                            y05Var12.N(12);
                            iE2 = y05Var12.E();
                        } else {
                            iE2 = 0;
                        }
                        if (y05Var11 != null) {
                            y05Var11.N(12);
                            iE3 = y05Var11.E();
                            if (iE3 > 0) {
                                iE4 = y05Var11.E() - 1;
                                y05Var12 = y05Var12;
                            } else {
                                y05Var11 = null;
                            }
                            iA = y40Var.a();
                            y40Var2 = y40Var;
                            String str7 = ue2Var6.n;
                            if (iA == -1 && (("audio/raw".equals(str7) || "audio/g711-mlaw".equals(str7) || "audio/g711-alaw".equals(str7)) && iE11 == 0 && iE2 == 0 && iE3 == 0)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            arrayList2 = new ArrayList();
                            if (y05Var11 == null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z5) {
                                i45 = w40Var.a;
                                jArr14 = new long[i45];
                                iArr13 = new int[i45];
                                while (w40Var.a()) {
                                    int i63 = w40Var.b;
                                    jArr14[i63] = w40Var.d;
                                    iArr13[i63] = w40Var.c;
                                }
                                j20 = iE13;
                                i46 = 8192 / iA;
                                iG = 0;
                                for (i47 = 0; i47 < i45; i47++) {
                                    iG += sq7.g(iArr13[i47], i46);
                                }
                                jArr15 = new long[iG];
                                iArr3 = new int[iG];
                                jArr5 = new long[iG];
                                iArrCopyOf = new int[iG];
                                i48 = 0;
                                i49 = 0;
                                i50 = 0;
                                i51 = 0;
                                i52 = 0;
                                while (i48 < i45) {
                                    int i64 = iArr13[i48];
                                    j21 = jArr14[i48];
                                    int i65 = i52;
                                    int i66 = i45;
                                    i53 = i51;
                                    i54 = i65;
                                    int i67 = i48;
                                    i55 = i64;
                                    while (i55 > 0) {
                                        int iMin = Math.min(i46, i55);
                                        jArr15[i54] = j21;
                                        int i68 = i46;
                                        int i69 = iA * iMin;
                                        iArr3[i54] = i69;
                                        i50 += i69;
                                        int iMax = Math.max(i53, i69);
                                        jArr5[i54] = ((long) i49) * j20;
                                        iArrCopyOf[i54] = 1;
                                        j21 += (long) iArr3[i54];
                                        i49 += iMin;
                                        i55 -= iMin;
                                        i54++;
                                        i46 = i68;
                                        i53 = iMax;
                                    }
                                    int i70 = i46;
                                    i48 = i67 + 1;
                                    int i71 = i54;
                                    i51 = i53;
                                    i45 = i66;
                                    i52 = i71;
                                    i46 = i70;
                                }
                                long j23 = j20 * ((long) i49);
                                j12 = i50;
                                if (z3) {
                                    jArr4 = new long[0];
                                } else {
                                    jArr4 = jArr15;
                                }
                                if (z3) {
                                    iArr3 = new int[0];
                                }
                                if (z3) {
                                    jArr5 = new long[0];
                                }
                                if (z3) {
                                    iArrCopyOf = new int[0];
                                }
                                arrayList3 = arrayList2;
                                j11 = j23;
                                i20 = iG;
                                i21 = i51;
                            } else {
                                if (z3) {
                                    jArr3 = new long[0];
                                } else {
                                    jArr3 = new long[iB2];
                                }
                                if (z3) {
                                    iArr = new int[0];
                                } else {
                                    iArr = new int[iB2];
                                }
                                if (z3) {
                                    jArrCopyOf = new long[0];
                                } else {
                                    jArrCopyOf = new long[iB2];
                                }
                                int i72 = iE3;
                                if (z3) {
                                    iArr2 = new int[0];
                                } else {
                                    iArr2 = new int[iB2];
                                }
                                i10 = iE11;
                                i11 = iE2;
                                i12 = iE13;
                                i13 = i72;
                                j8 = j2;
                                j9 = j8;
                                j10 = j9;
                                i14 = 0;
                                iM = 0;
                                i15 = 0;
                                iE5 = 0;
                                i16 = iE12;
                                iE6 = iE4;
                                y05Var2 = y05Var11;
                                i17 = 0;
                                while (true) {
                                    if (i17 < iB2) {
                                        arrayList3 = arrayList2;
                                        jArr4 = jArr3;
                                        iArrCopyOf = iArr2;
                                        i18 = i15;
                                        iArr3 = iArr;
                                        i19 = iB2;
                                        break;
                                    }
                                    zA = true;
                                    while (i15 == 0) {
                                        zA = w40Var.a();
                                        if (zA) {
                                            break;
                                        }
                                        j10 = w40Var.d;
                                        i15 = w40Var.c;
                                        arrayList2 = arrayList2;
                                        iB2 = iB2;
                                    }
                                    i22 = iB2;
                                    arrayList3 = arrayList2;
                                    if (!zA) {
                                        q40.I("BoxParsers", "Unexpected end of chunk data");
                                        if (z3) {
                                            long[] jArrCopyOf2 = Arrays.copyOf(jArr3, i17);
                                            int[] iArrCopyOf2 = Arrays.copyOf(iArr, i17);
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i17);
                                            int i73 = i17;
                                            iArrCopyOf = Arrays.copyOf(iArr2, i17);
                                            i19 = i73;
                                            jArr4 = jArrCopyOf2;
                                            iArr3 = iArrCopyOf2;
                                            i18 = i15;
                                            break;
                                        }
                                        jArr4 = jArr3;
                                        iArr3 = iArr;
                                        i19 = i17;
                                        i18 = i15;
                                        iArrCopyOf = iArr2;
                                        break;
                                    }
                                    if (y05Var12 != null) {
                                        while (iE5 == 0 && i11 > 0) {
                                            iE5 = y05Var12.E();
                                            iM = y05Var12.m();
                                            i11--;
                                        }
                                        iE5--;
                                    }
                                    iC = y40Var2.c();
                                    jArr6 = jArr3;
                                    iArr4 = iArr;
                                    long j24 = iC;
                                    j9 += j24;
                                    if (iC > i14) {
                                        i14 = iC;
                                    }
                                    if (z3) {
                                        i23 = i14;
                                        jArr7 = jArrCopyOf;
                                    } else {
                                        jArr6[i17] = j10;
                                        iArr4[i17] = iC;
                                        i23 = i14;
                                        jArr7 = jArrCopyOf;
                                        jArr7[i17] = j8 + ((long) iM);
                                        if (y05Var2 == null) {
                                            i24 = 1;
                                        } else {
                                            i24 = 0;
                                        }
                                        iArr2[i17] = i24;
                                        if (i17 == iE6) {
                                            iArr2[i17] = 1;
                                            arrayList4 = arrayList3;
                                            arrayList4.add(Integer.valueOf(i17));
                                        }
                                        if (y05Var2 != null && i17 == iE6 && (i13 = i13 - 1) > 0) {
                                            iE6 = y05Var2.E() - 1;
                                        }
                                        ArrayList arrayList8 = arrayList4;
                                        j8 += (long) i12;
                                        i16--;
                                        if (i16 != 0 && i10 > 0) {
                                            int iE14 = y05Var10.E();
                                            int iM8 = y05Var10.m();
                                            i10--;
                                            i16 = iE14;
                                            i12 = iM8;
                                        }
                                        j10 += j24;
                                        i15--;
                                        i17++;
                                        jArrCopyOf = jArr7;
                                        jArr3 = jArr6;
                                        iArr = iArr4;
                                        arrayList2 = arrayList8;
                                        iB2 = i22;
                                        i14 = i23;
                                    }
                                    arrayList4 = arrayList3;
                                    if (y05Var2 != null) {
                                        iE6 = y05Var2.E() - 1;
                                    }
                                    ArrayList arrayList9 = arrayList4;
                                    j8 += (long) i12;
                                    i16--;
                                    if (i16 != 0) {
                                    }
                                    j10 += j24;
                                    i15--;
                                    i17++;
                                    jArrCopyOf = jArr7;
                                    jArr3 = jArr6;
                                    iArr = iArr4;
                                    arrayList2 = arrayList9;
                                    iB2 = i22;
                                    i14 = i23;
                                }
                                long j25 = j8 + ((long) iM);
                                if (y05Var12 != null) {
                                    z7 = true;
                                    break;
                                }
                                while (true) {
                                    if (i11 > 0) {
                                        z7 = true;
                                        break;
                                    }
                                    if (y05Var12.E() != 0) {
                                        z7 = false;
                                        break;
                                    }
                                    y05Var12.m();
                                    i11--;
                                }
                                if (i13 == 0 || i16 != 0 || i18 != 0 || i10 != 0 || iE5 != 0 || !z7) {
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    dr0.r(sb, jd7VarA.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    dr0.r(sb, i16, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                                    sb.append(i10);
                                    sb.append(", remainingSamplesAtTimestampOffset ");
                                    sb.append(iE5);
                                    if (z7) {
                                        str2 = "";
                                    } else {
                                        str2 = ", ctts invalid";
                                    }
                                    sb.append(str2);
                                    q40.I("BoxParsers", sb.toString());
                                }
                                i20 = i19;
                                j11 = j25;
                                i21 = i14;
                                jArr5 = jArrCopyOf;
                                j12 = j9;
                            }
                            jArr8 = jArr4;
                            iArr5 = iArr3;
                            iArr6 = iArrCopyOf;
                            j13 = jd7VarA.f;
                            if (j13 > j2) {
                                jW7 = sq7.W(j12 * 8, 1000000L, j13, RoundingMode.HALF_DOWN);
                                if (jW7 > j2 && jW7 < 2147483647L) {
                                    te2 te2VarA4 = ue2Var6.a();
                                    te2VarA4.h = (int) jW7;
                                    jd7VarA = jd7VarA.a(new ue2(te2VarA4));
                                }
                            }
                            i25 = jd7VarA.b;
                            j14 = jd7VarA.c;
                            ue2Var3 = jd7VarA.g;
                            jArr9 = jd7VarA.j;
                            jArr10 = jd7VarA.i;
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            jW3 = sq7.W(j11, 1000000L, j14, roundingMode);
                            iArrP = ml6.P(arrayList3);
                            if (jArr10 == null) {
                                if (!z3) {
                                    sq7.V(jArr5, j14);
                                }
                                qd7Var2 = new qd7(jd7VarA, jArr8, iArr5, i21, jArr5, iArr6, iArrP, z6, jW3, i20);
                            } else {
                                jArr11 = jArr5;
                                if (z3) {
                                    jArr9.getClass();
                                    if (jArr10.length == 1 || jArr10[0] != j2) {
                                        for (i44 = 0; i44 < jArr10.length; i44++) {
                                            if (jArr9[i44] != -1) {
                                                j2 += jArr10[i44];
                                            }
                                        }
                                        jW6 = sq7.W(j2, 1000000L, jd7VarA.d, RoundingMode.DOWN);
                                    } else {
                                        jW6 = sq7.W(j11 - jArr9[0], 1000000L, jd7VarA.c, roundingMode);
                                    }
                                    qd7Var2 = new qd7(jd7VarA, jArr8, iArr5, i21, jArr11, iArr6, iArrP, z6, jW6, i20);
                                } else {
                                    if (jArr10.length == 1 || i25 != 1 || jArr11.length < 2) {
                                        j15 = j11;
                                        j16 = -1;
                                    } else {
                                        jArr9.getClass();
                                        long j26 = jArr9[0];
                                        j16 = -1;
                                        j15 = j11;
                                        long jW8 = sq7.W(jArr10[0], jd7VarA.c, jd7VarA.d, roundingMode) + j26;
                                        int length = jArr11.length - 1;
                                        int iJ = sq7.j(4, 0, length);
                                        int iJ2 = sq7.j(jArr11.length - 4, 0, length);
                                        if (jArr11[0] <= j26 && j26 < jArr11[iJ] && jArr11[iJ2] < jW8 && jW8 <= j15 + 2) {
                                            long jMax = Math.max(j2, j15 - jW8);
                                            long jW9 = sq7.W(j26 - jArr11[0], ue2Var3.G, jd7VarA.c, roundingMode);
                                            long jW10 = sq7.W(jMax, ue2Var3.G, jd7VarA.c, roundingMode);
                                            if ((jW9 != j2 || jW10 != j2) && jW9 <= 2147483647L && jW10 <= 2147483647L) {
                                                nl2Var.a = (int) jW9;
                                                nl2Var.b = (int) jW10;
                                                sq7.V(jArr11, j14);
                                                qd7Var2 = new qd7(jd7VarA, jArr8, iArr5, i21, jArr11, iArr6, iArrP, z6, sq7.W(jArr10[0], 1000000L, jd7VarA.d, roundingMode), i20);
                                            }
                                        }
                                        arrayList6.add(qd7Var);
                                    }
                                    if (jArr10.length == 1 || jArr10[0] != 0) {
                                        i26 = i20;
                                        if (i25 == 1) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        iArr7 = new int[jArr10.length];
                                        iArr8 = new int[jArr10.length];
                                        jArr9.getClass();
                                        i27 = 0;
                                        i28 = 0;
                                        z9 = false;
                                        i29 = 0;
                                        while (i28 < jArr10.length) {
                                            iArr12 = iArr8;
                                            j19 = jArr9[i28];
                                            if (j19 != j16) {
                                                i37 = i28;
                                                boolean z14 = z9;
                                                jW5 = sq7.W(jArr10[i28], jd7VarA.c, jd7VarA.d, RoundingMode.DOWN) + j19;
                                                iArr7[i37] = sq7.f(jArr11, j19, true);
                                                iB = sq7.b(jArr11, jW5, z8) - 1;
                                                i39 = 0;
                                                for (i38 = r5; i38 < jArr11.length; i38++) {
                                                    if (jArr11[i38] >= jW5) {
                                                        i39++;
                                                        if (i39 > ue2Var3.p) {
                                                            break;
                                                        }
                                                    } else {
                                                        iB = i38;
                                                    }
                                                }
                                                iArr12[i37] = iB + 1;
                                                i40 = iArr7[i37];
                                                while (true) {
                                                    i41 = iArr7[i37];
                                                    if (i41 > 0 || (iArr6[i41] & 1) != 0) {
                                                        break;
                                                        break;
                                                    }
                                                    iArr7[i37] = i41 - 1;
                                                }
                                                if (i41 == 0 && (iArr6[0] & 1) == 0) {
                                                    iArr7[i37] = i40;
                                                    while (true) {
                                                        i43 = iArr7[i37];
                                                        if (i43 < iArr12[i37] || (iArr6[i43] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr7[i37] = i43 + 1;
                                                    }
                                                }
                                                int i74 = iArr12[i37];
                                                i42 = iArr7[i37];
                                                int i75 = (i74 - i42) + i29;
                                                if (i27 != i42) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                z9 = z14 | z13;
                                                i29 = i75;
                                                i27 = i74;
                                            } else {
                                                i37 = i28;
                                            }
                                            i28 = i37 + 1;
                                            iArr8 = iArr12;
                                            z8 = z8;
                                        }
                                        iArr9 = iArr8;
                                        boolean z15 = z9;
                                        if (i29 != i26) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        z11 = z15 | z10;
                                        if (z11) {
                                            jArr12 = new long[i29];
                                        } else {
                                            jArr12 = jArr8;
                                        }
                                        if (z11) {
                                            iArr10 = new int[i29];
                                        } else {
                                            iArr10 = iArr5;
                                        }
                                        if (z11) {
                                            i21 = 0;
                                        }
                                        if (z11) {
                                            iArr11 = new int[i29];
                                        } else {
                                            iArr11 = iArr6;
                                        }
                                        if (z11) {
                                            arrayList5 = new ArrayList();
                                        } else {
                                            arrayList5 = arrayList3;
                                        }
                                        jArr13 = new long[i29];
                                        i30 = 0;
                                        z12 = false;
                                        i31 = 0;
                                        i32 = i21;
                                        j17 = 0;
                                        while (i30 < jArr10.length) {
                                            j18 = jArr9[i30];
                                            i33 = iArr7[i30];
                                            ue2 ue2Var7 = ue2Var3;
                                            i34 = iArr9[i30];
                                            long[] jArr19 = jArr10;
                                            if (z11) {
                                                int i76 = i34 - i33;
                                                System.arraycopy(jArr8, i33, jArr12, i31, i76);
                                                System.arraycopy(iArr5, i33, iArr10, i31, i76);
                                                System.arraycopy(iArr6, i33, iArr11, i31, i76);
                                            }
                                            i35 = i32;
                                            while (i33 < i34) {
                                                i36 = i33;
                                                int i77 = i34;
                                                long j27 = jd7VarA.d;
                                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                long jW11 = sq7.W(j17, 1000000L, j27, roundingMode2);
                                                jW4 = sq7.W(jArr11[i36] - j18, 1000000L, jd7VarA.c, roundingMode2);
                                                if (jW4 < 0) {
                                                    z12 = true;
                                                }
                                                jArr13[i31] = jW11 + jW4;
                                                if (z11 && iArr10[i31] > i35) {
                                                    i35 = iArr5[i36];
                                                }
                                                if (!z11 && !z6 && (iArr11[i31] & 1) != 0) {
                                                    arrayList5.add(Integer.valueOf(i31));
                                                }
                                                i31++;
                                                i33 = i36 + 1;
                                                i34 = i77;
                                            }
                                            j17 += jArr19[i30];
                                            i30++;
                                            i32 = i35;
                                            ue2Var3 = ue2Var7;
                                            jArr10 = jArr19;
                                        }
                                        ue2Var4 = ue2Var3;
                                        long jW12 = sq7.W(j17, 1000000L, jd7VarA.d, RoundingMode.DOWN);
                                        if (z12) {
                                            te2 te2VarA5 = ue2Var4.a();
                                            te2VarA5.s = true;
                                            jd7VarA = jd7VarA.a(new ue2(te2VarA5));
                                        }
                                        qd7Var = new qd7(jd7VarA, jArr12, iArr10, i32, jArr13, iArr11, ml6.P(arrayList5), z6, jW12, jArr12.length);
                                        arrayList6 = arrayList6;
                                    } else {
                                        jArr9.getClass();
                                        long j28 = jArr9[0];
                                        for (int i78 = 0; i78 < jArr11.length; i78++) {
                                            jArr11[i78] = sq7.W(jArr11[i78] - j28, 1000000L, jd7VarA.c, RoundingMode.DOWN);
                                        }
                                        qd7Var2 = new qd7(jd7VarA, jArr8, iArr5, i21, jArr11, iArr6, iArrP, z6, sq7.W(j15 - j28, 1000000L, jd7VarA.c, RoundingMode.DOWN), i20);
                                    }
                                    arrayList6.add(qd7Var);
                                }
                            }
                            qd7Var = qd7Var2;
                        } else {
                            iE3 = 0;
                        }
                        iE4 = -1;
                        iA = y40Var.a();
                        y40Var2 = y40Var;
                        String str8 = ue2Var6.n;
                        if (iA == -1) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        arrayList2 = new ArrayList();
                        if (y05Var11 == null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5) {
                            i45 = w40Var.a;
                            jArr14 = new long[i45];
                            iArr13 = new int[i45];
                            while (w40Var.a()) {
                                int i610 = w40Var.b;
                                jArr14[i610] = w40Var.d;
                                iArr13[i610] = w40Var.c;
                            }
                            j20 = iE13;
                            i46 = 8192 / iA;
                            iG = 0;
                            while (i47 < i45) {
                                iG += sq7.g(iArr13[i47], i46);
                            }
                            jArr15 = new long[iG];
                            iArr3 = new int[iG];
                            jArr5 = new long[iG];
                            iArrCopyOf = new int[iG];
                            i48 = 0;
                            i49 = 0;
                            i50 = 0;
                            i51 = 0;
                            i52 = 0;
                            while (i48 < i45) {
                                int i611 = iArr13[i48];
                                j21 = jArr14[i48];
                                int i612 = i52;
                                int i613 = i45;
                                i53 = i51;
                                i54 = i612;
                                int i614 = i48;
                                i55 = i611;
                                while (i55 > 0) {
                                    int iMin2 = Math.min(i46, i55);
                                    jArr15[i54] = j21;
                                    int i615 = i46;
                                    int i616 = iA * iMin2;
                                    iArr3[i54] = i616;
                                    i50 += i616;
                                    int iMax2 = Math.max(i53, i616);
                                    jArr5[i54] = ((long) i49) * j20;
                                    iArrCopyOf[i54] = 1;
                                    j21 += (long) iArr3[i54];
                                    i49 += iMin2;
                                    i55 -= iMin2;
                                    i54++;
                                    i46 = i615;
                                    i53 = iMax2;
                                }
                                int i79 = i46;
                                i48 = i614 + 1;
                                int i710 = i54;
                                i51 = i53;
                                i45 = i613;
                                i52 = i710;
                                i46 = i79;
                            }
                            long j29 = j20 * ((long) i49);
                            j12 = i50;
                            if (z3) {
                                jArr4 = new long[0];
                            } else {
                                jArr4 = jArr15;
                            }
                            if (z3) {
                                iArr3 = new int[0];
                            }
                            if (z3) {
                                jArr5 = new long[0];
                            }
                            if (z3) {
                                iArrCopyOf = new int[0];
                            }
                            arrayList3 = arrayList2;
                            j11 = j29;
                            i20 = iG;
                            i21 = i51;
                        } else {
                            if (z3) {
                                jArr3 = new long[0];
                            } else {
                                jArr3 = new long[iB2];
                            }
                            if (z3) {
                                iArr = new int[0];
                            } else {
                                iArr = new int[iB2];
                            }
                            if (z3) {
                                jArrCopyOf = new long[0];
                            } else {
                                jArrCopyOf = new long[iB2];
                            }
                            int i711 = iE3;
                            if (z3) {
                                iArr2 = new int[0];
                            } else {
                                iArr2 = new int[iB2];
                            }
                            i10 = iE11;
                            i11 = iE2;
                            i12 = iE13;
                            i13 = i711;
                            j8 = j2;
                            j9 = j8;
                            j10 = j9;
                            i14 = 0;
                            iM = 0;
                            i15 = 0;
                            iE5 = 0;
                            i16 = iE12;
                            iE6 = iE4;
                            y05Var2 = y05Var11;
                            i17 = 0;
                            while (true) {
                                if (i17 < iB2) {
                                    arrayList3 = arrayList2;
                                    jArr4 = jArr3;
                                    iArrCopyOf = iArr2;
                                    i18 = i15;
                                    iArr3 = iArr;
                                    i19 = iB2;
                                    break;
                                }
                                zA = true;
                                while (i15 == 0) {
                                    zA = w40Var.a();
                                    if (zA) {
                                        break;
                                        break;
                                    }
                                    j10 = w40Var.d;
                                    i15 = w40Var.c;
                                    arrayList2 = arrayList2;
                                    iB2 = iB2;
                                }
                                i22 = iB2;
                                arrayList3 = arrayList2;
                                if (!zA) {
                                    q40.I("BoxParsers", "Unexpected end of chunk data");
                                    if (z3) {
                                        jArr4 = jArr3;
                                        iArr3 = iArr;
                                        i19 = i17;
                                        i18 = i15;
                                        iArrCopyOf = iArr2;
                                        break;
                                    }
                                    long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i17);
                                    int[] iArrCopyOf3 = Arrays.copyOf(iArr, i17);
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i17);
                                    int i712 = i17;
                                    iArrCopyOf = Arrays.copyOf(iArr2, i17);
                                    i19 = i712;
                                    jArr4 = jArrCopyOf3;
                                    iArr3 = iArrCopyOf3;
                                    i18 = i15;
                                    break;
                                }
                                if (y05Var12 != null) {
                                    while (iE5 == 0) {
                                        iE5 = y05Var12.E();
                                        iM = y05Var12.m();
                                        i11--;
                                    }
                                    iE5--;
                                }
                                iC = y40Var2.c();
                                jArr6 = jArr3;
                                iArr4 = iArr;
                                long j210 = iC;
                                j9 += j210;
                                if (iC > i14) {
                                    i14 = iC;
                                }
                                if (z3) {
                                    jArr6[i17] = j10;
                                    iArr4[i17] = iC;
                                    i23 = i14;
                                    jArr7 = jArrCopyOf;
                                    jArr7[i17] = j8 + ((long) iM);
                                    if (y05Var2 == null) {
                                        i24 = 1;
                                    } else {
                                        i24 = 0;
                                    }
                                    iArr2[i17] = i24;
                                    if (i17 == iE6) {
                                        iArr2[i17] = 1;
                                        arrayList4 = arrayList3;
                                        arrayList4.add(Integer.valueOf(i17));
                                    }
                                    if (y05Var2 != null) {
                                        iE6 = y05Var2.E() - 1;
                                    }
                                    ArrayList arrayList10 = arrayList4;
                                    j8 += (long) i12;
                                    i16--;
                                    if (i16 != 0) {
                                    }
                                    j10 += j210;
                                    i15--;
                                    i17++;
                                    jArrCopyOf = jArr7;
                                    jArr3 = jArr6;
                                    iArr = iArr4;
                                    arrayList2 = arrayList10;
                                    iB2 = i22;
                                    i14 = i23;
                                } else {
                                    i23 = i14;
                                    jArr7 = jArrCopyOf;
                                }
                                arrayList4 = arrayList3;
                                if (y05Var2 != null) {
                                    iE6 = y05Var2.E() - 1;
                                }
                                ArrayList arrayList11 = arrayList4;
                                j8 += (long) i12;
                                i16--;
                                if (i16 != 0) {
                                }
                                j10 += j210;
                                i15--;
                                i17++;
                                jArrCopyOf = jArr7;
                                jArr3 = jArr6;
                                iArr = iArr4;
                                arrayList2 = arrayList11;
                                iB2 = i22;
                                i14 = i23;
                            }
                            long j211 = j8 + ((long) iM);
                            if (y05Var12 != null) {
                                z7 = true;
                                break;
                            }
                            while (true) {
                                if (i11 > 0) {
                                    z7 = true;
                                    break;
                                }
                                if (y05Var12.E() != 0) {
                                    z7 = false;
                                    break;
                                }
                                y05Var12.m();
                                i11--;
                            }
                            if (i13 == 0) {
                                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                dr0.r(sb2, jd7VarA.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                dr0.r(sb2, i16, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                                sb2.append(i10);
                                sb2.append(", remainingSamplesAtTimestampOffset ");
                                sb2.append(iE5);
                                if (z7) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb2.append(str2);
                                q40.I("BoxParsers", sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                dr0.r(sb3, jd7VarA.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                dr0.r(sb3, i16, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                                sb3.append(i10);
                                sb3.append(", remainingSamplesAtTimestampOffset ");
                                sb3.append(iE5);
                                if (z7) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb3.append(str2);
                                q40.I("BoxParsers", sb3.toString());
                            }
                            i20 = i19;
                            j11 = j211;
                            i21 = i14;
                            jArr5 = jArrCopyOf;
                            j12 = j9;
                        }
                        jArr8 = jArr4;
                        iArr5 = iArr3;
                        iArr6 = iArrCopyOf;
                        j13 = jd7VarA.f;
                        if (j13 > j2) {
                            jW7 = sq7.W(j12 * 8, 1000000L, j13, RoundingMode.HALF_DOWN);
                            if (jW7 > j2) {
                                te2 te2VarA6 = ue2Var6.a();
                                te2VarA6.h = (int) jW7;
                                jd7VarA = jd7VarA.a(new ue2(te2VarA6));
                            }
                        }
                        i25 = jd7VarA.b;
                        j14 = jd7VarA.c;
                        ue2Var3 = jd7VarA.g;
                        jArr9 = jd7VarA.j;
                        jArr10 = jd7VarA.i;
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        jW3 = sq7.W(j11, 1000000L, j14, roundingMode3);
                        iArrP = ml6.P(arrayList3);
                        if (jArr10 == null) {
                            if (!z3) {
                                sq7.V(jArr5, j14);
                            }
                            qd7Var2 = new qd7(jd7VarA, jArr8, iArr5, i21, jArr5, iArr6, iArrP, z6, jW3, i20);
                        } else {
                            jArr11 = jArr5;
                            if (z3) {
                                jArr9.getClass();
                                if (jArr10.length == 1) {
                                    while (i44 < jArr10.length) {
                                        if (jArr9[i44] != -1) {
                                            j2 += jArr10[i44];
                                        }
                                    }
                                    jW6 = sq7.W(j2, 1000000L, jd7VarA.d, RoundingMode.DOWN);
                                } else {
                                    while (i44 < jArr10.length) {
                                        if (jArr9[i44] != -1) {
                                            j2 += jArr10[i44];
                                        }
                                    }
                                    jW6 = sq7.W(j2, 1000000L, jd7VarA.d, RoundingMode.DOWN);
                                }
                                qd7Var2 = new qd7(jd7VarA, jArr8, iArr5, i21, jArr11, iArr6, iArrP, z6, jW6, i20);
                            } else if (jArr10.length == 1) {
                                j15 = j11;
                                j16 = -1;
                                if (jArr10.length == 1) {
                                }
                                i26 = i20;
                                if (i25 == 1) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                iArr7 = new int[jArr10.length];
                                iArr8 = new int[jArr10.length];
                                jArr9.getClass();
                                i27 = 0;
                                i28 = 0;
                                z9 = false;
                                i29 = 0;
                                while (i28 < jArr10.length) {
                                    iArr12 = iArr8;
                                    j19 = jArr9[i28];
                                    if (j19 != j16) {
                                        i37 = i28;
                                        boolean z16 = z9;
                                        jW5 = sq7.W(jArr10[i28], jd7VarA.c, jd7VarA.d, RoundingMode.DOWN) + j19;
                                        iArr7[i37] = sq7.f(jArr11, j19, true);
                                        iB = sq7.b(jArr11, jW5, z8) - 1;
                                        i39 = 0;
                                        while (i38 < jArr11.length) {
                                            if (jArr11[i38] >= jW5) {
                                                i39++;
                                                if (i39 > ue2Var3.p) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                iB = i38;
                                            }
                                        }
                                        iArr12[i37] = iB + 1;
                                        i40 = iArr7[i37];
                                        while (true) {
                                            i41 = iArr7[i37];
                                            if (i41 > 0) {
                                                break;
                                            }
                                            iArr7[i37] = i41 - 1;
                                        }
                                        if (i41 == 0) {
                                            iArr7[i37] = i40;
                                            while (true) {
                                                i43 = iArr7[i37];
                                                if (i43 < iArr12[i37]) {
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i37] = i43 + 1;
                                            }
                                        }
                                        int i713 = iArr12[i37];
                                        i42 = iArr7[i37];
                                        int i714 = (i713 - i42) + i29;
                                        if (i27 != i42) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        z9 = z16 | z13;
                                        i29 = i714;
                                        i27 = i713;
                                    } else {
                                        i37 = i28;
                                    }
                                    i28 = i37 + 1;
                                    iArr8 = iArr12;
                                    z8 = z8;
                                }
                                iArr9 = iArr8;
                                boolean z17 = z9;
                                if (i29 != i26) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z17 | z10;
                                if (z11) {
                                    jArr12 = new long[i29];
                                } else {
                                    jArr12 = jArr8;
                                }
                                if (z11) {
                                    iArr10 = new int[i29];
                                } else {
                                    iArr10 = iArr5;
                                }
                                if (z11) {
                                    i21 = 0;
                                }
                                if (z11) {
                                    iArr11 = new int[i29];
                                } else {
                                    iArr11 = iArr6;
                                }
                                if (z11) {
                                    arrayList5 = new ArrayList();
                                } else {
                                    arrayList5 = arrayList3;
                                }
                                jArr13 = new long[i29];
                                i30 = 0;
                                z12 = false;
                                i31 = 0;
                                i32 = i21;
                                j17 = 0;
                                while (i30 < jArr10.length) {
                                    j18 = jArr9[i30];
                                    i33 = iArr7[i30];
                                    ue2 ue2Var8 = ue2Var3;
                                    i34 = iArr9[i30];
                                    long[] jArr110 = jArr10;
                                    if (z11) {
                                        int i715 = i34 - i33;
                                        System.arraycopy(jArr8, i33, jArr12, i31, i715);
                                        System.arraycopy(iArr5, i33, iArr10, i31, i715);
                                        System.arraycopy(iArr6, i33, iArr11, i31, i715);
                                    }
                                    i35 = i32;
                                    while (i33 < i34) {
                                        i36 = i33;
                                        int i716 = i34;
                                        long j212 = jd7VarA.d;
                                        RoundingMode roundingMode4 = RoundingMode.DOWN;
                                        long jW13 = sq7.W(j17, 1000000L, j212, roundingMode4);
                                        jW4 = sq7.W(jArr11[i36] - j18, 1000000L, jd7VarA.c, roundingMode4);
                                        if (jW4 < 0) {
                                            z12 = true;
                                        }
                                        jArr13[i31] = jW13 + jW4;
                                        if (z11) {
                                            i35 = iArr5[i36];
                                        }
                                        if (!z11) {
                                        }
                                        i31++;
                                        i33 = i36 + 1;
                                        i34 = i716;
                                    }
                                    j17 += jArr110[i30];
                                    i30++;
                                    i32 = i35;
                                    ue2Var3 = ue2Var8;
                                    jArr10 = jArr110;
                                }
                                ue2Var4 = ue2Var3;
                                long jW14 = sq7.W(j17, 1000000L, jd7VarA.d, RoundingMode.DOWN);
                                if (z12) {
                                    te2 te2VarA7 = ue2Var4.a();
                                    te2VarA7.s = true;
                                    jd7VarA = jd7VarA.a(new ue2(te2VarA7));
                                }
                                qd7Var = new qd7(jd7VarA, jArr12, iArr10, i32, jArr13, iArr11, ml6.P(arrayList5), z6, jW14, jArr12.length);
                                arrayList6 = arrayList6;
                                arrayList6.add(qd7Var);
                            } else {
                                j15 = j11;
                                j16 = -1;
                                if (jArr10.length == 1) {
                                }
                                i26 = i20;
                                if (i25 == 1) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                iArr7 = new int[jArr10.length];
                                iArr8 = new int[jArr10.length];
                                jArr9.getClass();
                                i27 = 0;
                                i28 = 0;
                                z9 = false;
                                i29 = 0;
                                while (i28 < jArr10.length) {
                                    iArr12 = iArr8;
                                    j19 = jArr9[i28];
                                    if (j19 != j16) {
                                        i37 = i28;
                                        boolean z18 = z9;
                                        jW5 = sq7.W(jArr10[i28], jd7VarA.c, jd7VarA.d, RoundingMode.DOWN) + j19;
                                        iArr7[i37] = sq7.f(jArr11, j19, true);
                                        iB = sq7.b(jArr11, jW5, z8) - 1;
                                        i39 = 0;
                                        while (i38 < jArr11.length) {
                                            if (jArr11[i38] >= jW5) {
                                                i39++;
                                                if (i39 > ue2Var3.p) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                iB = i38;
                                            }
                                        }
                                        iArr12[i37] = iB + 1;
                                        i40 = iArr7[i37];
                                        while (true) {
                                            i41 = iArr7[i37];
                                            if (i41 > 0) {
                                                break;
                                                break;
                                            }
                                            iArr7[i37] = i41 - 1;
                                        }
                                        if (i41 == 0) {
                                            iArr7[i37] = i40;
                                            while (true) {
                                                i43 = iArr7[i37];
                                                if (i43 < iArr12[i37]) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i37] = i43 + 1;
                                            }
                                        }
                                        int i717 = iArr12[i37];
                                        i42 = iArr7[i37];
                                        int i718 = (i717 - i42) + i29;
                                        if (i27 != i42) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        z9 = z18 | z13;
                                        i29 = i718;
                                        i27 = i717;
                                    } else {
                                        i37 = i28;
                                    }
                                    i28 = i37 + 1;
                                    iArr8 = iArr12;
                                    z8 = z8;
                                }
                                iArr9 = iArr8;
                                boolean z19 = z9;
                                if (i29 != i26) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 = z19 | z10;
                                if (z11) {
                                    jArr12 = new long[i29];
                                } else {
                                    jArr12 = jArr8;
                                }
                                if (z11) {
                                    iArr10 = new int[i29];
                                } else {
                                    iArr10 = iArr5;
                                }
                                if (z11) {
                                    i21 = 0;
                                }
                                if (z11) {
                                    iArr11 = new int[i29];
                                } else {
                                    iArr11 = iArr6;
                                }
                                if (z11) {
                                    arrayList5 = new ArrayList();
                                } else {
                                    arrayList5 = arrayList3;
                                }
                                jArr13 = new long[i29];
                                i30 = 0;
                                z12 = false;
                                i31 = 0;
                                i32 = i21;
                                j17 = 0;
                                while (i30 < jArr10.length) {
                                    j18 = jArr9[i30];
                                    i33 = iArr7[i30];
                                    ue2 ue2Var9 = ue2Var3;
                                    i34 = iArr9[i30];
                                    long[] jArr111 = jArr10;
                                    if (z11) {
                                        int i719 = i34 - i33;
                                        System.arraycopy(jArr8, i33, jArr12, i31, i719);
                                        System.arraycopy(iArr5, i33, iArr10, i31, i719);
                                        System.arraycopy(iArr6, i33, iArr11, i31, i719);
                                    }
                                    i35 = i32;
                                    while (i33 < i34) {
                                        i36 = i33;
                                        int i7110 = i34;
                                        long j213 = jd7VarA.d;
                                        RoundingMode roundingMode5 = RoundingMode.DOWN;
                                        long jW15 = sq7.W(j17, 1000000L, j213, roundingMode5);
                                        jW4 = sq7.W(jArr11[i36] - j18, 1000000L, jd7VarA.c, roundingMode5);
                                        if (jW4 < 0) {
                                            z12 = true;
                                        }
                                        jArr13[i31] = jW15 + jW4;
                                        if (z11) {
                                            i35 = iArr5[i36];
                                        }
                                        if (!z11) {
                                        }
                                        i31++;
                                        i33 = i36 + 1;
                                        i34 = i7110;
                                    }
                                    j17 += jArr111[i30];
                                    i30++;
                                    i32 = i35;
                                    ue2Var3 = ue2Var9;
                                    jArr10 = jArr111;
                                }
                                ue2Var4 = ue2Var3;
                                long jW16 = sq7.W(j17, 1000000L, jd7VarA.d, RoundingMode.DOWN);
                                if (z12) {
                                    te2 te2VarA8 = ue2Var4.a();
                                    te2VarA8.s = true;
                                    jd7VarA = jd7VarA.a(new ue2(te2VarA8));
                                }
                                qd7Var = new qd7(jd7VarA, jArr12, iArr10, i32, jArr13, iArr11, ml6.P(arrayList5), z6, jW16, jArr12.length);
                                arrayList6 = arrayList6;
                                arrayList6.add(qd7Var);
                            }
                        }
                        qd7Var = qd7Var2;
                    }
                    arrayList6.add(qd7Var);
                }
            }
            i56 = i2 + 1;
            ug4Var2 = ug4Var;
            arrayList6 = arrayList6;
        }
        return arrayList6;
    }

    /* JADX WARN: Code duplicated, block: B:202:0x0351 */
    public static jd4 k(vg4 vg4Var) {
        int i;
        boolean z;
        jd4 jd4Var;
        jd4 jd4Var2;
        int iB;
        jd4 jd4Var3;
        Object objH;
        y05 y05Var = vg4Var.z;
        int i2 = 8;
        y05Var.N(8);
        boolean z2 = false;
        jd4 jd4Var4 = new jd4(new fd4[0]);
        while (y05Var.a() >= i2) {
            int i3 = y05Var.b;
            int iM = y05Var.m();
            int iM2 = y05Var.m();
            String str = null;
            if (iM2 == 1835365473) {
                y05Var.N(i3);
                int i4 = i3 + iM;
                y05Var.O(i2);
                a(y05Var);
                while (true) {
                    int i5 = y05Var.b;
                    if (i5 < i4) {
                        int iM3 = y05Var.m();
                        if (y05Var.m() == 1768715124) {
                            y05Var.N(i5);
                            int i6 = i5 + iM3;
                            y05Var.O(i2);
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                int i7 = y05Var.b;
                                if (i7 >= i6) {
                                    break;
                                }
                                int iM4 = y05Var.m() + i7;
                                int iM5 = y05Var.m();
                                int i8 = (iM5 >> 24) & 255;
                                try {
                                    if (i8 == 169 || i8 == 253) {
                                        int i9 = 16777215 & iM5;
                                        if (i9 == 6516084) {
                                            int iM6 = y05Var.m();
                                            if (y05Var.m() == 1684108385) {
                                                y05Var.O(8);
                                                String strW = y05Var.w(iM6 - 16);
                                                objH = new om0("und", strW, strW);
                                            } else {
                                                q40.I("MetadataUtil", "Failed to parse comment attribute: ".concat(w50.g(iM5)));
                                                objH = null;
                                            }
                                            y05Var.N(iM4);
                                        } else if (i9 == 7233901 || i9 == 7631467) {
                                            objH = j93.H(iM5, y05Var, "TIT2");
                                            y05Var.N(iM4);
                                        } else if (i9 == 6516589 || i9 == 7828084) {
                                            objH = j93.H(iM5, y05Var, "TCOM");
                                            y05Var.N(iM4);
                                        } else if (i9 == 6578553) {
                                            objH = j93.H(iM5, y05Var, "TDRC");
                                            y05Var.N(iM4);
                                        } else if (i9 == 4280916) {
                                            objH = j93.H(iM5, y05Var, "TPE1");
                                            y05Var.N(iM4);
                                        } else if (i9 == 7630703) {
                                            objH = j93.H(iM5, y05Var, "TSSE");
                                            y05Var.N(iM4);
                                        } else if (i9 == 6384738) {
                                            objH = j93.H(iM5, y05Var, "TALB");
                                            y05Var.N(iM4);
                                        } else if (i9 == 7108978) {
                                            objH = j93.H(iM5, y05Var, "USLT");
                                            y05Var.N(iM4);
                                        } else if (i9 == 6776174) {
                                            objH = j93.H(iM5, y05Var, "TCON");
                                            y05Var.N(iM4);
                                        } else if (i9 == 6779504) {
                                            objH = j93.H(iM5, y05Var, "TIT1");
                                            y05Var.N(iM4);
                                        } else if (i9 == 7173742) {
                                            objH = j93.H(iM5, y05Var, "MVNM");
                                            y05Var.N(iM4);
                                        } else if (i9 == 7173737) {
                                            Object objG = j93.G(iM5, "MVIN", y05Var, true, false);
                                            y05Var.N(iM4);
                                            objH = objG;
                                        } else {
                                            q40.j("MetadataUtil", "Skipped unknown metadata entry: ".concat(w50.g(iM5)));
                                            y05Var.N(iM4);
                                            objH = null;
                                        }
                                    } else {
                                        if (iM5 == 1735291493) {
                                            String strA = uy2.a(j93.F(y05Var) - 1);
                                            if (strA != null) {
                                                objH = new a97("TCON", str, e33.o(strA));
                                            } else {
                                                q40.I("MetadataUtil", "Failed to parse standard genre code");
                                                objH = str;
                                            }
                                        } else if (iM5 == 1684632427) {
                                            objH = j93.E(iM5, y05Var, "TPOS");
                                        } else if (iM5 == 1953655662) {
                                            objH = j93.E(iM5, y05Var, "TRCK");
                                        } else if (iM5 == 1953329263) {
                                            objH = j93.G(iM5, "TBPM", y05Var, true, z2);
                                        } else if (iM5 == 1668311404) {
                                            objH = j93.G(iM5, "TCMP", y05Var, true, true);
                                        } else if (iM5 == 1668249202) {
                                            objH = j93.D(y05Var);
                                        } else if (iM5 == 1631670868) {
                                            objH = j93.H(iM5, y05Var, "TPE2");
                                        } else if (iM5 == 1936682605) {
                                            objH = j93.H(iM5, y05Var, "TSOT");
                                        } else if (iM5 == 1936679276) {
                                            objH = j93.H(iM5, y05Var, "TSOA");
                                        } else if (iM5 == 1936679282) {
                                            objH = j93.H(iM5, y05Var, "TSOP");
                                        } else if (iM5 == 1936679265) {
                                            objH = j93.H(iM5, y05Var, "TSO2");
                                        } else if (iM5 == 1936679791) {
                                            objH = j93.H(iM5, y05Var, "TSOC");
                                        } else if (iM5 == 1920233063) {
                                            objH = j93.G(iM5, "ITUNESADVISORY", y05Var, z2, z2);
                                        } else if (iM5 == 1885823344) {
                                            objH = j93.G(iM5, "ITUNESGAPLESS", y05Var, z2, true);
                                        } else if (iM5 == 1936683886) {
                                            objH = j93.H(iM5, y05Var, "TVSHOWSORT");
                                        } else if (iM5 == 1953919848) {
                                            objH = j93.H(iM5, y05Var, "TVSHOW");
                                        } else if (iM5 == 757935405) {
                                            String strW2 = str;
                                            String strW3 = strW2;
                                            int i10 = -1;
                                            int i11 = -1;
                                            while (true) {
                                                int i12 = y05Var.b;
                                                if (i12 >= iM4) {
                                                    break;
                                                }
                                                int iM7 = y05Var.m();
                                                int iM8 = y05Var.m();
                                                y05Var.O(4);
                                                if (iM8 == 1835360622) {
                                                    strW2 = y05Var.w(iM7 - 12);
                                                } else if (iM8 == 1851878757) {
                                                    strW3 = y05Var.w(iM7 - 12);
                                                } else {
                                                    if (iM8 == 1684108385) {
                                                        i10 = i12;
                                                        i11 = iM7;
                                                    }
                                                    y05Var.O(iM7 - 12);
                                                }
                                            }
                                            if (strW2 == null || strW3 == null || i10 == -1) {
                                                objH = null;
                                            } else {
                                                y05Var.N(i10);
                                                y05Var.O(16);
                                                objH = new b73(strW2, strW3, y05Var.w(i11 - 16));
                                            }
                                            y05Var.N(iM4);
                                        } else {
                                            q40.j("MetadataUtil", "Skipped unknown metadata entry: ".concat(w50.g(iM5)));
                                            y05Var.N(iM4);
                                            objH = null;
                                        }
                                        y05Var.N(iM4);
                                    }
                                    if (objH != null) {
                                        arrayList.add(objH);
                                    }
                                    z2 = false;
                                    str = null;
                                } catch (Throwable th) {
                                    y05Var.N(iM4);
                                    throw th;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                jd4Var3 = new jd4(arrayList);
                                break;
                            }
                            break;
                        }
                        y05Var.N(i5 + iM3);
                        i2 = 8;
                        z2 = false;
                        str = null;
                    }
                    jd4Var3 = null;
                    break;
                }
                jd4Var4 = jd4Var4.b(jd4Var3);
                i = 8;
            } else if (iM2 == 1936553057) {
                y05Var.N(i3);
                int i13 = i3 + iM;
                y05Var.O(12);
                while (true) {
                    int i14 = y05Var.b;
                    if (i14 < i13) {
                        int iM9 = y05Var.m();
                        if (y05Var.m() == 1935766900) {
                            if (iM9 >= 16) {
                                y05Var.O(4);
                                int i15 = -1;
                                int i16 = 0;
                                for (int i17 = 0; i17 < 2; i17++) {
                                    int iA = y05Var.A();
                                    int iA2 = y05Var.A();
                                    if (iA == 0) {
                                        i15 = iA2;
                                    } else if (iA == 1) {
                                        i16 = iA2;
                                    }
                                }
                                if (i15 == 12) {
                                    iB = 240;
                                    i = 8;
                                } else if (i15 == 13) {
                                    iB = 120;
                                    i = 8;
                                } else if (i15 != 21) {
                                    iB = -2147483647;
                                    i = 8;
                                } else {
                                    i = 8;
                                    if (y05Var.a() < 8 || y05Var.b + 8 > i13) {
                                        iB = -2147483647;
                                    } else {
                                        int iM10 = y05Var.m();
                                        int iM11 = y05Var.m();
                                        if (iM10 < 12 || iM11 != 1936877170) {
                                            iB = -2147483647;
                                        } else {
                                            iB = y05Var.B();
                                        }
                                    }
                                }
                                if (iB != -2147483647) {
                                    jd4Var2 = new jd4(new fd4[]{new ds6(iB, i16)});
                                    break;
                                }
                                break;
                            }
                            jd4Var2 = null;
                            i = 8;
                            break;
                        }
                        y05Var.N(i14 + iM9);
                    } else {
                        i = 8;
                    }
                    jd4Var2 = null;
                    break;
                }
                jd4Var4 = jd4Var4.b(jd4Var2);
            } else {
                i = 8;
                if (iM2 == -1451722374) {
                    short sX = y05Var.x();
                    y05Var.O(2);
                    String strY = y05Var.y(sX, StandardCharsets.UTF_8);
                    int iMax = Math.max(strY.lastIndexOf(43), strY.lastIndexOf(45));
                    try {
                        try {
                            zg4 zg4Var = new zg4(Float.parseFloat(strY.substring(0, iMax)), Float.parseFloat(strY.substring(iMax, strY.length() - 1)));
                            fd4[] fd4VarArr = new fd4[1];
                            z = false;
                            try {
                                fd4VarArr[0] = zg4Var;
                                jd4Var = new jd4(fd4VarArr);
                            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                jd4Var = null;
                            }
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                            z = false;
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                        z = false;
                    }
                    jd4Var4 = jd4Var4.b(jd4Var);
                }
                y05Var.N(i3 + iM);
                i2 = i;
                z2 = z;
            }
            z = false;
            y05Var.N(i3 + iM);
            i2 = i;
            z2 = z;
        }
        return jd4Var4;
    }
}
