package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import defpackage.di1;
import defpackage.ks6;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SoLoader {
    public static pr2 b;
    public static int m;
    public static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    public static Context d = null;
    public static volatile ks6[] e = null;
    public static final AtomicInteger f = new AtomicInteger(0);
    public static oa1 g = null;
    public static final Set h = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final HashMap i = new HashMap();
    public static final Set j = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final HashMap k = new HashMap();
    public static boolean l = true;
    public static int n = 0;
    public static OpenSourceMergedSoMapping o = null;
    public static final boolean a = true;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static final class a extends UnsatisfiedLinkError {
    }

    public static void a(ArrayList arrayList) {
        String strI = SysUtil$MarshmallowSysdeps.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str = System.getenv("LD_LIBRARY_PATH");
        if (str != null && !str.equals("")) {
            strI = bv0.i(str, ":", strI);
        }
        for (String str2 : new HashSet(Arrays.asList(strI.split(":")))) {
            hm5.I("adding system library source: " + str2);
            arrayList.add(new fi1(new File(str2), 2));
        }
    }

    public static void b(String str, String str2, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (e == null) {
                Log.e("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (a) {
                if (str2 != null) {
                    Api18TraceUtils.a("SoLoader.loadLibrary[", str2, "]");
                }
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                try {
                    reentrantReadWriteLock.readLock().lock();
                    try {
                        for (ks6 ks6Var : e) {
                            if (p(ks6Var, str, i2, threadPolicy)) {
                                c.readLock().unlock();
                                if (a) {
                                    if (str2 != null) {
                                        Trace.endSection();
                                    }
                                    Trace.endSection();
                                }
                                if (z) {
                                    StrictMode.setThreadPolicy(threadPolicy);
                                    return;
                                }
                                return;
                            }
                        }
                        throw is6.a(str, d, e);
                    } catch (IOException e2) {
                        js6 js6Var = new js6(str, e2.toString());
                        js6Var.initCause(e2);
                        throw js6Var;
                    }
                } catch (Throwable th) {
                    if (a) {
                        if (str2 != null) {
                            Trace.endSection();
                        }
                        Trace.endSection();
                    }
                    if (z) {
                        StrictMode.setThreadPolicy(threadPolicy);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                c.readLock().unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            c.readLock().unlock();
            throw th3;
        }
    }

    public static int c(Context context) {
        int i2 = n;
        if (i2 != 0) {
            return i2;
        }
        int i3 = 1;
        if (context == null) {
            hm5.I("context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i4 = applicationInfo.flags;
        if ((i4 & 1) != 0) {
            i3 = (i4 & 128) != 0 ? 3 : 2;
        }
        hm5.I("ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i3);
        return i3;
    }

    public static synchronized sw d() {
        oa1 oa1Var;
        oa1Var = g;
        return oa1Var == null ? null : oa1Var.a();
    }

    public static void e(Context context, int i2) {
        if (j()) {
            Log.w("SoLoader", "SoLoader already initialized");
            return;
        }
        Log.w("SoLoader", "Initializing SoLoader: " + i2);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean zG = g(context);
            l = zG;
            if (zG) {
                int iC = c(context);
                n = iC;
                if ((i2 & 128) == 0) {
                    if (iC == 2 || (context != null && (context.getApplicationInfo().flags & 268435456) == 0)) {
                        i2 |= 8;
                    }
                }
                h(context, i2);
                i(context, i2);
                hm5.k0("SoLoader", "Init SoLoader delegate");
                ak4.q(new ck4(0));
            } else {
                f();
                hm5.k0("SoLoader", "Init System Loader delegate");
                ak4.q(new yk4(8));
            }
            Log.w("SoLoader", "SoLoader initialized: " + i2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    public static void f() {
        if (e != null) {
            return;
        }
        c.writeLock().lock();
        try {
            if (e == null) {
                e = new ks6[0];
            }
        } finally {
            c.writeLock().unlock();
        }
    }

    public static boolean g(Context context) {
        Exception e2;
        String packageName;
        if (o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            packageName = context.getPackageName();
            try {
                bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            } catch (Exception e3) {
                e2 = e3;
                Log.w("SoLoader", "Unexpected issue with package manager (" + packageName + ")", e2);
            }
        } catch (Exception e4) {
            e2 = e4;
            packageName = null;
        }
        return bundle == null || bundle.getBoolean("com.facebook.soloader.enabled", true);
    }

    public static synchronized void h(Context context, int i2) {
        try {
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                } else {
                    context = applicationContext;
                }
                d = context;
                g = new oa1(context, (i2 & 2048) != 0 ? 1 : 0);
            }
            if (b != null) {
                return;
            }
            b = new pr2(new bj4(7));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void i(Context context, int i2) {
        int i3;
        int i4;
        ReentrantReadWriteLock.WriteLock writeLock;
        if (e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (e != null) {
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                m = i2;
                ArrayList arrayList = new ArrayList();
                boolean z = (i2 & 512) != 0;
                boolean z2 = (i2 & 1024) != 0;
                if (z) {
                    x57 x57Var = new x57();
                    hm5.I("adding systemLoadWrapper source: " + x57Var);
                    arrayList.add(0, x57Var);
                } else if (z2) {
                    a(arrayList);
                    di1 di1Var = new di1();
                    di1Var.a = null;
                    di1Var.b = null;
                    arrayList.add(0, di1Var);
                } else {
                    a(arrayList);
                    if (context != null) {
                        if ((i2 & 1) != 0) {
                            int i5 = n;
                            if (i5 != 1) {
                                if (i5 != 2 && i5 != 3) {
                                    throw new RuntimeException("Unsupported app type, we should not reach here");
                                }
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            tj tjVar = new tj(d, i4);
                            hm5.I("Adding application source: ".concat(tjVar.toString()));
                            arrayList.add(0, tjVar);
                            hm5.I("Adding exo package source: lib-main");
                            arrayList.add(0, new gy1(context, "lib-main", true));
                        } else {
                            if (n == 2 || (context.getApplicationInfo().flags & 268435456) == 0) {
                                com.facebook.soloader.a aVar = new com.facebook.soloader.a(context);
                                hm5.I("validating/adding directApk source: ".concat(aVar.toString()));
                                if (!aVar.c.isEmpty()) {
                                    arrayList.add(0, aVar);
                                }
                            }
                            int i6 = n;
                            if (i6 != 1) {
                                if (i6 != 2 && i6 != 3) {
                                    throw new RuntimeException("Unsupported app type, we should not reach here");
                                }
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            tj tjVar2 = new tj(d, i3);
                            hm5.I("Adding application source: ".concat(tjVar2.toString()));
                            arrayList.add(0, tjVar2);
                            boolean z3 = (i2 & 4096) != 0;
                            if ((m & 8) == 0) {
                                arrayList.add(0, new hw(context, "lib-main", !z3));
                            }
                        }
                    }
                }
                ks6[] ks6VarArr = (ks6[]) arrayList.toArray(new ks6[arrayList.size()]);
                reentrantReadWriteLock.writeLock().lock();
                try {
                    int i7 = m;
                    int i8 = (i7 & 2) == 0 ? 0 : 1;
                    if ((i7 & 256) != 0) {
                        i8 |= 4;
                    }
                    if ((i7 & 128) == 0) {
                        i8 |= 8;
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                    int length = ks6VarArr.length;
                    while (true) {
                        int i9 = length - 1;
                        if (length <= 0) {
                            break;
                        }
                        String str = "Preparing SO source: " + ks6VarArr[i9];
                        if (hm5.a0(4, "SoLoader")) {
                            Log.i("SoLoader", str);
                        }
                        boolean z4 = a;
                        if (z4) {
                            Api18TraceUtils.a("SoLoader", "_", ks6VarArr[i9].getClass().getSimpleName());
                        }
                        ks6VarArr[i9].d(i8);
                        if (z4) {
                            Trace.endSection();
                        }
                        length = i9;
                    }
                    e = ks6VarArr;
                    f.getAndIncrement();
                    String str2 = "init finish: " + e.length + " SO sources prepared";
                    if (hm5.a0(4, "SoLoader")) {
                        Log.i("SoLoader", str2);
                    }
                    writeLock = c.writeLock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            writeLock.unlock();
        } catch (Throwable th2) {
            c.writeLock().unlock();
            throw th2;
        }
    }

    public static void init(Context context, int i2) {
        e(context, i2);
    }

    public static boolean j() {
        if (e != null) {
            return true;
        }
        c.readLock().lock();
        try {
            return e != null;
        } finally {
            c.readLock().unlock();
        }
    }

    public static void k(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = kv4.a;
        iv4[] iv4VarArr = (iv4[]) atomicReference.get();
        if (iv4VarArr != null && iv4VarArr.length > 0) {
            iv4 iv4Var = iv4VarArr[0];
            throw null;
        }
        try {
            o(str, null, null, i2 | 1, threadPolicy);
            iv4[] iv4VarArr2 = (iv4[]) atomicReference.get();
            if (iv4VarArr2 == null || iv4VarArr2.length <= 0) {
                return;
            }
            iv4 iv4Var2 = iv4VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                iv4[] iv4VarArr3 = (iv4[]) kv4.a.get();
                if (iv4VarArr3 == null || iv4VarArr3.length <= 0) {
                    throw th2;
                }
                iv4 iv4Var3 = iv4VarArr3[0];
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00ce */
    /* JADX WARN: Code duplicated, block: B:97:0x012b */
    public static boolean l(int i2, String str) {
        Boolean boolValueOf;
        String str2;
        if (e == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = c;
            reentrantReadWriteLock.readLock().lock();
            try {
                if (e == null) {
                    if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                        synchronized (SoLoader.class) {
                            try {
                                boolean zContains = h.contains(str);
                                boolean z = !zContains;
                                if (!zContains) {
                                    System.loadLibrary(str);
                                }
                                boolValueOf = Boolean.valueOf(z);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                    } else if (!j()) {
                        throw new IllegalStateException("SoLoader.init() not yet called");
                    }
                }
                reentrantReadWriteLock.readLock().unlock();
                boolValueOf = null;
            } catch (Throwable th2) {
                c.readLock().unlock();
                throw th2;
            }
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        if (!l) {
            return ak4.t(str);
        }
        if (n != 2) {
        }
        if (o != null) {
            switch (str) {
                case "mapbufferjni":
                case "rninstance":
                case "reactnativejni":
                case "reactnativeblob":
                case "react_featureflagsjni":
                case "reactnativejni_common":
                case "react_tracingjni":
                case "react_newarchdefaults":
                case "turbomodulejsijni":
                case "yoga":
                    str2 = "reactnative";
                    break;
                case "hermesinstancejni":
                case "jsijniprofiler":
                case "hermes_executor":
                    str2 = "hermestooling";
                    break;
                case "react_devsupportjni":
                case "uimanagerjni":
                case "jsinspector":
                case "fabricjni":
                    str2 = "reactnative";
                    break;
                default:
                    str2 = str;
                    break;
            }
        } else {
            str2 = null;
        }
        String str3 = str2 != null ? str2 : str;
        AtomicReference atomicReference = kv4.a;
        iv4[] iv4VarArr = (iv4[]) atomicReference.get();
        if (iv4VarArr != null && iv4VarArr.length > 0) {
            iv4 iv4Var = iv4VarArr[0];
            throw null;
        }
        try {
            boolean zN = n(System.mapLibraryName(str3), str, str2, i2);
            iv4[] iv4VarArr2 = (iv4[]) atomicReference.get();
            if (iv4VarArr2 == null || iv4VarArr2.length <= 0) {
                return zN;
            }
            iv4 iv4Var2 = iv4VarArr2[0];
            throw null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                iv4[] iv4VarArr3 = (iv4[]) kv4.a.get();
                if (iv4VarArr3 == null || iv4VarArr3.length <= 0) {
                    throw th4;
                }
                iv4 iv4Var3 = iv4VarArr3[0];
                throw null;
            }
        }
    }

    public static boolean m(String str) {
        return l ? l(0, str) : ak4.t(str);
    }

    public static boolean n(String str, String str2, String str3, int i2) {
        sw swVarD = null;
        while (true) {
            try {
                return o(str, str2, str3, i2, null);
            } catch (UnsatisfiedLinkError e2) {
                StringBuilder sbN = bv0.n("Running a recovery step for ", str, " due to ");
                sbN.append(e2.toString());
                Log.w("SoLoader", sbN.toString());
                ReentrantReadWriteLock reentrantReadWriteLock = c;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    try {
                        if (swVarD == null && (swVarD = d()) == null) {
                            Log.w("SoLoader", "No recovery strategy");
                            throw e2;
                        }
                        if (!q(e2, swVarD)) {
                            reentrantReadWriteLock.writeLock().unlock();
                            Log.w("SoLoader", "Failed to recover");
                            throw e2;
                        }
                        f.getAndIncrement();
                        reentrantReadWriteLock.writeLock().unlock();
                    } catch (Throwable th) {
                        reentrantReadWriteLock.writeLock().unlock();
                        throw th;
                    }
                } catch (oo4 e3) {
                    Log.e("SoLoader", "Base APK not found during recovery", e3);
                    throw e3;
                } catch (Exception e4) {
                    Log.e("SoLoader", "Got an exception during recovery, will throw the initial error instead", e4);
                    throw e2;
                }
            }
        }
    }

    public static boolean o(String str, String str2, String str3, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        Object obj;
        Object obj2;
        if (TextUtils.isEmpty(str2) || !j.contains(str2)) {
            Set set = h;
            if (!set.contains(str) || str3 != null) {
                synchronized (SoLoader.class) {
                    try {
                        if (!set.contains(str)) {
                            z = false;
                        } else {
                            if (str3 == null) {
                                return false;
                            }
                            z = true;
                        }
                        HashMap map = i;
                        if (map.containsKey(str)) {
                            obj = map.get(str);
                        } else {
                            Object obj3 = new Object();
                            map.put(str, obj3);
                            obj = obj3;
                        }
                        HashMap map2 = k;
                        if (map2.containsKey(str2)) {
                            obj2 = map2.get(str2);
                        } else {
                            Object obj4 = new Object();
                            map2.put(str2, obj4);
                            obj2 = obj4;
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = c;
                        reentrantReadWriteLock.readLock().lock();
                        try {
                            synchronized (obj) {
                                if (!z) {
                                    if (set.contains(str)) {
                                        if (str3 == null) {
                                            reentrantReadWriteLock.readLock().unlock();
                                            return false;
                                        }
                                        z = true;
                                    }
                                    if (!z) {
                                        try {
                                            hm5.I("About to load: " + str);
                                            b(str, str2, i2, threadPolicy);
                                            hm5.I("Loaded: " + str);
                                            set.add(str);
                                        } catch (UnsatisfiedLinkError e2) {
                                            String message = e2.getMessage();
                                            if (message == null || !message.contains("unexpected e_machine:")) {
                                                throw e2;
                                            }
                                            a aVar = new a("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil$MarshmallowSysdeps.getSupportedAbis()) + " error: " + message.substring(message.lastIndexOf("unexpected e_machine:")));
                                            aVar.initCause(e2);
                                            throw aVar;
                                        }
                                    }
                                }
                                synchronized (obj2) {
                                    try {
                                        if ((i2 & 16) == 0 && str3 != null && (TextUtils.isEmpty(str2) || !j.contains(str2))) {
                                            boolean z2 = a;
                                            if (z2 && o == null) {
                                                Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                            }
                                            try {
                                                try {
                                                    hm5.I("About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                                    OpenSourceMergedSoMapping openSourceMergedSoMapping = o;
                                                    if (openSourceMergedSoMapping == null) {
                                                        q23.x(str2);
                                                        throw null;
                                                    }
                                                    openSourceMergedSoMapping.a(str2);
                                                    j.add(str2);
                                                    if (z2 && o == null) {
                                                        Trace.endSection();
                                                    }
                                                } catch (UnsatisfiedLinkError e3) {
                                                    throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e3);
                                                }
                                            } catch (Throwable th) {
                                                if (!a || o != null) {
                                                    throw th;
                                                }
                                                Trace.endSection();
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                return !z;
                            }
                        } catch (Throwable th3) {
                            c.readLock().unlock();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public static boolean p(ks6 ks6Var, String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = kv4.a;
        iv4[] iv4VarArr = (iv4[]) atomicReference.get();
        if (iv4VarArr != null && iv4VarArr.length > 0) {
            iv4 iv4Var = iv4VarArr[0];
            throw null;
        }
        try {
            boolean z = ks6Var.c(str, i2, threadPolicy) != 0;
            iv4[] iv4VarArr2 = (iv4[]) atomicReference.get();
            if (iv4VarArr2 == null || iv4VarArr2.length <= 0) {
                return z;
            }
            iv4 iv4Var2 = iv4VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                iv4[] iv4VarArr3 = (iv4[]) kv4.a.get();
                if (iv4VarArr3 == null || iv4VarArr3.length <= 0) {
                    throw th2;
                }
                iv4 iv4Var3 = iv4VarArr3[0];
                throw null;
            }
        }
    }

    public static boolean q(UnsatisfiedLinkError unsatisfiedLinkError, jw5 jw5Var) {
        AtomicReference atomicReference = kv4.a;
        iv4[] iv4VarArr = (iv4[]) atomicReference.get();
        if (iv4VarArr != null && iv4VarArr.length > 0) {
            iv4 iv4Var = iv4VarArr[0];
            throw null;
        }
        try {
            boolean zJ = jw5Var.j(unsatisfiedLinkError, e);
            iv4[] iv4VarArr2 = (iv4[]) atomicReference.get();
            if (iv4VarArr2 == null || iv4VarArr2.length <= 0) {
                return zJ;
            }
            iv4 iv4Var2 = iv4VarArr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                iv4[] iv4VarArr3 = (iv4[]) kv4.a.get();
                if (iv4VarArr3 == null || iv4VarArr3.length <= 0) {
                    throw th2;
                }
                iv4 iv4Var3 = iv4VarArr3[0];
                throw null;
            }
        }
    }
}
