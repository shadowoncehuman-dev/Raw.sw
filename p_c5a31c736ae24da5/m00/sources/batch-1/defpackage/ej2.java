package defpackage;

import android.content.Intent;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ej2 implements dy7 {
    public static volatile uo4 a;
    public static final int[] b = {48000, 44100, 16000, 22050, 8000};
    public static final byte[] c = {0, 0, 0, 1};
    public static final float[] d = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object e = new Object();
    public static int[] f = new int[10];
    public static final Object g = new Object();
    public static boolean h;
    public static int i;

    public static Lazy A(fq3 fq3Var, pj2 pj2Var) {
        so4 so4Var = so4.K;
        pj2Var.getClass();
        int iOrdinal = fq3Var.ordinal();
        if (iOrdinal == 0) {
            return new z47(pj2Var);
        }
        if (iOrdinal == 1) {
            nc6 nc6Var = new nc6();
            nc6Var.x = pj2Var;
            nc6Var.y = so4Var;
            return nc6Var;
        }
        if (iOrdinal != 2) {
            c82.b();
            return null;
        }
        um7 um7Var = new um7();
        um7Var.x = pj2Var;
        um7Var.y = so4Var;
        return um7Var;
    }

    public static int B(ue2 ue2Var) {
        String strQ = q(ue2Var);
        if (Objects.equals(strQ, "video/avc")) {
            return 1;
        }
        return Objects.equals(strQ, "video/hevc") ? 2 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0062 */
    /* JADX WARN: Code duplicated, block: B:109:0x0068 */
    /* JADX WARN: Code duplicated, block: B:15:0x0043 */
    /* JADX WARN: Code duplicated, block: B:17:0x004c */
    /* JADX WARN: Code duplicated, block: B:20:0x005b */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:54:0x0103 */
    /* JADX WARN: Code duplicated, block: B:56:0x010d */
    /* JADX WARN: Code duplicated, block: B:58:0x0115 */
    /* JADX WARN: Code duplicated, block: B:59:0x011c */
    /* JADX WARN: Code duplicated, block: B:61:0x0124 */
    /* JADX WARN: Code duplicated, block: B:63:0x012f */
    /* JADX WARN: Code duplicated, block: B:65:0x0138 */
    /* JADX WARN: Code duplicated, block: B:66:0x013d */
    /* JADX WARN: Code duplicated, block: B:68:0x0145 */
    /* JADX WARN: Code duplicated, block: B:69:0x014c */
    /* JADX WARN: Code duplicated, block: B:71:0x0154 */
    /* JADX WARN: Code duplicated, block: B:72:0x015b */
    /* JADX WARN: Code duplicated, block: B:74:0x0163 */
    /* JADX WARN: Code duplicated, block: B:75:0x016a */
    /* JADX WARN: Code duplicated, block: B:77:0x0172 */
    /* JADX WARN: Code duplicated, block: B:78:0x017a */
    /* JADX WARN: Code duplicated, block: B:80:0x0182 */
    /* JADX WARN: Code duplicated, block: B:81:0x0188 */
    /* JADX WARN: Code duplicated, block: B:83:0x0191 */
    /* JADX WARN: Code duplicated, block: B:84:0x019a */
    /* JADX WARN: Code duplicated, block: B:86:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab */
    /* JADX WARN: Code duplicated, block: B:89:0x01b3 */
    public static aa0 C(fr2 fr2Var) {
        int i2;
        int length;
        boolean z;
        int length2;
        int i3;
        String string;
        String string2;
        fr2 fr2Var2 = fr2Var;
        int size = fr2Var2.size();
        boolean z2 = true;
        boolean z3 = true;
        int i4 = 0;
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        int iX = -1;
        int iX2 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int iX3 = -1;
        int iX4 = -1;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i4 < size) {
            String strB = fr2Var2.b(i4);
            String strF = fr2Var2.f(i4);
            if (u17.b0(strB, "Cache-Control", z2)) {
                if (str == null) {
                    str = strF;
                }
                i2 = 0;
                while (i2 < strF.length()) {
                    length = strF.length();
                    z = z2;
                    length2 = i2;
                    while (true) {
                        if (length2 < length) {
                            i3 = size;
                            length2 = strF.length();
                            break;
                        }
                        i3 = size;
                        if (m17.k0("=,;", strF.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i3;
                    }
                    string = m17.O0(strF.substring(i2, length2)).toString();
                    if (length2 != strF.length() || strF.charAt(length2) == ',' || strF.charAt(length2) == ';') {
                        i2 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = rq7.a;
                        int length4 = strF.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strF.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strF.length();
                                break;
                            }
                        }
                        if (length3 >= strF.length() || strF.charAt(length3) != '\"') {
                            int length5 = strF.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strF.length();
                                    break;
                                }
                                int i5 = length5;
                                if (m17.k0(",;", strF.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i5;
                            }
                            int i6 = length6;
                            string2 = m17.O0(strF.substring(length3, length6)).toString();
                            i2 = i6;
                        } else {
                            int i7 = length3 + 1;
                            int iP0 = m17.p0(strF, '\"', i7, 4);
                            string2 = strF.substring(i7, iP0);
                            i2 = iP0 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = z;
                        z4 = z2;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z2 = z;
                        z5 = z2;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iX = rq7.x(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iX2 = rq7.x(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z2 = z;
                            z6 = z2;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z2 = z;
                            z7 = z2;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z2 = z;
                            z8 = z2;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iX3 = rq7.x(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iX4 = rq7.x(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z2 = z;
                            z9 = z2;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z2 = z;
                            z10 = z2;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z2 = z;
                            z11 = z2;
                        }
                        z2 = z;
                    }
                    size = i3;
                }
                i4++;
                fr2Var2 = fr2Var;
                z2 = z2;
                size = size;
            } else {
                if (u17.b0(strB, "Pragma", z2)) {
                }
                i4++;
                fr2Var2 = fr2Var;
                z2 = z2;
                size = size;
            }
            z3 = false;
            i2 = 0;
            while (i2 < strF.length()) {
                length = strF.length();
                z = z2;
                length2 = i2;
                while (true) {
                    if (length2 < length) {
                        i3 = size;
                        length2 = strF.length();
                        break;
                    }
                    i3 = size;
                    if (m17.k0("=,;", strF.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i3;
                }
                string = m17.O0(strF.substring(i2, length2)).toString();
                if (length2 != strF.length()) {
                    i2 = length2 + 1;
                    string2 = null;
                } else {
                    i2 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = z;
                    z4 = z2;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z2 = z;
                    z5 = z2;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        iX = rq7.x(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iX2 = rq7.x(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z2 = z;
                        z6 = z2;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z2 = z;
                        z7 = z2;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z2 = z;
                        z8 = z2;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iX3 = rq7.x(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iX4 = rq7.x(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z2 = z;
                        z9 = z2;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z2 = z;
                        z10 = z2;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z2 = z;
                        z11 = z2;
                    }
                    z2 = z;
                }
                size = i3;
            }
            i4++;
            fr2Var2 = fr2Var;
            z2 = z2;
            size = size;
        }
        return new aa0(z4, z5, iX, iX2, z6, z7, z8, iX3, iX4, z9, z10, z11, !z3 ? null : str);
    }

    public static a5 D(be0 be0Var) {
        be0Var.s();
        return new a5(be0Var.i(6), be0Var.i(6), be0Var.i(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e */
    /* JADX WARN: Code duplicated, block: B:23:0x0064 */
    /* JADX WARN: Code duplicated, block: B:26:0x006c */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 */
    /* JADX WARN: Code duplicated, block: B:39:0x006e */
    public static pi4 E(be0 be0Var, boolean z, int i2, pi4 pi4Var) {
        int[] iArr;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean zH;
        int i6;
        int i7;
        int i8;
        int[] iArr2 = new int[6];
        if (!z) {
            if (pi4Var != null) {
                int i9 = pi4Var.a;
                zH = pi4Var.b;
                i6 = pi4Var.c;
                i7 = pi4Var.d;
                iArr2 = pi4Var.e;
                i3 = i9;
            } else {
                iArr = iArr2;
                i3 = 0;
                z2 = false;
                i4 = 0;
                i5 = 0;
            }
            int i10 = be0Var.i(8);
            i8 = 0;
            for (int i11 = 0; i11 < i2; i11++) {
                if (be0Var.h()) {
                    i8 += 88;
                }
                if (be0Var.h()) {
                    i8 += 8;
                }
            }
            be0Var.t(i8);
            if (i2 > 0) {
                be0Var.t((8 - i2) * 2);
            }
            return new pi4(i3, z2, i4, i5, iArr, i10);
        }
        int i12 = be0Var.i(2);
        zH = be0Var.h();
        i6 = be0Var.i(5);
        i7 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            if (be0Var.h()) {
                i7 |= 1 << i13;
            }
        }
        for (int i14 = 0; i14 < 6; i14++) {
            iArr2[i14] = be0Var.i(8);
        }
        i3 = i12;
        iArr = iArr2;
        z2 = zH;
        i4 = i6;
        i5 = i7;
        int i15 = be0Var.i(8);
        i8 = 0;
        while (i11 < i2) {
            if (be0Var.h()) {
                i8 += 88;
            }
            if (be0Var.h()) {
                i8 += 8;
            }
        }
        be0Var.t(i8);
        if (i2 > 0) {
            be0Var.t((8 - i2) * 2);
        }
        return new pi4(i3, z2, i4, i5, iArr, i15);
    }

    public static fa2 F(byte[] bArr, int i2, int i3) {
        byte b2;
        int i4 = i2 + 2;
        do {
            i3--;
            b2 = bArr[i3];
            if (b2 != 0) {
                break;
            }
        } while (i3 > i4);
        if (b2 == 0 || i3 <= i4) {
            return null;
        }
        be0 be0Var = new be0(bArr, i4, i3 + 1);
        while (be0Var.d(16)) {
            int i5 = be0Var.i(8);
            int i6 = 0;
            while (i5 == 255) {
                i6 += JfifUtil.MARKER_FIRST_BYTE;
                i5 = be0Var.i(8);
            }
            int i7 = i6 + i5;
            int i8 = be0Var.i(8);
            int i9 = 0;
            while (i8 == 255) {
                i9 += JfifUtil.MARKER_FIRST_BYTE;
                i8 = be0Var.i(8);
            }
            int i10 = i9 + i8;
            if (i10 == 0 || !be0Var.d(i10)) {
                return null;
            }
            if (i7 == 176) {
                int iM = be0Var.m();
                boolean zH = be0Var.h();
                int iM2 = zH ? be0Var.m() : 0;
                int iM3 = be0Var.m();
                int iM4 = -1;
                for (int i11 = 0; i11 <= iM3; i11++) {
                    iM4 = be0Var.m();
                    be0Var.m();
                    int i12 = be0Var.i(6);
                    if (i12 == 63) {
                        return null;
                    }
                    be0Var.i(i12 == 0 ? Math.max(0, iM - 30) : Math.max(0, (i12 + iM) - 31));
                    if (zH) {
                        int i13 = be0Var.i(6);
                        if (i13 == 63) {
                            return null;
                        }
                        be0Var.i(i13 == 0 ? Math.max(0, iM2 - 30) : Math.max(0, (i13 + iM2) - 31));
                    }
                    if (be0Var.h()) {
                        be0Var.t(10);
                    }
                }
                return new fa2(iM4, false);
            }
            be0Var.t(i10 * 8);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a */
    /* JADX WARN: Code duplicated, block: B:202:0x03b2 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9 */
    public static ri4 G(byte[] bArr, int i2, int i3, fk6 fk6Var) {
        int i4;
        int i5;
        int i6;
        int i7;
        int iM;
        int i8;
        int iM2;
        int i9;
        int i10;
        int iMax;
        int i11;
        int i12;
        int i13;
        int iF;
        int iG;
        int i14;
        d74 d74Var;
        be1 be1Var;
        a5 a5VarD = D(new be0(bArr, i2, i3));
        be0 be0Var = new be0(bArr, i2 + 2, i3);
        int i15 = 4;
        be0Var.t(4);
        int i16 = be0Var.i(3);
        int i17 = a5VarD.b;
        boolean z = i17 != 0 && i16 == 7;
        if (fk6Var != null) {
            e33 e33Var = (e33) fk6Var.x;
            if (e33Var.isEmpty()) {
                i4 = 0;
            } else {
                i4 = ((oi4) e33Var.get(Math.min(i17, e33Var.size() - 1))).a;
            }
        } else {
            i4 = 0;
        }
        pi4 pi4VarE = null;
        if (!z) {
            be0Var.s();
            pi4VarE = E(be0Var, true, i16, null);
        } else if (fk6Var != null) {
            d68 d68Var = (d68) fk6Var.y;
            int[] iArr = (int[]) d68Var.z;
            e33 e33Var2 = (e33) d68Var.y;
            int i18 = iArr[i4];
            if (e33Var2.size() > i18) {
                pi4VarE = (pi4) e33Var2.get(i18);
            }
        }
        be0Var.m();
        if (z) {
            int i19 = be0Var.h() ? be0Var.i(8) : -1;
            if (fk6Var == null || (be1Var = (be1) fk6Var.z) == null) {
                iM = 0;
                iM2 = 0;
                i8 = 0;
                i10 = 0;
                i7 = 0;
                i9 = 0;
            } else {
                e33 e33Var3 = (e33) be1Var.y;
                if (i19 == -1) {
                    i19 = ((int[]) be1Var.z)[i4];
                }
                if (i19 == -1 || e33Var3.size() <= i19) {
                    iM = 0;
                    iM2 = 0;
                    i8 = 0;
                    i10 = 0;
                    i7 = 0;
                    i9 = 0;
                } else {
                    qi4 qi4Var = (qi4) e33Var3.get(i19);
                    int i20 = qi4Var.a;
                    i8 = qi4Var.d;
                    int i21 = qi4Var.e;
                    iM = qi4Var.b;
                    iM2 = qi4Var.c;
                    i7 = i21;
                    i9 = i7;
                    i10 = i8;
                }
            }
        } else {
            int iM3 = be0Var.m();
            if (iM3 == 3) {
                be0Var.s();
            }
            int iM4 = be0Var.m();
            int iM5 = be0Var.m();
            if (be0Var.h()) {
                int iM6 = be0Var.m();
                int iM7 = be0Var.m();
                int iM8 = be0Var.m();
                int iM9 = be0Var.m();
                i5 = iM4 - ((iM6 + iM7) * ((iM3 == 1 || iM3 == 2) ? 2 : 1));
                i6 = iM5 - ((iM8 + iM9) * (iM3 == 1 ? 2 : 1));
            } else {
                i5 = iM4;
                i6 = iM5;
            }
            i7 = i6;
            iM = be0Var.m();
            i8 = i5;
            iM2 = be0Var.m();
            i9 = iM5;
            i10 = iM4;
        }
        int iM10 = be0Var.m();
        if (z) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i22 = be0Var.h() ? 0 : i16; i22 <= i16; i22++) {
                be0Var.m();
                iMax = Math.max(be0Var.m(), iMax);
                be0Var.m();
            }
        }
        be0Var.m();
        be0Var.m();
        be0Var.m();
        be0Var.m();
        be0Var.m();
        be0Var.m();
        if (be0Var.h()) {
            int i23 = 6;
            if (z ? be0Var.h() : false) {
                be0Var.t(6);
            } else if (be0Var.h()) {
                int i24 = 0;
                while (i24 < i15) {
                    int i25 = 0;
                    while (i25 < i23) {
                        if (be0Var.h()) {
                            int iMin = Math.min(64, 1 << ((i24 << 1) + 4));
                            if (i24 > 1) {
                                be0Var.n();
                            }
                            for (int i26 = 0; i26 < iMin; i26++) {
                                be0Var.n();
                            }
                        } else {
                            be0Var.m();
                        }
                        i25 += i24 == 3 ? 3 : 1;
                        i23 = 6;
                    }
                    i24++;
                    i15 = 4;
                    i23 = 6;
                }
            }
        }
        be0Var.t(2);
        if (be0Var.h()) {
            be0Var.t(8);
            be0Var.m();
            be0Var.m();
            be0Var.s();
        }
        int iM11 = be0Var.m();
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i27 = 0;
        int iM12 = -1;
        int i28 = -1;
        while (i27 < iM11) {
            if (i27 == 0 || !be0Var.h()) {
                int iM13 = be0Var.m();
                iM12 = be0Var.m();
                int[] iArr3 = new int[iM13];
                int i29 = 0;
                while (i29 < iM13) {
                    iArr3[i29] = (i29 > 0 ? iArr3[i29 - 1] : 0) - (be0Var.m() + 1);
                    be0Var.s();
                    i29++;
                }
                int[] iArr4 = new int[iM12];
                int i30 = 0;
                while (i30 < iM12) {
                    iArr4[i30] = be0Var.m() + 1 + (i30 > 0 ? iArr4[i30 - 1] : 0);
                    be0Var.s();
                    i30++;
                }
                i28 = iM13;
                iArr2 = iArr3;
                iArrCopyOf = iArr4;
            } else {
                int i31 = i28 + iM12;
                int iM14 = (1 - ((be0Var.h() ? 1 : 0) * 2)) * (be0Var.m() + 1);
                int i32 = i31 + 1;
                boolean[] zArr = new boolean[i32];
                for (int i33 = 0; i33 <= i31; i33++) {
                    if (be0Var.h()) {
                        zArr[i33] = true;
                    } else {
                        zArr[i33] = be0Var.h();
                    }
                }
                int[] iArr5 = new int[i32];
                int[] iArr6 = new int[i32];
                int i34 = 0;
                for (int i35 = iM12 - 1; i35 >= 0; i35--) {
                    int i36 = iArrCopyOf[i35] + iM14;
                    if (i36 < 0 && zArr[i28 + i35]) {
                        iArr5[i34] = i36;
                        i34++;
                    }
                }
                if (iM14 < 0 && zArr[i31]) {
                    iArr5[i34] = iM14;
                    i34++;
                }
                int i37 = i34;
                int[] iArr7 = iArr2;
                for (int i38 = 0; i38 < i28; i38++) {
                    int i39 = iArr7[i38] + iM14;
                    if (i39 < 0 && zArr[i38]) {
                        iArr5[i37] = i39;
                        i37++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i37);
                int i40 = 0;
                for (int i41 = i28 - 1; i41 >= 0; i41--) {
                    int i42 = iArr7[i41] + iM14;
                    if (i42 > 0 && zArr[i41]) {
                        iArr6[i40] = i42;
                        i40++;
                    }
                }
                if (iM14 > 0 && zArr[i31]) {
                    iArr6[i40] = iM14;
                    i40++;
                }
                int i43 = i37;
                int i44 = i40;
                for (int i45 = 0; i45 < iM12; i45++) {
                    int i46 = iArrCopyOf[i45] + iM14;
                    if (i46 > 0 && zArr[i28 + i45]) {
                        iArr6[i44] = i46;
                        i44++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i44);
                iM12 = i44;
                i28 = i43;
                iArr2 = iArrCopyOf2;
            }
            i27++;
            iM11 = iM11;
            i4 = i4;
        }
        int i47 = i4;
        if (be0Var.h()) {
            int iM15 = be0Var.m();
            for (int i48 = 0; i48 < iM15; i48++) {
                be0Var.t(iM10 + 5);
            }
        }
        be0Var.t(2);
        float f2 = 1.0f;
        if (be0Var.h()) {
            if (be0Var.h()) {
                int i49 = be0Var.i(8);
                if (i49 == 255) {
                    int i50 = be0Var.i(16);
                    int i51 = be0Var.i(16);
                    if (i50 != 0 && i51 != 0) {
                        f2 = i50 / i51;
                    }
                } else if (i49 < 17) {
                    f2 = d[i49];
                } else {
                    bv0.t("Unexpected aspect_ratio_idc value: ", i49, "NalUnitUtil");
                }
            }
            if (be0Var.h()) {
                be0Var.s();
            }
            if (be0Var.h()) {
                be0Var.t(3);
                i14 = be0Var.h() ? 1 : 2;
                if (be0Var.h()) {
                    int i52 = be0Var.i(8);
                    int i53 = be0Var.i(8);
                    be0Var.t(8);
                    iF = sl0.f(i52);
                    iG = sl0.g(i53);
                } else {
                    iF = -1;
                    iG = -1;
                }
            } else if (fk6Var == null || (d74Var = (d74) fk6Var.A) == null) {
                iF = -1;
                iG = -1;
                i14 = -1;
            } else {
                e33 e33Var4 = (e33) d74Var.y;
                int i54 = ((int[]) d74Var.z)[i47];
                if (e33Var4.size() > i54) {
                    si4 si4Var = (si4) e33Var4.get(i54);
                    int i55 = si4Var.a;
                    int i56 = si4Var.b;
                    iG = si4Var.c;
                    iF = i55;
                    i14 = i56;
                } else {
                    iF = -1;
                    iG = -1;
                    i14 = -1;
                }
            }
            if (be0Var.h()) {
                be0Var.m();
                be0Var.m();
            }
            be0Var.s();
            if (be0Var.h()) {
                i7 *= 2;
            }
            i11 = iF;
            i13 = iG;
            i12 = i14;
        } else {
            i11 = -1;
            i12 = -1;
            i13 = -1;
        }
        return new ri4(i16, pi4VarE, iM, iM2, i8, i7, i10, i9, f2, iMax, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:482:0x0159 */
    /* JADX WARN: Code duplicated, block: B:60:0x0116 */
    /* JADX WARN: Code duplicated, block: B:62:0x011c */
    /* JADX WARN: Code duplicated, block: B:64:0x0122 */
    /* JADX WARN: Code duplicated, block: B:65:0x0128 */
    /* JADX WARN: Code duplicated, block: B:67:0x012e */
    /* JADX WARN: Code duplicated, block: B:69:0x013b */
    /* JADX WARN: Code duplicated, block: B:72:0x0146 */
    /* JADX WARN: Code duplicated, block: B:74:0x014b */
    /* JADX WARN: Code duplicated, block: B:76:0x0153 */
    /* JADX WARN: Multi-variable type inference failed */
    public static fk6 H(byte[] bArr, int i2, int i3) {
        int[] iArr;
        d74 d74Var;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        g06 g06Var;
        boolean[][] zArr;
        int i8;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        int i9;
        boolean zH;
        int i10;
        int i11;
        int i12;
        boolean zH2;
        boolean zH3;
        int iM;
        int i13;
        int i14;
        int i15;
        boolean z2;
        boolean z3;
        be0 be0Var = new be0(bArr, i2, i3);
        D(be0Var);
        be0Var.t(4);
        boolean zH4 = be0Var.h();
        boolean zH5 = be0Var.h();
        int i16 = be0Var.i(6);
        int i17 = i16 + 1;
        int i18 = be0Var.i(3);
        be0Var.t(17);
        pi4 pi4VarE = E(be0Var, true, i18, null);
        for (int i19 = be0Var.h() ? 0 : i18; i19 <= i18; i19++) {
            be0Var.m();
            be0Var.m();
            be0Var.m();
        }
        int i20 = be0Var.i(6);
        int iM2 = be0Var.m() + 1;
        int i21 = 6;
        d68 d68Var = new d68(e33.o(pi4VarE), new int[1]);
        boolean z4 = i17 >= 2 && iM2 >= 2;
        boolean z5 = zH4 && zH5;
        int i22 = i20 + 1;
        boolean z6 = i22 >= i17;
        if (!z4 || !z5 || !z6) {
            return new fk6(null, d68Var, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iM2, i22);
        int i23 = 1;
        int[] iArr5 = new int[iM2];
        int[] iArr6 = new int[iM2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i24 = 1; i24 < iM2; i24++) {
            int i25 = 0;
            for (int i26 = 0; i26 <= i20; i26++) {
                if (be0Var.h()) {
                    iArr4[i24][i25] = i26;
                    iArr6[i24] = i26;
                    i25++;
                }
                iArr5[i24] = i25;
            }
        }
        if (be0Var.h()) {
            be0Var.t(64);
            if (be0Var.h()) {
                be0Var.m();
            }
            int iM3 = be0Var.m();
            int i27 = 0;
            while (i27 < iM3) {
                be0Var.m();
                if (i27 == 0 || be0Var.h()) {
                    boolean zH6 = be0Var.h();
                    boolean zH7 = be0Var.h();
                    z3 = zH6;
                    z2 = zH7;
                    if (zH6 || zH7) {
                        zH = be0Var.h();
                        if (zH) {
                            be0Var.t(19);
                        }
                        be0Var.t(8);
                        if (zH) {
                            be0Var.t(4);
                        }
                        be0Var.t(15);
                        i11 = zH6;
                        i10 = zH7;
                    }
                    i12 = 0;
                    while (i12 <= i18) {
                        zH2 = be0Var.h();
                        if (!zH2) {
                            zH2 = be0Var.h();
                        }
                        if (zH2) {
                            be0Var.m();
                            zH3 = false;
                        } else {
                            zH3 = be0Var.h();
                        }
                        if (zH3) {
                            iM = 0;
                        } else {
                            iM = be0Var.m();
                        }
                        int[][] iArr7 = iArr4;
                        i13 = i11 + i10;
                        int[] iArr8 = iArr6;
                        i14 = 0;
                        while (i14 < i13) {
                            int i28 = i13;
                            for (i15 = 0; i15 <= iM; i15++) {
                                be0Var.m();
                                be0Var.m();
                                if (zH) {
                                    be0Var.m();
                                    be0Var.m();
                                }
                                be0Var.s();
                            }
                            i14++;
                            i13 = i28;
                        }
                        i12++;
                        i27 = i27;
                        iArr4 = iArr7;
                        iArr6 = iArr8;
                    }
                    i27++;
                } else {
                    z3 = false;
                    z2 = false;
                }
                zH = false;
                i11 = z3;
                i10 = z2;
                i12 = 0;
                while (i12 <= i18) {
                    zH2 = be0Var.h();
                    if (!zH2) {
                        zH2 = be0Var.h();
                    }
                    if (zH2) {
                        be0Var.m();
                        zH3 = false;
                    } else {
                        zH3 = be0Var.h();
                    }
                    if (zH3) {
                        iM = be0Var.m();
                    } else {
                        iM = 0;
                    }
                    int[][] iArr9 = iArr4;
                    i13 = i11 + i10;
                    int[] iArr10 = iArr6;
                    i14 = 0;
                    while (i14 < i13) {
                        int i29 = i13;
                        while (i15 <= iM) {
                            be0Var.m();
                            be0Var.m();
                            if (zH) {
                                be0Var.m();
                                be0Var.m();
                            }
                            be0Var.s();
                        }
                        i14++;
                        i13 = i29;
                    }
                    i12++;
                    i27 = i27;
                    iArr4 = iArr9;
                    iArr6 = iArr10;
                }
                i27++;
            }
        }
        int[][] iArr11 = iArr4;
        int[] iArr12 = iArr6;
        if (!be0Var.h()) {
            return new fk6(null, d68Var, null, null);
        }
        int i30 = be0Var.e;
        if (i30 > 0) {
            be0Var.t(8 - i30);
        }
        pi4 pi4VarE2 = E(be0Var, false, i18, pi4VarE);
        boolean zH8 = be0Var.h();
        boolean[] zArr3 = new boolean[16];
        int i31 = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            boolean zH9 = be0Var.h();
            zArr3[i32] = zH9;
            if (zH9) {
                i31++;
            }
        }
        if (i31 == 0 || !zArr3[1]) {
            return new fk6(null, d68Var, null, null);
        }
        int[] iArr13 = new int[i31];
        for (int i33 = 0; i33 < i31 - (zH8 ? 1 : 0); i33++) {
            iArr13[i33] = be0Var.i(3);
        }
        int[] iArr14 = new int[i31 + 1];
        if (zH8) {
            int i34 = 1;
            while (i34 < i31) {
                int[] iArr15 = iArr14;
                for (int i35 = 0; i35 < i34; i35++) {
                    iArr15[i34] = iArr13[i35] + 1 + iArr15[i34];
                }
                i34++;
                iArr14 = iArr15;
            }
            iArr = iArr14;
            iArr[i31] = 6;
        } else {
            iArr = iArr14;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i17, i31);
        int[] iArr17 = new int[i17];
        iArr17[0] = 0;
        boolean zH10 = be0Var.h();
        int i36 = 1;
        while (i36 < i17) {
            if (zH10) {
                i9 = i36;
                iArr17[i9] = be0Var.i(i21);
            } else {
                i9 = i36;
                iArr17[i9] = i9;
            }
            if (zH8) {
                int i37 = 0;
                while (i37 < i31) {
                    int i38 = i37 + 1;
                    iArr16[i9][i37] = (iArr17[i9] & ((1 << iArr[i38]) - 1)) >> iArr[i37];
                    i37 = i38;
                }
            } else {
                int i39 = 0;
                while (i39 < i31) {
                    int i40 = i39;
                    iArr16[i9][i40] = be0Var.i(iArr13[i39] + 1);
                    i39 = i40 + 1;
                }
            }
            i36 = i9 + 1;
            i21 = 6;
        }
        int[] iArr18 = new int[i22];
        int i41 = 1;
        int i42 = 0;
        while (i42 < i17) {
            iArr18[iArr17[i42]] = -1;
            int[] iArr19 = iArr18;
            int i43 = 0;
            int i44 = 0;
            while (i43 < 16) {
                if (zArr3[i43]) {
                    if (i43 == i23) {
                        iArr19[iArr17[i42]] = iArr16[i42][i44];
                    }
                    i44++;
                }
                i43++;
                i23 = 1;
            }
            if (i42 > 0) {
                int i45 = 0;
                while (true) {
                    if (i45 >= i42) {
                        i41++;
                        break;
                    }
                    int i46 = i45;
                    if (iArr19[iArr17[i42]] == iArr19[iArr17[i45]]) {
                        break;
                    }
                    i45 = i46 + 1;
                }
            }
            i42++;
            iArr18 = iArr19;
            i23 = 1;
        }
        int[] iArr20 = iArr18;
        int i47 = be0Var.i(4);
        if (i41 < 2 || i47 == 0) {
            return new fk6(null, d68Var, null, null);
        }
        int[] iArr21 = new int[i41];
        for (int i48 = 0; i48 < i41; i48++) {
            iArr21[i48] = be0Var.i(i47);
        }
        int[] iArr22 = new int[i22];
        for (int i49 = 0; i49 < i17; i49++) {
            iArr22[Math.min(iArr17[i49], i20)] = i49;
        }
        b33 b33VarJ = e33.j();
        int i50 = 0;
        while (i50 <= i20) {
            int[] iArr23 = iArr22;
            int i51 = i41;
            int iMin = Math.min(iArr20[i50], i51 - 1);
            b33VarJ.c(new oi4(iArr23[i50], iMin >= 0 ? iArr21[iMin] : -1));
            i50++;
            iArr22 = iArr23;
            iArr17 = iArr17;
            i41 = i51;
        }
        int[] iArr24 = iArr17;
        g06 g06VarG = b33VarJ.g();
        if (((oi4) g06VarG.get(0)).b == -1) {
            return new fk6(null, d68Var, null, null);
        }
        int i52 = 1;
        while (true) {
            if (i52 > i20) {
                i52 = -1;
                break;
            }
            if (((oi4) g06VarG.get(i52)).b != -1) {
                break;
            }
            i52++;
        }
        if (i52 == -1) {
            return new fk6(null, d68Var, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i17, i17);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i17, i17);
        for (int i53 = 1; i53 < i17; i53++) {
            for (int i54 = 0; i54 < i53; i54++) {
                boolean[] zArr6 = zArr4[i53];
                boolean[] zArr7 = zArr5[i53];
                boolean zH11 = be0Var.h();
                zArr7[i54] = zH11;
                zArr6[i54] = zH11;
            }
        }
        for (int i55 = 1; i55 < i17; i55++) {
            int i56 = 0;
            while (i56 < i16) {
                boolean[][] zArr8 = zArr4;
                for (int i57 = 0; i57 < i55; i57++) {
                    boolean[] zArr9 = zArr5[i55];
                    if (zArr9[i57] && zArr5[i57][i56]) {
                        zArr9[i56] = true;
                        break;
                    }
                }
                i56++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr25 = new int[i22];
        for (int i58 = 0; i58 < i17; i58++) {
            int i59 = 0;
            for (int i60 = 0; i60 < i58; i60++) {
                i59 += zArr10[i58][i60] ? 1 : 0;
            }
            iArr25[iArr24[i58]] = i59;
        }
        int i61 = 0;
        for (int i62 = 0; i62 < i17; i62++) {
            if (iArr25[iArr24[i62]] == 0) {
                i61++;
            }
        }
        if (i61 > 1) {
            return new fk6(null, d68Var, null, null);
        }
        int[] iArr26 = new int[i17];
        int[] iArr27 = new int[iM2];
        if (be0Var.h()) {
            int i63 = 0;
            while (i63 < i17) {
                int i64 = i63;
                iArr26[i64] = be0Var.i(3);
                i63 = i64 + 1;
            }
        } else {
            Arrays.fill(iArr26, 0, i17, i18);
        }
        int i65 = 0;
        while (i65 < iM2) {
            int i66 = i65;
            boolean[][] zArr11 = zArr5;
            int[] iArr28 = iArr26;
            int iMax = 0;
            for (int i67 = 0; i67 < iArr5[i66]; i67++) {
                iMax = Math.max(iMax, iArr28[((oi4) g06VarG.get(iArr11[i66][i67])).a]);
            }
            iArr27[i66] = iMax + 1;
            i65 = i66 + 1;
            zArr5 = zArr11;
            iArr26 = iArr28;
        }
        boolean[][] zArr12 = zArr5;
        if (be0Var.h()) {
            int i68 = 0;
            while (i68 < i16) {
                int i69 = i68 + 1;
                int i70 = i69;
                while (i70 < i17) {
                    if (zArr10[i70][i68]) {
                        be0Var.t(3);
                    }
                    i70++;
                    i16 = i16;
                }
                i68 = i69;
            }
        }
        be0Var.s();
        int iM4 = be0Var.m() + 1;
        b33 b33VarJ2 = e33.j();
        b33VarJ2.c(pi4VarE);
        if (iM4 > 1) {
            b33VarJ2.c(pi4VarE2);
            for (int i71 = 2; i71 < iM4; i71++) {
                pi4VarE2 = E(be0Var, be0Var.h(), i18, pi4VarE2);
                b33VarJ2.c(pi4VarE2);
            }
        }
        g06 g06VarG2 = b33VarJ2.g();
        int iM5 = be0Var.m() + iM2;
        if (iM5 > iM2) {
            return new fk6(null, d68Var, null, null);
        }
        int i72 = be0Var.i(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM5, i22);
        int[] iArr29 = new int[iM5];
        int i73 = 0;
        int[] iArr30 = new int[iM5];
        int i74 = 0;
        while (i74 < iM2) {
            iArr29[i74] = i73;
            iArr30[i74] = iArr12[i74];
            if (i72 == 0) {
                i8 = i74;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                Arrays.fill(zArr13[i8], i73, iArr5[i8], true);
                iArr2[i8] = iArr5[i8];
            } else {
                i8 = i74;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                if (i72 == 1) {
                    int i75 = iArr12[i8];
                    for (int i76 = 0; i76 < iArr5[i8]; i76++) {
                        zArr2[i8][i76] = iArr11[i8][i76] == i75;
                    }
                    iArr2[i8] = 1;
                } else {
                    i73 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i74 = i8 + 1;
                zArr13 = zArr2;
                iArr29 = iArr2;
                iArr27 = iArr3;
            }
            i73 = 0;
            i74 = i8 + 1;
            zArr13 = zArr2;
            iArr29 = iArr2;
            iArr27 = iArr3;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr31 = iArr29;
        int[] iArr32 = iArr27;
        int[] iArr33 = new int[i22];
        int i77 = 2;
        int[] iArr34 = new int[2];
        iArr34[1] = i22;
        iArr34[i73] = iM5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr34);
        int i78 = 1;
        int i79 = 0;
        while (i78 < iM5) {
            if (i72 == i77) {
                for (int i80 = 0; i80 < iArr5[i78]; i80++) {
                    zArr14[i78][i80] = be0Var.h();
                    int i81 = iArr31[i78];
                    boolean z7 = zArr14[i78][i80];
                    iArr31[i78] = i81 + (z7 ? 1 : 0);
                    if (z7) {
                        iArr30[i78] = iArr11[i78][i80];
                    }
                }
            }
            if (i79 == 0) {
                i7 = 0;
                if (iArr11[i78][0] == 0 && zArr14[i78][0]) {
                    for (int i82 = 1; i82 < iArr5[i78]; i82++) {
                        if (iArr11[i78][i82] == i52 && zArr14[i78][i52]) {
                            i79 = i78;
                        }
                    }
                }
            } else {
                i7 = 0;
            }
            int i83 = i7;
            while (i83 < iArr5[i78]) {
                if (iM4 > 1) {
                    zArr15[i78][i83] = zArr14[i78][i83];
                    g06Var = g06VarG2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = cl1.c(iM4);
                    if (!zArr[i78][i83]) {
                        int i84 = ((oi4) g06VarG.get(iArr11[i78][i83])).a;
                        int i85 = i7;
                        while (i85 < i83) {
                            int i86 = i85;
                            if (zArr12[i84][((oi4) g06VarG.get(iArr11[i78][i86])).a]) {
                                zArr[i78][i83] = true;
                                break;
                            }
                            i85 = i86 + 1;
                        }
                    }
                    if (zArr[i78][i83]) {
                        if (i79 <= 0 || i78 != i79) {
                            be0Var.t(iC);
                        } else {
                            iArr33[i83] = be0Var.i(iC);
                        }
                    }
                } else {
                    g06Var = g06VarG2;
                    zArr = zArr15;
                }
                i83++;
                g06VarG2 = g06Var;
                zArr15 = zArr;
            }
            g06 g06Var2 = g06VarG2;
            boolean[][] zArr16 = zArr15;
            if (iArr31[i78] == 1 && iArr25[iArr30[i78]] > 0) {
                be0Var.s();
            }
            i78++;
            g06VarG2 = g06Var2;
            zArr15 = zArr16;
            i77 = 2;
        }
        g06 g06Var3 = g06VarG2;
        boolean[][] zArr17 = zArr15;
        if (i79 == 0) {
            return new fk6(null, d68Var, null, null);
        }
        int iM6 = be0Var.m();
        int i87 = iM6 + 1;
        ek8.f(i87, "expectedSize");
        ek8.f(i87, "initialCapacity");
        int[] iArr35 = new int[i17];
        Object[] objArrCopyOf = new Object[i87];
        int i88 = 0;
        int i89 = 0;
        boolean z8 = false;
        while (i88 < i87) {
            int i90 = i88;
            int i91 = be0Var.i(16);
            int i92 = be0Var.i(16);
            boolean z9 = z8;
            if (be0Var.h()) {
                i4 = be0Var.i(2);
                if (i4 == 3) {
                    be0Var.s();
                }
                i5 = be0Var.i(4);
                i6 = be0Var.i(4);
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            if (be0Var.h()) {
                int iM7 = be0Var.m();
                int iM8 = be0Var.m();
                int iM9 = be0Var.m();
                int iM10 = be0Var.m();
                i91 -= (iM7 + iM8) * ((i4 == 1 || i4 == 2) ? 2 : 1);
                i92 -= (iM9 + iM10) * (i4 == 1 ? 2 : 1);
            }
            qi4 qi4Var = new qi4(i4, i5, i6, i91, i92);
            int iB = x23.b(objArrCopyOf.length, i89 + 1);
            if (iB > objArrCopyOf.length || z9) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                z = false;
            } else {
                z = z9;
            }
            objArrCopyOf[i89] = qi4Var;
            i89++;
            i88 = i90 + 1;
            z8 = z;
        }
        if (i87 <= 1 || !be0Var.h()) {
            for (int i93 = 1; i93 < i17; i93++) {
                iArr35[i93] = Math.min(i93, iM6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = cl1.c(i87);
            for (int i94 = 1; i94 < i17; i94++) {
                iArr35[i94] = be0Var.i(iC2);
            }
        }
        be1 be1Var = new be1(e33.i(i89, objArrCopyOf), iArr35);
        be0Var.t(2);
        for (int i95 = 1; i95 < i17; i95++) {
            if (iArr25[iArr24[i95]] == 0) {
                be0Var.s();
            }
        }
        for (int i96 = 1; i96 < iM5; i96++) {
            boolean zH12 = be0Var.h();
            int i97 = 0;
            while (i97 < iArr32[i96]) {
                if ((i97 <= 0 || !zH12) ? i97 == 0 : be0Var.h()) {
                    for (int i98 = 0; i98 < iArr5[i96]; i98++) {
                        if (zArr17[i96][i98]) {
                            be0Var.m();
                        }
                    }
                    be0Var.m();
                    be0Var.m();
                }
                i97++;
            }
        }
        int iM11 = be0Var.m() + 2;
        if (be0Var.h()) {
            be0Var.t(iM11);
        } else {
            for (int i99 = 1; i99 < i17; i99++) {
                for (int i100 = 0; i100 < i99; i100++) {
                    if (zArr10[i99][i100]) {
                        be0Var.t(iM11);
                    }
                }
            }
        }
        int iM12 = be0Var.m();
        for (int i101 = 1; i101 <= iM12; i101++) {
            be0Var.t(8);
        }
        if (be0Var.h()) {
            int i102 = be0Var.e;
            if (i102 > 0) {
                be0Var.t(8 - i102);
            }
            if (!be0Var.h() ? be0Var.h() : true) {
                be0Var.s();
            }
            boolean zH13 = be0Var.h();
            boolean zH14 = be0Var.h();
            if (zH13 || zH14) {
                for (int i103 = 0; i103 < iM2; i103++) {
                    for (int i104 = 0; i104 < iArr32[i103]; i104++) {
                        boolean zH15 = zH13 ? be0Var.h() : false;
                        boolean zH16 = zH14 ? be0Var.h() : false;
                        if (zH15) {
                            be0Var.t(32);
                        }
                        if (zH16) {
                            be0Var.t(18);
                        }
                    }
                }
            }
            boolean zH17 = be0Var.h();
            int i105 = zH17 ? be0Var.i(4) + 1 : i17;
            ek8.f(i105, "expectedSize");
            ek8.f(i105, "initialCapacity");
            int[] iArr36 = new int[i17];
            Object[] objArrCopyOf2 = new Object[i105];
            int i106 = 0;
            int i107 = 0;
            boolean z10 = false;
            while (i106 < i105) {
                be0Var.t(3);
                int i108 = be0Var.h() ? 1 : 2;
                int iF = sl0.f(be0Var.i(8));
                boolean z11 = zH17;
                int iG = sl0.g(be0Var.i(8));
                be0Var.t(8);
                si4 si4Var = new si4(iF, i108, iG);
                int iB2 = x23.b(objArrCopyOf2.length, i107 + 1);
                if (iB2 > objArrCopyOf2.length || z10) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iB2);
                    z10 = false;
                }
                objArrCopyOf2[i107] = si4Var;
                i106++;
                i107++;
                zH17 = z11;
                z10 = z10;
            }
            if (zH17 && i105 > 1) {
                for (int i109 = 0; i109 < i17; i109++) {
                    iArr36[i109] = be0Var.i(4);
                }
            }
            d74Var = new d74(e33.i(i107, objArrCopyOf2), iArr36);
        } else {
            d74Var = null;
        }
        return new fk6(g06VarG, new d68(g06Var3, iArr33), be1Var, d74Var);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ae */
    /* JADX WARN: Code duplicated, block: B:102:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5 */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:111:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:113:0x01dc */
    /* JADX WARN: Code duplicated, block: B:114:0x01de */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6 */
    /* JADX WARN: Code duplicated, block: B:118:0x01fc */
    /* JADX WARN: Code duplicated, block: B:119:0x01ff */
    /* JADX WARN: Code duplicated, block: B:122:0x0208 */
    /* JADX WARN: Code duplicated, block: B:125:0x0214 */
    /* JADX WARN: Code duplicated, block: B:128:0x021f */
    /* JADX WARN: Code duplicated, block: B:131:0x0228 */
    /* JADX WARN: Code duplicated, block: B:134:0x022f */
    /* JADX WARN: Code duplicated, block: B:137:0x023b */
    /* JADX WARN: Code duplicated, block: B:139:0x0261 */
    /* JADX WARN: Code duplicated, block: B:61:0x011c */
    /* JADX WARN: Code duplicated, block: B:64:0x012e */
    /* JADX WARN: Code duplicated, block: B:66:0x0140 */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 */
    /* JADX WARN: Code duplicated, block: B:68:0x0145 */
    /* JADX WARN: Code duplicated, block: B:69:0x0148 */
    /* JADX WARN: Code duplicated, block: B:71:0x014c */
    /* JADX WARN: Code duplicated, block: B:72:0x014f */
    /* JADX WARN: Code duplicated, block: B:93:0x018c */
    /* JADX WARN: Code duplicated, block: B:95:0x0192 */
    /* JADX WARN: Code duplicated, block: B:97:0x019c */
    public static ui4 I(byte[] bArr, int i2, int i3) {
        int iM;
        int iM2;
        int i4;
        boolean z;
        int i5;
        int iM3;
        boolean z2;
        boolean zH;
        int i6;
        int i7;
        int i8;
        int iM4;
        int iF;
        float f2;
        int i9;
        int i10;
        int i11;
        float f3;
        int i12;
        int i13;
        int iG;
        boolean zH2;
        boolean zH3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        be0 be0Var = new be0(bArr, i2 + 1, i3);
        int i19 = be0Var.i(8);
        int i20 = be0Var.i(8);
        int i21 = be0Var.i(8);
        int iM5 = be0Var.m();
        if (i19 == 100 || i19 == 110 || i19 == 122 || i19 == 244 || i19 == 44 || i19 == 83 || i19 == 86 || i19 == 118 || i19 == 128 || i19 == 138) {
            iM = be0Var.m();
            boolean zH4 = iM == 3 ? be0Var.h() : false;
            int iM6 = be0Var.m();
            iM2 = be0Var.m();
            be0Var.s();
            if (be0Var.h()) {
                int i22 = iM != 3 ? 8 : 12;
                i4 = 16;
                int i23 = 0;
                while (i23 < i22) {
                    if (be0Var.h()) {
                        int i24 = i23 < 6 ? 16 : 64;
                        int iN = 8;
                        int i25 = 8;
                        for (int i26 = 0; i26 < i24; i26++) {
                            if (iN != 0) {
                                iN = ((be0Var.n() + i25) + IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) % IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
                            }
                            if (iN != 0) {
                                i25 = iN;
                            }
                        }
                    }
                    i23++;
                }
            } else {
                i4 = 16;
            }
            z = zH4;
            i5 = iM6;
        } else {
            iM = 1;
            i4 = 16;
            i5 = 0;
            z = false;
            iM2 = 0;
        }
        int iM7 = be0Var.m() + 4;
        int iM8 = be0Var.m();
        if (iM8 != 0) {
            if (iM8 == 1) {
                boolean zH5 = be0Var.h();
                be0Var.n();
                be0Var.n();
                i19 = i19;
                long jM = be0Var.m();
                iM8 = iM8;
                for (int i27 = 0; i27 < jM; i27++) {
                    be0Var.m();
                }
                iM2 = iM2;
                z2 = zH5;
                iM3 = 0;
            } else {
                iM3 = 0;
            }
            be0Var.m();
            be0Var.s();
            int iM9 = be0Var.m() + 1;
            int iM10 = be0Var.m() + 1;
            zH = be0Var.h();
            i6 = 2 - (zH ? 1 : 0);
            int i28 = iM10 * i6;
            if (!zH) {
                be0Var.s();
            }
            be0Var.s();
            i7 = iM9 * 16;
            i8 = i28 * 16;
            if (be0Var.h()) {
                int iM11 = be0Var.m();
                int iM12 = be0Var.m();
                int iM13 = be0Var.m();
                int iM14 = be0Var.m();
                if (iM == 0) {
                    i17 = 1;
                } else {
                    if (iM == 3) {
                        i17 = 1;
                    } else {
                        i17 = 2;
                    }
                    if (iM == 1) {
                        i18 = 2;
                    } else {
                        i18 = 1;
                    }
                    i6 *= i18;
                }
                i7 -= (iM11 + iM12) * i17;
                i8 -= (iM13 + iM14) * i6;
            }
            int i29 = i8;
            int i30 = i7;
            int i31 = i19;
            iM4 = ((i31 != 44 || i31 == 86 || i31 == 100 || i31 == 110 || i31 == 122 || i31 == 244) && (i20 & 16) != 0) ? 0 : i4;
            iF = -1;
            f2 = 1.0f;
            if (be0Var.h()) {
                if (!be0Var.h()) {
                    i14 = be0Var.i(8);
                    if (i14 == 255) {
                        int i32 = i4;
                        i15 = be0Var.i(i32);
                        i16 = be0Var.i(i32);
                        if (i15 != 0 && i16 != 0) {
                            f2 = i15 / i16;
                        }
                    } else if (i14 < 17) {
                        f2 = d[i14];
                    } else {
                        bv0.t("Unexpected aspect_ratio_idc value: ", i14, "NalUnitUtil");
                    }
                }
                if (be0Var.h()) {
                    be0Var.s();
                }
                if (be0Var.h()) {
                    be0Var.t(3);
                    if (be0Var.h()) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    if (be0Var.h()) {
                        int i33 = be0Var.i(8);
                        int i34 = be0Var.i(8);
                        be0Var.t(8);
                        iF = sl0.f(i33);
                        iG = sl0.g(i34);
                    } else {
                        iG = -1;
                    }
                } else {
                    i13 = -1;
                    iG = -1;
                }
                if (be0Var.h()) {
                    be0Var.m();
                    be0Var.m();
                }
                if (be0Var.h()) {
                    be0Var.t(65);
                }
                zH2 = be0Var.h();
                if (zH2) {
                    M(be0Var);
                }
                zH3 = be0Var.h();
                if (zH3) {
                    M(be0Var);
                }
                if (zH2 || zH3) {
                    be0Var.s();
                }
                be0Var.s();
                if (be0Var.h()) {
                    be0Var.s();
                    be0Var.m();
                    be0Var.m();
                    be0Var.m();
                    be0Var.m();
                    iM4 = be0Var.m();
                    be0Var.m();
                }
                f3 = f2;
                i12 = iF;
                i10 = i13;
                i11 = iG;
                i9 = iM4;
            } else {
                iM7 = iM7;
                i9 = iM4;
                i10 = -1;
                i11 = -1;
                f3 = 1.0f;
                i12 = -1;
            }
            return new ui4(i31, i20, i21, iM5, i30, i29, f3, i5, iM2, z, zH, iM7, iM8, iM3, z2, i12, i10, i11, i9);
        }
        iM3 = be0Var.m() + 4;
        z2 = false;
        be0Var.m();
        be0Var.s();
        int iM15 = be0Var.m() + 1;
        int iM16 = be0Var.m() + 1;
        zH = be0Var.h();
        i6 = 2 - (zH ? 1 : 0);
        int i210 = iM16 * i6;
        if (!zH) {
            be0Var.s();
        }
        be0Var.s();
        i7 = iM15 * 16;
        i8 = i210 * 16;
        if (be0Var.h()) {
            int iM17 = be0Var.m();
            int iM18 = be0Var.m();
            int iM19 = be0Var.m();
            int iM110 = be0Var.m();
            if (iM == 0) {
                i17 = 1;
            } else {
                if (iM == 3) {
                    i17 = 1;
                } else {
                    i17 = 2;
                }
                if (iM == 1) {
                    i18 = 2;
                } else {
                    i18 = 1;
                }
                i6 *= i18;
            }
            i7 -= (iM17 + iM18) * i17;
            i8 -= (iM19 + iM110) * i6;
        }
        int i211 = i8;
        int i35 = i7;
        int i36 = i19;
        if (i36 != 44) {
        }
        iF = -1;
        f2 = 1.0f;
        if (be0Var.h()) {
            if (!be0Var.h()) {
                i14 = be0Var.i(8);
                if (i14 == 255) {
                    int i37 = i4;
                    i15 = be0Var.i(i37);
                    i16 = be0Var.i(i37);
                    if (i15 != 0) {
                        f2 = i15 / i16;
                    }
                } else if (i14 < 17) {
                    f2 = d[i14];
                } else {
                    bv0.t("Unexpected aspect_ratio_idc value: ", i14, "NalUnitUtil");
                }
            }
            if (be0Var.h()) {
                be0Var.s();
            }
            if (be0Var.h()) {
                be0Var.t(3);
                if (be0Var.h()) {
                    i13 = 1;
                } else {
                    i13 = 2;
                }
                if (be0Var.h()) {
                    int i38 = be0Var.i(8);
                    int i39 = be0Var.i(8);
                    be0Var.t(8);
                    iF = sl0.f(i38);
                    iG = sl0.g(i39);
                } else {
                    iG = -1;
                }
            } else {
                i13 = -1;
                iG = -1;
            }
            if (be0Var.h()) {
                be0Var.m();
                be0Var.m();
            }
            if (be0Var.h()) {
                be0Var.t(65);
            }
            zH2 = be0Var.h();
            if (zH2) {
                M(be0Var);
            }
            zH3 = be0Var.h();
            if (zH3) {
                M(be0Var);
            }
            if (zH2) {
                be0Var.s();
            } else {
                be0Var.s();
            }
            be0Var.s();
            if (be0Var.h()) {
                be0Var.s();
                be0Var.m();
                be0Var.m();
                be0Var.m();
                be0Var.m();
                iM4 = be0Var.m();
                be0Var.m();
            }
            f3 = f2;
            i12 = iF;
            i10 = i13;
            i11 = iG;
            i9 = iM4;
        } else {
            iM7 = iM7;
            i9 = iM4;
            i10 = -1;
            i11 = -1;
            f3 = 1.0f;
            i12 = -1;
        }
        return new ui4(i36, i20, i21, iM5, i35, i211, f3, i5, iM2, z, zH, iM7, iM8, iM3, z2, i12, i10, i11, i9);
    }

    public static e67 J(ti2 ti2Var, String str) {
        return K(new t37(ti2Var), str);
    }

    public static e67 K(w76 w76Var, String str) {
        Map mapB;
        fl6 fl6Var;
        w76Var.getClass();
        j86 j86VarB0 = w76Var.B0("PRAGMA table_info(`" + str + "`)");
        try {
            long j = 0;
            if (j86VarB0.v0()) {
                int i2 = qs5.i(j86VarB0, "name");
                int i3 = qs5.i(j86VarB0, "type");
                int i4 = qs5.i(j86VarB0, "notnull");
                int i5 = qs5.i(j86VarB0, "pk");
                int i6 = qs5.i(j86VarB0, "dflt_value");
                k14 k14Var = new k14();
                do {
                    String strD0 = j86VarB0.d0(i2);
                    k14Var.put(strD0, new b67((int) j86VarB0.getLong(i5), 2, strD0, j86VarB0.d0(i3), j86VarB0.isNull(i6) ? null : j86VarB0.d0(i6), j86VarB0.getLong(i4) != 0));
                } while (j86VarB0.v0());
                mapB = k14Var.b();
                j93.e(j86VarB0, null);
            } else {
                mapB = er1.x;
                j93.e(j86VarB0, null);
            }
            j86 j86VarB1 = w76Var.B0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int i7 = qs5.i(j86VarB1, "id");
                int i8 = qs5.i(j86VarB1, "seq");
                int i9 = qs5.i(j86VarB1, "table");
                int i10 = qs5.i(j86VarB1, "on_delete");
                int i11 = qs5.i(j86VarB1, "on_update");
                List listU = qj8.u(j86VarB1);
                j86VarB1.reset();
                fl6 fl6Var2 = new fl6();
                while (j86VarB1.v0()) {
                    if (j86VarB1.getLong(i8) == j) {
                        int i12 = (int) j86VarB1.getLong(i7);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i13 = i7;
                        ArrayList<ud2> arrayList3 = new ArrayList();
                        for (Object obj : listU) {
                            int i14 = i8;
                            List list = listU;
                            if (((ud2) obj).x == i12) {
                                arrayList3.add(obj);
                            }
                            i8 = i14;
                            listU = list;
                        }
                        int i15 = i8;
                        List list2 = listU;
                        for (ud2 ud2Var : arrayList3) {
                            arrayList.add(ud2Var.z);
                            arrayList2.add(ud2Var.A);
                        }
                        fl6Var2.add(new c67(j86VarB1.d0(i9), j86VarB1.d0(i10), j86VarB1.d0(i11), arrayList, arrayList2));
                        i7 = i13;
                        i8 = i15;
                        listU = list2;
                        j = 0;
                    }
                }
                fl6 fl6VarB = ml6.b(fl6Var2);
                j93.e(j86VarB1, null);
                j86 j86VarB2 = w76Var.B0("PRAGMA index_list(`" + str + "`)");
                try {
                    int i16 = qs5.i(j86VarB2, "name");
                    int i17 = qs5.i(j86VarB2, "origin");
                    int i18 = qs5.i(j86VarB2, "unique");
                    if (i16 == -1 || i17 == -1 || i18 == -1) {
                        j93.e(j86VarB2, null);
                        fl6Var = null;
                    } else {
                        fl6 fl6Var3 = new fl6();
                        while (j86VarB2.v0()) {
                            if ("c".equals(j86VarB2.d0(i17))) {
                                d67 d67VarV = qj8.v(w76Var, j86VarB2.d0(i16), j86VarB2.getLong(i18) == 1);
                                if (d67VarV == null) {
                                    j93.e(j86VarB2, null);
                                    fl6Var = null;
                                } else {
                                    fl6Var3.add(d67VarV);
                                }
                            }
                        }
                        fl6 fl6VarB2 = ml6.b(fl6Var3);
                        j93.e(j86VarB2, null);
                        fl6Var = fl6VarB2;
                    }
                    return new e67(str, mapB, fl6VarB, fl6Var);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        j93.e(j86VarB2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    j93.e(j86VarB1, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                j93.e(j86VarB0, th5);
                throw th6;
            }
        }
    }

    public static final void L(xc0 xc0Var, rt0 rt0Var, boolean z) {
        Object objT = xc0Var.t();
        Throwable thD = xc0Var.d(objT);
        Object z46Var = thD != null ? new z46(thD) : xc0Var.e(objT);
        if (!z) {
            rt0Var.resumeWith(z46Var);
            return;
        }
        rt0Var.getClass();
        tj1 tj1Var = (tj1) rt0Var;
        rt0 rt0Var2 = tj1Var.B;
        Object obj = tj1Var.D;
        fv0 context = rt0Var2.getContext();
        Object objE = qj8.E(context, obj);
        ll7 ll7VarM = objE != qj8.d ? t73.M(rt0Var2, context, objE) : null;
        try {
            rt0Var2.resumeWith(z46Var);
        } finally {
            if (ll7VarM == null || ll7VarM.j0()) {
                qj8.x(context, objE);
            }
        }
    }

    public static void M(be0 be0Var) {
        int iM = be0Var.m() + 1;
        be0Var.t(8);
        for (int i2 = 0; i2 < iM; i2++) {
            be0Var.m();
            be0Var.m();
            be0Var.s();
        }
        be0Var.t(20);
    }

    public static int N(byte[] bArr, int i2) {
        int i3;
        synchronized (e) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                try {
                    while (true) {
                        if (i4 >= i2 - 2) {
                            i4 = i2;
                            break;
                        }
                        if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                            break;
                        }
                        i4++;
                    }
                    if (i4 < i2) {
                        int[] iArr = f;
                        if (iArr.length <= i5) {
                            f = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f[i5] = i4;
                        i4 += 3;
                        i5++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = f[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static boolean O(int i2, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }

    public static Object P(Function2 function2, Object obj, rt0 rt0Var) {
        function2.getClass();
        fv0 context = rt0Var.getContext();
        Object u73Var = context == ar1.x ? new u73(rt0Var) : new v73(rt0Var, context);
        yh7.h(2, function2);
        return function2.invoke(obj, u73Var);
    }

    public static ArrayList d(byte[] bArr) {
        long j = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void e(String str, boolean z) throws b15 {
        if (!z) {
            throw b15.a(null, str);
        }
    }

    public static void f(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static final qi7 g(fs7 fs7Var) {
        int iOrdinal = fs7Var.ordinal();
        if (iOrdinal == 0) {
            return qi7.A;
        }
        if (iOrdinal == 1) {
            return qi7.y;
        }
        if (iOrdinal == 2) {
            return qi7.z;
        }
        c82.b();
        return null;
    }

    public static final void h(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        jf4.k(dr0.f(i2, "toIndex (", i3, ") is greater than size (", ")."));
    }

    public static boolean i(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static jl6 j(Set set, s95 s95Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof jl6)) {
                return new kl6(set2, s95Var);
            }
            jl6 jl6Var = (jl6) set2;
            s95 s95Var2 = jl6Var.y;
            s95Var2.getClass();
            return new kl6((SortedSet) jl6Var.x, new u95(Arrays.asList(s95Var2, s95Var)));
        }
        if (!(set instanceof jl6)) {
            set.getClass();
            return new jl6(set, s95Var);
        }
        jl6 jl6Var2 = (jl6) set;
        s95 s95Var3 = jl6Var2.y;
        s95Var3.getClass();
        return new jl6(jl6Var2.x, new u95(Arrays.asList(s95Var3, s95Var)));
    }

    public static v28 k(or0 or0Var, int i2, ArrayList arrayList, v28 v28Var) {
        int i3;
        int i4 = i2 == 0 ? or0Var.n0 : or0Var.o0;
        if (i4 != -1 && (v28Var == null || i4 != v28Var.b)) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                v28 v28Var2 = (v28) arrayList.get(i5);
                if (v28Var2.b == i4) {
                    if (v28Var != null) {
                        v28Var.c(i2, v28Var2);
                        arrayList.remove(v28Var);
                    }
                    v28Var = v28Var2;
                    break;
                }
            }
        } else if (i4 != -1) {
            return v28Var;
        }
        if (v28Var == null) {
            if (or0Var instanceof zr2) {
                zr2 zr2Var = (zr2) or0Var;
                int i6 = 0;
                while (true) {
                    if (i6 >= zr2Var.r0) {
                        i3 = -1;
                        break;
                    }
                    or0 or0Var2 = zr2Var.q0[i6];
                    if ((i2 == 0 && (i3 = or0Var2.n0) != -1) || (i2 == 1 && (i3 = or0Var2.o0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        v28 v28Var3 = (v28) arrayList.get(i7);
                        if (v28Var3.b == i3) {
                            v28Var = v28Var3;
                            break;
                        }
                    }
                }
            }
            if (v28Var == null) {
                v28Var = new v28();
                v28Var.a = new ArrayList();
                v28Var.d = null;
                v28Var.e = -1;
                int i8 = v28.f;
                v28.f = i8 + 1;
                v28Var.b = i8;
                v28Var.c = i2;
            }
            arrayList.add(v28Var);
        }
        ArrayList arrayList2 = v28Var.a;
        if (arrayList2.contains(or0Var)) {
            return v28Var;
        }
        arrayList2.add(or0Var);
        if (or0Var instanceof zp2) {
            zp2 zp2Var = (zp2) or0Var;
            zp2Var.t0.c(zp2Var.u0 == 0 ? 1 : 0, v28Var, arrayList);
        }
        int i9 = v28Var.b;
        if (i2 == 0) {
            or0Var.n0 = i9;
            or0Var.I.c(i2, v28Var, arrayList);
            or0Var.K.c(i2, v28Var, arrayList);
        } else {
            or0Var.o0 = i9;
            or0Var.J.c(i2, v28Var, arrayList);
            or0Var.M.c(i2, v28Var, arrayList);
            or0Var.L.c(i2, v28Var, arrayList);
        }
        or0Var.P.c(i2, v28Var, arrayList);
        return v28Var;
    }

    public static int l(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        t78.s(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            f(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            f(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            f(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    f(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    public static t94 m(String str) {
        str.getClass();
        Matcher matcher = t94.d.matcher(str);
        if (!matcher.lookingAt()) {
            p70.q(d37.i('\"', "No subtype found for: \"", str));
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strGroup.toLowerCase(locale);
        lowerCase.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        strGroup2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = t94.e.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (u17.h0(strGroup4, "'", false) && u17.a0(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new t94(str, lowerCase, (String[]) arrayList.toArray(new String[0]));
    }

    public static final nh3 n(pj6 pj6Var) {
        pj6Var.getClass();
        if (pj6Var instanceof qj6) {
            return n(((qj6) pj6Var).a);
        }
        return null;
    }

    public static String o(List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = (byte[]) list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                b33 b33VarJ = e33.j();
                int i3 = 0;
                while (i3 < bArr.length) {
                    int iL = l(bArr, i3, bArr.length, zArr);
                    if (iL != bArr.length) {
                        b33VarJ.c(Integer.valueOf(iL));
                    }
                    i3 = iL + 3;
                }
                g06 g06VarG = b33VarJ.g();
                for (int i4 = 0; i4 < g06VarG.A; i4++) {
                    if (((Integer) g06VarG.get(i4)).intValue() + 3 < length) {
                        be0 be0Var = new be0(bArr, ((Integer) g06VarG.get(i4)).intValue() + 3, length);
                        a5 a5VarD = D(be0Var);
                        if (a5VarD.a == 33 && a5VarD.b == 0) {
                            be0Var.t(4);
                            int i5 = be0Var.i(3);
                            be0Var.s();
                            pi4 pi4VarE = E(be0Var, true, i5, null);
                            return mk0.a(pi4VarE.a, pi4VarE.b, pi4VarE.c, pi4VarE.d, pi4VarE.e, pi4VarE.f);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int p(int i2) {
        if (i2 == 20) {
            return 63750;
        }
        if (i2 == 30) {
            return 2250000;
        }
        switch (i2) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i2) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static String q(ue2 ue2Var) {
        String str = ue2Var.n;
        String str2 = ue2Var.k;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return ue2Var.n;
    }

    public static long r(byte b2, byte b3) {
        int i2;
        int i3;
        int i4 = b2 & 255;
        int i5 = b2 & 3;
        if (i5 != 0) {
            i2 = 2;
            if (i5 != 1 && i5 != 2) {
                i2 = b3 & 63;
            }
        } else {
            i2 = 1;
        }
        int i6 = i4 >> 3;
        int i7 = i6 & 3;
        if (i6 >= 16) {
            i3 = 2500 << i7;
        } else if (i6 >= 12) {
            i3 = 10000 << (i6 & 1);
        } else {
            i3 = i7 == 3 ? 60000 : 10000 << i7;
        }
        return ((long) i2) * ((long) i3);
    }

    public static int s(Set set) {
        Iterator it = set.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    public static JSONObject t(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            Map map = (Map) new d68(str).E().y;
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                obj.getClass();
                ps3 ps3Var = (ps3) obj;
                if ((ps3Var instanceof c17) || (ps3Var instanceof m30) || (ps3Var instanceof cr4)) {
                    jSONObject.put(str2, ((y83) ps3Var).get());
                }
            }
            return jSONObject;
        } catch (JSONException e2) {
            Log.e("q46", "Failed to parse manifest header content", e2);
            return null;
        } catch (z05 e3) {
            Log.e("q46", "Failed to parse manifest header content", e3);
            return null;
        }
    }

    public static rt0 u(rt0 rt0Var) {
        rt0 rt0VarIntercepted;
        rt0Var.getClass();
        tt0 tt0Var = rt0Var instanceof tt0 ? (tt0) rt0Var : null;
        return (tt0Var == null || (rt0VarIntercepted = tt0Var.intercepted()) == null) ? rt0Var : rt0VarIntercepted;
    }

    public static il6 v(Set set, s33 s33Var) {
        t78.o(set, "set1");
        t78.o(s33Var, "set2");
        return new il6(set, s33Var);
    }

    public static boolean w(byte[] bArr, int i2, ue2 ue2Var) {
        int i3;
        if (Objects.equals(ue2Var.n, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) == 0 && ((i3 = b2 & 31) == 1 || i3 == 9 || i3 == 14)) {
                return false;
            }
        } else if (Objects.equals(ue2Var.n, "video/hevc")) {
            a5 a5VarD = D(new be0(bArr, 4, i2 + 4));
            int i4 = a5VarD.a;
            if (i4 == 35) {
                return false;
            }
            if (i4 <= 14 && i4 % 2 == 0 && a5VarD.c == ue2Var.E - 1) {
                return false;
            }
        }
        return true;
    }

    public static boolean x(Intent intent) {
        String action;
        String str;
        if (intent == null || (action = intent.getAction()) == null) {
            return false;
        }
        if (!action.equals("com.google.android.c2dm.intent.RECEIVE") && !action.equals("com.google.firebase.messaging.RECEIVE_DIRECT_BOOT")) {
            return false;
        }
        String stringExtra = intent.getStringExtra("google.c.sender.id");
        String stringExtra2 = intent.getStringExtra("from");
        if (y(stringExtra)) {
            str = stringExtra;
        } else {
            str = y(stringExtra2) ? stringExtra2 : null;
        }
        if (str == null || str.equals("226773419681")) {
            return false;
        }
        StringBuilder sbO = dr0.o("dropped a push from sender ", str, " (google.c.sender.id=", stringExtra, ", from=");
        sbO.append(stringExtra2);
        sbO.append(")");
        Log.i("PushSenderFilter", sbO.toString());
        return true;
    }

    public static boolean y(String str) {
        if (str != null && str.length() != 0) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if ('0' <= cCharAt && cCharAt < ':') {
                }
            }
            return true;
        }
        return false;
    }

    public static final void z() {
        if (a == null) {
            synchronized (ej2.class) {
                if (a == null) {
                    a = new uo4(20);
                }
            }
        }
    }

    @Override // defpackage.dy7
    public void a() {
    }

    @Override // defpackage.dy7
    public void b() {
    }
}
