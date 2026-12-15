package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class au1 {
    public static final au1 a = new au1();
    public static final it1 b = it1.x;
    public static final ct1 c = new ct1(vi4.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1))));
    public static final xt1 d = c(zt1.E, new String[0]);
    public static final xt1 e = c(zt1.R, new String[0]);
    public static final Set f = ml6.O(new jt1());

    public static final ut1 a(vt1 vt1Var, boolean z, String... strArr) {
        if (!z) {
            return new ut1(vt1Var, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new na7(vt1Var, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static final ut1 b(vt1 vt1Var, String... strArr) {
        return a(vt1Var, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final xt1 c(zt1 zt1Var, String... strArr) {
        zt1Var.getClass();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return e(zt1Var, dr1.x, d(zt1Var, (String[]) Arrays.copyOf(strArr2, strArr2.length)), (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static yt1 d(zt1 zt1Var, String... strArr) {
        zt1Var.getClass();
        return new yt1(zt1Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static xt1 e(zt1 zt1Var, List list, eh7 eh7Var, String... strArr) {
        zt1Var.getClass();
        return new xt1(eh7Var, b(vt1.B, eh7Var.toString()), zt1Var, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean f(f51 f51Var) {
        if (f51Var != null) {
            return (f51Var instanceof ct1) || (f51Var.h() instanceof ct1) || f51Var == b;
        }
        return false;
    }
}
