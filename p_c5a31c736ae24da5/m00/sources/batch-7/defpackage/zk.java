package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zk extends ej2 {
    public static dj6 Q(Object[] objArr) {
        return objArr.length == 0 ? hr1.a : new cl(0, objArr);
    }

    public static boolean R(Object obj, Object[] objArr) {
        objArr.getClass();
        return g0(obj, objArr) >= 0;
    }

    public static void S(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void T(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void U(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static /* synthetic */ void V(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        T(0, i, i2, objArr, objArr2);
    }

    public static /* synthetic */ void W(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = (i2 & 2) != 0 ? 0 : 1;
        if ((i2 & 8) != 0) {
            i = iArr.length;
        }
        S(i3, 0, i, iArr, iArr2);
    }

    public static byte[] X(byte[] bArr, int i, int i2) {
        bArr.getClass();
        ej2.h(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    public static Object[] Y(Object[] objArr, int i, int i2) {
        objArr.getClass();
        ej2.h(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    public static void Z(Object[] objArr, Object obj, int i, int i2) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, obj);
    }

    public static void a0(long[] jArr) {
        int length = jArr.length;
        jArr.getClass();
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static ArrayList c0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object d0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        a66.k("Array is empty.");
        return null;
    }

    public static Object e0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static Integer f0(int i, int[] iArr) {
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    public static int g0(Object obj, Object[] objArr) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void h0(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        objArr.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            vv.c(sb, obj, function1);
        }
        sb.append(charSequence3);
    }

    public static String i0(int i, int[] iArr) {
        String str = (i & 2) != 0 ? "" : "[";
        String str2 = (i & 4) == 0 ? "]" : "";
        iArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        int i2 = 0;
        for (int i3 : iArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) String.valueOf(i3));
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }

    public static String j0(byte[] bArr, String str, Function1 function1, int i) {
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            function1 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (function1 != null) {
                sb.append((CharSequence) function1.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String k0(Object[] objArr, String str, String str2, String str3, Function1 function1, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            function1 = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        h0(objArr, sb, str4, str5, str6, "...", function1);
        return sb.toString();
    }

    public static Object l0(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        a66.k("Array is empty.");
        return null;
    }

    public static byte[] m0(byte[] bArr, byte b) {
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + 1);
        bArrCopyOf[length] = b;
        return bArrCopyOf;
    }

    public static byte[] n0(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static char o0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            a66.k("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        p70.s("Array has more than one element.");
        return (char) 0;
    }

    public static Object p0(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            a66.k("Array is empty.");
            return null;
        }
        if (length == 1) {
            return objArr[0];
        }
        p70.s("Array has more than one element.");
        return null;
    }

    public static List q0(byte[] bArr, int i) {
        if (i < 0) {
            p70.q(bv0.g("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return dr1.x;
        }
        if (i >= bArr.length) {
            return s0(bArr);
        }
        if (i == 1) {
            return hl0.S(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final void r0(Object[] objArr, LinkedHashSet linkedHashSet) {
        objArr.getClass();
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
    }

    public static List s0(byte[] bArr) {
        bArr.getClass();
        int length = bArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return hl0.S(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    public static List t0(double[] dArr) {
        dArr.getClass();
        int length = dArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return hl0.S(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static List u0(float[] fArr) {
        fArr.getClass();
        int length = fArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return hl0.S(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List v0(int[] iArr) {
        iArr.getClass();
        int length = iArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return hl0.S(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List w0(long[] jArr) {
        jArr.getClass();
        int length = jArr.length;
        if (length == 0) {
            return dr1.x;
        }
        if (length == 1) {
            return hl0.S(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List x0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? y0(objArr) : hl0.S(objArr[0]);
        }
        return dr1.x;
    }

    public static ArrayList y0(Object[] objArr) {
        objArr.getClass();
        return new ArrayList(new ak(objArr, false));
    }

    public static Set z0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return ir1.x;
        }
        if (length == 1) {
            return ml6.O(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(objArr.length));
        r0(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
