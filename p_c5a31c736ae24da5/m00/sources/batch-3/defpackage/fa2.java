package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fa2 implements k10, cs7, jw5, ro1 {
    public static volatile fa2 z;
    public int x;
    public static final Object y = new Object();
    public static final float[] A = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 1.0E11f, 1.0E12f, 1.0E13f, 1.0E14f, 1.0E15f, 1.0E16f, 1.0E17f, 1.0E18f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};
    public static final float[] B = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};
    public static final String[] C = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    public /* synthetic */ fa2(int i, boolean z2) {
        this.x = i;
    }

    public static fa2 m() {
        fa2 fa2Var;
        synchronized (y) {
            try {
                if (z == null) {
                    z = new fa2(3, false);
                }
                fa2Var = z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fa2Var;
    }

    public static String r(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3 */
    public Object A0(se3 se3Var, float f) {
        int i;
        int iArgb;
        float f2;
        int iArgb2;
        float f3;
        float f4;
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        boolean z2 = se3Var.p() == 1;
        if (z2) {
            se3Var.t0();
        }
        while (se3Var.hasNext()) {
            arrayList.add(Float.valueOf((float) se3Var.nextDouble()));
        }
        int i4 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.x = 2;
        }
        if (z2) {
            se3Var.n0();
        }
        if (this.x == -1) {
            this.x = arrayList.size() / 4;
        }
        int i5 = this.x;
        float[] fArr = new float[i5];
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i = this.x * 4;
            if (i6 >= i) {
                break;
            }
            int i9 = i6 / 4;
            double dFloatValue = ((Float) arrayList.get(i6)).floatValue();
            int i10 = i3;
            int i11 = i6 % 4;
            if (i11 != 0) {
                if (i11 == i2) {
                    i7 = (int) (dFloatValue * 255.0d);
                } else if (i11 == 2) {
                    i8 = (int) (dFloatValue * 255.0d);
                } else if (i11 == 3) {
                    iArr[i9] = Color.argb(255, i7, i8, (int) (dFloatValue * 255.0d));
                }
            } else if (i9 > 0) {
                float f5 = (float) dFloatValue;
                if (fArr[i9 - 1] >= f5) {
                    fArr[i9] = f5 + 0.01f;
                } else {
                    fArr[i9] = (float) dFloatValue;
                }
            } else {
                fArr[i9] = (float) dFloatValue;
            }
            i6++;
            i3 = i10;
            i2 = 1;
        }
        int i12 = i3;
        gp2 gp2Var = new gp2(fArr, iArr);
        if (arrayList.size() <= i) {
            return gp2Var;
        }
        int size = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i13 = i12;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i13] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i13] = ((Float) arrayList.get(i)).floatValue();
                i13++;
            }
            i++;
        }
        float[] fArrCopyOf = gp2Var.a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i14 = i12;
            int i15 = i14;
            int i16 = i15;
            int i17 = i16;
            while (i14 < length) {
                float f6 = i16 < fArrCopyOf.length ? fArrCopyOf[i16] : Float.NaN;
                float f7 = i17 < size ? fArr2[i17] : Float.NaN;
                if (Float.isNaN(f7) || f6 < f7) {
                    fArr4[i14] = f6;
                    i16++;
                } else if (Float.isNaN(f6) || f7 < f6) {
                    fArr4[i14] = f7;
                    i17++;
                } else {
                    fArr4[i14] = f6;
                    i16++;
                    i17++;
                    i15++;
                }
                i14++;
            }
            fArrCopyOf = i15 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i15);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i18 = i12;
        while (i18 < length2) {
            float f8 = fArrCopyOf[i18];
            int iBinarySearch = Arrays.binarySearch(fArr, f8);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f8);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f9 = fArr3[iBinarySearch2];
                if (i5 < i4 || f8 == fArr[i12]) {
                    iArgb = iArr[i12];
                } else {
                    int i19 = 1;
                    while (true) {
                        if (i19 >= i5) {
                            p70.s("Unreachable code.");
                            return null;
                        }
                        f2 = fArr[i19];
                        if (f2 >= f8 || i19 == i5 - 1) {
                            break;
                        }
                        i19++;
                    }
                    if (i19 != i5 - 1 || f8 < f2) {
                        int i20 = i19 - 1;
                        float f10 = fArr[i20];
                        int iJ = x78.j((f8 - f10) / (f2 - f10), iArr[i20], iArr[i19]);
                        iArgb = Color.argb((int) (f9 * 255.0f), Color.red(iJ), Color.green(iJ), Color.blue(iJ));
                    } else {
                        iArgb = Color.argb((int) (f9 * 255.0f), Color.red(iArr[i19]), Color.green(iArr[i19]), Color.blue(iArr[i19]));
                    }
                }
                iArr2[i18] = iArgb;
            } else {
                int i21 = iArr[iBinarySearch];
                if (size < i4 || f8 <= fArr2[i12]) {
                    iArgb2 = Color.argb((int) (fArr3[i12] * 255.0f), Color.red(i21), Color.green(i21), Color.blue(i21));
                } else {
                    int i22 = 1;
                    while (true) {
                        if (i22 >= size) {
                            p70.s("Unreachable code.");
                            return null;
                        }
                        f3 = fArr2[i22];
                        if (f3 >= f8 || i22 == size - 1) {
                            break;
                        }
                        i22++;
                    }
                    if (f3 <= f8) {
                        f4 = fArr3[i22];
                    } else {
                        int i23 = i22 - 1;
                        float f11 = fArr2[i23];
                        f4 = le4.f(fArr3[i23], fArr3[i22], (f8 - f11) / (f3 - f11));
                    }
                    iArgb2 = Color.argb((int) (f4 * 255.0f), Color.red(i21), Color.green(i21), Color.blue(i21));
                }
                iArr2[i18] = iArgb2;
            }
            i18++;
            i4 = 2;
        }
        return new gp2(fArrCopyOf, iArr2);
    }

    public void a(String str, String str2) {
        if (this.x <= 3) {
            Log.d(str, str2);
        }
    }

    @Override // defpackage.ro1
    public int c(Context context, String str, boolean z2) {
        return 0;
    }

    @Override // defpackage.ro1
    public int d(Context context, String str) {
        return this.x;
    }

    @Override // defpackage.k10
    public s71 e(int i, int i2, int i3) {
        return null;
    }

    @Override // defpackage.k10
    public void g(k71 k71Var, j10 j10Var, a10 a10Var, int i) {
        k71 k71Var2;
        j10 j10Var2;
        a10 a10Var2;
        k71Var.getClass();
        int i2 = this.x;
        int i3 = 1;
        if (1 > i2) {
            return;
        }
        while (true) {
            int iP = (i + i3) % a10Var.c.p();
            g12.a.getClass();
            if (vo4.l(2)) {
                g12.l(fa2.class, "Preparing frame %d, last drawn: %d", Integer.valueOf(iP), Integer.valueOf(i));
            }
            int iHashCode = (a10Var.hashCode() * 31) + iP;
            synchronized (((SparseArray) k71Var.C)) {
                if (((SparseArray) k71Var.C).get(iHashCode) != null) {
                    g12.n("Already scheduled decode job for frame %d", Integer.valueOf(iP), k71.class);
                } else if (j10Var.e(iP)) {
                    g12.n("Frame %d is cached already.", Integer.valueOf(iP), k71.class);
                } else {
                    k71Var2 = k71Var;
                    j10Var2 = j10Var;
                    a10Var2 = a10Var;
                    j71 j71Var = new j71(k71Var2, a10Var2, j10Var2, iP, iHashCode);
                    ((SparseArray) k71Var2.C).put(iHashCode, j71Var);
                    ((ta1) ((uj6) k71Var2.B)).execute(j71Var);
                }
                k71Var2 = k71Var;
                j10Var2 = j10Var;
                a10Var2 = a10Var;
            }
            if (i3 == i2) {
                return;
            }
            i3++;
            k71Var = k71Var2;
            a10Var = a10Var2;
            j10Var = j10Var2;
        }
    }

    public void i(String str, String str2) {
        str.getClass();
        int i = this.x;
        if (str2 == null) {
            g12.u("BridgelessReact", "ReactHost{%d}.%s", Integer.valueOf(i), str);
        } else {
            g12.u("BridgelessReact", "ReactHost{%d}.%s: %s", Integer.valueOf(i), str, str2);
        }
    }

    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        if (unsatisfiedLinkError instanceof js6) {
            js6 js6Var = (js6) unsatisfiedLinkError;
            String str = js6Var.x;
            String message = js6Var.getMessage();
            if (str == null) {
                Log.e("SoLoader", "No so name provided in ULE, cannot recover");
                return false;
            }
            if (!(js6Var instanceof is6)) {
                if (message != null && (message.contains("/app/") || message.contains("/mnt/"))) {
                    Log.e("SoLoader", "Reunpacking BackupSoSources due to " + js6Var + ", retrying for specific library " + str);
                    int length = ks6VarArr.length;
                    for (int i = 0; i < length; i++) {
                        ks6 ks6Var = ks6VarArr[i];
                        if (ks6Var instanceof hw) {
                            hw hwVar = (hw) ks6Var;
                            try {
                                Log.e("SoLoader", "Preparing BackupSoSource for the first time BackupSoSource");
                                hwVar.d(0);
                                for (ks6 ks6Var2 : ks6VarArr) {
                                    if ((ks6Var2 instanceof fi1) && !(ks6Var2 instanceof hw)) {
                                        ((fi1) ks6Var2).b |= 1;
                                    }
                                }
                                return true;
                            } catch (Exception e) {
                                Log.e("SoLoader", "Encountered an exception while reunpacking BackupSoSource BackupSoSource for library " + str + ": ", e);
                                break;
                            }
                        }
                    }
                }
            } else if ((this.x & 1) != 0) {
                Log.e("SoLoader", "Reunpacking BackupSoSources due to " + js6Var + ", retrying for specific library " + str);
                try {
                    for (ks6 ks6Var3 : ks6VarArr) {
                        if ((ks6Var3 instanceof hw) && ((hw) ks6Var3).j(str)) {
                            return true;
                        }
                    }
                } catch (IOException e2) {
                    Log.e("SoLoader", "Failed to run recovery for backup so source due to: " + e2);
                    return false;
                }
            }
        }
        return false;
    }

    public void k(String str, String str2) {
        if (this.x <= 6) {
            Log.e(str, str2);
        }
    }

    public void l(String str, String str2, Throwable th) {
        if (this.x <= 6) {
            Log.e(str, str2, th);
        }
    }

    public int n(int i) {
        int i2 = this.x;
        int i3 = i % i2;
        Integer numValueOf = Integer.valueOf(i3);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i3 + i2;
    }

    public Object o(wj3 wj3Var, Object obj) {
        zg7 zg7Var = (zg7) obj;
        zg7Var.getClass();
        wj3Var.getClass();
        return zg7Var.x.get(this.x);
    }

    public void p(String str, String str2) {
        if (this.x <= 4) {
            Log.i(str, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x008a */
    /* JADX WARN: Code duplicated, block: B:118:0x0101 */
    /* JADX WARN: Code duplicated, block: B:15:0x0043 */
    /* JADX WARN: Code duplicated, block: B:17:0x0049 */
    /* JADX WARN: Code duplicated, block: B:18:0x004b */
    /* JADX WARN: Code duplicated, block: B:19:0x004e */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 */
    /* JADX WARN: Code duplicated, block: B:48:0x0097 */
    /* JADX WARN: Code duplicated, block: B:49:0x0098 */
    /* JADX WARN: Code duplicated, block: B:51:0x009c */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:72:0x00de */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:84:0x0105 */
    /* JADX WARN: Code duplicated, block: B:85:0x0106 */
    /* JADX WARN: Code duplicated, block: B:86:0x0108 */
    /* JADX WARN: Code duplicated, block: B:87:0x010a */
    public float q(int i, int i2, String str) {
        boolean z2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        float f;
        char cCharAt;
        int i10;
        char cCharAt2;
        boolean z4;
        boolean z5;
        int i11;
        int i12;
        int i13;
        char cCharAt3;
        char cCharAt4;
        this.x = i;
        if (i >= i2) {
            return Float.NaN;
        }
        char cCharAt5 = str.charAt(i);
        if (cCharAt5 != '+') {
            if (cCharAt5 != '-') {
                z2 = false;
            } else {
                z2 = true;
            }
            int i14 = this.x;
            long j = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z3 = false;
            i6 = 0;
            while (true) {
                i7 = this.x;
                if (i7 >= i2) {
                    break;
                }
                cCharAt4 = str.charAt(i7);
                if (cCharAt4 != '0') {
                    if (i3 == 0) {
                        i5++;
                    } else {
                        i4++;
                    }
                } else if (cCharAt4 < '1' && cCharAt4 <= '9') {
                    int i15 = i3 + i4;
                    while (i4 > 0) {
                        if (j > 922337203685477580L) {
                            return Float.NaN;
                        }
                        j *= 10;
                        i4--;
                    }
                    if (j > 922337203685477580L) {
                        return Float.NaN;
                    }
                    j = (j * 10) + ((long) (cCharAt4 - '0'));
                    i3 = i15 + 1;
                    if (j < 0) {
                        return Float.NaN;
                    }
                } else {
                    if (cCharAt4 != '.' || z3) {
                        break;
                    }
                    i6 = this.x - i14;
                    z3 = true;
                }
                this.x++;
            }
            if (!z3 && this.x == i6 + 1) {
                return Float.NaN;
            }
            if (i3 == 0) {
                if (i5 == 0) {
                    return Float.NaN;
                }
                i3 = 1;
            }
            if (z3) {
                i4 = (i6 - i5) - i3;
            }
            i8 = this.x;
            if (i8 < i2 && ((cCharAt = str.charAt(i8)) == 'E' || cCharAt == 'e')) {
                i10 = this.x + 1;
                this.x = i10;
                if (i10 == i2) {
                    return Float.NaN;
                }
                cCharAt2 = str.charAt(i10);
                if (cCharAt2 != '+') {
                    if (cCharAt2 != '-') {
                        switch (cCharAt2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                z4 = false;
                                z5 = false;
                                break;
                            default:
                                this.x--;
                                z5 = true;
                                z4 = false;
                                break;
                        }
                    } else {
                        z4 = true;
                    }
                    if (!z5) {
                        i11 = this.x;
                        i12 = 0;
                        while (true) {
                            i13 = this.x;
                            if (i13 >= i2 && (cCharAt3 = str.charAt(i13)) >= '0' && cCharAt3 <= '9') {
                                if (i12 > 922337203685477580L) {
                                    return Float.NaN;
                                }
                                i12 = (i12 * 10) + (cCharAt3 - '0');
                                this.x++;
                            }
                        }
                        if (this.x == i11) {
                            return Float.NaN;
                        }
                        if (z4) {
                            i4 -= i12;
                        } else {
                            i4 += i12;
                        }
                    }
                } else {
                    z4 = false;
                }
                this.x++;
                z5 = false;
                if (!z5) {
                    i11 = this.x;
                    i12 = 0;
                    while (true) {
                        i13 = this.x;
                        if (i13 >= i2) {
                        }
                        i12 = (i12 * 10) + (cCharAt3 - '0');
                        this.x++;
                    }
                    if (this.x == i11) {
                        return Float.NaN;
                    }
                    if (z4) {
                        i4 -= i12;
                    } else {
                        i4 += i12;
                    }
                }
            }
            i9 = i3 + i4;
            if (i9 <= 39 || i9 < -44) {
                return Float.NaN;
            }
            float f2 = j;
            if (j != 0) {
                if (i4 > 0) {
                    f = A[i4];
                } else if (i4 < 0) {
                    if (i4 < -38) {
                        f2 = (float) (((double) f2) * 1.0E-20d);
                        i4 += 20;
                    }
                    f = B[-i4];
                }
                f2 *= f;
            }
            return z2 ? -f2 : f2;
        }
        z2 = false;
        this.x++;
        int i16 = this.x;
        long j2 = 0;
        i3 = 0;
        i4 = 0;
        i5 = 0;
        z3 = false;
        i6 = 0;
        while (true) {
            i7 = this.x;
            if (i7 >= i2) {
                break;
                break;
            }
            cCharAt4 = str.charAt(i7);
            if (cCharAt4 != '0') {
                if (cCharAt4 < '1') {
                }
                if (cCharAt4 != '.') {
                    break;
                }
                break;
                break;
            }
            if (i3 == 0) {
                i5++;
            } else {
                i4++;
            }
            this.x++;
        }
        if (!z3) {
        }
        if (i3 == 0) {
            if (i5 == 0) {
                return Float.NaN;
            }
            i3 = 1;
        }
        if (z3) {
            i4 = (i6 - i5) - i3;
        }
        i8 = this.x;
        if (i8 < i2) {
            i10 = this.x + 1;
            this.x = i10;
            if (i10 == i2) {
                return Float.NaN;
            }
            cCharAt2 = str.charAt(i10);
            if (cCharAt2 != '+') {
                if (cCharAt2 != '-') {
                    switch (cCharAt2) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            z4 = false;
                            z5 = false;
                            break;
                        default:
                            this.x--;
                            z5 = true;
                            z4 = false;
                            break;
                    }
                } else {
                    z4 = true;
                }
                if (!z5) {
                    i11 = this.x;
                    i12 = 0;
                    while (true) {
                        i13 = this.x;
                        if (i13 >= i2) {
                        }
                        i12 = (i12 * 10) + (cCharAt3 - '0');
                        this.x++;
                    }
                    if (this.x == i11) {
                        return Float.NaN;
                    }
                    if (z4) {
                        i4 -= i12;
                    } else {
                        i4 += i12;
                    }
                }
            } else {
                z4 = false;
            }
            this.x++;
            z5 = false;
            if (!z5) {
                i11 = this.x;
                i12 = 0;
                while (true) {
                    i13 = this.x;
                    if (i13 >= i2) {
                    }
                    i12 = (i12 * 10) + (cCharAt3 - '0');
                    this.x++;
                }
                if (this.x == i11) {
                    return Float.NaN;
                }
                if (z4) {
                    i4 -= i12;
                } else {
                    i4 += i12;
                }
            }
        }
        i9 = i3 + i4;
        if (i9 <= 39) {
        }
        return Float.NaN;
    }

    public void s(String str, String str2) {
        if (this.x <= 5) {
            Log.w(str, str2);
        }
    }

    @Override // defpackage.k10
    public void b() {
    }

    @Override // defpackage.k10
    public void f() {
    }

    @Override // defpackage.k10
    public void h(int i, int i2) {
    }
}
