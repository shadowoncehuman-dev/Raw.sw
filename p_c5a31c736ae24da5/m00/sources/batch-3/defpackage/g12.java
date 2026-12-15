package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g12 {
    public static final vo4 a = vo4.B;

    public static final void a(String str, String str2) {
        a.getClass();
        if (vo4.l(3)) {
            str.getClass();
            vo4.o(str, 3, str2);
        }
    }

    public static final void b(String str, String str2, Object obj) {
        a.getClass();
        if (vo4.l(3)) {
            str.getClass();
            vo4.o(str, 3, k(str2, obj));
        }
    }

    public static final void c(String str, String str2, Object obj, Object obj2) {
        a.getClass();
        if (vo4.l(3)) {
            str.getClass();
            vo4.o(str, 3, k(str2, obj, obj2));
        }
    }

    public static final void d(Class cls, Exception exc, String str, Object... objArr) {
        a.getClass();
        if (vo4.l(6)) {
            vo4.n(6, cls.getSimpleName(), k(str, Arrays.copyOf(objArr, objArr.length)), exc);
        }
    }

    public static final void e(Class cls, String str, Throwable th) {
        a.getClass();
        if (vo4.l(6)) {
            vo4.n(6, cls.getSimpleName(), str, th);
        }
    }

    public static final void f(String str, Class cls) {
        a.getClass();
        if (vo4.l(6)) {
            vo4.o(cls.getSimpleName(), 6, str);
        }
    }

    public static final void g(String str, String str2) {
        a.getClass();
        if (vo4.l(6)) {
            str.getClass();
            str2.getClass();
            vo4.o(str, 6, str2);
        }
    }

    public static final void h(String str, String str2, Throwable th) {
        a.getClass();
        if (vo4.l(6)) {
            str.getClass();
            th.getClass();
            vo4.n(6, str, str2, th);
        }
    }

    public static final void i(String str, String str2, Object... objArr) {
        a.getClass();
        if (vo4.l(6)) {
            str.getClass();
            vo4.o(str, 6, k(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void j(String str, Throwable th, String str2, Object... objArr) {
        a.getClass();
        if (vo4.l(6)) {
            vo4.n(6, str, k(str2, Arrays.copyOf(objArr, objArr.length)), th);
        }
    }

    public static String k(String str, Object... objArr) {
        str.getClass();
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(null, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final void l(Class cls, String str, Object obj, Object obj2) {
        a.getClass();
        if (vo4.l(2)) {
            cls.getClass();
            vo4.o(cls.getSimpleName(), 2, k(str, obj, obj2));
        }
    }

    public static final void m(Class cls, String str, Object obj, Object obj2, Object obj3) {
        boolean zL = vo4.l(2);
        vo4 vo4Var = a;
        vo4Var.getClass();
        if (zL) {
            String strK = k(str, obj, obj2, obj3);
            vo4Var.getClass();
            if (zL) {
                cls.getClass();
                vo4.o(cls.getSimpleName(), 2, strK);
            }
        }
    }

    public static final void n(String str, Object obj, Class cls) {
        a.getClass();
        if (vo4.l(2)) {
            vo4.o(cls.getSimpleName(), 2, k(str, obj));
        }
    }

    public static final void o(String str, String str2, Integer num, Integer num2) {
        a.getClass();
        if (vo4.l(2)) {
            str.getClass();
            vo4.o(str, 2, k(str2, num, num2));
        }
    }

    public static final void p(Class cls, String str, Exception exc) {
        a.getClass();
        if (vo4.l(5)) {
            vo4.n(5, cls.getSimpleName(), str, exc);
        }
    }

    public static final void q(Class cls, String str, Object... objArr) {
        a.getClass();
        if (vo4.l(5)) {
            vo4.o(cls.getSimpleName(), 5, k(str, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void r(Exception exc, String str, Object... objArr) {
        a.getClass();
        if (vo4.l(5)) {
            p(n60.class, k(str, Arrays.copyOf(objArr, objArr.length)), exc);
        }
    }

    public static final void s(String str, String str2) {
        a.getClass();
        if (vo4.l(5)) {
            str.getClass();
            vo4.o(str, 5, str2);
        }
    }

    public static final void t(String str, String str2, Exception exc) {
        a.getClass();
        if (vo4.l(5)) {
            str2.getClass();
            vo4.n(5, str, str2, exc);
        }
    }

    public static final void u(String str, String str2, Object... objArr) {
        a.getClass();
        if (vo4.l(5)) {
            str.getClass();
            vo4.o(str, 5, k(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public static final void v(Throwable th, String str, Object... objArr) {
        a.getClass();
        if (vo4.l(5)) {
            String strK = k(str, Arrays.copyOf(objArr, objArr.length));
            th.getClass();
            vo4.n(5, "ReactNative", strK, th);
        }
    }

    public static final void w(String str, String str2, Object... objArr) {
        a.getClass();
        if (vo4.l(6)) {
            vo4.o(str, 6, k(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }
}
