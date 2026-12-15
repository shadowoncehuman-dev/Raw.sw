package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rn8 {
    public static final xe4 a;

    static {
        ln8 ln8Var = ln8.c;
        a = new xe4(25);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        bm8 bm8Var = (bm8) obj;
        co8 co8Var = bm8Var.zzc;
        co8 co8Var2 = ((bm8) obj2).zzc;
        co8 co8Var3 = co8.f;
        if (!co8Var3.equals(co8Var2)) {
            if (co8Var3.equals(co8Var)) {
                int i = co8Var.a + co8Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(co8Var.b, i);
                System.arraycopy(co8Var2.b, 0, iArrCopyOf, co8Var.a, co8Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(co8Var.c, i);
                System.arraycopy(co8Var2.c, 0, objArrCopyOf, co8Var.a, co8Var2.a);
                co8Var = new co8(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                co8Var.getClass();
                if (!co8Var2.equals(co8Var3)) {
                    if (!co8Var.e) {
                        p70.b();
                        return;
                    }
                    int i2 = co8Var.a + co8Var2.a;
                    co8Var.e(i2);
                    System.arraycopy(co8Var2.b, 0, co8Var.b, co8Var.a, co8Var2.a);
                    System.arraycopy(co8Var2.c, 0, co8Var.c, co8Var.a, co8Var2.a);
                    co8Var.a = i2;
                }
            }
        }
        bm8Var.zzc = co8Var;
    }

    public static void c(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hl8Var.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        hl8Var.l(i3);
        while (i2 < list.size()) {
            hl8Var.o(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void d(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hl8Var.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        hl8Var.l(i3);
        while (i2 < list.size()) {
            hl8Var.m(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void e(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof tm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.g(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += hl8.a(((Long) list.get(i3)).longValue());
            }
            hl8Var.l(iA);
            while (i2 < list.size()) {
                hl8Var.n(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tm8 tm8Var = (tm8) list;
        if (!z) {
            while (i2 < tm8Var.z) {
                hl8Var.g(i, tm8Var.b(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < tm8Var.z; i4++) {
            iA2 += hl8.a(tm8Var.b(i4));
        }
        hl8Var.l(iA2);
        while (i2 < tm8Var.z) {
            hl8Var.n(tm8Var.b(i2));
            i2++;
        }
    }

    public static void f(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof tm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.g(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += hl8.a(((Long) list.get(i3)).longValue());
            }
            hl8Var.l(iA);
            while (i2 < list.size()) {
                hl8Var.n(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tm8 tm8Var = (tm8) list;
        if (!z) {
            while (i2 < tm8Var.z) {
                hl8Var.g(i, tm8Var.b(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < tm8Var.z; i4++) {
            iA2 += hl8.a(tm8Var.b(i4));
        }
        hl8Var.l(iA2);
        while (i2 < tm8Var.z) {
            hl8Var.n(tm8Var.b(i2));
            i2++;
        }
    }

    public static void g(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof tm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    hl8Var.g(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iA += hl8.a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            hl8Var.l(iA);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                hl8Var.n((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        tm8 tm8Var = (tm8) list;
        if (!z) {
            while (i2 < tm8Var.z) {
                long jB = tm8Var.b(i2);
                hl8Var.g(i, (jB >> 63) ^ (jB + jB));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < tm8Var.z; i4++) {
            long jB2 = tm8Var.b(i4);
            iA2 += hl8.a((jB2 >> 63) ^ (jB2 + jB2));
        }
        hl8Var.l(iA2);
        while (i2 < tm8Var.z) {
            long jB3 = tm8Var.b(i2);
            hl8Var.n((jB3 >> 63) ^ (jB3 + jB3));
            i2++;
        }
    }

    public static void h(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof tm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            hl8Var.l(i3);
            while (i2 < list.size()) {
                hl8Var.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tm8 tm8Var = (tm8) list;
        if (!z) {
            while (i2 < tm8Var.z) {
                hl8Var.h(i, tm8Var.b(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < tm8Var.z; i6++) {
            tm8Var.b(i6);
            i5 += 8;
        }
        hl8Var.l(i5);
        while (i2 < tm8Var.z) {
            hl8Var.o(tm8Var.b(i2));
            i2++;
        }
    }

    public static void i(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof tm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            hl8Var.l(i3);
            while (i2 < list.size()) {
                hl8Var.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        tm8 tm8Var = (tm8) list;
        if (!z) {
            while (i2 < tm8Var.z) {
                hl8Var.h(i, tm8Var.b(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < tm8Var.z; i6++) {
            tm8Var.b(i6);
            i5 += 8;
        }
        hl8Var.l(i5);
        while (i2 < tm8Var.z) {
            hl8Var.o(tm8Var.b(i2));
            i2++;
        }
    }

    public static void j(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof cm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += hl8.a(((Integer) list.get(i3)).intValue());
            }
            hl8Var.l(iA);
            while (i2 < list.size()) {
                hl8Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cm8 cm8Var = (cm8) list;
        if (!z) {
            while (i2 < cm8Var.z) {
                hl8Var.d(i, cm8Var.c(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < cm8Var.z; i4++) {
            iA2 += hl8.a(cm8Var.c(i4));
        }
        hl8Var.l(iA2);
        while (i2 < cm8Var.z) {
            hl8Var.k(cm8Var.c(i2));
            i2++;
        }
    }

    public static void k(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof cm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.e(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iR = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iR += hl8.r(((Integer) list.get(i3)).intValue());
            }
            hl8Var.l(iR);
            while (i2 < list.size()) {
                hl8Var.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cm8 cm8Var = (cm8) list;
        if (!z) {
            while (i2 < cm8Var.z) {
                hl8Var.e(i, cm8Var.c(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iR2 = 0;
        for (int i4 = 0; i4 < cm8Var.z; i4++) {
            iR2 += hl8.r(cm8Var.c(i4));
        }
        hl8Var.l(iR2);
        while (i2 < cm8Var.z) {
            hl8Var.l(cm8Var.c(i2));
            i2++;
        }
    }

    public static void l(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof cm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    hl8Var.e(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iR = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iR += hl8.r((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            hl8Var.l(iR);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                hl8Var.l((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        cm8 cm8Var = (cm8) list;
        if (!z) {
            while (i2 < cm8Var.z) {
                int iC = cm8Var.c(i2);
                hl8Var.e(i, (iC >> 31) ^ (iC + iC));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iR2 = 0;
        for (int i4 = 0; i4 < cm8Var.z; i4++) {
            int iC2 = cm8Var.c(i4);
            iR2 += hl8.r((iC2 >> 31) ^ (iC2 + iC2));
        }
        hl8Var.l(iR2);
        while (i2 < cm8Var.z) {
            int iC3 = cm8Var.c(i2);
            hl8Var.l((iC3 >> 31) ^ (iC3 + iC3));
            i2++;
        }
    }

    public static void m(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof cm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            hl8Var.l(i3);
            while (i2 < list.size()) {
                hl8Var.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cm8 cm8Var = (cm8) list;
        if (!z) {
            while (i2 < cm8Var.z) {
                hl8Var.f(i, cm8Var.c(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cm8Var.z; i6++) {
            cm8Var.c(i6);
            i5 += 4;
        }
        hl8Var.l(i5);
        while (i2 < cm8Var.z) {
            hl8Var.m(cm8Var.c(i2));
            i2++;
        }
    }

    public static void n(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof cm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            hl8Var.l(i3);
            while (i2 < list.size()) {
                hl8Var.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cm8 cm8Var = (cm8) list;
        if (!z) {
            while (i2 < cm8Var.z) {
                hl8Var.f(i, cm8Var.c(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < cm8Var.z; i6++) {
            cm8Var.c(i6);
            i5 += 4;
        }
        hl8Var.l(i5);
        while (i2 < cm8Var.z) {
            hl8Var.m(cm8Var.c(i2));
            i2++;
        }
    }

    public static void o(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!(list instanceof cm8)) {
            if (!z) {
                while (i2 < list.size()) {
                    hl8Var.d(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hl8Var.c(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += hl8.a(((Integer) list.get(i3)).intValue());
            }
            hl8Var.l(iA);
            while (i2 < list.size()) {
                hl8Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        cm8 cm8Var = (cm8) list;
        if (!z) {
            while (i2 < cm8Var.z) {
                hl8Var.d(i, cm8Var.c(i2));
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < cm8Var.z; i4++) {
            iA2 += hl8.a(cm8Var.c(i4));
        }
        hl8Var.l(iA2);
        while (i2 < cm8Var.z) {
            hl8Var.k(cm8Var.c(i2));
            i2++;
        }
    }

    public static void p(int i, List list, jv6 jv6Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hl8 hl8Var = (hl8) jv6Var.x;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                hl8Var.l(i << 3);
                hl8Var.j(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        hl8Var.c(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        hl8Var.l(i3);
        while (i2 < list.size()) {
            hl8Var.j(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tm8)) {
            int iA = 0;
            while (i < size) {
                iA += hl8.a(((Long) list.get(i)).longValue());
                i++;
            }
            return iA;
        }
        tm8 tm8Var = (tm8) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += hl8.a(tm8Var.b(i));
            i++;
        }
        return iA2;
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tm8)) {
            int iA = 0;
            while (i < size) {
                iA += hl8.a(((Long) list.get(i)).longValue());
                i++;
            }
            return iA;
        }
        tm8 tm8Var = (tm8) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += hl8.a(tm8Var.b(i));
            i++;
        }
        return iA2;
    }

    public static int s(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tm8)) {
            int iA = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iA += hl8.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iA;
        }
        tm8 tm8Var = (tm8) list;
        int iA2 = 0;
        while (i < size) {
            long jB = tm8Var.b(i);
            iA2 += hl8.a((jB >> 63) ^ (jB + jB));
            i++;
        }
        return iA2;
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cm8)) {
            int iA = 0;
            while (i < size) {
                iA += hl8.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        cm8 cm8Var = (cm8) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += hl8.a(cm8Var.c(i));
            i++;
        }
        return iA2;
    }

    public static int u(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cm8)) {
            int iA = 0;
            while (i < size) {
                iA += hl8.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        cm8 cm8Var = (cm8) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += hl8.a(cm8Var.c(i));
            i++;
        }
        return iA2;
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cm8)) {
            int iR = 0;
            while (i < size) {
                iR += hl8.r(((Integer) list.get(i)).intValue());
                i++;
            }
            return iR;
        }
        cm8 cm8Var = (cm8) list;
        int iR2 = 0;
        while (i < size) {
            iR2 += hl8.r(cm8Var.c(i));
            i++;
        }
        return iR2;
    }

    public static int w(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cm8)) {
            int iR = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iR += hl8.r((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iR;
        }
        cm8 cm8Var = (cm8) list;
        int iR2 = 0;
        while (i < size) {
            int iC = cm8Var.c(i);
            iR2 += hl8.r((iC >> 31) ^ (iC + iC));
            i++;
        }
        return iR2;
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hl8.r(i << 3) + 4) * size;
    }

    public static int y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hl8.r(i << 3) + 8) * size;
    }
}
