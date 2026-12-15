package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.testranker.android.R;
import java.io.Closeable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class qj8 {
    public static oc7 a;
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final ic3 d = new ic3("NO_THREAD_ELEMENTS", 1);
    public static final im0 e = new im0(17);
    public static final im0 f = new im0(18);
    public static final im0 g = new im0(19);
    public static Constructor h;

    public static final nf2 B(nf2 nf2Var, nf2 nf2Var2) {
        nf2Var.getClass();
        of2 of2Var = nf2Var.a;
        nf2Var2.getClass();
        of2 of2Var2 = nf2Var2.a;
        if (!nf2Var.equals(nf2Var2) && !of2Var2.c()) {
            String str = of2Var.a;
            String str2 = of2Var2.a;
            if (!u17.h0(str, str2, false) || str.charAt(str2.length()) != '.') {
                return nf2Var;
            }
        }
        if (of2Var2.c()) {
            return nf2Var;
        }
        return nf2Var.equals(nf2Var2) ? nf2.c : new nf2(of2Var.a.substring(of2Var2.a.length() + 1));
    }

    public static final Object C(fv0 fv0Var) {
        Object objFold = fv0Var.fold(0, e);
        objFold.getClass();
        return objFold;
    }

    public static final String D(String str, int i, String str2) {
        if (str.length() <= i) {
            return str;
        }
        Log.w("ExpoAppMetrics", str2);
        return str.substring(0, i - 1).concat("…");
    }

    public static final Object E(fv0 fv0Var, Object obj) {
        if (obj == null) {
            obj = C(fv0Var);
        }
        if (obj == 0) {
            return d;
        }
        if (obj instanceof Integer) {
            return fv0Var.fold(new ha7(((Number) obj).intValue(), fv0Var), g);
        }
        da7 da7Var = (da7) obj;
        ThreadLocal threadLocal = da7Var.y;
        Object obj2 = threadLocal.get();
        threadLocal.set(da7Var.x);
        return obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object F(fv0 fv0Var, Function2 function2, rt0 rt0Var) {
        fv0 context = rt0Var.getContext();
        fv0 fv0VarPlus = !((Boolean) fv0Var.fold(Boolean.FALSE, new im0(2))).booleanValue() ? context.plus(fv0Var) : t73.k(context, fv0Var, false);
        qx4.l(fv0VarPlus);
        if (fv0VarPlus == context) {
            yd6 yd6Var = new yd6(rt0Var, fv0VarPlus);
            return qx4.U(yd6Var, true, yd6Var, function2);
        }
        uo4 uo4Var = uo4.A;
        if (t73.d(fv0VarPlus.get(uo4Var), context.get(uo4Var))) {
            ll7 ll7Var = new ll7(rt0Var, fv0VarPlus);
            fv0 fv0Var2 = ((k1) ll7Var).B;
            Object objE = E(fv0Var2, null);
            try {
                return qx4.U(ll7Var, true, ll7Var, function2);
            } finally {
                x(fv0Var2, objE);
            }
        }
        uj1 uj1Var = new uj1(rt0Var, fv0VarPlus);
        try {
            qs5.J(ej2.u(((bx) function2).create(uj1Var, uj1Var)), Unit.INSTANCE);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = uj1.D;
            do {
                int i = atomicIntegerFieldUpdater.get(uj1Var);
                if (i != 0) {
                    if (i != 2) {
                        a66.m("Already suspended");
                        return null;
                    }
                    Object objG = to.G(uj1Var.F());
                    if (objG instanceof fn0) {
                        throw ((fn0) objG).a;
                    }
                    return objG;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(uj1Var, 0, 1));
            return ov0.x;
        } catch (Throwable th) {
            Throwable th2 = th;
            if (th2 instanceof kj1) {
                th2 = ((kj1) th2).x;
            }
            uj1Var.resumeWith(tn2.f(th2));
            throw th2;
        }
    }

    public static String G(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static mc1 b(nv0 nv0Var, Function2 function2) {
        mc1 mc1Var = new mc1(t73.w(nv0Var, ar1.x), true);
        mc1Var.h0(qv0.x, mc1Var, function2);
        return mc1Var;
    }

    public static void c(String str, boolean z) {
        if (z) {
            return;
        }
        p70.s(str);
    }

    public static void d(int i) {
        if (i >= 0) {
            return;
        }
        a66.i();
    }

    public static void e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        of7.p(str);
    }

    public static final void f(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                hl0.d(th, th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d4 */
    public static dz5 h(Class cls) {
        fu2 fu2Var;
        ln3 no2Var;
        hn3 hn3Var;
        cls.getClass();
        cv5 cv5Var = new cv5();
        cv5Var.x = null;
        cv5Var.y = null;
        cv5Var.z = 0;
        cv5Var.A = null;
        cv5Var.B = null;
        cv5Var.C = null;
        cv5Var.D = null;
        cv5Var.E = null;
        a3 a3VarP = ua1.p(cls.getDeclaredAnnotations());
        while (a3VarP.hasNext()) {
            Annotation annotation = (Annotation) a3VarP.next();
            annotation.getClass();
            Class clsQ = yh7.q(yh7.m(annotation));
            uh0 uh0VarA = by5.a(clsQ);
            nf2 nf2VarA = uh0VarA.a();
            if (nf2VarA.equals(gf3.a)) {
                no2Var = new k66(cv5Var);
            } else if (nf2VarA.equals(gf3.o)) {
                no2Var = new r21(cv5Var);
            } else if (cv5.F || cv5Var.D != null || (hn3Var = (hn3) cv5.G.get(uh0VarA)) == null) {
                no2Var = null;
            } else {
                cv5Var.D = hn3Var;
                no2Var = new no2(cv5Var);
            }
            if (no2Var != null) {
                lq7.D(no2Var, annotation, clsQ);
            }
        }
        td4 td4Var = td4.g;
        if (cv5Var.D == null || cv5Var.x == null) {
            fu2Var = null;
        } else {
            td4 td4Var2 = new td4(cv5Var.x, (cv5Var.z & 8) != 0);
            if (td4Var2.b(td4Var)) {
                hn3 hn3Var2 = cv5Var.D;
                if ((hn3Var2 == hn3.B || hn3Var2 == hn3.C || hn3Var2 == hn3.F) && cv5Var.A == null) {
                    fu2Var = null;
                }
            } else {
                cv5Var.C = cv5Var.A;
                cv5Var.A = null;
            }
            String[] strArr = cv5Var.E;
            if (strArr != null) {
                y00.a(strArr);
            }
            fu2Var = new fu2(cv5Var.D, td4Var2, cv5Var.A, cv5Var.C, cv5Var.B, cv5Var.y, cv5Var.z);
        }
        if (fu2Var == null) {
            return null;
        }
        return new dz5(cls, fu2Var);
    }

    public static View i(xf2 xf2Var, String str) {
        View viewInflate = LayoutInflater.from(xf2Var).inflate(R.layout.alert_title_layout, (ViewGroup) null);
        viewInflate.getClass();
        View viewFindViewById = viewInflate.findViewById(R.id.alert_title);
        sn2.c(viewFindViewById);
        TextView textView = (TextView) viewFindViewById;
        textView.setText(str);
        textView.setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            l5.s(textView);
            return viewInflate;
        }
        nw7.p(textView, new vs5(1, textView));
        return viewInflate;
    }

    public static String j(xf2 xf2Var) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        try {
            packageInfo = xf2Var.getPackageManager().getPackageInfo(xf2Var.getPackageName(), 64);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return null;
        }
        return Base64.encodeToString(m(signatureArr[0].toByteArray()).getBytes(), 2);
    }

    public static int k(Context context, int i, int i2) {
        TypedValue typedValueZ = oc8.z(context, i);
        Integer numValueOf = typedValueZ != null ? Integer.valueOf(w(context, typedValueZ)) : null;
        return numValueOf != null ? numValueOf.intValue() : i2;
    }

    public static String l(Context context, int i) {
        if (context == null) {
            return "";
        }
        if (i == 1) {
            return context.getString(R.string.fingerprint_error_hw_not_available);
        }
        if (i != 7) {
            switch (i) {
                case 9:
                    break;
                case 10:
                    return context.getString(R.string.fingerprint_error_user_canceled);
                case 11:
                    return context.getString(R.string.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(R.string.fingerprint_error_hw_not_present);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i);
                    return context.getString(R.string.default_error_msg);
            }
        }
        return context.getString(R.string.fingerprint_error_lockout);
    }

    public static String m(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString((b2 >> 4) & 15));
                sb.append(Integer.toHexString(b2 & 15));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final Object n(rp4 rp4Var, wj3 wj3Var) {
        rp4Var.getClass();
        wj3Var.getClass();
        return rp4Var.invoke();
    }

    public static Object o(Method method, Class cls, Object obj, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = h;
        if (declaredConstructor == null) {
            declaredConstructor = yx.k().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            h = declaredConstructor;
        }
        return yx.l(yx.m(yx.n(yx.o(declaredConstructor.newInstance(cls, -1)), method, cls), obj), objArr);
    }

    public static boolean p(int i) {
        if (i == 0) {
            return false;
        }
        ThreadLocal threadLocal = dm0.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        if (dArr.length != 3) {
            p70.s("outXyz must have a length of 3.");
            return false;
        }
        double d2 = ((double) iRed) / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iGreen) / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) iBlue) / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static ny6 q(nv0 nv0Var, fv0 fv0Var, qv0 qv0Var, Function2 function2, int i) {
        if ((i & 1) != 0) {
            fv0Var = ar1.x;
        }
        if ((i & 2) != 0) {
            qv0Var = qv0.x;
        }
        fv0 fv0VarW = t73.w(nv0Var, fv0Var);
        ny6 bq3Var = qv0Var == qv0.y ? new bq3(fv0VarW, function2) : new ny6(fv0VarW, true);
        bq3Var.h0(qv0Var, bq3Var, function2);
        return bq3Var;
    }

    public static int r(float f2, int i, int i2) {
        return dm0.c(dm0.e(i2, Math.round(Color.alpha(i2) * f2)), i);
    }

    public static final void s(Context context, String str, Function1 function1) {
        Uri uriN;
        String scheme;
        context.getClass();
        str.getClass();
        try {
            uriN = Uri.parse(str);
            if (uriN.getScheme() == null) {
                uriN = hl0.n(str, context);
            }
        } catch (Exception unused) {
            uriN = hl0.n(str, context);
        }
        boolean zH0 = false;
        if (uriN != null && (scheme = uriN.getScheme()) != null) {
            zH0 = u17.h0(scheme, "res", false);
        }
        if (zH0) {
            uriN.getClass();
            String string = uriN.toString();
            string.getClass();
            uriN = Uri.parse(u17.f0(string, "res:/", "android.resource://" + context.getPackageName() + "/"));
        }
        if (uriN == null) {
            new Handler(Looper.getMainLooper()).post(new lt1(12, function1));
            return;
        }
        z32 z32Var = new z32(1, function1);
        d23 d23VarA = f23.d(uriN).a();
        w13 w13Var = w13.q;
        q58.v(w13Var, "ImagePipelineFactory was not initialized!");
        w13Var.c().a(d23VarA, context, null, null, null).l(new k03(z32Var, context, uriN), jc0.x);
    }

    public static final String t(String str) {
        str.getClass();
        return u17.h0(str, "on", false) ? "top".concat(str.substring(2)) : str;
    }

    public static final List u(j86 j86Var) {
        int i = qs5.i(j86Var, "id");
        int i2 = qs5.i(j86Var, "seq");
        int i3 = qs5.i(j86Var, "from");
        int i4 = qs5.i(j86Var, "to");
        ms3 ms3VarB = hl0.B();
        while (j86Var.v0()) {
            ms3VarB.add(new ud2(j86Var.d0(i3), (int) j86Var.getLong(i), (int) j86Var.getLong(i2), j86Var.d0(i4)));
        }
        return gl0.V0(hl0.i(ms3VarB));
    }

    public static final d67 v(w76 w76Var, String str, boolean z) {
        j86 j86VarB0 = w76Var.B0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int i = qs5.i(j86VarB0, "seqno");
            int i2 = qs5.i(j86VarB0, "cid");
            int i3 = qs5.i(j86VarB0, "name");
            int i4 = qs5.i(j86VarB0, "desc");
            if (i != -1 && i2 != -1 && i3 != -1 && i4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (j86VarB0.v0()) {
                    if (((int) j86VarB0.getLong(i2)) >= 0) {
                        int i5 = (int) j86VarB0.getLong(i);
                        String strD0 = j86VarB0.d0(i3);
                        String str2 = j86VarB0.getLong(i4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i5), strD0);
                        linkedHashMap2.put(Integer.valueOf(i5), str2);
                    }
                }
                List listW0 = gl0.W0(linkedHashMap.entrySet(), new y94(18));
                ArrayList arrayList = new ArrayList(il0.j0(listW0, 10));
                Iterator it = listW0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listB1 = gl0.b1(arrayList);
                List listW1 = gl0.W0(linkedHashMap2.entrySet(), new y94(19));
                ArrayList arrayList2 = new ArrayList(il0.j0(listW1, 10));
                Iterator it2 = listW1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                d67 d67Var = new d67(str, z, listB1, gl0.b1(arrayList2));
                j93.e(j86VarB0, null);
                return d67Var;
            }
            j93.e(j86VarB0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(j86VarB0, th);
                throw th2;
            }
        }
    }

    public static int w(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? context.getColor(i) : typedValue.data;
    }

    public static final void x(fv0 fv0Var, Object obj) {
        if (obj == d) {
            return;
        }
        if (!(obj instanceof ha7)) {
            Object objFold = fv0Var.fold(null, f);
            objFold.getClass();
            ((da7) objFold).y.set(obj);
            return;
        }
        ha7 ha7Var = (ha7) obj;
        da7[] da7VarArr = ha7Var.c;
        int length = da7VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            da7 da7Var = da7VarArr[length];
            da7Var.getClass();
            da7Var.y.set(ha7Var.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object y(fv0 fv0Var, Function2 function2) throws Throwable {
        yu1 yu1VarA;
        fv0 fv0VarK;
        Thread threadCurrentThread = Thread.currentThread();
        ev0 ev0Var = uo4.A;
        hv0 hv0Var = (hv0) fv0Var.get(ev0Var);
        ar1 ar1Var = ar1.x;
        if (hv0Var == null) {
            yu1VarA = ea7.a();
            fv0VarK = t73.k(ar1Var, fv0Var.plus(yu1VarA), true);
            ra1 ra1Var = xj1.a;
            if (fv0VarK != ra1Var && fv0VarK.get(ev0Var) == null) {
                fv0VarK = fv0VarK.plus(ra1Var);
            }
        } else {
            yu1VarA = (yu1) ea7.a.get();
            fv0VarK = t73.k(ar1Var, fv0Var, true);
            ra1 ra1Var2 = xj1.a;
            if (fv0VarK != ra1Var2 && fv0VarK.get(ev0Var) == null) {
                fv0VarK = fv0VarK.plus(ra1Var2);
            }
        }
        m20 m20Var = new m20(fv0VarK, threadCurrentThread, yu1VarA);
        m20Var.h0(qv0.x, m20Var, function2);
        yu1 yu1Var = m20Var.D;
        if (yu1Var != null) {
            int i = yu1.A;
            yu1Var.u0(false);
        }
        while (true) {
            try {
                long jX0 = yu1Var != null ? yu1Var.x0() : Long.MAX_VALUE;
                if (m20Var.L()) {
                    break;
                }
                LockSupport.parkNanos(m20Var, jX0);
                if (Thread.interrupted()) {
                    m20Var.n(new InterruptedException());
                }
            } catch (Throwable th) {
                if (yu1Var != null) {
                    int i2 = yu1.A;
                    yu1Var.o0(false);
                }
                throw th;
            }
        }
        if (yu1Var != null) {
            int i3 = yu1.A;
            yu1Var.o0(false);
        }
        Object objG = to.G(m20Var.F());
        fn0 fn0Var = objG instanceof fn0 ? (fn0) objG : null;
        if (fn0Var == null) {
            return objG;
        }
        throw fn0Var.a;
    }

    public void A(fb0 fb0Var, Collection collection) {
        fb0Var.getClass();
        fb0Var.g0(collection);
    }

    public abstract void a(fb0 fb0Var);

    public abstract void g(fb0 fb0Var, fb0 fb0Var2);
}
