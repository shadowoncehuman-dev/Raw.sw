package defpackage;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManager;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j93 {
    public static boolean a = false;
    public static final int[] b = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] c = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] d = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    public static final int[] e = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};
    public static final byte[] f = {112, 114, 111, 0};
    public static final byte[] g = {112, 114, 109, 0};

    public static final boolean A(rd5 rd5Var) {
        rd5Var.getClass();
        return rd5Var.b() == null;
    }

    public static final int B(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * (i2 + (i2 >> 7))) >> 8) << 24);
    }

    public static Map C(Map map) {
        String strConcat;
        HashSet<String> hashSet = new HashSet();
        for (String str : map.keySet()) {
            if (!u17.h0(str, "top", false)) {
                hashSet.add(str);
            }
        }
        if (!(map instanceof HashMap)) {
            map = new HashMap(map);
        }
        for (String str2 : hashSet) {
            Object obj = map.get(str2);
            if (obj == null) {
                a66.m("Required value was null.");
                return null;
            }
            if (u17.h0(str2, "on", false)) {
                strConcat = str2.substring(2);
            } else {
                String strSubstring = str2.substring(0, 1);
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = strSubstring.toUpperCase(locale);
                upperCase.getClass();
                strConcat = upperCase.concat(str2.substring(1));
            }
            map.put("top".concat(strConcat), obj);
        }
        return map;
    }

    public static fe D(y05 y05Var) {
        String str;
        int iM = y05Var.m();
        if (y05Var.m() != 1684108385) {
            q40.I("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM2 = y05Var.m();
        byte[] bArr = b50.a;
        int i = iM2 & 16777215;
        if (i == 13) {
            str = "image/jpeg";
        } else {
            str = i == 14 ? "image/png" : null;
        }
        if (str == null) {
            bv0.t("Unrecognized cover art flags: ", i, "MetadataUtil");
            return null;
        }
        y05Var.O(4);
        int i2 = iM - 16;
        byte[] bArr2 = new byte[i2];
        y05Var.k(bArr2, 0, i2);
        return new fe(str, null, 3, bArr2);
    }

    public static a97 E(int i, y05 y05Var, String str) {
        int iM = y05Var.m();
        if (y05Var.m() == 1684108385 && iM >= 22) {
            y05Var.O(10);
            int iH = y05Var.H();
            if (iH > 0) {
                String strG = pa3.g(iH, "");
                int iH2 = y05Var.H();
                if (iH2 > 0) {
                    strG = strG + "/" + iH2;
                }
                return new a97(str, null, e33.o(strG));
            }
        }
        q40.I("MetadataUtil", "Failed to parse index/count attribute: ".concat(w50.g(i)));
        return null;
    }

    public static int F(y05 y05Var) {
        int iM = y05Var.m();
        if (y05Var.m() == 1684108385) {
            y05Var.O(8);
            int i = iM - 16;
            if (i == 1) {
                return y05Var.A();
            }
            if (i == 2) {
                return y05Var.H();
            }
            if (i == 3) {
                return y05Var.D();
            }
            if (i == 4 && (y05Var.j() & 128) == 0) {
                return y05Var.E();
            }
        }
        q40.I("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static ty2 G(int i, String str, y05 y05Var, boolean z, boolean z2) {
        int iF = F(y05Var);
        if (z2) {
            iF = Math.min(1, iF);
        }
        if (iF >= 0) {
            return z ? new a97(str, null, e33.o(Integer.toString(iF))) : new om0("und", str, Integer.toString(iF));
        }
        q40.I("MetadataUtil", "Failed to parse uint8 attribute: ".concat(w50.g(i)));
        return null;
    }

    public static a97 H(int i, y05 y05Var, String str) {
        int iM = y05Var.m();
        if (y05Var.m() == 1684108385) {
            y05Var.O(8);
            return new a97(str, null, e33.o(y05Var.w(iM - 16)));
        }
        q40.I("MetadataUtil", "Failed to parse text attribute: ".concat(w50.g(i)));
        return null;
    }

    public static int[] I(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iJ = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iJ += (int) eo7.J(byteArrayInputStream, 2);
            iArr[i2] = iJ;
        }
        return iArr;
    }

    public static void J(int i, int[] iArr, int i2, z00 z00Var) {
        int i3;
        int i4;
        int i5;
        z00.e(z00Var);
        int[] iArr2 = new int[i];
        int iD = z00.d(z00Var, 2);
        char c2 = 3;
        boolean z = false;
        boolean z2 = true;
        if (iD == 1) {
            int i6 = i - 1;
            int[] iArr3 = new int[4];
            int iD2 = z00.d(z00Var, 2) + 1;
            int i7 = 0;
            while (i6 != 0) {
                i6 >>= 1;
                i7++;
            }
            for (int i8 = 0; i8 < iD2; i8++) {
                int iD3 = z00.d(z00Var, i7) % i;
                iArr3[i8] = iD3;
                iArr2[iD3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iD2 != 1) {
                if (iD2 == 2) {
                    int i9 = iArr3[0];
                    int i10 = iArr3[1];
                    z = i9 != i10;
                    iArr2[i10] = 1;
                } else if (iD2 != 3) {
                    int i11 = iArr3[0];
                    int i12 = iArr3[1];
                    boolean z3 = (i11 == i12 || i11 == (i4 = iArr3[2]) || i11 == (i5 = iArr3[3]) || i12 == i4 || i12 == i5 || i4 == i5) ? false : true;
                    if (z00.d(z00Var, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z2 = z3;
                } else {
                    int i13 = iArr3[0];
                    int i14 = iArr3[1];
                    if (i13 != i14 && i13 != (i3 = iArr3[2]) && i14 != i3) {
                        z = true;
                    }
                }
                z2 = z;
            }
        } else {
            int[] iArr4 = new int[18];
            int i15 = 0;
            int i16 = 32;
            while (iD < 18 && i16 > 0) {
                int i17 = b[iD];
                z00.b(z00Var);
                long j = z00Var.f;
                char c3 = c2;
                int i18 = z00Var.g;
                int i19 = e[((int) (j >>> i18)) & 15];
                z00Var.g = i18 + (i19 >> 16);
                int i20 = i19 & 65535;
                iArr4[i17] = i20;
                if (i20 != 0) {
                    i16 -= 32 >> i20;
                    i15++;
                }
                iD++;
                c2 = c3;
            }
            if (i15 != 1 && i16 != 0) {
                z2 = false;
            }
            int[] iArr5 = new int[32];
            hm5.F(0, 5, 18, iArr5, iArr4);
            int i21 = 8;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 32768;
            while (i22 < i && i25 > 0) {
                z00.e(z00Var);
                z00.b(z00Var);
                long j2 = z00Var.f;
                int i26 = z00Var.g;
                int i27 = iArr5[((int) (j2 >>> i26)) & 31];
                z00Var.g = i26 + (i27 >> 16);
                int i28 = i27 & 65535;
                if (i28 < 16) {
                    int i29 = i22 + 1;
                    iArr2[i22] = i28;
                    if (i28 != 0) {
                        i25 -= 32768 >> i28;
                        i21 = i28;
                    }
                    i22 = i29;
                    i24 = 0;
                } else {
                    int i30 = i28 - 14;
                    int i31 = i28 == 16 ? i21 : 0;
                    if (i23 != i31) {
                        i23 = i31;
                        i24 = 0;
                    }
                    int iD4 = z00.d(z00Var, i30) + 3 + (i24 > 0 ? (i24 - 2) << i30 : i24);
                    int i32 = iD4 - i24;
                    if (i22 + i32 > i) {
                        p70.m("symbol + repeatDelta > numSymbols");
                        return;
                    }
                    int i33 = 0;
                    while (i33 < i32) {
                        iArr2[i22] = i23;
                        i33++;
                        i22++;
                    }
                    if (i23 != 0) {
                        i25 -= i32 << (15 - i23);
                    }
                    i24 = iD4;
                }
            }
            if (i25 != 0) {
                p70.m("Unused space");
                return;
            }
            int i34 = i - i22;
            int i35 = 0;
            while (i35 < i34) {
                int iMin = Math.min(i35 + 1024, i34) - i35;
                System.arraycopy(ek8.D, 0, iArr2, i22 + i35, iMin);
                i35 += iMin;
            }
        }
        if (z2) {
            hm5.F(i2, 8, i, iArr, iArr2);
        } else {
            p70.m("Can't readHuffmanCode");
        }
    }

    public static dh1[] K(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, dh1[] dh1VarArr) throws IOException {
        byte[] bArr3 = e74.g;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, e74.h)) {
                a66.m("Unsupported meta version");
                return null;
            }
            int iJ = (int) eo7.J(fileInputStream, 2);
            byte[] bArrA = eo7.A(fileInputStream, (int) eo7.J(fileInputStream, 4), (int) eo7.J(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                a66.m("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA);
            try {
                dh1[] dh1VarArrM = M(byteArrayInputStream, bArr2, iJ, dh1VarArr);
                byteArrayInputStream.close();
                return dh1VarArrM;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(e74.b, bArr2)) {
            a66.m("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            a66.m("Unsupported meta version");
            return null;
        }
        int iJ2 = (int) eo7.J(fileInputStream, 1);
        byte[] bArrA2 = eo7.A(fileInputStream, (int) eo7.J(fileInputStream, 4), (int) eo7.J(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            a66.m("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrA2);
        try {
            dh1[] dh1VarArrL = L(byteArrayInputStream2, iJ2, dh1VarArr);
            byteArrayInputStream2.close();
            return dh1VarArrL;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static dh1[] L(ByteArrayInputStream byteArrayInputStream, int i, dh1[] dh1VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new dh1[0];
        }
        if (i != dh1VarArr.length) {
            a66.m("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iJ = (int) eo7.J(byteArrayInputStream, 2);
            iArr[i2] = (int) eo7.J(byteArrayInputStream, 2);
            strArr[i2] = new String(eo7.y(byteArrayInputStream, iJ), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            dh1 dh1Var = dh1VarArr[i3];
            if (!dh1Var.b.equals(strArr[i3])) {
                a66.m("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            dh1Var.e = i4;
            dh1Var.h = I(byteArrayInputStream, i4);
        }
        return dh1VarArr;
    }

    public static dh1[] M(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, dh1[] dh1VarArr) {
        dh1 dh1Var;
        if (byteArrayInputStream.available() == 0) {
            return new dh1[0];
        }
        if (i != dh1VarArr.length) {
            a66.m("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            eo7.J(byteArrayInputStream, 2);
            String str = new String(eo7.y(byteArrayInputStream, (int) eo7.J(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long J = eo7.J(byteArrayInputStream, 4);
            int iJ = (int) eo7.J(byteArrayInputStream, 2);
            if (dh1VarArr.length <= 0) {
                dh1Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= dh1VarArr.length) {
                    dh1Var = null;
                    break;
                }
                if (dh1VarArr[i3].b.equals(strSubstring)) {
                    dh1Var = dh1VarArr[i3];
                    break;
                }
                i3++;
            }
            if (dh1Var == null) {
                a66.m("Missing profile key: ".concat(str));
                return null;
            }
            dh1Var.d = J;
            int[] iArrI = I(byteArrayInputStream, iJ);
            if (Arrays.equals(bArr, e74.f)) {
                dh1Var.e = iJ;
                dh1Var.h = iArrI;
            }
        }
        return dh1VarArr;
    }

    public static dh1[] N(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, e74.c)) {
            a66.m("Unsupported version");
            return null;
        }
        int iJ = (int) eo7.J(fileInputStream, 1);
        byte[] bArrA = eo7.A(fileInputStream, (int) eo7.J(fileInputStream, 4), (int) eo7.J(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            a66.m("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA);
        try {
            dh1[] dh1VarArrP = P(byteArrayInputStream, str, iJ);
            byteArrayInputStream.close();
            return dh1VarArrP;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static int O(int[] iArr, int i, z00 z00Var) {
        long j = z00Var.f;
        int i2 = z00Var.g;
        int i3 = (int) (j >>> i2);
        int i4 = i + (i3 & 255);
        int i5 = iArr[i4];
        int i6 = i5 >> 16;
        int i7 = i5 & 65535;
        if (i6 <= 8) {
            z00Var.g = i2 + i6;
            return i7;
        }
        int i8 = iArr[i4 + i7 + ((i3 & ((1 << i6) - 1)) >>> 8)];
        z00Var.g = (i8 >> 16) + 8 + i2;
        return i8 & 65535;
    }

    public static dh1[] P(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new dh1[0];
        }
        dh1[] dh1VarArr = new dh1[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iJ = (int) eo7.J(byteArrayInputStream, 2);
            int iJ2 = (int) eo7.J(byteArrayInputStream, 2);
            dh1VarArr[i3] = new dh1(str, new String(eo7.y(byteArrayInputStream, iJ), StandardCharsets.UTF_8), eo7.J(byteArrayInputStream, 4), iJ2, (int) eo7.J(byteArrayInputStream, 4), (int) eo7.J(byteArrayInputStream, 4), new int[iJ2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            dh1 dh1Var = dh1VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = dh1Var.f;
            int i6 = dh1Var.g;
            TreeMap treeMap = dh1Var.i;
            int i7 = iAvailable - i5;
            int iJ3 = i2;
            while (byteArrayInputStream.available() > i7) {
                iJ3 += (int) eo7.J(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iJ3), 1);
                int iJ4 = (int) eo7.J(byteArrayInputStream, 2);
                while (iJ4 > 0) {
                    eo7.J(byteArrayInputStream, 2);
                    int iJ5 = (int) eo7.J(byteArrayInputStream, 1);
                    if (iJ5 != 6 && iJ5 != 7) {
                        while (iJ5 > 0) {
                            eo7.J(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iJ6 = (int) eo7.J(byteArrayInputStream, 1); iJ6 > 0; iJ6--) {
                                eo7.J(byteArrayInputStream, 2);
                            }
                            iJ5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iJ4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                a66.m("Read too much data during profile line parse");
                return null;
            }
            dh1Var.h = I(byteArrayInputStream, dh1Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(eo7.y(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return dh1VarArr;
    }

    public static void Q(Map map, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (obj != null && yh7.B(value) && yh7.B(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap map3 = new HashMap((Map) obj);
                    map.replace(str, yh7.f(map3));
                    obj = map3;
                }
                Map mapF = yh7.f(obj);
                value.getClass();
                Q(mapF, yh7.f(value));
            } else {
                map.put(str, value);
            }
        }
    }

    public static final void R(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static float S(ReadableArray readableArray, int i, float f2, float f3) {
        double d2;
        String string;
        if (readableArray.size() > i) {
            int i2 = er6.a[readableArray.getType(i).ordinal()];
            if (i2 == 1) {
                d2 = readableArray.getDouble(i);
            } else if (i2 == 2 && (string = readableArray.getString(i)) != null && u17.a0(string, "%", false)) {
                try {
                    d2 = (Double.parseDouble(m17.m0(1, string)) * ((double) f2)) / 100.0d;
                } catch (NumberFormatException unused) {
                }
            }
            return (float) d2;
        }
        return f3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 */
    /* JADX WARN: Code duplicated, block: B:12:0x0025 */
    public static final int T(qi6 qi6Var, int i) {
        int i2;
        int[] iArr = qi6Var.C;
        int i3 = i + 1;
        int length = qi6Var.B.length;
        iArr.getClass();
        int i4 = length - 1;
        int i5 = 0;
        while (i5 <= i4) {
            i2 = (i5 + i4) >>> 1;
            int i6 = iArr[i2];
            if (i6 < i3) {
                i5 = i2 + 1;
            } else {
                if (i6 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                i4 = i2 - 1;
            }
        }
        i2 = (-i5) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void U(Drawable drawable, Drawable.Callback callback, ke7 ke7Var) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        je7 je7Var = drawable instanceof je7 ? (je7) drawable : null;
        if (je7Var != null) {
            je7Var.q(ke7Var);
        }
    }

    public static void V(int i, jd4 jd4Var, te2 te2Var, jd4 jd4Var2, jd4... jd4VarArr) {
        if (jd4Var2 == null) {
            jd4Var2 = new jd4(new fd4[0]);
        }
        if (jd4Var != null) {
            b33 b33VarJ = e33.j();
            for (fd4 fd4Var : jd4Var.a) {
                if (w34.class.isAssignableFrom(fd4Var.getClass())) {
                    b33VarJ.c((fd4) w34.class.cast(fd4Var));
                }
            }
            c33 c33VarM = b33VarJ.g().m(0);
            while (c33VarM.hasNext()) {
                w34 w34Var = (w34) c33VarM.next();
                if (!w34Var.a.equals("com.android.capture.fps") || i == 2) {
                    jd4Var2 = jd4Var2.a(w34Var);
                }
            }
        }
        for (jd4 jd4Var3 : jd4VarArr) {
            jd4Var2 = jd4Var2.b(jd4Var3);
        }
        if (jd4Var2.a.length > 0) {
            te2Var.k = jd4Var2;
        }
    }

    public static j63 W(int i, l63 l63Var) {
        l63Var.getClass();
        d(i > 0, Integer.valueOf(i));
        int i2 = ((j63) l63Var).x;
        int i3 = ((j63) l63Var).y;
        if (((j63) l63Var).z <= 0) {
            i = -i;
        }
        return new j63(i2, i3, i);
    }

    public static boolean X(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, dh1[] dh1VarArr) throws IOException {
        int i;
        long j;
        int length;
        byte[] bArr2 = e74.f;
        byte[] bArr3 = e74.e;
        byte[] bArr4 = e74.b;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = e74.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM = m(dh1VarArr, bArr5);
                eo7.W(byteArrayOutputStream, dh1VarArr.length, 1);
                eo7.W(byteArrayOutputStream, bArrM.length, 4);
                byte[] bArrG = eo7.g(bArrM);
                eo7.W(byteArrayOutputStream, bArrG.length, 4);
                byteArrayOutputStream.write(bArrG);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                eo7.W(byteArrayOutputStream, dh1VarArr.length, 1);
                for (dh1 dh1Var : dh1VarArr) {
                    int size = dh1Var.i.size() * 4;
                    String strS = s(bArr3, dh1Var.a, dh1Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    eo7.X(byteArrayOutputStream, strS.getBytes(charset).length);
                    eo7.X(byteArrayOutputStream, dh1Var.h.length);
                    eo7.W(byteArrayOutputStream, size, 4);
                    eo7.W(byteArrayOutputStream, dh1Var.c, 4);
                    byteArrayOutputStream.write(strS.getBytes(charset));
                    Iterator it = dh1Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        eo7.X(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        eo7.X(byteArrayOutputStream, 0);
                    }
                    for (int i3 : dh1Var.h) {
                        eo7.X(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr6 = e74.d;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrM2 = m(dh1VarArr, bArr6);
                eo7.W(byteArrayOutputStream, dh1VarArr.length, 1);
                eo7.W(byteArrayOutputStream, bArrM2.length, 4);
                byte[] bArrG2 = eo7.g(bArrM2);
                eo7.W(byteArrayOutputStream, bArrG2.length, 4);
                byteArrayOutputStream.write(bArrG2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            eo7.X(byteArrayOutputStream, dh1VarArr.length);
            for (dh1 dh1Var2 : dh1VarArr) {
                String str = dh1Var2.a;
                TreeMap treeMap = dh1Var2.i;
                String strS2 = s(bArr2, str, dh1Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                eo7.X(byteArrayOutputStream, strS2.getBytes(charset2).length);
                eo7.X(byteArrayOutputStream, treeMap.size());
                eo7.X(byteArrayOutputStream, dh1Var2.h.length);
                eo7.W(byteArrayOutputStream, dh1Var2.c, 4);
                byteArrayOutputStream.write(strS2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    eo7.X(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : dh1Var2.h) {
                    eo7.X(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            eo7.X(byteArrayOutputStream2, dh1VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (dh1 dh1Var3 : dh1VarArr) {
                eo7.W(byteArrayOutputStream2, dh1Var3.c, 4);
                eo7.W(byteArrayOutputStream2, dh1Var3.d, 4);
                eo7.W(byteArrayOutputStream2, dh1Var3.g, 4);
                String strS3 = s(bArr4, dh1Var3.a, dh1Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strS3.getBytes(charset3).length;
                eo7.X(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strS3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            p68 p68Var = new p68(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList.add(p68Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < dh1VarArr.length) {
                try {
                    dh1 dh1Var4 = dh1VarArr[i7];
                    eo7.X(byteArrayOutputStream3, i7);
                    eo7.X(byteArrayOutputStream3, dh1Var4.e);
                    i8 = i8 + 4 + (dh1Var4.e * i5);
                    int[] iArr = dh1Var4.h;
                    int length3 = iArr.length;
                    int i9 = i2;
                    while (i2 < length3) {
                        int i10 = iArr[i2];
                        eo7.X(byteArrayOutputStream3, i10 - i9);
                        i2++;
                        i5 = i5;
                        i9 = i10;
                    }
                    i7++;
                    i2 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i11 = i5;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            p68 p68Var2 = new p68(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList.add(p68Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            for (int i13 = 0; i13 < dh1VarArr.length; i13++) {
                try {
                    dh1 dh1Var5 = dh1VarArr[i13];
                    Iterator it3 = dh1Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        d0(byteArrayOutputStream5, iIntValue, dh1Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            e0(byteArrayOutputStream6, dh1Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            eo7.X(byteArrayOutputStream4, i13);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            eo7.W(byteArrayOutputStream4, length4, 4);
                            eo7.X(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i14 + length4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            p68 p68Var3 = new p68(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList.add(p68Var3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            eo7.W(byteArrayOutputStream, arrayList.size(), 4);
            int i15 = 0;
            while (i15 < arrayList.size()) {
                p68 p68Var4 = (p68) arrayList.get(i15);
                int i16 = p68Var4.a;
                byte[] bArr7 = p68Var4.b;
                if (i16 != 1) {
                    i = i11;
                    if (i16 == i) {
                        j = 1;
                    } else if (i16 == 3) {
                        j = 2;
                    } else if (i16 == 4) {
                        j = 3;
                    } else {
                        if (i16 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                } else {
                    i = i11;
                    j = 0;
                }
                eo7.W(byteArrayOutputStream, j, 4);
                eo7.W(byteArrayOutputStream, size2, 4);
                if (p68Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrG3 = eo7.g(bArr7);
                    arrayList2.add(bArrG3);
                    eo7.W(byteArrayOutputStream, bArrG3.length, 4);
                    eo7.W(byteArrayOutputStream, length5, 4);
                    length = bArrG3.length;
                } else {
                    arrayList2.add(bArr7);
                    eo7.W(byteArrayOutputStream, bArr7.length, 4);
                    eo7.W(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                i11 = i;
            }
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i17));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static l63 Y(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new l63(i, i2 - 1, 1);
        }
        l63 l63Var = l63.A;
        return l63.A;
    }

    public static final boolean a(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (t73.g(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static hi7 a0(hi7 hi7Var) {
        if (!(hi7Var instanceof n43)) {
            return new jd0(hi7Var, 0);
        }
        n43 n43Var = (n43) hi7Var;
        ai7[] ai7VarArr = n43Var.b;
        ei7[] ei7VarArr = n43Var.c;
        ei7VarArr.getClass();
        ai7VarArr.getClass();
        int iMin = Math.min(ei7VarArr.length, ai7VarArr.length);
        ArrayList<Pair> arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new Pair(ei7VarArr[i], ai7VarArr[i]));
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        for (Pair pair : arrayList) {
            arrayList2.add(l((ei7) pair.x, (ai7) pair.y));
        }
        return new n43(ai7VarArr, (ei7[]) arrayList2.toArray(new ei7[0]), true);
    }

    public static final String b(Object[] objArr, int i, int i2, w3 w3Var) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == w3Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void b0(ByteArrayOutputStream byteArrayOutputStream, dh1 dh1Var) throws IOException {
        e0(byteArrayOutputStream, dh1Var);
        int i = dh1Var.g;
        int[] iArr = dh1Var.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            eo7.X(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : dh1Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static i66 c(int i, String str) {
        TreeMap treeMap = i66.F;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                i66 i66Var = new i66(i);
                i66Var.y = str;
                i66Var.E = i;
                return i66Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            i66 i66Var2 = (i66) entryCeilingEntry.getValue();
            i66Var2.getClass();
            i66Var2.y = str;
            i66Var2.E = i;
            return i66Var2;
        }
    }

    public static void c0(ByteArrayOutputStream byteArrayOutputStream, dh1 dh1Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        eo7.X(byteArrayOutputStream, str.getBytes(charset).length);
        eo7.X(byteArrayOutputStream, dh1Var.e);
        eo7.W(byteArrayOutputStream, dh1Var.f, 4);
        eo7.W(byteArrayOutputStream, dh1Var.c, 4);
        eo7.W(byteArrayOutputStream, dh1Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static final void d(boolean z, Number number) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }

    public static void d0(ByteArrayOutputStream byteArrayOutputStream, int i, dh1 dh1Var) throws IOException {
        int i2 = dh1Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : dh1Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final void e(AutoCloseable autoCloseable, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    d37.n(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    hl0.d(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    a66.i();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e0(ByteArrayOutputStream byteArrayOutputStream, dh1 dh1Var) {
        int i = 0;
        for (Map.Entry entry : dh1Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                eo7.X(byteArrayOutputStream, iIntValue - i);
                eo7.X(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    public static double f(double d2) {
        if (d2 < 0.0d) {
            return 0.0d;
        }
        if (d2 > 1.0d) {
            return 1.0d;
        }
        return d2;
    }

    public static float g(float f2, float f3, float f4) {
        if (f3 <= f4) {
            if (f2 < f3) {
                return f3;
            }
            return f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int h(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static int i(int i, l63 l63Var) {
        int i2 = ((j63) l63Var).y;
        int i3 = ((j63) l63Var).x;
        if (!l63Var.isEmpty()) {
            if (i < Integer.valueOf(i3).intValue()) {
                return Integer.valueOf(i3).intValue();
            }
            return i > Integer.valueOf(i2).intValue() ? Integer.valueOf(i2).intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + l63Var + '.');
    }

    public static long j(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbL = bv0.l(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbL.append(j2);
        sbL.append('.');
        throw new IllegalArgumentException(sbL.toString());
    }

    public static final void k(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static final ei7 l(ei7 ei7Var, ai7 ai7Var) {
        if (ai7Var == null || ei7Var.a() == fs7.z) {
            return ei7Var;
        }
        if (ai7Var.C() != ei7Var.a()) {
            id0 id0Var = new id0(ei7Var);
            zg7.y.getClass();
            return new xy6(new fd0(ei7Var, id0Var, false, zg7.z));
        }
        if (!ei7Var.c()) {
            return new xy6(ei7Var.b());
        }
        aw3 aw3Var = iw3.e;
        aw3Var.getClass();
        return new xy6(new gq3(aw3Var, new o4(5, ei7Var)));
    }

    public static byte[] m(dh1[] dh1VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (dh1 dh1Var : dh1VarArr) {
            length += ((((dh1Var.g * 2) + 7) & (-8)) / 8) + (dh1Var.e * 2) + s(bArr, dh1Var.a, dh1Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + dh1Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, e74.d)) {
            int length2 = dh1VarArr.length;
            while (i < length2) {
                dh1 dh1Var2 = dh1VarArr[i];
                c0(byteArrayOutputStream, dh1Var2, s(bArr, dh1Var2.a, dh1Var2.b));
                b0(byteArrayOutputStream, dh1Var2);
                i++;
            }
        } else {
            for (dh1 dh1Var3 : dh1VarArr) {
                c0(byteArrayOutputStream, dh1Var3, s(bArr, dh1Var3.a, dh1Var3.b));
            }
            int length3 = dh1VarArr.length;
            while (i < length3) {
                b0(byteArrayOutputStream, dh1VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static void n(lz6 lz6Var, int i) {
        int i2;
        z00 z00Var = lz6Var.c;
        int[] iArr = lz6Var.p;
        int i3 = i * 2;
        z00.b(z00Var);
        int i4 = i * 1080;
        int iO = O(lz6Var.e, i4, z00Var);
        int[] iArr2 = lz6Var.n;
        int[] iArr3 = lz6Var.f;
        z00.b(z00Var);
        int iO2 = O(iArr3, i4, z00Var);
        iArr2[i] = z00.d(z00Var, u53.g[iO2]) + u53.f[iO2];
        if (iO == 1) {
            i2 = iArr[i3 + 1] + 1;
        } else {
            i2 = iO == 0 ? iArr[i3] : iO - 2;
        }
        int i5 = lz6Var.o[i];
        if (i2 >= i5) {
            i2 -= i5;
        }
        int i6 = i3 + 1;
        iArr[i3] = iArr[i6];
        iArr[i6] = i2;
    }

    public static int o(int i, byte[] bArr, z00 z00Var) {
        int iD;
        z00.e(z00Var);
        if (z00.d(z00Var, 1) != 0) {
            int iD2 = z00.d(z00Var, 3);
            iD = iD2 == 0 ? 1 : z00.d(z00Var, iD2) + (1 << iD2);
        } else {
            iD = 0;
        }
        int i2 = iD + 1;
        if (i2 == 1) {
            int i3 = 0;
            while (i3 < i) {
                int iMin = Math.min(i3 + 1024, i) - i3;
                System.arraycopy(ek8.C, 0, bArr, i3, iMin);
                i3 += iMin;
            }
        } else {
            int iD3 = z00.d(z00Var, 1) == 1 ? z00.d(z00Var, 4) + 1 : 0;
            int[] iArr = new int[1080];
            J(i2 + iD3, iArr, 0, z00Var);
            int i4 = 0;
            while (i4 < i) {
                z00.e(z00Var);
                z00.b(z00Var);
                int iO = O(iArr, 0, z00Var);
                if (iO == 0) {
                    bArr[i4] = 0;
                } else if (iO <= iD3) {
                    for (int iD4 = z00.d(z00Var, iO) + (1 << iO); iD4 != 0; iD4--) {
                        if (i4 >= i) {
                            p70.m("Corrupted context map");
                            return 0;
                        }
                        bArr[i4] = 0;
                        i4++;
                    }
                } else {
                    bArr[i4] = (byte) (iO - iD3);
                }
                i4++;
            }
            if (z00.d(z00Var, 1) == 1) {
                int[] iArr2 = new int[256];
                for (int i5 = 0; i5 < 256; i5++) {
                    iArr2[i5] = i5;
                }
                for (int i6 = 0; i6 < i; i6++) {
                    int i7 = bArr[i6] & 255;
                    int i8 = iArr2[i7];
                    bArr[i6] = (byte) i8;
                    if (i7 != 0) {
                        while (i7 > 0) {
                            iArr2[i7] = iArr2[i7 - 1];
                            i7--;
                        }
                        iArr2[0] = i8;
                    }
                }
            }
        }
        return i2;
    }

    public static void p(lz6 lz6Var) {
        n(lz6Var, 0);
        int i = lz6Var.p[1];
        int i2 = i << 6;
        lz6Var.A = i2;
        lz6Var.v = ((int[]) lz6Var.k.A)[lz6Var.z[i2] & 255];
        byte b2 = lz6Var.y[i];
        int[] iArr = t73.b;
        lz6Var.C = iArr[b2];
        lz6Var.D = iArr[b2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:155:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:156:0x03c7 */
    /* JADX WARN: Code duplicated, block: B:158:0x03ce */
    /* JADX WARN: Code duplicated, block: B:161:0x03f7 */
    /* JADX WARN: Code duplicated, block: B:165:0x0435 */
    /* JADX WARN: Code duplicated, block: B:167:0x043b */
    /* JADX WARN: Code duplicated, block: B:169:0x0442 */
    /* JADX WARN: Code duplicated, block: B:174:0x047e */
    /* JADX WARN: Code duplicated, block: B:175:0x0480 */
    /* JADX WARN: Code duplicated, block: B:178:0x0498 */
    /* JADX WARN: Code duplicated, block: B:180:0x04a1 */
    /* JADX WARN: Code duplicated, block: B:184:0x04f7 */
    /* JADX WARN: Code duplicated, block: B:188:0x0503 */
    /* JADX WARN: Code duplicated, block: B:190:0x050c */
    /* JADX WARN: Code duplicated, block: B:191:0x0511 */
    /* JADX WARN: Code duplicated, block: B:193:0x0515 */
    /* JADX WARN: Code duplicated, block: B:195:0x051d */
    /* JADX WARN: Code duplicated, block: B:198:0x0542 */
    /* JADX WARN: Code duplicated, block: B:199:0x0544 */
    /* JADX WARN: Code duplicated, block: B:202:0x0557 */
    /* JADX WARN: Code duplicated, block: B:205:0x0585 */
    /* JADX WARN: Code duplicated, block: B:206:0x0596 */
    /* JADX WARN: Code duplicated, block: B:209:0x059c */
    /* JADX WARN: Code duplicated, block: B:211:0x05a2 */
    /* JADX WARN: Code duplicated, block: B:214:0x05a9 */
    /* JADX WARN: Code duplicated, block: B:217:0x05b3 */
    /* JADX WARN: Code duplicated, block: B:218:0x05b9 */
    /* JADX WARN: Code duplicated, block: B:219:0x05bb */
    /* JADX WARN: Code duplicated, block: B:222:0x05c9 */
    /* JADX WARN: Code duplicated, block: B:225:0x05e0 */
    /* JADX WARN: Code duplicated, block: B:234:0x060b */
    /* JADX WARN: Code duplicated, block: B:239:0x063a */
    /* JADX WARN: Code duplicated, block: B:397:0x0643 */
    /* JADX WARN: Code duplicated, block: B:398:0x063f */
    /* JADX WARN: Code duplicated, block: B:416:0x0603 */
    /* JADX WARN: Code duplicated, block: B:417:0x0628 */
    /* JADX WARN: Code duplicated, block: B:418:? */
    /* JADX WARN: Code duplicated, block: B:419:? */
    /* JADX WARN: Code duplicated, block: B:421:0x046d */
    /* JADX WARN: Code duplicated, block: B:422:0x047b */
    /* JADX WARN: Code duplicated, block: B:423:0x04e8 */
    public static void q(lz6 lz6Var) {
        int i;
        int i2;
        int iD;
        int i3;
        char c2;
        int i4;
        int i5;
        int iO;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iO2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24 = lz6Var.a;
        int[] iArr2 = lz6Var.p;
        qi2 qi2Var = lz6Var.m;
        qi2 qi2Var2 = lz6Var.k;
        qi2 qi2Var3 = lz6Var.l;
        z00 z00Var = lz6Var.c;
        int[] iArr3 = lz6Var.n;
        if (i24 == 0) {
            a66.m("Can't decompress until initialized");
            return;
        }
        if (i24 == 11) {
            a66.m("Can't decompress after close");
            return;
        }
        int i25 = 1;
        int i26 = lz6Var.P - 1;
        byte[] bArr = lz6Var.d;
        while (true) {
            int i27 = lz6Var.a;
            int i28 = i25;
            if (i27 == 10) {
                if (i27 == 10) {
                    if (lz6Var.g < 0) {
                        p70.m("Invalid metablock length");
                        return;
                    }
                    int i29 = (64 - z00Var.g) & 7;
                    if (i29 == 0 || z00.d(z00Var, i29) == 0) {
                        z00.a(z00Var, true);
                        return;
                    } else {
                        p70.m("Corrupted padding bits");
                        return;
                    }
                }
                return;
            }
            if (i27 != 12) {
                switch (i27) {
                    case 1:
                        if (lz6Var.g < 0) {
                            p70.m("Invalid metablock length");
                            return;
                        }
                        if (lz6Var.h) {
                            lz6Var.b = 10;
                            lz6Var.X = lz6Var.r;
                            lz6Var.W = 0;
                            lz6Var.a = 12;
                        } else {
                            qi2Var2.z = null;
                            qi2Var2.A = null;
                            qi2Var3.z = null;
                            qi2Var3.A = null;
                            qi2Var.z = null;
                            qi2Var.A = null;
                            z00.e(z00Var);
                            boolean z = z00.d(z00Var, 1) == 1;
                            lz6Var.h = z;
                            lz6Var.g = 0;
                            lz6Var.i = false;
                            lz6Var.j = false;
                            if (!z || z00.d(z00Var, 1) == 0) {
                                int iD2 = z00.d(z00Var, 2) + 4;
                                if (iD2 == 7) {
                                    lz6Var.j = true;
                                    if (z00.d(z00Var, 1) != 0) {
                                        p70.m("Corrupted reserved bit");
                                        return;
                                    }
                                    int iD3 = z00.d(z00Var, 2);
                                    if (iD3 != 0) {
                                        for (int i30 = 0; i30 < iD3; i30++) {
                                            int iD4 = z00.d(z00Var, 8);
                                            if (iD4 == 0 && i30 + 1 == iD3 && iD3 > 1) {
                                                p70.m("Exuberant nibble");
                                                return;
                                            }
                                            lz6Var.g = (iD4 << (i30 * 8)) | lz6Var.g;
                                        }
                                    }
                                } else {
                                    for (int i31 = 0; i31 < iD2; i31++) {
                                        int iD5 = z00.d(z00Var, 4);
                                        if (iD5 == 0 && i31 + 1 == iD2 && iD2 > 4) {
                                            p70.m("Exuberant nibble");
                                            return;
                                        }
                                        lz6Var.g = (iD5 << (i31 * 4)) | lz6Var.g;
                                    }
                                }
                                lz6Var.g++;
                                if (!lz6Var.h) {
                                    lz6Var.i = z00.d(z00Var, 1) == 1;
                                }
                            }
                            if (lz6Var.g != 0 || lz6Var.j) {
                                if (lz6Var.i || lz6Var.j) {
                                    int i32 = (64 - z00Var.g) & 7;
                                    if (i32 != 0 && z00.d(z00Var, i32) != 0) {
                                        p70.m("Corrupted padding bits");
                                        return;
                                    }
                                    lz6Var.a = lz6Var.j ? 4 : 5;
                                } else {
                                    lz6Var.a = 2;
                                }
                                if (!lz6Var.j) {
                                    long j = lz6Var.Q + ((long) lz6Var.g);
                                    lz6Var.Q = j;
                                    int i33 = lz6Var.P;
                                    int i34 = lz6Var.O;
                                    if (i33 < i34) {
                                        if (i34 > j) {
                                            int length = ((int) j) + lz6Var.R.length;
                                            while (true) {
                                                int i35 = i34 >> 1;
                                                if (i35 > length) {
                                                    i34 = i35;
                                                } else if (!lz6Var.h && i34 < 16384 && lz6Var.O >= 16384) {
                                                    i34 = 16384;
                                                }
                                            }
                                        }
                                        int i36 = lz6Var.P;
                                        if (i34 > i36) {
                                            byte[] bArr2 = new byte[i34 + 37];
                                            byte[] bArr3 = lz6Var.d;
                                            if (bArr3 != null) {
                                                System.arraycopy(bArr3, 0, bArr2, 0, i36);
                                            } else {
                                                byte[] bArr4 = lz6Var.R;
                                                if (bArr4.length != 0) {
                                                    int length2 = bArr4.length;
                                                    int i37 = lz6Var.N;
                                                    if (length2 > i37) {
                                                        int i38 = length2 - i37;
                                                        length2 = i37;
                                                        i = i38;
                                                    } else {
                                                        i = 0;
                                                    }
                                                    System.arraycopy(bArr4, i, bArr2, 0, length2);
                                                    lz6Var.r = length2;
                                                    lz6Var.S = length2;
                                                }
                                            }
                                            lz6Var.d = bArr2;
                                            lz6Var.P = i34;
                                        }
                                    }
                                }
                            }
                        }
                        i26 = lz6Var.P - 1;
                        bArr = lz6Var.d;
                        i25 = 1;
                        break;
                        break;
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        int i39 = i28;
                        int[] iArr4 = lz6Var.f;
                        int[] iArr5 = lz6Var.o;
                        int i40 = 0;
                        while (i40 < 3) {
                            if (z00.d(z00Var, i39) != 0) {
                                int iD6 = z00.d(z00Var, 3);
                                iD = iD6 == 0 ? i39 : z00.d(z00Var, iD6) + (i39 << iD6);
                            } else {
                                iD = 0;
                            }
                            iArr5[i40] = iD + 1;
                            iArr3[i40] = 268435456;
                            int i41 = iArr5[i40];
                            if (i41 > i39) {
                                int i42 = i40 * 1080;
                                J(i41 + 2, lz6Var.e, i42, z00Var);
                                J(26, iArr4, i42, z00Var);
                                z00.b(z00Var);
                                int iO3 = O(iArr4, i42, z00Var);
                                iArr3[i40] = z00.d(z00Var, u53.g[iO3]) + u53.f[iO3];
                            }
                            i40++;
                            i39 = 1;
                        }
                        z00.e(z00Var);
                        lz6Var.J = z00.d(z00Var, 2);
                        int iD7 = z00.d(z00Var, 4);
                        int i43 = lz6Var.J;
                        int i44 = (iD7 << i43) + 16;
                        lz6Var.H = i44;
                        lz6Var.I = (1 << i43) - 1;
                        int i45 = i44 + (48 << i43);
                        char c3 = 0;
                        lz6Var.y = new byte[iArr5[0]];
                        int i46 = 0;
                        while (true) {
                            int i47 = iArr5[c3];
                            if (i46 >= i47) {
                                int i48 = i47 << 6;
                                byte[] bArr5 = new byte[i48];
                                lz6Var.z = bArr5;
                                int iO4 = o(i48, bArr5, z00Var);
                                lz6Var.u = true;
                                for (int i49 = 0; i49 < (iArr5[0] << 6); i49++) {
                                    if (lz6Var.z[i49] != (i49 >> 6)) {
                                        lz6Var.u = false;
                                        int i50 = iArr5[2] << 2;
                                        byte[] bArr6 = new byte[i50];
                                        lz6Var.G = bArr6;
                                        int iO5 = o(i50, bArr6, z00Var);
                                        qi2Var2.y = 256;
                                        qi2Var2.z = new int[iO4 * 1080];
                                        qi2Var2.A = new int[iO4];
                                        int i51 = iArr5[1];
                                        qi2Var3.y = 704;
                                        qi2Var3.z = new int[i51 * 1080];
                                        qi2Var3.A = new int[i51];
                                        qi2Var.y = i45;
                                        qi2Var.z = new int[iO5 * 1080];
                                        qi2Var.A = new int[iO5];
                                        qi2.l(qi2Var2, z00Var);
                                        qi2.l(qi2Var3, z00Var);
                                        qi2.l(qi2Var, z00Var);
                                        lz6Var.A = 0;
                                        lz6Var.B = 0;
                                        int[] iArr6 = t73.b;
                                        byte b2 = lz6Var.y[0];
                                        lz6Var.C = iArr6[b2];
                                        i2 = 1;
                                        lz6Var.D = iArr6[b2 + 1];
                                        lz6Var.v = ((int[]) qi2Var2.A)[0];
                                        lz6Var.E = ((int[]) qi2Var3.A)[0];
                                        iArr2[4] = 1;
                                        iArr2[2] = 1;
                                        iArr2[0] = 1;
                                        iArr2[5] = 0;
                                        iArr2[3] = 0;
                                        iArr2[1] = 0;
                                        lz6Var.a = 3;
                                        if (lz6Var.g > 0) {
                                            z00.e(z00Var);
                                            if (iArr3[i2] == 0) {
                                                n(lz6Var, i2);
                                                lz6Var.E = ((int[]) qi2Var3.A)[iArr2[3]];
                                            }
                                            iArr3[i2] = iArr3[i2] - i2;
                                            z00.b(z00Var);
                                            int iO6 = O((int[]) qi2Var3.z, lz6Var.E, z00Var);
                                            i3 = iO6 >>> 6;
                                            lz6Var.F = 0;
                                            if (i3 >= 2) {
                                                i3 -= 2;
                                                lz6Var.F = -1;
                                            }
                                            int i52 = u53.l[i3] + ((iO6 >>> 3) & 7);
                                            int i53 = u53.m[i3] + (iO6 & 7);
                                            lz6Var.x = z00.d(z00Var, u53.i[i52]) + u53.h[i52];
                                            lz6Var.L = z00.d(z00Var, u53.k[i53]) + u53.j[i53];
                                            c2 = 0;
                                            lz6Var.w = 0;
                                            lz6Var.a = 6;
                                            if (lz6Var.u) {
                                                int i54 = lz6Var.r;
                                                i4 = bArr[(i54 - 1) & i26] & 255;
                                                i5 = bArr[(i54 - 2) & i26] & 255;
                                                while (true) {
                                                    if (lz6Var.w < lz6Var.x) {
                                                        z00.e(z00Var);
                                                        if (iArr3[0] == 0) {
                                                            p(lz6Var);
                                                        }
                                                        byte[] bArr7 = lz6Var.z;
                                                        int i55 = lz6Var.A;
                                                        int[] iArr7 = t73.a;
                                                        int i56 = bArr7[i55 + (iArr7[lz6Var.D + i5] | iArr7[lz6Var.C + i4])] & 255;
                                                        iArr3[0] = iArr3[0] - 1;
                                                        z00.b(z00Var);
                                                        iO = O((int[]) qi2Var2.z, ((int[]) qi2Var2.A)[i56], z00Var);
                                                        i6 = lz6Var.r;
                                                        bArr[i6] = (byte) iO;
                                                        lz6Var.w++;
                                                        lz6Var.r = i6 + 1;
                                                        if (i6 == i26) {
                                                            i7 = 6;
                                                            lz6Var.b = 6;
                                                            lz6Var.X = lz6Var.P;
                                                            lz6Var.W = 0;
                                                            lz6Var.a = 12;
                                                        } else {
                                                            int i57 = i4;
                                                            i4 = iO;
                                                            i5 = i57;
                                                        }
                                                    }
                                                }
                                                if (lz6Var.a == i7) {
                                                    i8 = lz6Var.g - lz6Var.x;
                                                    lz6Var.g = i8;
                                                    if (i8 <= 0) {
                                                        if (lz6Var.F < 0) {
                                                            z00.e(z00Var);
                                                            if (iArr3[2] == 0) {
                                                                n(lz6Var, 2);
                                                                lz6Var.B = iArr2[5] << 2;
                                                            }
                                                            iArr3[2] = iArr3[2] - 1;
                                                            z00.b(z00Var);
                                                            int[] iArr8 = (int[]) qi2Var.z;
                                                            int[] iArr9 = (int[]) qi2Var.A;
                                                            byte[] bArr8 = lz6Var.G;
                                                            int i58 = lz6Var.B;
                                                            i15 = lz6Var.L;
                                                            if (i15 > 4) {
                                                                i16 = 3;
                                                            } else {
                                                                i16 = i15 - 2;
                                                            }
                                                            iO2 = O(iArr8, iArr9[bArr8[i58 + i16] & 255], z00Var);
                                                            lz6Var.F = iO2;
                                                            i17 = lz6Var.H;
                                                            if (iO2 >= i17) {
                                                                int i59 = iO2 - i17;
                                                                int i60 = lz6Var.I & i59;
                                                                int i61 = i59 >>> lz6Var.J;
                                                                lz6Var.F = i61;
                                                                int i62 = (i61 >>> 1) + 1;
                                                                lz6Var.F = i17 + i60 + ((z00.d(z00Var, i62) + ((((i61 & 1) + 2) << i62) - 4)) << lz6Var.J);
                                                            }
                                                        }
                                                        i9 = lz6Var.F;
                                                        iArr = lz6Var.q;
                                                        i10 = lz6Var.t;
                                                        if (i9 < 16) {
                                                            i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                                        } else {
                                                            i11 = i9 - 15;
                                                        }
                                                        lz6Var.K = i11;
                                                        if (i11 >= 0) {
                                                            p70.m("Negative distance");
                                                            return;
                                                        }
                                                        i12 = lz6Var.s;
                                                        i13 = lz6Var.N;
                                                        if (i12 != i13 || (i14 = lz6Var.r) >= i13) {
                                                            lz6Var.s = i13;
                                                        } else {
                                                            lz6Var.s = i14;
                                                        }
                                                        lz6Var.M = lz6Var.r;
                                                        if (i11 > lz6Var.s) {
                                                            if (i9 > 0) {
                                                                iArr[i10 & 3] = i11;
                                                                lz6Var.t = i10 + 1;
                                                            }
                                                            if (lz6Var.L <= lz6Var.g) {
                                                                p70.m("Invalid backward reference");
                                                                return;
                                                            }
                                                            lz6Var.w = 0;
                                                            lz6Var.a = 7;
                                                            int i63 = lz6Var.r;
                                                            i19 = (i63 - lz6Var.K) & i26;
                                                            i20 = lz6Var.L - lz6Var.w;
                                                            if (i19 + i20 < i26 || i63 + i20 >= i26) {
                                                                while (true) {
                                                                    i21 = lz6Var.w;
                                                                    if (i21 < lz6Var.L) {
                                                                        i22 = lz6Var.r;
                                                                        bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                                        lz6Var.g--;
                                                                        lz6Var.w = i21 + 1;
                                                                        lz6Var.r = i22 + 1;
                                                                        if (i22 == i26) {
                                                                            i23 = 7;
                                                                            lz6Var.b = 7;
                                                                            lz6Var.X = lz6Var.P;
                                                                            lz6Var.W = 0;
                                                                            lz6Var.a = 12;
                                                                        }
                                                                    }
                                                                }
                                                                if (lz6Var.a == i23) {
                                                                    lz6Var.a = 3;
                                                                }
                                                            } else {
                                                                int i64 = 0;
                                                                while (i64 < i20) {
                                                                    bArr[i63] = bArr[i19];
                                                                    i64++;
                                                                    i63++;
                                                                    i19++;
                                                                }
                                                                lz6Var.w += i20;
                                                                lz6Var.g -= i20;
                                                                lz6Var.r += i20;
                                                            }
                                                            i23 = 7;
                                                            if (lz6Var.a == i23) {
                                                                lz6Var.a = 3;
                                                            }
                                                        } else {
                                                            lz6Var.a = 9;
                                                        }
                                                    } else {
                                                        lz6Var.a = 3;
                                                    }
                                                }
                                                break;
                                            } else {
                                                while (lz6Var.w < lz6Var.x) {
                                                    z00.e(z00Var);
                                                    if (iArr3[c2] == 0) {
                                                        p(lz6Var);
                                                    }
                                                    iArr3[c2] = iArr3[c2] - 1;
                                                    z00.b(z00Var);
                                                    bArr[lz6Var.r] = (byte) O((int[]) qi2Var2.z, lz6Var.v, z00Var);
                                                    lz6Var.w++;
                                                    i18 = lz6Var.r;
                                                    lz6Var.r = i18 + 1;
                                                    if (i18 == i26) {
                                                        lz6Var.b = 6;
                                                        lz6Var.X = lz6Var.P;
                                                        lz6Var.W = 0;
                                                        lz6Var.a = 12;
                                                    } else {
                                                        c2 = 0;
                                                    }
                                                }
                                            }
                                            i7 = 6;
                                            if (lz6Var.a == i7) {
                                                i8 = lz6Var.g - lz6Var.x;
                                                lz6Var.g = i8;
                                                if (i8 <= 0) {
                                                    if (lz6Var.F < 0) {
                                                        z00.e(z00Var);
                                                        if (iArr3[2] == 0) {
                                                            n(lz6Var, 2);
                                                            lz6Var.B = iArr2[5] << 2;
                                                        }
                                                        iArr3[2] = iArr3[2] - 1;
                                                        z00.b(z00Var);
                                                        int[] iArr10 = (int[]) qi2Var.z;
                                                        int[] iArr11 = (int[]) qi2Var.A;
                                                        byte[] bArr9 = lz6Var.G;
                                                        int i510 = lz6Var.B;
                                                        i15 = lz6Var.L;
                                                        if (i15 > 4) {
                                                            i16 = 3;
                                                        } else {
                                                            i16 = i15 - 2;
                                                        }
                                                        iO2 = O(iArr10, iArr11[bArr9[i510 + i16] & 255], z00Var);
                                                        lz6Var.F = iO2;
                                                        i17 = lz6Var.H;
                                                        if (iO2 >= i17) {
                                                            int i511 = iO2 - i17;
                                                            int i65 = lz6Var.I & i511;
                                                            int i66 = i511 >>> lz6Var.J;
                                                            lz6Var.F = i66;
                                                            int i67 = (i66 >>> 1) + 1;
                                                            lz6Var.F = i17 + i65 + ((z00.d(z00Var, i67) + ((((i66 & 1) + 2) << i67) - 4)) << lz6Var.J);
                                                        }
                                                    }
                                                    i9 = lz6Var.F;
                                                    iArr = lz6Var.q;
                                                    i10 = lz6Var.t;
                                                    if (i9 < 16) {
                                                        i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                                    } else {
                                                        i11 = i9 - 15;
                                                    }
                                                    lz6Var.K = i11;
                                                    if (i11 >= 0) {
                                                        p70.m("Negative distance");
                                                        return;
                                                    }
                                                    i12 = lz6Var.s;
                                                    i13 = lz6Var.N;
                                                    if (i12 != i13) {
                                                        lz6Var.s = i13;
                                                    } else {
                                                        lz6Var.s = i13;
                                                    }
                                                    lz6Var.M = lz6Var.r;
                                                    if (i11 > lz6Var.s) {
                                                        if (i9 > 0) {
                                                            iArr[i10 & 3] = i11;
                                                            lz6Var.t = i10 + 1;
                                                        }
                                                        if (lz6Var.L <= lz6Var.g) {
                                                            p70.m("Invalid backward reference");
                                                            return;
                                                        }
                                                        lz6Var.w = 0;
                                                        lz6Var.a = 7;
                                                        int i68 = lz6Var.r;
                                                        i19 = (i68 - lz6Var.K) & i26;
                                                        i20 = lz6Var.L - lz6Var.w;
                                                        if (i19 + i20 < i26) {
                                                            while (true) {
                                                                i21 = lz6Var.w;
                                                                if (i21 < lz6Var.L) {
                                                                    i22 = lz6Var.r;
                                                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                                    lz6Var.g--;
                                                                    lz6Var.w = i21 + 1;
                                                                    lz6Var.r = i22 + 1;
                                                                    if (i22 == i26) {
                                                                        i23 = 7;
                                                                        lz6Var.b = 7;
                                                                        lz6Var.X = lz6Var.P;
                                                                        lz6Var.W = 0;
                                                                        lz6Var.a = 12;
                                                                    }
                                                                } else {
                                                                    i23 = 7;
                                                                }
                                                            }
                                                        } else {
                                                            while (true) {
                                                                i21 = lz6Var.w;
                                                                if (i21 < lz6Var.L) {
                                                                    i22 = lz6Var.r;
                                                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                                    lz6Var.g--;
                                                                    lz6Var.w = i21 + 1;
                                                                    lz6Var.r = i22 + 1;
                                                                    if (i22 == i26) {
                                                                        i23 = 7;
                                                                        lz6Var.b = 7;
                                                                        lz6Var.X = lz6Var.P;
                                                                        lz6Var.W = 0;
                                                                        lz6Var.a = 12;
                                                                    }
                                                                } else {
                                                                    i23 = 7;
                                                                }
                                                            }
                                                        }
                                                        if (lz6Var.a == i23) {
                                                            lz6Var.a = 3;
                                                        }
                                                    } else {
                                                        lz6Var.a = 9;
                                                    }
                                                } else {
                                                    lz6Var.a = 3;
                                                }
                                            }
                                        } else {
                                            lz6Var.a = i2;
                                        }
                                    }
                                    break;
                                }
                                int i512 = iArr5[2] << 2;
                                byte[] bArr10 = new byte[i512];
                                lz6Var.G = bArr10;
                                int iO7 = o(i512, bArr10, z00Var);
                                qi2Var2.y = 256;
                                qi2Var2.z = new int[iO4 * 1080];
                                qi2Var2.A = new int[iO4];
                                int i513 = iArr5[1];
                                qi2Var3.y = 704;
                                qi2Var3.z = new int[i513 * 1080];
                                qi2Var3.A = new int[i513];
                                qi2Var.y = i45;
                                qi2Var.z = new int[iO7 * 1080];
                                qi2Var.A = new int[iO7];
                                qi2.l(qi2Var2, z00Var);
                                qi2.l(qi2Var3, z00Var);
                                qi2.l(qi2Var, z00Var);
                                lz6Var.A = 0;
                                lz6Var.B = 0;
                                int[] iArr12 = t73.b;
                                byte b3 = lz6Var.y[0];
                                lz6Var.C = iArr12[b3];
                                i2 = 1;
                                lz6Var.D = iArr12[b3 + 1];
                                lz6Var.v = ((int[]) qi2Var2.A)[0];
                                lz6Var.E = ((int[]) qi2Var3.A)[0];
                                iArr2[4] = 1;
                                iArr2[2] = 1;
                                iArr2[0] = 1;
                                iArr2[5] = 0;
                                iArr2[3] = 0;
                                iArr2[1] = 0;
                                lz6Var.a = 3;
                                if (lz6Var.g > 0) {
                                    z00.e(z00Var);
                                    if (iArr3[i2] == 0) {
                                        n(lz6Var, i2);
                                        lz6Var.E = ((int[]) qi2Var3.A)[iArr2[3]];
                                    }
                                    iArr3[i2] = iArr3[i2] - i2;
                                    z00.b(z00Var);
                                    int iO8 = O((int[]) qi2Var3.z, lz6Var.E, z00Var);
                                    i3 = iO8 >>> 6;
                                    lz6Var.F = 0;
                                    if (i3 >= 2) {
                                        i3 -= 2;
                                        lz6Var.F = -1;
                                    }
                                    int i514 = u53.l[i3] + ((iO8 >>> 3) & 7);
                                    int i515 = u53.m[i3] + (iO8 & 7);
                                    lz6Var.x = z00.d(z00Var, u53.i[i514]) + u53.h[i514];
                                    lz6Var.L = z00.d(z00Var, u53.k[i515]) + u53.j[i515];
                                    c2 = 0;
                                    lz6Var.w = 0;
                                    lz6Var.a = 6;
                                    if (lz6Var.u) {
                                        int i516 = lz6Var.r;
                                        i4 = bArr[(i516 - 1) & i26] & 255;
                                        i5 = bArr[(i516 - 2) & i26] & 255;
                                        while (true) {
                                            if (lz6Var.w < lz6Var.x) {
                                                z00.e(z00Var);
                                                if (iArr3[0] == 0) {
                                                    p(lz6Var);
                                                }
                                                byte[] bArr11 = lz6Var.z;
                                                int i517 = lz6Var.A;
                                                int[] iArr13 = t73.a;
                                                int i518 = bArr11[i517 + (iArr13[lz6Var.D + i5] | iArr13[lz6Var.C + i4])] & 255;
                                                iArr3[0] = iArr3[0] - 1;
                                                z00.b(z00Var);
                                                iO = O((int[]) qi2Var2.z, ((int[]) qi2Var2.A)[i518], z00Var);
                                                i6 = lz6Var.r;
                                                bArr[i6] = (byte) iO;
                                                lz6Var.w++;
                                                lz6Var.r = i6 + 1;
                                                if (i6 == i26) {
                                                    i7 = 6;
                                                    lz6Var.b = 6;
                                                    lz6Var.X = lz6Var.P;
                                                    lz6Var.W = 0;
                                                    lz6Var.a = 12;
                                                } else {
                                                    int i519 = i4;
                                                    i4 = iO;
                                                    i5 = i519;
                                                }
                                            }
                                        }
                                        if (lz6Var.a == i7) {
                                            i8 = lz6Var.g - lz6Var.x;
                                            lz6Var.g = i8;
                                            if (i8 <= 0) {
                                                if (lz6Var.F < 0) {
                                                    z00.e(z00Var);
                                                    if (iArr3[2] == 0) {
                                                        n(lz6Var, 2);
                                                        lz6Var.B = iArr2[5] << 2;
                                                    }
                                                    iArr3[2] = iArr3[2] - 1;
                                                    z00.b(z00Var);
                                                    int[] iArr14 = (int[]) qi2Var.z;
                                                    int[] iArr15 = (int[]) qi2Var.A;
                                                    byte[] bArr12 = lz6Var.G;
                                                    int i5110 = lz6Var.B;
                                                    i15 = lz6Var.L;
                                                    if (i15 > 4) {
                                                        i16 = 3;
                                                    } else {
                                                        i16 = i15 - 2;
                                                    }
                                                    iO2 = O(iArr14, iArr15[bArr12[i5110 + i16] & 255], z00Var);
                                                    lz6Var.F = iO2;
                                                    i17 = lz6Var.H;
                                                    if (iO2 >= i17) {
                                                        int i5111 = iO2 - i17;
                                                        int i69 = lz6Var.I & i5111;
                                                        int i610 = i5111 >>> lz6Var.J;
                                                        lz6Var.F = i610;
                                                        int i611 = (i610 >>> 1) + 1;
                                                        lz6Var.F = i17 + i69 + ((z00.d(z00Var, i611) + ((((i610 & 1) + 2) << i611) - 4)) << lz6Var.J);
                                                    }
                                                }
                                                i9 = lz6Var.F;
                                                iArr = lz6Var.q;
                                                i10 = lz6Var.t;
                                                if (i9 < 16) {
                                                    i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                                } else {
                                                    i11 = i9 - 15;
                                                }
                                                lz6Var.K = i11;
                                                if (i11 >= 0) {
                                                    p70.m("Negative distance");
                                                    return;
                                                }
                                                i12 = lz6Var.s;
                                                i13 = lz6Var.N;
                                                if (i12 != i13) {
                                                    lz6Var.s = i13;
                                                } else {
                                                    lz6Var.s = i13;
                                                }
                                                lz6Var.M = lz6Var.r;
                                                if (i11 > lz6Var.s) {
                                                    if (i9 > 0) {
                                                        iArr[i10 & 3] = i11;
                                                        lz6Var.t = i10 + 1;
                                                    }
                                                    if (lz6Var.L <= lz6Var.g) {
                                                        p70.m("Invalid backward reference");
                                                        return;
                                                    }
                                                    lz6Var.w = 0;
                                                    lz6Var.a = 7;
                                                    int i612 = lz6Var.r;
                                                    i19 = (i612 - lz6Var.K) & i26;
                                                    i20 = lz6Var.L - lz6Var.w;
                                                    if (i19 + i20 < i26) {
                                                        while (true) {
                                                            i21 = lz6Var.w;
                                                            if (i21 < lz6Var.L) {
                                                                i22 = lz6Var.r;
                                                                bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                                lz6Var.g--;
                                                                lz6Var.w = i21 + 1;
                                                                lz6Var.r = i22 + 1;
                                                                if (i22 == i26) {
                                                                    i23 = 7;
                                                                    lz6Var.b = 7;
                                                                    lz6Var.X = lz6Var.P;
                                                                    lz6Var.W = 0;
                                                                    lz6Var.a = 12;
                                                                }
                                                            } else {
                                                                i23 = 7;
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            i21 = lz6Var.w;
                                                            if (i21 < lz6Var.L) {
                                                                i22 = lz6Var.r;
                                                                bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                                lz6Var.g--;
                                                                lz6Var.w = i21 + 1;
                                                                lz6Var.r = i22 + 1;
                                                                if (i22 == i26) {
                                                                    i23 = 7;
                                                                    lz6Var.b = 7;
                                                                    lz6Var.X = lz6Var.P;
                                                                    lz6Var.W = 0;
                                                                    lz6Var.a = 12;
                                                                }
                                                            } else {
                                                                i23 = 7;
                                                            }
                                                        }
                                                    }
                                                    if (lz6Var.a == i23) {
                                                        lz6Var.a = 3;
                                                    }
                                                } else {
                                                    lz6Var.a = 9;
                                                }
                                            } else {
                                                lz6Var.a = 3;
                                            }
                                        }
                                        break;
                                    } else {
                                        while (lz6Var.w < lz6Var.x) {
                                            z00.e(z00Var);
                                            if (iArr3[c2] == 0) {
                                                p(lz6Var);
                                            }
                                            iArr3[c2] = iArr3[c2] - 1;
                                            z00.b(z00Var);
                                            bArr[lz6Var.r] = (byte) O((int[]) qi2Var2.z, lz6Var.v, z00Var);
                                            lz6Var.w++;
                                            i18 = lz6Var.r;
                                            lz6Var.r = i18 + 1;
                                            if (i18 == i26) {
                                                lz6Var.b = 6;
                                                lz6Var.X = lz6Var.P;
                                                lz6Var.W = 0;
                                                lz6Var.a = 12;
                                            } else {
                                                c2 = 0;
                                            }
                                        }
                                    }
                                    i7 = 6;
                                    if (lz6Var.a == i7) {
                                        i8 = lz6Var.g - lz6Var.x;
                                        lz6Var.g = i8;
                                        if (i8 <= 0) {
                                            if (lz6Var.F < 0) {
                                                z00.e(z00Var);
                                                if (iArr3[2] == 0) {
                                                    n(lz6Var, 2);
                                                    lz6Var.B = iArr2[5] << 2;
                                                }
                                                iArr3[2] = iArr3[2] - 1;
                                                z00.b(z00Var);
                                                int[] iArr16 = (int[]) qi2Var.z;
                                                int[] iArr17 = (int[]) qi2Var.A;
                                                byte[] bArr13 = lz6Var.G;
                                                int i5112 = lz6Var.B;
                                                i15 = lz6Var.L;
                                                if (i15 > 4) {
                                                    i16 = 3;
                                                } else {
                                                    i16 = i15 - 2;
                                                }
                                                iO2 = O(iArr16, iArr17[bArr13[i5112 + i16] & 255], z00Var);
                                                lz6Var.F = iO2;
                                                i17 = lz6Var.H;
                                                if (iO2 >= i17) {
                                                    int i5113 = iO2 - i17;
                                                    int i613 = lz6Var.I & i5113;
                                                    int i614 = i5113 >>> lz6Var.J;
                                                    lz6Var.F = i614;
                                                    int i615 = (i614 >>> 1) + 1;
                                                    lz6Var.F = i17 + i613 + ((z00.d(z00Var, i615) + ((((i614 & 1) + 2) << i615) - 4)) << lz6Var.J);
                                                }
                                            }
                                            i9 = lz6Var.F;
                                            iArr = lz6Var.q;
                                            i10 = lz6Var.t;
                                            if (i9 < 16) {
                                                i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                            } else {
                                                i11 = i9 - 15;
                                            }
                                            lz6Var.K = i11;
                                            if (i11 >= 0) {
                                                p70.m("Negative distance");
                                                return;
                                            }
                                            i12 = lz6Var.s;
                                            i13 = lz6Var.N;
                                            if (i12 != i13) {
                                                lz6Var.s = i13;
                                            } else {
                                                lz6Var.s = i13;
                                            }
                                            lz6Var.M = lz6Var.r;
                                            if (i11 > lz6Var.s) {
                                                if (i9 > 0) {
                                                    iArr[i10 & 3] = i11;
                                                    lz6Var.t = i10 + 1;
                                                }
                                                if (lz6Var.L <= lz6Var.g) {
                                                    p70.m("Invalid backward reference");
                                                    return;
                                                }
                                                lz6Var.w = 0;
                                                lz6Var.a = 7;
                                                int i616 = lz6Var.r;
                                                i19 = (i616 - lz6Var.K) & i26;
                                                i20 = lz6Var.L - lz6Var.w;
                                                if (i19 + i20 < i26) {
                                                    while (true) {
                                                        i21 = lz6Var.w;
                                                        if (i21 < lz6Var.L) {
                                                            i22 = lz6Var.r;
                                                            bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                            lz6Var.g--;
                                                            lz6Var.w = i21 + 1;
                                                            lz6Var.r = i22 + 1;
                                                            if (i22 == i26) {
                                                                i23 = 7;
                                                                lz6Var.b = 7;
                                                                lz6Var.X = lz6Var.P;
                                                                lz6Var.W = 0;
                                                                lz6Var.a = 12;
                                                            }
                                                        } else {
                                                            i23 = 7;
                                                        }
                                                    }
                                                } else {
                                                    while (true) {
                                                        i21 = lz6Var.w;
                                                        if (i21 < lz6Var.L) {
                                                            i22 = lz6Var.r;
                                                            bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                            lz6Var.g--;
                                                            lz6Var.w = i21 + 1;
                                                            lz6Var.r = i22 + 1;
                                                            if (i22 == i26) {
                                                                i23 = 7;
                                                                lz6Var.b = 7;
                                                                lz6Var.X = lz6Var.P;
                                                                lz6Var.W = 0;
                                                                lz6Var.a = 12;
                                                            }
                                                        } else {
                                                            i23 = 7;
                                                        }
                                                    }
                                                }
                                                if (lz6Var.a == i23) {
                                                    lz6Var.a = 3;
                                                }
                                            } else {
                                                lz6Var.a = 9;
                                            }
                                        } else {
                                            lz6Var.a = 3;
                                        }
                                    }
                                } else {
                                    lz6Var.a = i2;
                                }
                            } else {
                                int iMin = Math.min(i46 + 96, i47);
                                while (i46 < iMin) {
                                    lz6Var.y[i46] = (byte) (z00.d(z00Var, 2) << 1);
                                    i46++;
                                }
                                z00.e(z00Var);
                                c3 = 0;
                            }
                            break;
                        }
                        break;
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        i2 = i28;
                        if (lz6Var.g > 0) {
                            z00.e(z00Var);
                            if (iArr3[i2] == 0) {
                                n(lz6Var, i2);
                                lz6Var.E = ((int[]) qi2Var3.A)[iArr2[3]];
                            }
                            iArr3[i2] = iArr3[i2] - i2;
                            z00.b(z00Var);
                            int iO9 = O((int[]) qi2Var3.z, lz6Var.E, z00Var);
                            i3 = iO9 >>> 6;
                            lz6Var.F = 0;
                            if (i3 >= 2) {
                                i3 -= 2;
                                lz6Var.F = -1;
                            }
                            int i5114 = u53.l[i3] + ((iO9 >>> 3) & 7);
                            int i5115 = u53.m[i3] + (iO9 & 7);
                            lz6Var.x = z00.d(z00Var, u53.i[i5114]) + u53.h[i5114];
                            lz6Var.L = z00.d(z00Var, u53.k[i5115]) + u53.j[i5115];
                            c2 = 0;
                            lz6Var.w = 0;
                            lz6Var.a = 6;
                            if (lz6Var.u) {
                                int i5116 = lz6Var.r;
                                i4 = bArr[(i5116 - 1) & i26] & 255;
                                i5 = bArr[(i5116 - 2) & i26] & 255;
                                while (true) {
                                    if (lz6Var.w < lz6Var.x) {
                                        z00.e(z00Var);
                                        if (iArr3[0] == 0) {
                                            p(lz6Var);
                                        }
                                        byte[] bArr14 = lz6Var.z;
                                        int i5117 = lz6Var.A;
                                        int[] iArr18 = t73.a;
                                        int i5118 = bArr14[i5117 + (iArr18[lz6Var.D + i5] | iArr18[lz6Var.C + i4])] & 255;
                                        iArr3[0] = iArr3[0] - 1;
                                        z00.b(z00Var);
                                        iO = O((int[]) qi2Var2.z, ((int[]) qi2Var2.A)[i5118], z00Var);
                                        i6 = lz6Var.r;
                                        bArr[i6] = (byte) iO;
                                        lz6Var.w++;
                                        lz6Var.r = i6 + 1;
                                        if (i6 == i26) {
                                            i7 = 6;
                                            lz6Var.b = 6;
                                            lz6Var.X = lz6Var.P;
                                            lz6Var.W = 0;
                                            lz6Var.a = 12;
                                        } else {
                                            int i5119 = i4;
                                            i4 = iO;
                                            i5 = i5119;
                                        }
                                    }
                                }
                                if (lz6Var.a == i7) {
                                    i8 = lz6Var.g - lz6Var.x;
                                    lz6Var.g = i8;
                                    if (i8 <= 0) {
                                        if (lz6Var.F < 0) {
                                            z00.e(z00Var);
                                            if (iArr3[2] == 0) {
                                                n(lz6Var, 2);
                                                lz6Var.B = iArr2[5] << 2;
                                            }
                                            iArr3[2] = iArr3[2] - 1;
                                            z00.b(z00Var);
                                            int[] iArr19 = (int[]) qi2Var.z;
                                            int[] iArr110 = (int[]) qi2Var.A;
                                            byte[] bArr15 = lz6Var.G;
                                            int i51110 = lz6Var.B;
                                            i15 = lz6Var.L;
                                            if (i15 > 4) {
                                                i16 = 3;
                                            } else {
                                                i16 = i15 - 2;
                                            }
                                            iO2 = O(iArr19, iArr110[bArr15[i51110 + i16] & 255], z00Var);
                                            lz6Var.F = iO2;
                                            i17 = lz6Var.H;
                                            if (iO2 >= i17) {
                                                int i51111 = iO2 - i17;
                                                int i617 = lz6Var.I & i51111;
                                                int i618 = i51111 >>> lz6Var.J;
                                                lz6Var.F = i618;
                                                int i619 = (i618 >>> 1) + 1;
                                                lz6Var.F = i17 + i617 + ((z00.d(z00Var, i619) + ((((i618 & 1) + 2) << i619) - 4)) << lz6Var.J);
                                            }
                                        }
                                        i9 = lz6Var.F;
                                        iArr = lz6Var.q;
                                        i10 = lz6Var.t;
                                        if (i9 < 16) {
                                            i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                        } else {
                                            i11 = i9 - 15;
                                        }
                                        lz6Var.K = i11;
                                        if (i11 >= 0) {
                                            p70.m("Negative distance");
                                            return;
                                        }
                                        i12 = lz6Var.s;
                                        i13 = lz6Var.N;
                                        if (i12 != i13) {
                                            lz6Var.s = i13;
                                        } else {
                                            lz6Var.s = i13;
                                        }
                                        lz6Var.M = lz6Var.r;
                                        if (i11 > lz6Var.s) {
                                            if (i9 > 0) {
                                                iArr[i10 & 3] = i11;
                                                lz6Var.t = i10 + 1;
                                            }
                                            if (lz6Var.L <= lz6Var.g) {
                                                p70.m("Invalid backward reference");
                                                return;
                                            }
                                            lz6Var.w = 0;
                                            lz6Var.a = 7;
                                            int i6110 = lz6Var.r;
                                            i19 = (i6110 - lz6Var.K) & i26;
                                            i20 = lz6Var.L - lz6Var.w;
                                            if (i19 + i20 < i26) {
                                                while (true) {
                                                    i21 = lz6Var.w;
                                                    if (i21 < lz6Var.L) {
                                                        i22 = lz6Var.r;
                                                        bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                        lz6Var.g--;
                                                        lz6Var.w = i21 + 1;
                                                        lz6Var.r = i22 + 1;
                                                        if (i22 == i26) {
                                                            i23 = 7;
                                                            lz6Var.b = 7;
                                                            lz6Var.X = lz6Var.P;
                                                            lz6Var.W = 0;
                                                            lz6Var.a = 12;
                                                        }
                                                    } else {
                                                        i23 = 7;
                                                    }
                                                }
                                            } else {
                                                while (true) {
                                                    i21 = lz6Var.w;
                                                    if (i21 < lz6Var.L) {
                                                        i22 = lz6Var.r;
                                                        bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                        lz6Var.g--;
                                                        lz6Var.w = i21 + 1;
                                                        lz6Var.r = i22 + 1;
                                                        if (i22 == i26) {
                                                            i23 = 7;
                                                            lz6Var.b = 7;
                                                            lz6Var.X = lz6Var.P;
                                                            lz6Var.W = 0;
                                                            lz6Var.a = 12;
                                                        }
                                                    } else {
                                                        i23 = 7;
                                                    }
                                                }
                                            }
                                            if (lz6Var.a == i23) {
                                                lz6Var.a = 3;
                                            }
                                        } else {
                                            lz6Var.a = 9;
                                        }
                                    } else {
                                        lz6Var.a = 3;
                                    }
                                }
                                break;
                            } else {
                                while (lz6Var.w < lz6Var.x) {
                                    z00.e(z00Var);
                                    if (iArr3[c2] == 0) {
                                        p(lz6Var);
                                    }
                                    iArr3[c2] = iArr3[c2] - 1;
                                    z00.b(z00Var);
                                    bArr[lz6Var.r] = (byte) O((int[]) qi2Var2.z, lz6Var.v, z00Var);
                                    lz6Var.w++;
                                    i18 = lz6Var.r;
                                    lz6Var.r = i18 + 1;
                                    if (i18 == i26) {
                                        lz6Var.b = 6;
                                        lz6Var.X = lz6Var.P;
                                        lz6Var.W = 0;
                                        lz6Var.a = 12;
                                    } else {
                                        c2 = 0;
                                    }
                                }
                            }
                            i7 = 6;
                            if (lz6Var.a == i7) {
                                i8 = lz6Var.g - lz6Var.x;
                                lz6Var.g = i8;
                                if (i8 <= 0) {
                                    if (lz6Var.F < 0) {
                                        z00.e(z00Var);
                                        if (iArr3[2] == 0) {
                                            n(lz6Var, 2);
                                            lz6Var.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        z00.b(z00Var);
                                        int[] iArr111 = (int[]) qi2Var.z;
                                        int[] iArr112 = (int[]) qi2Var.A;
                                        byte[] bArr16 = lz6Var.G;
                                        int i51112 = lz6Var.B;
                                        i15 = lz6Var.L;
                                        if (i15 > 4) {
                                            i16 = 3;
                                        } else {
                                            i16 = i15 - 2;
                                        }
                                        iO2 = O(iArr111, iArr112[bArr16[i51112 + i16] & 255], z00Var);
                                        lz6Var.F = iO2;
                                        i17 = lz6Var.H;
                                        if (iO2 >= i17) {
                                            int i51113 = iO2 - i17;
                                            int i6111 = lz6Var.I & i51113;
                                            int i6112 = i51113 >>> lz6Var.J;
                                            lz6Var.F = i6112;
                                            int i6113 = (i6112 >>> 1) + 1;
                                            lz6Var.F = i17 + i6111 + ((z00.d(z00Var, i6113) + ((((i6112 & 1) + 2) << i6113) - 4)) << lz6Var.J);
                                        }
                                    }
                                    i9 = lz6Var.F;
                                    iArr = lz6Var.q;
                                    i10 = lz6Var.t;
                                    if (i9 < 16) {
                                        i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                    } else {
                                        i11 = i9 - 15;
                                    }
                                    lz6Var.K = i11;
                                    if (i11 >= 0) {
                                        p70.m("Negative distance");
                                        return;
                                    }
                                    i12 = lz6Var.s;
                                    i13 = lz6Var.N;
                                    if (i12 != i13) {
                                        lz6Var.s = i13;
                                    } else {
                                        lz6Var.s = i13;
                                    }
                                    lz6Var.M = lz6Var.r;
                                    if (i11 > lz6Var.s) {
                                        if (i9 > 0) {
                                            iArr[i10 & 3] = i11;
                                            lz6Var.t = i10 + 1;
                                        }
                                        if (lz6Var.L <= lz6Var.g) {
                                            p70.m("Invalid backward reference");
                                            return;
                                        }
                                        lz6Var.w = 0;
                                        lz6Var.a = 7;
                                        int i6114 = lz6Var.r;
                                        i19 = (i6114 - lz6Var.K) & i26;
                                        i20 = lz6Var.L - lz6Var.w;
                                        if (i19 + i20 < i26) {
                                            while (true) {
                                                i21 = lz6Var.w;
                                                if (i21 < lz6Var.L) {
                                                    i22 = lz6Var.r;
                                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                    lz6Var.g--;
                                                    lz6Var.w = i21 + 1;
                                                    lz6Var.r = i22 + 1;
                                                    if (i22 == i26) {
                                                        i23 = 7;
                                                        lz6Var.b = 7;
                                                        lz6Var.X = lz6Var.P;
                                                        lz6Var.W = 0;
                                                        lz6Var.a = 12;
                                                    }
                                                } else {
                                                    i23 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i21 = lz6Var.w;
                                                if (i21 < lz6Var.L) {
                                                    i22 = lz6Var.r;
                                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                    lz6Var.g--;
                                                    lz6Var.w = i21 + 1;
                                                    lz6Var.r = i22 + 1;
                                                    if (i22 == i26) {
                                                        i23 = 7;
                                                        lz6Var.b = 7;
                                                        lz6Var.X = lz6Var.P;
                                                        lz6Var.W = 0;
                                                        lz6Var.a = 12;
                                                    }
                                                } else {
                                                    i23 = 7;
                                                }
                                            }
                                        }
                                        if (lz6Var.a == i23) {
                                            lz6Var.a = 3;
                                        }
                                    } else {
                                        lz6Var.a = 9;
                                    }
                                } else {
                                    lz6Var.a = 3;
                                }
                            }
                        } else {
                            lz6Var.a = i2;
                        }
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        bArr = bArr;
                        while (lz6Var.g > 0) {
                            z00.e(z00Var);
                            z00.d(z00Var, 8);
                            lz6Var.g--;
                        }
                        lz6Var.a = 1;
                        break;
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        byte[] bArr17 = lz6Var.d;
                        int i70 = lz6Var.g;
                        if (i70 > 0) {
                            int iMin2 = Math.min(lz6Var.P - lz6Var.r, i70);
                            int i71 = lz6Var.r;
                            if ((z00Var.g & 7) != 0) {
                                p70.m("Unaligned copyBytes");
                                return;
                            }
                            int i72 = iMin2;
                            while (true) {
                                int i73 = z00Var.g;
                                if (i73 != 64 && i72 != 0) {
                                    bArr17[i71] = (byte) (z00Var.f >>> i73);
                                    z00Var.g = i73 + 8;
                                    i72--;
                                    i71++;
                                    bArr = bArr;
                                }
                            }
                            bArr = bArr;
                            if (i72 != 0) {
                                int iMin3 = Math.min(z00.c(z00Var), i72 >> 2);
                                if (iMin3 > 0) {
                                    int i74 = iMin3 << 2;
                                    System.arraycopy(z00Var.a, z00Var.h << 2, bArr17, i71, i74);
                                    i71 += i74;
                                    i72 -= i74;
                                    z00Var.h += iMin3;
                                }
                                if (i72 != 0) {
                                    if (z00.c(z00Var) > 0) {
                                        z00.b(z00Var);
                                        while (i72 != 0) {
                                            long j2 = z00Var.f;
                                            int i75 = z00Var.g;
                                            bArr17[i71] = (byte) (j2 >>> i75);
                                            z00Var.g = i75 + 8;
                                            i72--;
                                            i71++;
                                        }
                                        z00.a(z00Var, false);
                                    } else {
                                        while (i72 > 0) {
                                            try {
                                                int i76 = z00Var.d.read(bArr17, i71, i72);
                                                if (i76 == -1) {
                                                    throw new n50("Unexpected end of input");
                                                }
                                                i71 += i76;
                                                i72 -= i76;
                                            } catch (IOException e2) {
                                                throw new n50("Failed to read input", e2);
                                            }
                                        }
                                    }
                                }
                            }
                            lz6Var.g -= iMin2;
                            int i77 = lz6Var.r + iMin2;
                            lz6Var.r = i77;
                            int i78 = lz6Var.P;
                            if (i77 == i78) {
                                lz6Var.b = 5;
                                lz6Var.X = i78;
                                lz6Var.W = 0;
                                lz6Var.a = 12;
                            } else {
                                if (z00Var.g == 64) {
                                    z00.e(z00Var);
                                    z00.a(z00Var, false);
                                    z00.b(z00Var);
                                    z00.b(z00Var);
                                }
                                lz6Var.a = 1;
                            }
                        } else {
                            if (z00Var.g == 64) {
                                z00.e(z00Var);
                                z00.a(z00Var, false);
                                z00.b(z00Var);
                                z00.b(z00Var);
                            }
                            lz6Var.a = i28;
                            bArr = bArr;
                        }
                        break;
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        bArr = bArr;
                        c2 = 0;
                        if (lz6Var.u) {
                            int i51114 = lz6Var.r;
                            i4 = bArr[(i51114 - 1) & i26] & 255;
                            i5 = bArr[(i51114 - 2) & i26] & 255;
                            while (true) {
                                if (lz6Var.w < lz6Var.x) {
                                    z00.e(z00Var);
                                    if (iArr3[0] == 0) {
                                        p(lz6Var);
                                    }
                                    byte[] bArr18 = lz6Var.z;
                                    int i51115 = lz6Var.A;
                                    int[] iArr113 = t73.a;
                                    int i51116 = bArr18[i51115 + (iArr113[lz6Var.D + i5] | iArr113[lz6Var.C + i4])] & 255;
                                    iArr3[0] = iArr3[0] - 1;
                                    z00.b(z00Var);
                                    iO = O((int[]) qi2Var2.z, ((int[]) qi2Var2.A)[i51116], z00Var);
                                    i6 = lz6Var.r;
                                    bArr[i6] = (byte) iO;
                                    lz6Var.w++;
                                    lz6Var.r = i6 + 1;
                                    if (i6 == i26) {
                                        i7 = 6;
                                        lz6Var.b = 6;
                                        lz6Var.X = lz6Var.P;
                                        lz6Var.W = 0;
                                        lz6Var.a = 12;
                                    } else {
                                        int i51117 = i4;
                                        i4 = iO;
                                        i5 = i51117;
                                    }
                                }
                            }
                            if (lz6Var.a == i7) {
                                i8 = lz6Var.g - lz6Var.x;
                                lz6Var.g = i8;
                                if (i8 <= 0) {
                                    if (lz6Var.F < 0) {
                                        z00.e(z00Var);
                                        if (iArr3[2] == 0) {
                                            n(lz6Var, 2);
                                            lz6Var.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        z00.b(z00Var);
                                        int[] iArr114 = (int[]) qi2Var.z;
                                        int[] iArr115 = (int[]) qi2Var.A;
                                        byte[] bArr19 = lz6Var.G;
                                        int i51118 = lz6Var.B;
                                        i15 = lz6Var.L;
                                        if (i15 > 4) {
                                            i16 = 3;
                                        } else {
                                            i16 = i15 - 2;
                                        }
                                        iO2 = O(iArr114, iArr115[bArr19[i51118 + i16] & 255], z00Var);
                                        lz6Var.F = iO2;
                                        i17 = lz6Var.H;
                                        if (iO2 >= i17) {
                                            int i51119 = iO2 - i17;
                                            int i6115 = lz6Var.I & i51119;
                                            int i6116 = i51119 >>> lz6Var.J;
                                            lz6Var.F = i6116;
                                            int i6117 = (i6116 >>> 1) + 1;
                                            lz6Var.F = i17 + i6115 + ((z00.d(z00Var, i6117) + ((((i6116 & 1) + 2) << i6117) - 4)) << lz6Var.J);
                                        }
                                    }
                                    i9 = lz6Var.F;
                                    iArr = lz6Var.q;
                                    i10 = lz6Var.t;
                                    if (i9 < 16) {
                                        i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                    } else {
                                        i11 = i9 - 15;
                                    }
                                    lz6Var.K = i11;
                                    if (i11 >= 0) {
                                        p70.m("Negative distance");
                                        return;
                                    }
                                    i12 = lz6Var.s;
                                    i13 = lz6Var.N;
                                    if (i12 != i13) {
                                        lz6Var.s = i13;
                                    } else {
                                        lz6Var.s = i13;
                                    }
                                    lz6Var.M = lz6Var.r;
                                    if (i11 > lz6Var.s) {
                                        if (i9 > 0) {
                                            iArr[i10 & 3] = i11;
                                            lz6Var.t = i10 + 1;
                                        }
                                        if (lz6Var.L <= lz6Var.g) {
                                            p70.m("Invalid backward reference");
                                            return;
                                        }
                                        lz6Var.w = 0;
                                        lz6Var.a = 7;
                                        int i6118 = lz6Var.r;
                                        i19 = (i6118 - lz6Var.K) & i26;
                                        i20 = lz6Var.L - lz6Var.w;
                                        if (i19 + i20 < i26) {
                                            while (true) {
                                                i21 = lz6Var.w;
                                                if (i21 < lz6Var.L) {
                                                    i22 = lz6Var.r;
                                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                    lz6Var.g--;
                                                    lz6Var.w = i21 + 1;
                                                    lz6Var.r = i22 + 1;
                                                    if (i22 == i26) {
                                                        i23 = 7;
                                                        lz6Var.b = 7;
                                                        lz6Var.X = lz6Var.P;
                                                        lz6Var.W = 0;
                                                        lz6Var.a = 12;
                                                    }
                                                } else {
                                                    i23 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i21 = lz6Var.w;
                                                if (i21 < lz6Var.L) {
                                                    i22 = lz6Var.r;
                                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                    lz6Var.g--;
                                                    lz6Var.w = i21 + 1;
                                                    lz6Var.r = i22 + 1;
                                                    if (i22 == i26) {
                                                        i23 = 7;
                                                        lz6Var.b = 7;
                                                        lz6Var.X = lz6Var.P;
                                                        lz6Var.W = 0;
                                                        lz6Var.a = 12;
                                                    }
                                                } else {
                                                    i23 = 7;
                                                }
                                            }
                                        }
                                        if (lz6Var.a == i23) {
                                            lz6Var.a = 3;
                                        }
                                    } else {
                                        lz6Var.a = 9;
                                    }
                                } else {
                                    lz6Var.a = 3;
                                }
                            }
                            break;
                        } else {
                            while (lz6Var.w < lz6Var.x) {
                                z00.e(z00Var);
                                if (iArr3[c2] == 0) {
                                    p(lz6Var);
                                }
                                iArr3[c2] = iArr3[c2] - 1;
                                z00.b(z00Var);
                                bArr[lz6Var.r] = (byte) O((int[]) qi2Var2.z, lz6Var.v, z00Var);
                                lz6Var.w++;
                                i18 = lz6Var.r;
                                lz6Var.r = i18 + 1;
                                if (i18 == i26) {
                                    lz6Var.b = 6;
                                    lz6Var.X = lz6Var.P;
                                    lz6Var.W = 0;
                                    lz6Var.a = 12;
                                } else {
                                    c2 = 0;
                                }
                            }
                        }
                        i7 = 6;
                        if (lz6Var.a == i7) {
                            i8 = lz6Var.g - lz6Var.x;
                            lz6Var.g = i8;
                            if (i8 <= 0) {
                                if (lz6Var.F < 0) {
                                    z00.e(z00Var);
                                    if (iArr3[2] == 0) {
                                        n(lz6Var, 2);
                                        lz6Var.B = iArr2[5] << 2;
                                    }
                                    iArr3[2] = iArr3[2] - 1;
                                    z00.b(z00Var);
                                    int[] iArr116 = (int[]) qi2Var.z;
                                    int[] iArr117 = (int[]) qi2Var.A;
                                    byte[] bArr110 = lz6Var.G;
                                    int i511110 = lz6Var.B;
                                    i15 = lz6Var.L;
                                    if (i15 > 4) {
                                        i16 = 3;
                                    } else {
                                        i16 = i15 - 2;
                                    }
                                    iO2 = O(iArr116, iArr117[bArr110[i511110 + i16] & 255], z00Var);
                                    lz6Var.F = iO2;
                                    i17 = lz6Var.H;
                                    if (iO2 >= i17) {
                                        int i511111 = iO2 - i17;
                                        int i6119 = lz6Var.I & i511111;
                                        int i61110 = i511111 >>> lz6Var.J;
                                        lz6Var.F = i61110;
                                        int i61111 = (i61110 >>> 1) + 1;
                                        lz6Var.F = i17 + i6119 + ((z00.d(z00Var, i61111) + ((((i61110 & 1) + 2) << i61111) - 4)) << lz6Var.J);
                                    }
                                }
                                i9 = lz6Var.F;
                                iArr = lz6Var.q;
                                i10 = lz6Var.t;
                                if (i9 < 16) {
                                    i11 = iArr[(c[i9] + i10) & 3] + d[i9];
                                } else {
                                    i11 = i9 - 15;
                                }
                                lz6Var.K = i11;
                                if (i11 >= 0) {
                                    p70.m("Negative distance");
                                    return;
                                }
                                i12 = lz6Var.s;
                                i13 = lz6Var.N;
                                if (i12 != i13) {
                                    lz6Var.s = i13;
                                } else {
                                    lz6Var.s = i13;
                                }
                                lz6Var.M = lz6Var.r;
                                if (i11 > lz6Var.s) {
                                    if (i9 > 0) {
                                        iArr[i10 & 3] = i11;
                                        lz6Var.t = i10 + 1;
                                    }
                                    if (lz6Var.L <= lz6Var.g) {
                                        p70.m("Invalid backward reference");
                                        return;
                                    }
                                    lz6Var.w = 0;
                                    lz6Var.a = 7;
                                    int i61112 = lz6Var.r;
                                    i19 = (i61112 - lz6Var.K) & i26;
                                    i20 = lz6Var.L - lz6Var.w;
                                    if (i19 + i20 < i26) {
                                        while (true) {
                                            i21 = lz6Var.w;
                                            if (i21 < lz6Var.L) {
                                                i22 = lz6Var.r;
                                                bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                lz6Var.g--;
                                                lz6Var.w = i21 + 1;
                                                lz6Var.r = i22 + 1;
                                                if (i22 == i26) {
                                                    i23 = 7;
                                                    lz6Var.b = 7;
                                                    lz6Var.X = lz6Var.P;
                                                    lz6Var.W = 0;
                                                    lz6Var.a = 12;
                                                }
                                            } else {
                                                i23 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i21 = lz6Var.w;
                                            if (i21 < lz6Var.L) {
                                                i22 = lz6Var.r;
                                                bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                                lz6Var.g--;
                                                lz6Var.w = i21 + 1;
                                                lz6Var.r = i22 + 1;
                                                if (i22 == i26) {
                                                    i23 = 7;
                                                    lz6Var.b = 7;
                                                    lz6Var.X = lz6Var.P;
                                                    lz6Var.W = 0;
                                                    lz6Var.a = 12;
                                                }
                                            } else {
                                                i23 = 7;
                                            }
                                        }
                                    }
                                    if (lz6Var.a == i23) {
                                        lz6Var.a = 3;
                                    }
                                } else {
                                    lz6Var.a = 9;
                                }
                            } else {
                                lz6Var.a = 3;
                            }
                        }
                        break;
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        bArr = bArr;
                        int i61113 = lz6Var.r;
                        i19 = (i61113 - lz6Var.K) & i26;
                        i20 = lz6Var.L - lz6Var.w;
                        if (i19 + i20 < i26) {
                            while (true) {
                                i21 = lz6Var.w;
                                if (i21 < lz6Var.L) {
                                    i22 = lz6Var.r;
                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                    lz6Var.g--;
                                    lz6Var.w = i21 + 1;
                                    lz6Var.r = i22 + 1;
                                    if (i22 == i26) {
                                        i23 = 7;
                                        lz6Var.b = 7;
                                        lz6Var.X = lz6Var.P;
                                        lz6Var.W = 0;
                                        lz6Var.a = 12;
                                    }
                                } else {
                                    i23 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i21 = lz6Var.w;
                                if (i21 < lz6Var.L) {
                                    i22 = lz6Var.r;
                                    bArr[i22] = bArr[(i22 - lz6Var.K) & i26];
                                    lz6Var.g--;
                                    lz6Var.w = i21 + 1;
                                    lz6Var.r = i22 + 1;
                                    if (i22 == i26) {
                                        i23 = 7;
                                        lz6Var.b = 7;
                                        lz6Var.X = lz6Var.P;
                                        lz6Var.W = 0;
                                        lz6Var.a = 12;
                                    }
                                } else {
                                    i23 = 7;
                                }
                            }
                        }
                        if (lz6Var.a == i23) {
                            lz6Var.a = 3;
                        }
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        int i79 = lz6Var.P;
                        System.arraycopy(bArr, i79, bArr, 0, lz6Var.M - i79);
                        lz6Var.a = 3;
                        bArr = bArr;
                        break;
                    case 9:
                        int i80 = lz6Var.L;
                        if (i80 < 4 || i80 > 24) {
                            p70.m("Invalid backward reference");
                            return;
                        }
                        int i81 = v05.a[i80];
                        int i82 = (lz6Var.K - lz6Var.s) - 1;
                        int i83 = v05.b[i80];
                        int i84 = i82 & ((i28 << i83) - 1);
                        int i85 = i82 >>> i83;
                        int i86 = (i84 * i80) + i81;
                        ee7[] ee7VarArr = ee7.d;
                        if (i85 >= ee7VarArr.length) {
                            p70.m("Invalid backward reference");
                            return;
                        }
                        int i87 = lz6Var.M;
                        byte[] bArr20 = nh1.a;
                        ee7 ee7Var = ee7VarArr[i85];
                        int i88 = i87;
                        for (byte b4 : ee7Var.a) {
                            bArr[i88] = b4;
                            i88++;
                        }
                        int i89 = ee7Var.b;
                        int i90 = i89 >= 12 ? i89 - 11 : 0;
                        if (i90 > i80) {
                            i90 = i80;
                        }
                        int i91 = i86 + i90;
                        int i92 = (i80 - i90) - (i89 <= 9 ? i89 : 0);
                        int i93 = i92;
                        while (i93 > 0) {
                            bArr[i88] = bArr20[i91];
                            i93--;
                            i88++;
                            i91++;
                        }
                        if (i89 == 11 || i89 == 10) {
                            int i94 = i88 - i92;
                            if (i89 == 10) {
                                i92 = i28;
                            }
                            while (i92 > 0) {
                                byte b5 = bArr[i94];
                                int i95 = b5 & 255;
                                if (i95 < 192) {
                                    if (i95 >= 97 && i95 <= 122) {
                                        bArr[i94] = (byte) (b5 ^ 32);
                                    }
                                    i94++;
                                    i92--;
                                } else if (i95 < 224) {
                                    int i96 = i94 + 1;
                                    bArr[i96] = (byte) (bArr[i96] ^ 32);
                                    i94 += 2;
                                    i92 -= 2;
                                } else {
                                    int i97 = i94 + 2;
                                    bArr[i97] = (byte) (bArr[i97] ^ 5);
                                    i94 += 3;
                                    i92 -= 3;
                                }
                            }
                        }
                        byte[] bArr21 = ee7Var.c;
                        for (byte b6 : bArr21) {
                            bArr[i88] = b6;
                            i88++;
                        }
                        int i98 = i88 - i87;
                        int i99 = lz6Var.M + i98;
                        lz6Var.M = i99;
                        lz6Var.r += i98;
                        lz6Var.g -= i98;
                        int i100 = lz6Var.P;
                        if (i99 >= i100) {
                            lz6Var.b = 8;
                            lz6Var.X = i100;
                            lz6Var.W = 0;
                            lz6Var.a = 12;
                        } else {
                            lz6Var.a = 3;
                        }
                        bArr = bArr;
                        break;
                        break;
                    default:
                        throw new n50("Unexpected state " + lz6Var.a);
                }
            } else {
                bArr = bArr;
                int i101 = lz6Var.S;
                if (i101 != 0) {
                    lz6Var.W += i101;
                    lz6Var.S = 0;
                }
                int iMin4 = Math.min(lz6Var.U - lz6Var.V, lz6Var.X - lz6Var.W);
                if (iMin4 != 0) {
                    System.arraycopy(lz6Var.d, lz6Var.W, lz6Var.Y, lz6Var.T + lz6Var.V, iMin4);
                    lz6Var.V += iMin4;
                    lz6Var.W += iMin4;
                }
                if (lz6Var.V >= lz6Var.U) {
                    return;
                }
                int i102 = lz6Var.r;
                int i103 = lz6Var.N;
                if (i102 >= i103) {
                    lz6Var.s = i103;
                }
                lz6Var.r = i102 & i26;
                lz6Var.a = lz6Var.b;
            }
            bArr = bArr;
            i25 = 1;
        }
    }

    public static String r(u80 u80Var) {
        StringBuilder sb = new StringBuilder(u80Var.size());
        for (int i = 0; i < u80Var.size(); i++) {
            byte bA = u80Var.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String s(byte[] bArr, String str, String str2) {
        byte[] bArr2 = e74.e;
        byte[] bArr3 = e74.f;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return bv0.j(bv0.m(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static final void t(fv0 fv0Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = iv0.a.iterator();
        while (it.hasNext()) {
            try {
                ((ia) it.next()).o0(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    hl0.d(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            hl0.d(th, new eh1(fv0Var));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static int u(String str) {
        if (str == null) {
            return -1;
        }
        String strP = je4.p(str);
        strP.getClass();
        switch (strP) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int v(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static final LinkedHashMap w(hx7 hx7Var) {
        return x14.W(tj7.c, x14.U(new Pair[]{new Pair("ViewManagerNames", new ArrayList(((r57) hx7Var).H())), new Pair("LazyViewManagersEnabled", Boolean.TRUE)}));
    }

    public static final LinkedHashMap x(List list, Map map, Map map2) {
        list.getClass();
        Map map3 = tj7.c;
        map3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map3);
        Map map4 = tj7.a;
        Map map5 = tj7.b;
        if (map != null) {
            map.putAll(map4);
        }
        if (map2 != null) {
            map2.putAll(map5);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ViewManager viewManager = (ViewManager) it.next();
            String name = viewManager.getName();
            name.getClass();
            LinkedHashMap linkedHashMapY = y(viewManager, map, map2);
            if (!linkedHashMapY.isEmpty()) {
                linkedHashMap.put(name, linkedHashMapY);
            }
        }
        linkedHashMap.put("genericBubblingEventTypes", map4);
        linkedHashMap.put("genericDirectEventTypes", map5);
        return linkedHashMap;
    }

    public static final LinkedHashMap y(ViewManager viewManager, Map map, Map map2) {
        gr5 gr5Var = ak4.c;
        viewManager.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (gr5Var.useFabricInterop()) {
                exportedCustomBubblingEventTypeConstants = C(exportedCustomBubblingEventTypeConstants);
            }
            Q(map, exportedCustomBubblingEventTypeConstants);
            Q(exportedCustomBubblingEventTypeConstants, null);
            linkedHashMap.put("bubblingEventTypes", exportedCustomBubblingEventTypeConstants);
        }
        Map exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        viewManager.getName().getClass();
        if (exportedCustomDirectEventTypeConstants != null) {
            if (gr5Var.useFabricInterop()) {
                exportedCustomDirectEventTypeConstants = C(exportedCustomDirectEventTypeConstants);
            }
            Q(map2, exportedCustomDirectEventTypeConstants);
            Q(exportedCustomDirectEventTypeConstants, null);
            linkedHashMap.put("directEventTypes", exportedCustomDirectEventTypeConstants);
        }
        Map exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    public static boolean z(String str) {
        be beVar = c28.a;
        Set<ce> setUnmodifiableSet = Collections.unmodifiableSet(ce.c);
        HashSet<ce> hashSet = new HashSet();
        for (ce ceVar : setUnmodifiableSet) {
            if (ceVar.a.equals(str)) {
                hashSet.add(ceVar);
            }
        }
        if (hashSet.isEmpty()) {
            of7.n("Unknown feature ".concat(str));
            return false;
        }
        for (ce ceVar2 : hashSet) {
            if (ceVar2.a() || ceVar2.b()) {
                return true;
            }
        }
        return false;
    }

    public abstract void Z(int i);
}
