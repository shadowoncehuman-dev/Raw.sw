package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xd6 {
    public static final Class a;
    public static final am7 b;
    public static final cm7 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        rg5 rg5Var = rg5.c;
        am7 am7Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            rg5 rg5Var2 = rg5.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                am7Var = (am7) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = am7Var;
        c = new cm7();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += vk0.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vk0.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vk0.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += vk0.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += vk0.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) list.get(i2)).intValue();
            i += vk0.i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return i;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += vk0.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vk0.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += vk0.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static void k(am7 am7Var, Object obj, Object obj2) {
        ((cm7) am7Var).getClass();
        yl2 yl2Var = (yl2) obj;
        bm7 bm7Var = yl2Var.unknownFields;
        bm7 bm7Var2 = ((yl2) obj2).unknownFields;
        bm7 bm7Var3 = bm7.f;
        if (!bm7Var3.equals(bm7Var2)) {
            if (bm7Var3.equals(bm7Var)) {
                int i = bm7Var.a + bm7Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(bm7Var.b, i);
                System.arraycopy(bm7Var2.b, 0, iArrCopyOf, bm7Var.a, bm7Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(bm7Var.c, i);
                System.arraycopy(bm7Var2.c, 0, objArrCopyOf, bm7Var.a, bm7Var2.a);
                bm7Var = new bm7(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                bm7Var.getClass();
                if (!bm7Var2.equals(bm7Var3)) {
                    if (!bm7Var.e) {
                        p70.b();
                        return;
                    }
                    int i2 = bm7Var.a + bm7Var2.a;
                    bm7Var.a(i2);
                    System.arraycopy(bm7Var2.b, 0, bm7Var.b, bm7Var.a, bm7Var2.a);
                    System.arraycopy(bm7Var2.c, 0, bm7Var.c, bm7Var.a, bm7Var2.a);
                    bm7Var.a = i2;
                }
            }
        }
        yl2Var.unknownFields = bm7Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3++;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                vk0Var.getClass();
                vk0Var.t(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3 += 8;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += vk0.j(((Integer) list.get(i3)).intValue());
        }
        vk0Var.D(iJ);
        while (i2 < list.size()) {
            vk0Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3 += 4;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3 += 8;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                vk0Var.getClass();
                vk0Var.r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3 += 4;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += vk0.j(((Integer) list.get(i3)).intValue());
        }
        vk0Var.D(iJ);
        while (i2 < list.size()) {
            vk0Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += vk0.j(((Long) list.get(i3)).longValue());
        }
        vk0Var.D(iJ);
        while (i2 < list.size()) {
            vk0Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3 += 4;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = vk0.f;
            i3 += 8;
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                vk0Var.C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += vk0.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            vk0Var.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                vk0Var.E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += vk0.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        vk0Var.D(iJ);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            vk0Var.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += vk0.i(((Integer) list.get(i4)).intValue());
        }
        vk0Var.D(i3);
        while (i2 < list.size()) {
            vk0Var.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, pm4 pm4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        vk0 vk0Var = (vk0) pm4Var.y;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                vk0Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        vk0Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += vk0.j(((Long) list.get(i3)).longValue());
        }
        vk0Var.D(iJ);
        while (i2 < list.size()) {
            vk0Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, y63 y63Var, Object obj2, am7 am7Var) {
        return obj2;
    }
}
