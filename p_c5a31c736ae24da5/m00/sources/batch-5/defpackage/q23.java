package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.rnscreens.ScreenStackFragment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class q23 {
    public static final String[] a = {"best fit", "lookup"};
    public static final String[] b = {"base", "accent", "case", "variant"};
    public static final String[] c = {"upper", "lower", "false"};
    public static final String[] d = {"sort", "search"};
    public static final pj6[] e = new pj6[0];
    public static Method f;
    public static Method g;
    public static boolean h;
    public static d68 i;
    public static float j;
    public static int k;
    public static int l;
    public static String m;
    public static Path n;
    public static ArrayList o;
    public static float p;
    public static float q;
    public static float r;
    public static float s;
    public static float t;
    public static float u;
    public static boolean v;
    public static int w;

    public static void A(float f2, float f3) {
        I();
        p = f2;
        r = f2;
        q = f3;
        s = f3;
        Path path = n;
        float f4 = j;
        path.lineTo(f2 * f4, f4 * f3);
        o.add(new r15(4, new u75[]{new u75(f2, f3)}));
    }

    public static MappedByteBuffer B(Uri uri, Context context) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static void C(float f2, float f3) {
        p = f2;
        r = f2;
        t = f2;
        q = f3;
        s = f3;
        u = f3;
        Path path = n;
        float f4 = j;
        path.moveTo(f2 * f4, f4 * f3);
        o.add(new r15(3, new u75[]{new u75(f2, f3)}));
    }

    public static zj5 D(mm2 mm2Var, int i2, su1 su1Var) {
        zj5 zj5Var = (zj5) zj5.e.f();
        if (zj5Var == null) {
            zj5Var = new zj5();
            zj5Var.c = 4;
        }
        View viewQ = mm2Var.q();
        zj5Var.init(t73.s(viewQ), viewQ.getId());
        zj5Var.a = m(mm2Var);
        zj5Var.b = mm2Var.x;
        zj5Var.c = i2;
        zj5Var.d = su1Var;
        return zj5Var;
    }

    public static boolean E() {
        K();
        char cCharAt = m.charAt(k);
        if (cCharAt != '0' && cCharAt != '1') {
            throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(k), m));
        }
        int i2 = k + 1;
        k = i2;
        if (i2 < l && m.charAt(i2) == ',') {
            k++;
        }
        K();
        return cCharAt == '1';
    }

    public static float F() {
        int i2;
        char cCharAt;
        if (k == l) {
            throw new Error(dr0.j("Unexpected end (s=", m, ")"));
        }
        K();
        int i3 = k;
        if (i3 == l) {
            throw new Error(dr0.j("Unexpected end (s=", m, ")"));
        }
        char cCharAt2 = m.charAt(i3);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            int i4 = k + 1;
            k = i4;
            cCharAt2 = m.charAt(i4);
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            J();
            int i5 = k;
            if (i5 < l) {
                cCharAt2 = m.charAt(i5);
            }
        } else if (cCharAt2 != '.') {
            jf4.m("Invalid number formating character '%c' (i=%d, s=%s)", new Object[]{Character.valueOf(cCharAt2), Integer.valueOf(k), m});
            return 0.0f;
        }
        if (cCharAt2 == '.') {
            k++;
            J();
            int i6 = k;
            if (i6 < l) {
                cCharAt2 = m.charAt(i6);
            }
        }
        if ((cCharAt2 == 'e' || cCharAt2 == 'E') && (i2 = k + 1) < l && (cCharAt = m.charAt(i2)) != 'm' && cCharAt != 'x') {
            int i7 = k + 1;
            k = i7;
            char cCharAt3 = m.charAt(i7);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                k++;
                J();
            } else {
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    jf4.m("Invalid number formating character '%c' (i=%d, s=%s)", new Object[]{Character.valueOf(cCharAt3), Integer.valueOf(k), m});
                    return 0.0f;
                }
                J();
            }
        }
        String strSubstring = m.substring(i3, k);
        float f2 = Float.parseFloat(strSubstring);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            jf4.m("Invalid number '%s' (start=%d, i=%d, s=%s)", new Object[]{strSubstring, Integer.valueOf(i3), Integer.valueOf(k), m});
            return 0.0f;
        }
        K();
        int i8 = k;
        if (i8 < l && m.charAt(i8) == ',') {
            k++;
        }
        return f2;
    }

    public static void G(float f2, float f3, float f4, float f5) {
        r = f2;
        s = f3;
        float f6 = f2 * 2.0f;
        float f7 = f3 * 2.0f;
        n((p + f6) / 3.0f, (q + f7) / 3.0f, (f4 + f6) / 3.0f, (f5 + f7) / 3.0f, f4, f5);
    }

    public static final int H(fe6 fe6Var, int i2, float f2) {
        so6 so6Var;
        Integer numG;
        int iIntValue;
        fe6Var.getClass();
        uf2 fragment = fe6Var.getFragment();
        return (fragment == null || (so6Var = ((ScreenStackFragment) fragment).L0) == null || (numG = so6Var.g()) == null || i2 <= (iIntValue = (int) (((float) numG.intValue()) + f2))) ? i2 : iIntValue;
    }

    public static void I() {
        if (v) {
            return;
        }
        t = p;
        u = q;
        v = true;
    }

    public static void J() {
        while (true) {
            int i2 = k;
            if (i2 >= l || !Character.isDigit(m.charAt(i2))) {
                return;
            } else {
                k++;
            }
        }
    }

    public static void K() {
        while (true) {
            int i2 = k;
            if (i2 >= l || !Character.isWhitespace(m.charAt(i2))) {
                return;
            } else {
                k++;
            }
        }
    }

    public static final String L(String str) {
        if (str == null) {
            return null;
        }
        return u17.h0(str, "file:///", false) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }

    public static final boolean M(fe6 fe6Var) {
        fe6Var.getClass();
        return fe6Var.getStackPresentation() == de6.A;
    }

    public static final void N(String str) throws bl7 {
        str.getClass();
        if (str.length() != 0 && !str.equals(".") && !str.equals("..")) {
            int i2 = 0;
            while (true) {
                if (i2 >= str.length()) {
                    return;
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt == '/' || cCharAt == '\\') {
                    break;
                } else {
                    i2++;
                }
            }
        }
        throw new bl7("child name must be a single path segment");
    }

    public static Object O(p77 p77Var) throws ExecutionException {
        if (p77Var.g()) {
            return p77Var.e();
        }
        if (((or8) p77Var).d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(p77Var.d());
    }

    public static final WritableMap a(Rect rect) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", ak4.A(rect.left));
        writableMapCreateMap.putDouble("y", ak4.A(rect.top));
        writableMapCreateMap.putDouble("width", ak4.A(rect.width()));
        writableMapCreateMap.putDouble("height", ak4.A(rect.height()));
        return writableMapCreateMap;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01d0 */
    public static void b(float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        double d2;
        int iCeil;
        float f10;
        float fTan;
        float fCos;
        float fSin;
        int i2;
        float f11 = p;
        float f12 = q;
        if (f3 == 0.0f) {
            f7 = f2 == 0.0f ? f6 - f12 : f2;
        } else {
            f7 = f3;
        }
        float fAbs = Math.abs(f7);
        float fAbs2 = Math.abs(f2 == 0.0f ? f5 - f11 : f2);
        if (fAbs2 == 0.0f || fAbs == 0.0f || (f5 == f11 && f6 == f12)) {
            A(f5, f6);
            return;
        }
        float radians = (float) Math.toRadians(f4);
        double d3 = radians;
        float fCos2 = (float) Math.cos(d3);
        float fSin2 = (float) Math.sin(d3);
        float f13 = f5 - f11;
        float f14 = f6 - f12;
        float f15 = ((fSin2 * f14) / 2.0f) + ((fCos2 * f13) / 2.0f);
        float f16 = -fSin2;
        float f17 = ((fCos2 * f14) / 2.0f) + ((f16 * f13) / 2.0f);
        float f18 = fAbs2 * fAbs2;
        float f19 = f18 * fAbs * fAbs;
        float f20 = fAbs * fAbs * f15 * f15;
        float f21 = f18 * f17 * f17;
        float f22 = (f19 - f21) - f20;
        if (f22 < 0.0f) {
            float fSqrt = (float) Math.sqrt(1.0f - (f22 / f19));
            fAbs2 *= fSqrt;
            fAbs *= fSqrt;
            f9 = f13 / 2.0f;
            f8 = f14 / 2.0f;
        } else {
            float fSqrt2 = (float) Math.sqrt(f22 / (f21 + f20));
            if (z == z2) {
                fSqrt2 = -fSqrt2;
            }
            float f23 = (((-fSqrt2) * f17) * fAbs2) / fAbs;
            float f24 = ((fSqrt2 * f15) * fAbs) / fAbs2;
            float f25 = (fCos2 * f23) - (fSin2 * f24);
            f8 = (f14 / 2.0f) + (f24 * fCos2) + (f23 * fSin2);
            f9 = (f13 / 2.0f) + f25;
        }
        float f26 = fCos2 / fAbs2;
        float f27 = fSin2 / fAbs2;
        float f28 = f16 / fAbs;
        float f29 = fCos2 / fAbs;
        float f30 = -f9;
        float f31 = -f8;
        float f32 = f9;
        float f33 = f8;
        float fAtan2 = (float) Math.atan2((f29 * f31) + (f28 * f30), (f27 * f31) + (f30 * f26));
        float f34 = f13 - f32;
        float f35 = f14 - f33;
        float fAtan3 = (float) Math.atan2((f29 * f35) + (f28 * f34), (f27 * f35) + (f26 * f34));
        float f36 = f32 + f11;
        float f37 = f33 + f12;
        float f38 = f13 + f11;
        float f39 = f14 + f12;
        I();
        r = f38;
        p = f38;
        s = f39;
        q = f39;
        if (fAbs2 == fAbs && radians == 0) {
            float degrees = (float) Math.toDegrees(fAtan2);
            float fAbs3 = Math.abs((degrees - ((float) Math.toDegrees(fAtan3))) % 360.0f);
            if (!z ? fAbs3 > 180.0f : fAbs3 < 180.0f) {
                fAbs3 = 360.0f - fAbs3;
            }
            if (!z2) {
                fAbs3 = -fAbs3;
            }
            float f40 = j;
            n.arcTo(new RectF((f36 - fAbs2) * f40, (f37 - fAbs2) * f40, (f36 + fAbs2) * f40, (f37 + fAbs2) * f40), degrees, fAbs3);
            o.add(new r15(1, new u75[]{new u75(f38, f39)}));
            return;
        }
        float fCos3 = (float) Math.cos(d3);
        float fSin3 = (float) Math.sin(d3);
        float f41 = fCos3 * fAbs2;
        float f42 = (-fSin3) * fAbs;
        float f43 = fSin3 * fAbs2;
        float f44 = fCos3 * fAbs;
        float f45 = fAtan3 - fAtan2;
        if (f45 >= 0 || !z2) {
            if (f45 > 0 && !z2) {
                d2 = ((double) f45) - 6.283185307179586d;
            }
            double dPow = Math.pow(10.0d, 4.0d);
            iCeil = (int) Math.ceil(Math.abs(Math.round((((double) f45) / 1.5707963267948966d) * dPow) / dPow));
            f10 = f45 / iCeil;
            fTan = (float) (Math.tan(f10 / 4.0f) * 1.3333333333333333d);
            double d4 = fAtan2;
            fCos = (float) Math.cos(d4);
            fSin = (float) Math.sin(d4);
            i2 = 0;
            while (i2 < iCeil) {
                float f46 = fCos - (fTan * fSin);
                float f47 = (fCos * fTan) + fSin;
                float f48 = fAtan2 + f10;
                double d5 = f48;
                float f49 = f10;
                float fCos4 = (float) Math.cos(d5);
                fSin = (float) Math.sin(d5);
                float f50 = (fTan * fSin) + fCos4;
                float f51 = fSin - (fTan * fCos4);
                float f52 = (f42 * f47) + (f41 * f46) + f36;
                float f53 = (f47 * f44) + (f46 * f43) + f37;
                float f54 = (f42 * f51) + (f41 * f50) + f36;
                float f55 = (f51 * f44) + (f50 * f43) + f37;
                float f56 = (f42 * fSin) + (f41 * fCos4) + f36;
                float f57 = (f44 * fSin) + (f43 * fCos4) + f37;
                Path path = n;
                float f58 = j;
                path.cubicTo(f52 * f58, f53 * f58, f54 * f58, f55 * f58, f56 * f58, f57 * f58);
                o.add(new r15(1, new u75[]{new u75(f52, f53), new u75(f54, f55), new u75(f56, f57)}));
                i2++;
                fAtan2 = f48;
                f44 = f44;
                f36 = f36;
                f37 = f37;
                f41 = f41;
                iCeil = iCeil;
                fTan = fTan;
                fCos = fCos4;
                f43 = f43;
                f10 = f49;
            }
        }
        d2 = ((double) f45) + 6.283185307179586d;
        f45 = (float) d2;
        double dPow2 = Math.pow(10.0d, 4.0d);
        iCeil = (int) Math.ceil(Math.abs(Math.round((((double) f45) / 1.5707963267948966d) * dPow2) / dPow2));
        f10 = f45 / iCeil;
        fTan = (float) (Math.tan(f10 / 4.0f) * 1.3333333333333333d);
        double d6 = fAtan2;
        fCos = (float) Math.cos(d6);
        fSin = (float) Math.sin(d6);
        i2 = 0;
        while (i2 < iCeil) {
            float f410 = fCos - (fTan * fSin);
            float f411 = (fCos * fTan) + fSin;
            float f412 = fAtan2 + f10;
            double d7 = f412;
            float f413 = f10;
            float fCos5 = (float) Math.cos(d7);
            fSin = (float) Math.sin(d7);
            float f59 = (fTan * fSin) + fCos5;
            float f510 = fSin - (fTan * fCos5);
            float f511 = (f42 * f411) + (f41 * f410) + f36;
            float f512 = (f411 * f44) + (f410 * f43) + f37;
            float f513 = (f42 * f510) + (f41 * f59) + f36;
            float f514 = (f510 * f44) + (f59 * f43) + f37;
            float f515 = (f42 * fSin) + (f41 * fCos5) + f36;
            float f516 = (f44 * fSin) + (f43 * fCos5) + f37;
            Path path2 = n;
            float f517 = j;
            path2.cubicTo(f511 * f517, f512 * f517, f513 * f517, f514 * f517, f515 * f517, f516 * f517);
            o.add(new r15(1, new u75[]{new u75(f511, f512), new u75(f513, f514), new u75(f515, f516)}));
            i2++;
            fAtan2 = f412;
            f44 = f44;
            f36 = f36;
            f37 = f37;
            f41 = f41;
            iCeil = iCeil;
            fTan = fTan;
            fCos = fCos5;
            f43 = f43;
            f10 = f413;
        }
    }

    public static qb0 c(mc1 mc1Var) {
        nb0 nb0Var = new nb0();
        nb0Var.c = new m36();
        qb0 qb0Var = new qb0(nb0Var);
        nb0Var.b = qb0Var;
        nb0Var.a = bv0.class;
        try {
            mc1Var.Z(new cv0(nb0Var, 0, mc1Var));
            nb0Var.a = "Deferred.asListenableFuture";
            return qb0Var;
        } catch (Exception e2) {
            qb0Var.y.k(e2);
            return qb0Var;
        }
    }

    public static Object d(p77 p77Var) throws InterruptedException {
        lq7.k("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            a66.m("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        lq7.m(p77Var, "Task must not be null");
        if (p77Var.f()) {
            return O(p77Var);
        }
        d66 d66Var = new d66(9);
        Executor executor = y77.b;
        p77Var.c(executor, d66Var);
        p77Var.b(executor, d66Var);
        or8 or8Var = (or8) p77Var;
        or8Var.b.e(new gh8(executor, d66Var));
        or8Var.p();
        ((CountDownLatch) d66Var.x).await();
        return O(p77Var);
    }

    public static Object e(p77 p77Var, long j2, TimeUnit timeUnit) throws TimeoutException {
        lq7.k("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            a66.m("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        lq7.m(p77Var, "Task must not be null");
        lq7.m(timeUnit, "TimeUnit must not be null");
        if (p77Var.f()) {
            return O(p77Var);
        }
        d66 d66Var = new d66(9);
        Executor executor = y77.b;
        p77Var.c(executor, d66Var);
        p77Var.b(executor, d66Var);
        or8 or8Var = (or8) p77Var;
        or8Var.b.e(new gh8(executor, d66Var));
        or8Var.p();
        if (((CountDownLatch) d66Var.x).await(j2, timeUnit)) {
            return O(p77Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static final Set f(pj6 pj6Var) {
        pj6Var.getClass();
        if (pj6Var instanceof ta0) {
            return ((ta0) pj6Var).b();
        }
        HashSet hashSet = new HashSet(pj6Var.d());
        int iD = pj6Var.d();
        for (int i2 = 0; i2 < iD; i2++) {
            hashSet.add(pj6Var.e(i2));
        }
        return hashSet;
    }

    public static or8 g(Callable callable, Executor executor) {
        lq7.m(executor, "Executor must not be null");
        or8 or8Var = new or8();
        executor.execute(new e98(or8Var, callable, 24, false));
        return or8Var;
    }

    public static void h(boolean z) {
        if (z) {
            return;
        }
        a66.i();
    }

    public static final pj6[] i(List list) {
        pj6[] pj6VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (pj6VarArr = (pj6[]) list.toArray(new pj6[0])) == null) ? e : pj6VarArr;
    }

    public static boolean j(File file, Resources resources, int i2) throws Throwable {
        Throwable th;
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zK = k(file, inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zK;
            } catch (Throwable th2) {
                th = th2;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenRawResource = null;
        }
    }

    public static boolean k(File file, InputStream inputStream) throws Throwable {
        Throwable th;
        IOException e2;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 != -1) {
                            fileOutputStream2.write(bArr, 0, i2);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e3) {
                    e2 = e3;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e2.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e4) {
                e2 = e4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static kn0 l(String str, String str2) {
        cu cuVar = new cu(str, str2);
        jn0 jn0VarB = kn0.b(cu.class);
        jn0VarB.c = 1;
        jn0VarB.g = new in0(0, cuVar);
        return jn0VarB.b();
    }

    public static WritableMap m(mm2 mm2Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("handlerTag", mm2Var.d);
        writableMapCreateMap.putInt("state", mm2Var.h);
        writableMapCreateMap.putInt("numberOfTouches", mm2Var.q);
        writableMapCreateMap.putInt("eventType", mm2Var.p);
        writableMapCreateMap.putInt("pointerType", mm2Var.I);
        WritableArray writableArrayCreateArray = mm2Var.n;
        mm2Var.n = null;
        if (writableArrayCreateArray == null) {
            writableArrayCreateArray = Arguments.createArray();
        }
        writableMapCreateMap.putArray("changedTouches", writableArrayCreateArray);
        WritableArray writableArrayCreateArray2 = mm2Var.o;
        mm2Var.o = null;
        if (writableArrayCreateArray2 == null) {
            writableArrayCreateArray2 = Arguments.createArray();
        }
        writableMapCreateMap.putArray("allTouches", writableArrayCreateArray2);
        if (mm2Var.M && mm2Var.h == 4) {
            writableMapCreateMap.putInt("state", 2);
        }
        return writableMapCreateMap;
    }

    public static void n(float f2, float f3, float f4, float f5, float f6, float f7) {
        I();
        p = f6;
        q = f7;
        Path path = n;
        float f8 = j;
        path.cubicTo(f2 * f8, f3 * f8, f4 * f8, f5 * f8, f6 * f8, f8 * f7);
        o.add(new r15(1, new u75[]{new u75(f2, f3), new u75(f4, f5), new u75(f6, f7)}));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00be */
    public static final int o(u66 u66Var, k36 k36Var, or1 or1Var, int i2) {
        float f2;
        double d2;
        int i3;
        int i4;
        int i5;
        u66Var.getClass();
        or1Var.getClass();
        int i6 = 1;
        if (!or1.G(or1Var)) {
            return 1;
        }
        if (!or1.G(or1Var)) {
            a66.m("Check failed.");
            return 0;
        }
        int i7 = 2;
        if (k36Var != null) {
            int i8 = k36Var.a;
            int i9 = k36Var.b;
            if (i9 <= 0 || i8 <= 0) {
                f2 = 1.0f;
            } else {
                or1Var.m0();
                if (or1Var.B != 0) {
                    or1Var.m0();
                    if (or1Var.C == 0) {
                        f2 = 1.0f;
                    } else {
                        if (u66Var.a == -1) {
                            or1Var.m0();
                            i3 = or1Var.z;
                            if (i3 != 0 && i3 != 90 && i3 != 180 && i3 != 270) {
                                a66.m("Check failed.");
                                return 0;
                            }
                        } else {
                            i3 = 0;
                        }
                        boolean z = i3 == 90 || i3 == 270;
                        if (z) {
                            or1Var.m0();
                            i4 = or1Var.C;
                        } else {
                            or1Var.m0();
                            i4 = or1Var.B;
                        }
                        if (z) {
                            or1Var.m0();
                            i5 = or1Var.B;
                        } else {
                            or1Var.m0();
                            i5 = or1Var.C;
                        }
                        float f3 = i8 / i4;
                        float f4 = i9 / i5;
                        f2 = f3 < f4 ? f4 : f3;
                        Object[] objArr = {Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i4), Integer.valueOf(i5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f2)};
                        g12.a.getClass();
                        if (vo4.l(2)) {
                            vo4.o("DownsampleUtil", 2, g12.k("Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Arrays.copyOf(objArr, 7)));
                        }
                    }
                } else {
                    f2 = 1.0f;
                }
            }
        } else {
            f2 = 1.0f;
        }
        or1Var.m0();
        if (or1Var.y == i91.a) {
            if (f2 <= 0.6666667f) {
                do {
                    i6 = i7;
                    i7 = i6 * 2;
                    d2 = 1.0d / ((double) i7);
                } while ((d2 * 0.3333333432674408d) + d2 > f2);
            }
        } else if (f2 <= 0.6666667f) {
            while (true) {
                double d3 = i7;
                if (((1.0d / (Math.pow(d3, 2.0d) - d3)) * 0.3333333432674408d) + (1.0d / d3) <= f2) {
                    break;
                }
                i7++;
            }
            i6 = i7 - 1;
        }
        or1Var.m0();
        int i10 = or1Var.C;
        or1Var.m0();
        int iMax = Math.max(i10, or1Var.B);
        float f5 = k36Var != null ? 2048.0f : i2;
        while (iMax / i6 > f5) {
            or1Var.m0();
            i6 = or1Var.y == i91.a ? i6 * 2 : i6 + 1;
        }
        return i6;
    }

    public static final void p(Canvas canvas, boolean z) {
        Method method;
        Method method2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z) {
                e20.l(canvas);
                return;
            } else {
                e20.u(canvas);
                return;
            }
        }
        if (!h) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Object[].class);
                    Object objInvoke = declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    objInvoke.getClass();
                    f = (Method) objInvoke;
                    Object objInvoke2 = declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                    objInvoke2.getClass();
                    g = (Method) objInvoke2;
                } else {
                    f = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    g = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method3 = f;
                if (method3 != null && g != null) {
                    method3.setAccessible(true);
                    Method method4 = g;
                    if (method4 != null) {
                        method4.setAccessible(true);
                    }
                    h = true;
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        try {
            if (z && (method2 = f) != null) {
                method2.invoke(canvas, null);
            }
            if (z || (method = g) == null) {
                return;
            }
            method.invoke(canvas, null);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
        }
    }

    public static or8 q(Exception exc) {
        or8 or8Var = new or8();
        or8Var.m(exc);
        return or8Var;
    }

    public static or8 r(Object obj) {
        or8 or8Var = new or8();
        or8Var.l(obj);
        return or8Var;
    }

    public static kn0 s(String str, c82 c82Var) {
        jn0 jn0VarB = kn0.b(cu.class);
        jn0VarB.c = 1;
        jn0VarB.a(xd1.a(Context.class));
        jn0VarB.g = new m60(str, 7, c82Var);
        return jn0VarB.b();
    }

    public static kr2 t(ReactContext reactContext) {
        WeakHashMap weakHashMap = kr2.g;
        Object kr2Var = weakHashMap.get(reactContext);
        if (kr2Var == null) {
            kr2Var = new kr2(reactContext);
            weakHashMap.put(reactContext, kr2Var);
        }
        return (kr2) kr2Var;
    }

    public static String u(String str) {
        return bv0.i(str, ". ", "Make sure that the expo-audio config plugin is properly configured with 'enableBackgroundPlayback: true' to avoid issues with lock screen controls and background audio playback.");
    }

    public static String v(String str) {
        return bv0.i(str, ". ", "Make sure that the expo-audio config plugin is properly configured with 'enableBackgroundRecording: true' to avoid issues with background recording.");
    }

    public static File w(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static void x(String str) {
        throw new IllegalArgumentException(dr0.i("Unknown library: ", str));
    }

    public static final boolean y(Uri uri) {
        uri.getClass();
        return t73.d(uri.getScheme(), "content");
    }

    public static final boolean z(fe6 fe6Var) {
        fe6Var.getClass();
        return fe6Var.getStackPresentation() == de6.A && fe6Var.getSheetDetents().a.size() == 1 && ((Number) gl0.B0(fe6Var.getSheetDetents().a)).doubleValue() == -1.0d;
    }
}
