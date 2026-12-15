package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.rnscreens.ScreenFragment;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ek8 {
    public static boolean E;
    public static boolean F;
    public static boolean G;
    public static volatile ey4 x;
    public static final int[] y = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] z = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] A = {3, 6};
    public static final int[] B = {1, 2, 4, 5, 7, 8};
    public static final byte[] C = new byte[1024];
    public static final int[] D = new int[1024];

    public static final s58 A(String str, String str2) {
        StringBuilder sbO = pa3.o(str2, " when parsing an Instant from \"");
        sbO.append(M(64, str));
        sbO.append('\"');
        return new s58(sbO.toString(), 1, str);
    }

    public static final int B(int i, String str) {
        return (str.charAt(i + 1) - '0') + ((str.charAt(i) - '0') * 10);
    }

    public static xa C(af3 af3Var, zy3 zy3Var) {
        return new xa(3, jl3.a(af3Var, zy3Var, cr7.c(), to4.H, true));
    }

    public static byte[] D(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr, 0, 4096);
            if (i < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static int E(InputStream inputStream, byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                break;
            }
            i2 += i3;
        }
        return i2;
    }

    public static og7 G(og7 og7Var, String[] strArr, Map map) {
        int i = 0;
        if (og7Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (og7) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                og7 og7Var2 = new og7();
                int length = strArr.length;
                while (i < length) {
                    og7Var2.a((og7) map.get(strArr[i]));
                    i++;
                }
                return og7Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                og7Var.a((og7) map.get(strArr[0]));
                return og7Var;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    og7Var.a((og7) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return og7Var;
    }

    public static void H(fe6 fe6Var, Activity activity) {
        Boolean bool;
        if (activity == null) {
            return;
        }
        fe6 fe6VarO = o(fe6Var, ee6.z);
        boolean zBooleanValue = (fe6VarO == null || (bool = fe6VarO.g0) == null) ? false : bool.booleanValue();
        Window window = activity.getWindow();
        UiThreadUtil.runOnUiThread(new ir(zBooleanValue, new o66(window, window.getDecorView()), 4));
    }

    public static void I(fe6 fe6Var, Activity activity) {
        qx4 j48Var;
        qx4 j48Var2;
        Boolean bool;
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        fe6 fe6VarO = o(fe6Var, ee6.A);
        if (!((fe6VarO == null || (bool = fe6VarO.h0) == null) ? false : bool.booleanValue())) {
            d66 d66Var = new d66(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                j48Var = new l48(window, d66Var);
            } else if (i >= 30) {
                j48Var = new k48(window, d66Var);
            } else {
                j48Var = i >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
            }
            j48Var.T(2);
            return;
        }
        d66 d66Var2 = new d66(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            j48Var2 = new l48(window, d66Var2);
        } else if (i2 >= 30) {
            j48Var2 = new k48(window, d66Var2);
        } else {
            j48Var2 = i2 >= 26 ? new j48(window, d66Var2) : new i48(window, d66Var2);
        }
        j48Var2.F(2);
        j48Var2.S();
    }

    public static void J(View view, m34 m34Var) {
        sp1 sp1Var = m34Var.y.b;
        if (sp1Var == null || !sp1Var.a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        k34 k34Var = m34Var.y;
        if (k34Var.l != elevation) {
            k34Var.l = elevation;
            m34Var.v();
        }
    }

    public static void K(fe6 fe6Var, Activity activity, ReactContext reactContext) {
        String statusBarStyle;
        if (activity == null || reactContext == null) {
            return;
        }
        fe6 fe6VarO = o(fe6Var, ee6.y);
        if (fe6VarO == null || (statusBarStyle = fe6VarO.getStatusBarStyle()) == null) {
            statusBarStyle = "light";
        }
        UiThreadUtil.runOnUiThread(new fp1(activity, statusBarStyle, 2));
    }

    public static final bf1 L(lr7 lr7Var) {
        lr7Var.getClass();
        bf1 bf1Var = (bf1) ka3.d.get(lr7Var);
        return bf1Var == null ? cf1.f(lr7Var) : bf1Var;
    }

    public static final String M(int i, String str) {
        if (str.length() <= i) {
            return str.toString();
        }
        return str.subSequence(0, i).toString() + "...";
    }

    public static void N(fe6 fe6Var, Activity activity, ReactContext reactContext) {
        Integer screenOrientation;
        if (E && activity != null) {
            fe6 fe6VarO = o(fe6Var, ee6.x);
            activity.setRequestedOrientation((fe6VarO == null || (screenOrientation = fe6VarO.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
        }
        if (F) {
            K(fe6Var, activity, reactContext);
            H(fe6Var, activity);
        }
        if (G) {
            I(fe6Var, activity);
        }
    }

    public static void O(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static Object P(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        a66.m(bv0.j(dr0.o("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object c(vb5 vb5Var, uq0 uq0Var, tt0 tt0Var) {
        tb5 tb5Var;
        if (tt0Var instanceof tb5) {
            tb5Var = (tb5) tt0Var;
            int i = tb5Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tb5Var.z = i - Integer.MIN_VALUE;
            } else {
                tb5Var = new tb5(tt0Var);
            }
        } else {
            tb5Var = new tb5(tt0Var);
        }
        Object obj = tb5Var.y;
        int i2 = tb5Var.z;
        try {
            if (i2 == 0) {
                tn2.C(obj);
                if (tb5Var.getContext().get(so4.G) != vb5Var) {
                    a66.m("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                tb5Var.x = uq0Var;
                tb5Var.z = 1;
                xc0 xc0Var = new xc0(1, ej2.u(tb5Var));
                xc0Var.u();
                vb5Var.C.x(new kr1(xc0Var, 2));
                Object objS = xc0Var.s();
                ov0 ov0Var = ov0.x;
                if (objS == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uq0Var = tb5Var.x;
                tn2.C(obj);
            }
            uq0Var.invoke();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            uq0Var.invoke();
            throw th;
        }
    }

    public static void d(Object obj, Object obj2) {
        if (obj == null) {
            of7.p(pa3.h(obj2, "null key in entry: null="));
        } else {
            if (obj2 != null) {
                return;
            }
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
    }

    public static void f(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0033 */
    /* JADX WARN: Code duplicated, block: B:28:0x0034 */
    public static boolean g(fe6 fe6Var, ee6 ee6Var) {
        int iOrdinal = ee6Var.ordinal();
        if (iOrdinal == 0) {
            if (fe6Var.getScreenOrientation() != null) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 1) {
            if (fe6Var.getStatusBarStyle() != null) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 2) {
            if (fe6Var.g0 != null) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 3) {
            if (fe6Var.N != null) {
                return true;
            }
            return false;
        }
        if (iOrdinal != 4) {
            c82.b();
            return false;
        }
        if (fe6Var.h0 != null) {
            return true;
        }
        return false;
    }

    public static fe6 i(fe6 fe6Var, ee6 ee6Var) {
        af6 fragmentWrapper;
        if (fe6Var == null || (fragmentWrapper = fe6Var.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator it = ((ScreenFragment) fragmentWrapper).u0.iterator();
        while (it.hasNext()) {
            fe6 topScreen = ((pe6) it.next()).getTopScreen();
            fe6 fe6VarI = i(topScreen, ee6Var);
            if (fe6VarI != null) {
                return fe6VarI;
            }
            if (topScreen != null && g(topScreen, ee6Var)) {
                return topScreen;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046 */
    /* JADX WARN: Code duplicated, block: B:17:0x004a */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 */
    public static f70 k(nf2 nf2Var, iw3 iw3Var, nf4 nf4Var, InputStream inputStream) throws IOException {
        gf5 gf5Var;
        rk0 rk0Var;
        s3 s3Var;
        nf2Var.getClass();
        nf4Var.getClass();
        try {
            a70 a70Var = a70.f;
            a70 a70VarW = vj8.w(inputStream);
            a70 a70Var2 = a70.f;
            int i = ((g00) a70VarW).c;
            a70Var2.getClass();
            int i2 = ((g00) a70Var2).c;
            int i3 = ((g00) a70VarW).b;
            int i4 = ((g00) a70Var2).b;
            if (i3 == 0) {
                if (i4 == 0 && i == i2) {
                    q02 q02Var = new q02();
                    g70.a(q02Var);
                    pg3 pg3Var = gf5.H;
                    pg3Var.getClass();
                    rk0Var = new rk0(inputStream);
                    s3Var = (s3) pg3Var.b(rk0Var, q02Var);
                    try {
                        rk0Var.a(0);
                        if (s3Var.b()) {
                            l83 l83Var = new l83(new pl7().getMessage());
                            l83Var.x = s3Var;
                            throw l83Var;
                        }
                        gf5Var = (gf5) s3Var;
                    } catch (l83 e) {
                        e.x = s3Var;
                        throw e;
                    }
                } else {
                    gf5Var = null;
                }
            } else if (i3 != i4 || i > i2) {
                gf5Var = null;
            } else {
                q02 q02Var2 = new q02();
                g70.a(q02Var2);
                pg3 pg3Var2 = gf5.H;
                pg3Var2.getClass();
                rk0Var = new rk0(inputStream);
                s3Var = (s3) pg3Var2.b(rk0Var, q02Var2);
                try {
                    rk0Var.a(0);
                    if (s3Var.b()) {
                        l83 l83Var2 = new l83(new pl7().getMessage());
                        l83Var2.x = s3Var;
                        throw l83Var2;
                    }
                    gf5Var = (gf5) s3Var;
                } catch (l83 e2) {
                    e2.x = s3Var;
                    throw e2;
                }
            }
            gf5 gf5Var2 = gf5Var;
            inputStream.close();
            if (gf5Var2 != null) {
                return new f70(nf2Var, iw3Var, nf4Var, gf5Var2, a70VarW);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + a70Var2 + ", actual " + a70VarW + ". Please update Kotlin");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(inputStream, th);
                throw th2;
            }
        }
    }

    public static un2 l(int i) {
        if (i != 0) {
            return i != 1 ? new a76() : new vz0();
        }
        return new a76();
    }

    public static final Object m(long j, i47 i47Var) {
        if (j <= 0) {
            return Unit.INSTANCE;
        }
        xc0 xc0Var = new xc0(1, ej2.u(i47Var));
        xc0Var.u();
        if (j < Long.MAX_VALUE) {
            q(xc0Var.B).K(j, xc0Var);
        }
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    public static boolean n(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static fe6 o(fe6 fe6Var, ee6 ee6Var) {
        fe6 fe6VarI = i(fe6Var, ee6Var);
        if (fe6VarI != null) {
            return fe6VarI;
        }
        if (g(fe6Var, ee6Var)) {
            return fe6Var;
        }
        for (ViewParent container = fe6Var.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof fe6) {
                fe6 fe6Var2 = (fe6) container;
                if (g(fe6Var2, ee6Var)) {
                    return fe6Var2;
                }
            }
        }
        return null;
    }

    public static final void p(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    public static final wc1 q(fv0 fv0Var) {
        dv0 dv0Var = fv0Var.get(uo4.A);
        wc1 wc1Var = dv0Var instanceof wc1 ? (wc1) dv0Var : null;
        return wc1Var == null ? p81.a : wc1Var;
    }

    public static void r() {
        Iterator it = Collections.EMPTY_LIST.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
    }

    public static lk3 s(fk3 fk3Var) {
        fk3Var.getClass();
        return new lk3(mk3.x, fk3Var);
    }

    public static xa v(af3 af3Var, zy3 zy3Var) {
        return new xa(0, jl3.a(af3Var, zy3Var, 1.0f, so4.A, false));
    }

    public static ya w(se3 se3Var, zy3 zy3Var, boolean z2) {
        return new ya(4, jl3.a(se3Var, zy3Var, z2 ? cr7.c() : 1.0f, to4.B, false));
    }

    public static xa x(af3 af3Var, zy3 zy3Var, int i) {
        fa2 fa2Var = new fa2();
        fa2Var.x = i;
        ArrayList arrayListA = jl3.a(af3Var, zy3Var, 1.0f, fa2Var, false);
        for (int i2 = 0; i2 < arrayListA.size(); i2++) {
            gl3 gl3Var = (gl3) arrayListA.get(i2);
            gp2 gp2Var = (gp2) gl3Var.b;
            gp2 gp2Var2 = (gp2) gl3Var.c;
            if (gp2Var != null && gp2Var2 != null) {
                float[] fArr = gp2Var.a;
                int length = fArr.length;
                float[] fArr2 = gp2Var2.a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i3 = 0;
                    for (int i4 = 0; i4 < length2; i4++) {
                        float f2 = fArr3[i4];
                        if (f2 != f) {
                            fArr3[i3] = f2;
                            i3++;
                            f = fArr3[i4];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i3);
                    gl3Var = new gl3(gp2Var.b(fArrCopyOfRange), gp2Var2.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i2, gl3Var);
        }
        return new xa(1, arrayListA);
    }

    public static xa y(se3 se3Var, zy3 zy3Var) {
        return new xa(2, jl3.a(se3Var, zy3Var, 1.0f, s9.D, false));
    }

    public static final s58 z(String str, String str2, int i, Function1 function1) {
        char cCharAt = str.charAt(i);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return A(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i);
    }

    public abstract void F();

    public abstract View t(int i);

    public abstract boolean u();
}
