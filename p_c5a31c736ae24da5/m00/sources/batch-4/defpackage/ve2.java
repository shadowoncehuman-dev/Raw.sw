package defpackage;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ve2 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final String[] g = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] h = {44100, 48000, 32000};
    public static final int[] i = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] j = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] l = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] m = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final v22 n;
    public static final v22[] o;

    static {
        v22 v22Var = new v22("CLIENT_TELEMETRY", 1L);
        n = v22Var;
        o = new v22[]{v22Var};
    }

    public static Object A(pj2 pj2Var, tt0 tt0Var) {
        return qj8.F(ar1.x, new li(18, null, pj2Var), tt0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object B(MediaMetadataRetriever mediaMetadataRetriever, t62 t62Var, tt0 tt0Var) throws Exception {
        f64 f64Var;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        if (tt0Var instanceof f64) {
            f64Var = (f64) tt0Var;
            int i2 = f64Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f64Var.z = i2 - Integer.MIN_VALUE;
            } else {
                f64Var = new f64(tt0Var);
            }
        } else {
            f64Var = new f64(tt0Var);
        }
        Object objInvoke = f64Var.y;
        int i3 = f64Var.z;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z = false;
        try {
            if (i3 == 0) {
                tn2.C(objInvoke);
                f64Var.x = mediaMetadataRetriever;
                f64Var.z = 1;
                objInvoke = t62Var.invoke(mediaMetadataRetriever, f64Var);
                Object obj = ov0.x;
                mediaMetadataRetriever = mediaMetadataRetriever;
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                MediaMetadataRetriever mediaMetadataRetriever2 = f64Var.x;
                tn2.C(objInvoke);
                mediaMetadataRetriever = mediaMetadataRetriever2;
            }
            if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
                return objInvoke;
            }
            if (!(mediaMetadataRetriever instanceof ExecutorService)) {
                if (mediaMetadataRetriever != 0) {
                    mediaMetadataRetriever.release();
                    return objInvoke;
                }
                a66.i();
                return null;
            }
            ExecutorService executorService = (ExecutorService) mediaMetadataRetriever;
            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                executorService.shutdown();
                while (!zIsTerminated2) {
                    try {
                        zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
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
            return objInvoke;
        } catch (Throwable th) {
            if (mediaMetadataRetriever instanceof AutoCloseable) {
                mediaMetadataRetriever.close();
            } else if (mediaMetadataRetriever instanceof ExecutorService) {
                ExecutorService executorService2 = (ExecutorService) mediaMetadataRetriever;
                if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService2.isTerminated())) {
                    executorService2.shutdown();
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused2) {
                            if (!z) {
                                executorService2.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                if (mediaMetadataRetriever == 0) {
                    a66.i();
                    return null;
                }
                mediaMetadataRetriever.release();
            }
            throw th;
        }
    }

    public static Enum C(Class cls, Object obj) {
        try {
            if (obj instanceof r93) {
                return Enum.valueOf(cls, "UNDEFINED");
            }
            if (obj instanceof q93) {
                return null;
            }
            String str = (String) obj;
            if (str.equals("2-digit")) {
                return Enum.valueOf(cls, "DIGIT2");
            }
            for (Enum r3 : (Enum[]) cls.getEnumConstants()) {
                if (r3.name().compareToIgnoreCase(str) == 0) {
                    return r3;
                }
            }
            return null;
        } catch (IllegalArgumentException unused) {
        }
    }

    public static void D(Context context, sa6 sa6Var, boolean z) {
        or8 or8VarQ;
        int i2;
        if (Build.VERSION.SDK_INT >= 29) {
            SharedPreferences sharedPreferencesM = m(context);
            if (sharedPreferencesM.contains("proxy_retention") && sharedPreferencesM.getBoolean("proxy_retention", false) == z) {
                return;
            }
            k76 k76Var = (k76) sa6Var.A;
            if (k76Var.c.f() >= 241100000) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_retention", z);
                mr8 mr8VarE = mr8.e(k76Var.b);
                synchronized (mr8VarE) {
                    i2 = mr8VarE.a;
                    mr8VarE.a = i2 + 1;
                }
                or8VarQ = mr8VarE.f(new vq8(i2, 4, bundle, 0));
            } else {
                or8VarQ = q23.q(new IOException("SERVICE_NOT_AVAILABLE"));
            }
            or8VarQ.c(new wj(2), new c84(context, z, 3));
        }
    }

    public static Set E(fr2 fr2Var) {
        int size = fr2Var.size();
        TreeSet treeSet = null;
        for (int i2 = 0; i2 < size; i2++) {
            if ("Vary".equalsIgnoreCase(fr2Var.b(i2))) {
                String strF = fr2Var.f(i2);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    comparator.getClass();
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = m17.E0(strF, new char[]{','}).iterator();
                while (it.hasNext()) {
                    treeSet.add(m17.O0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? ir1.x : treeSet;
    }

    public static URI F(URI uri) {
        String rawPath;
        if (uri.getRawAuthority() == null || !((rawPath = uri.getRawPath()) == null || rawPath.length() == 0)) {
            return uri;
        }
        return new URI(uri.getScheme() + "://" + uri.getRawAuthority() + "/");
    }

    public static Object a(String str, Object obj, Object obj2, Double d2, Object obj3) throws t93 {
        if (obj instanceof r93) {
            return obj3;
        }
        if (!(obj instanceof Double)) {
            throw new t93(str.concat(" value is invalid."));
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(dDoubleValue) || dDoubleValue > d2.doubleValue() || dDoubleValue < ((Double) obj2).doubleValue()) {
            throw new t93(str.concat(" value is invalid."));
        }
        return obj;
    }

    public static Object b(Map map, String str, int i2, Object obj, Object obj2) throws t93 {
        Object objB = hl0.b(map, str);
        if (objB instanceof r93) {
            return obj2;
        }
        if (objB instanceof q93) {
            objB = "";
        }
        if (i2 == 1 && !(objB instanceof Boolean)) {
            throw new t93("Boolean option expected but not found");
        }
        if (i2 == 2 && !(objB instanceof String)) {
            throw new t93("String option expected but not found");
        }
        if ((obj instanceof r93) || Arrays.asList((Object[]) obj).contains(objB)) {
            return objB;
        }
        throw new t93("String option expected but not found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v1, types: [z46] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static final Map c(String str) {
        ?? z46Var;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            rc3 rc3Var = sc3.d;
            rc3Var.getClass();
            Object obj = (md3) rc3Var.b(md3.Companion.serializer(), str);
            if (obj instanceof ge3) {
                Map map = (Map) obj;
                z46Var = new LinkedHashMap(y14.Q(map.size()));
                for (Object obj2 : map.entrySet()) {
                    z46Var.put(((Map.Entry) obj2).getKey(), hm5.O((md3) ((Map.Entry) obj2).getValue()));
                }
            } else {
                z46Var = 0;
            }
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return (Map) (z46Var instanceof z46 ? 0 : z46Var);
    }

    public static void d(int i2, int i3) throws qn2 {
        GLES20.glBindTexture(i2, i3);
        g();
        GLES20.glTexParameteri(i2, 10240, 9729);
        g();
        GLES20.glTexParameteri(i2, 10241, 9729);
        g();
        GLES20.glTexParameteri(i2, 10242, 33071);
        g();
        GLES20.glTexParameteri(i2, 10243, 33071);
        g();
    }

    public static final Object e(Object obj, boolean z) {
        jg3 jg3Var;
        obj.getClass();
        if (z) {
            obj = (fh3) obj;
            if ((obj instanceof eh3) && (jg3Var = ((eh3) obj).i) != null) {
                nf2 nf2Var = jg3Var.A;
                if (nf2Var == null) {
                    jg3.a(15);
                    throw null;
                }
                String strD = tf3.b(nf2Var).d();
                strD.getClass();
                return new dh3(strD);
            }
        }
        return obj;
    }

    public static void g() throws qn2 {
        StringBuilder sb = new StringBuilder();
        ek8.f(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            Integer numValueOf = Integer.valueOf(iGlGetError);
            int i3 = i2 + 1;
            int iB = x23.b(objArrCopyOf.length, i3);
            if (iB > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
            }
            objArrCopyOf[i2] = numValueOf;
            z = true;
            i2 = i3;
        }
        if (z) {
            throw new qn2(sb.toString(), e33.i(i2, objArrCopyOf));
        }
    }

    public static void h(String str, boolean z) throws qn2 {
        if (z) {
            return;
        }
        c33 c33Var = e33.y;
        throw new qn2(str, g06.B);
    }

    public static FloatBuffer i(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    public static final void j(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public static final float k(View view, float f2) {
        view.getClass();
        float f3 = view.getResources().getDisplayMetrics().density;
        return f3 > 0.0f ? f2 * f3 : ak4.E(f2);
    }

    public static int l(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = h[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? i[i5 - 1] : j[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? k[i5 - 1] : l[i5 - 1];
        } else {
            i7 = m[i5 - 1];
        }
        if (i3 == 3) {
            return ((i7 * 144) / i8) + i9;
        }
        return (((i4 == 1 ? 72 : 144) * i7) / i8) + i9;
    }

    public static SharedPreferences m(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static final Drawable n(Context context, String str) {
        context.getClass();
        if (str == null) {
            return null;
        }
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier > 0) {
            return l70.o(context, identifier);
        }
        int identifier2 = context.getResources().getIdentifier(str, "drawable", "android");
        if (identifier2 > 0) {
            return l70.o(context, identifier2);
        }
        Log.w("SystemDrawable", "[RNScreens] Unable to resolve drawable resource with the name ".concat(str));
        return null;
    }

    public static final int o(tk tkVar, Object obj, int i2) {
        int i3 = tkVar.z;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iC = u53.c(i3, i2, tkVar.x);
            if (iC < 0 || t73.d(obj, tkVar.y[iC])) {
                return iC;
            }
            int i4 = iC + 1;
            while (i4 < i3 && tkVar.x[i4] == i2) {
                if (t73.d(obj, tkVar.y[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iC - 1; i5 >= 0 && tkVar.x[i5] == i2; i5--) {
                if (t73.d(obj, tkVar.y[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static boolean p(String str) throws qn2 {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        h("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        h("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        g();
        String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    public static String q(jv2 jv2Var) {
        jv2Var.getClass();
        x80 x80Var = x80.A;
        return pr2.j(jv2Var.i).b("MD5").d();
    }

    public static final float t(float f2, float f3) {
        return f3 > 0.0f ? f2 / f3 : ak4.A(f2);
    }

    public static final float u(View view, float f2) {
        view.getClass();
        return t(f2, view.getResources().getDisplayMetrics().density);
    }

    public static int v(mv5 mv5Var) throws IOException {
        try {
            v50 v50Var = mv5Var.y;
            mv5Var.w0(1L);
            long j2 = 0;
            while (true) {
                long j3 = j2 + 1;
                if (!mv5Var.f0(j3)) {
                    break;
                }
                byte bW = v50Var.w(j2);
                if ((bW >= 48 && bW <= 57) || (j2 == 0 && bW == 45)) {
                    j2 = j3;
                }
                if (j2 != 0) {
                    break;
                }
                f66.i(16);
                String string = Integer.toString(bW, 16);
                string.getClass();
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
            }
            long jM0 = v50Var.m0();
            String strO = mv5Var.O(Long.MAX_VALUE);
            if (jM0 >= 0 && jM0 <= 2147483647L && strO.length() <= 0) {
                return (int) jM0;
            }
            throw new IOException("expected an int but was \"" + jM0 + strO + '\"');
        } catch (NumberFormatException e2) {
            c82.l(e2.getMessage());
            return 0;
        }
    }

    public static final Object w(Object obj) {
        return obj instanceof fn0 ? tn2.f(((fn0) obj).a) : obj;
    }

    public static final void x(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.endViewTransition(view);
            viewGroup.removeView(view);
        }
        view.setVisibility(0);
        view.setTranslationY(0.0f);
    }

    public static final zo3 y(fk6 fk6Var, aa3 aa3Var) {
        fk6Var.getClass();
        aa3Var.getClass();
        return new zo3(fk6Var, aa3Var, false);
    }

    public static final int z(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        p70.s("[RNScreens] Unable to resolve Material theme dimension.");
        return 0;
    }

    public void f(int i2) {
        new Handler(Looper.getMainLooper()).post(new po(i2, 7, this));
    }

    public abstract void r(int i2);

    public abstract void s(Typeface typeface);
}
