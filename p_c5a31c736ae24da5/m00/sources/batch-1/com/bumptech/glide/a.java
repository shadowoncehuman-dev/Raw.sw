package com.bumptech.glide;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.bumptech.glide.module.AppGlideModule;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import defpackage.a36;
import defpackage.ab4;
import defpackage.ao2;
import defpackage.b7;
import defpackage.bo2;
import defpackage.c71;
import defpackage.c82;
import defpackage.cj2;
import defpackage.xq7;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements ComponentCallbacks2 {
    public static volatile a F;
    public static volatile boolean G;
    public final wn2 A;
    public final c71 B;
    public final a36 C;
    public final lp1 D;
    public final ArrayList E = new ArrayList();
    public final hs1 x;
    public final x10 y;
    public final h04 z;

    public a(Context context, hs1 hs1Var, h04 h04Var, x10 x10Var, c71 c71Var, a36 a36Var, lp1 lp1Var, int i, uo4 uo4Var, ok okVar, List list, List list2, AppGlideModule appGlideModule, jm4 jm4Var) {
        this.x = hs1Var;
        this.y = x10Var;
        this.B = c71Var;
        this.z = h04Var;
        this.C = a36Var;
        this.D = lp1Var;
        this.A = new wn2(context, c71Var, new cj2(this, list2, appGlideModule, 10), uo4Var, okVar, list, hs1Var, jm4Var, i);
    }

    public static a a(Context context) {
        if (F == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e) {
                c82.m("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
                return null;
            } catch (InstantiationException e2) {
                c82.m("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
                return null;
            } catch (NoSuchMethodException e3) {
                c82.m("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
                return null;
            } catch (InvocationTargetException e4) {
                c82.m("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
                return null;
            }
            synchronized (a.class) {
                if (F == null) {
                    if (G) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    G = true;
                    try {
                        b(context, generatedAppGlideModule);
                        G = false;
                    } catch (Throwable th) {
                        G = false;
                        throw th;
                    }
                }
            }
        }
        return F;
    }

    public static void b(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        List list;
        vn2 vn2Var = new vn2();
        Context applicationContext = context.getApplicationContext();
        List list2 = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || !(generatedAppGlideModule instanceof GeneratedAppGlideModuleImpl)) {
            if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Loading Glide modules");
            }
            ArrayList arrayList = new ArrayList();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    if (Log.isLoggable("ManifestParser", 2)) {
                        Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                    }
                    for (String str : applicationInfo.metaData.keySet()) {
                        if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                            arrayList.add(eo7.x(str));
                            if (Log.isLoggable("ManifestParser", 3)) {
                                Log.d("ManifestParser", "Loaded Glide module: " + str);
                            }
                        }
                    }
                    if (Log.isLoggable("ManifestParser", 3)) {
                        Log.d("ManifestParser", "Finished loading Glide modules");
                    }
                } else if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Got null app info metadata");
                }
            } catch (PackageManager.NameNotFoundException e) {
                if (Log.isLoggable("ManifestParser", 6)) {
                    Log.e("ManifestParser", "Failed to parse glide modules", e);
                }
            }
            list = arrayList;
        } else {
            list = list2;
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
                if (hashSet.contains(okHttpGlideModule.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + okHttpGlideModule);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + ((OkHttpGlideModule) it2.next()).getClass());
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((OkHttpGlideModule) it3.next()).getClass();
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.d0(applicationContext, vn2Var);
        }
        if (vn2Var.g == null) {
            b7 b7Var = new b7(1);
            if (ao2.y == 0) {
                ao2.y = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i = ao2.y;
            if (TextUtils.isEmpty("source")) {
                p70.s("Name must be non-null and non-empty, but given: source");
                return;
            }
            vn2Var.g = new ao2(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new zn2(b7Var, "source", false)));
        }
        if (vn2Var.h == null) {
            b7 b7Var2 = new b7(1);
            if (TextUtils.isEmpty("disk-cache")) {
                p70.s("Name must be non-null and non-empty, but given: disk-cache");
                return;
            }
            vn2Var.h = new ao2(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new zn2(b7Var2, "disk-cache", true)));
        }
        if (vn2Var.n == null) {
            if (ao2.y == 0) {
                ao2.y = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i2 = ao2.y >= 4 ? 2 : 1;
            b7 b7Var3 = new b7(1);
            if (TextUtils.isEmpty("animation")) {
                p70.s("Name must be non-null and non-empty, but given: animation");
                return;
            }
            vn2Var.n = new ao2(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new zn2(b7Var3, "animation", true)));
        }
        if (vn2Var.j == null) {
            ab4 ab4Var = new ab4(applicationContext);
            a5 a5Var = new a5();
            Context context2 = ab4Var.a;
            float f = ab4Var.d;
            ActivityManager activityManager = ab4Var.b;
            int i3 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
            a5Var.c = i3;
            int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
            DisplayMetrics displayMetrics = (DisplayMetrics) ab4Var.c.x;
            float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
            int iRound2 = Math.round(f2 * f);
            int iRound3 = Math.round(f2 * 2.0f);
            int i4 = iRound - i3;
            int i5 = iRound3 + iRound2;
            if (i5 <= i4) {
                a5Var.b = iRound3;
                a5Var.a = iRound2;
            } else {
                float f3 = i4 / (f + 2.0f);
                a5Var.b = Math.round(f3 * 2.0f);
                a5Var.a = Math.round(f3 * f);
            }
            if (Log.isLoggable("MemorySizeCalculator", 3)) {
                StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
                sb.append(Formatter.formatFileSize(context2, a5Var.b));
                sb.append(", pool size: ");
                sb.append(Formatter.formatFileSize(context2, a5Var.a));
                sb.append(", byte array size: ");
                sb.append(Formatter.formatFileSize(context2, i3));
                sb.append(", memory class limited? ");
                sb.append(i5 > iRound);
                sb.append(", max size: ");
                sb.append(Formatter.formatFileSize(context2, iRound));
                sb.append(", memoryClass: ");
                sb.append(activityManager.getMemoryClass());
                sb.append(", isLowMemoryDevice: ");
                sb.append(activityManager.isLowRamDevice());
                Log.d("MemorySizeCalculator", sb.toString());
            }
            vn2Var.j = a5Var;
        }
        if (vn2Var.k == null) {
            vn2Var.k = new lp1(20);
        }
        if (vn2Var.d == null) {
            int i6 = vn2Var.j.a;
            if (i6 > 0) {
                vn2Var.d = new e04(i6);
            } else {
                vn2Var.d = new lp1(15);
            }
        }
        if (vn2Var.e == null) {
            vn2Var.e = new c71(vn2Var.j.c);
        }
        if (vn2Var.f == null) {
            vn2Var.f = new h04(vn2Var.j.b);
        }
        if (vn2Var.i == null) {
            vn2Var.i = new k66(applicationContext);
        }
        if (vn2Var.c == null) {
            vn2Var.c = new hs1(vn2Var.f, vn2Var.i, vn2Var.h, vn2Var.g, new ao2(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10000L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new zn2(new b7(1), "source-unlimited", false))), vn2Var.n);
        }
        List list3 = vn2Var.o;
        if (list3 == null) {
            vn2Var.o = Collections.EMPTY_LIST;
        } else {
            vn2Var.o = Collections.unmodifiableList(list3);
        }
        bo2 bo2Var = vn2Var.b;
        bo2Var.getClass();
        a aVar = new a(applicationContext, vn2Var.c, vn2Var.f, vn2Var.d, vn2Var.e, new a36(), vn2Var.k, vn2Var.l, vn2Var.m, vn2Var.a, vn2Var.o, list, generatedAppGlideModule, new jm4(bo2Var));
        applicationContext.registerComponentCallbacks(aVar);
        F = aVar;
    }

    public static z26 c(Context context) {
        xq7.j(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).C.b(context);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        hl0.g();
        this.z.f(0L);
        this.y.k();
        c71 c71Var = this.B;
        synchronized (c71Var) {
            c71Var.d(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        long j;
        hl0.g();
        synchronized (this.E) {
            try {
                Iterator it = this.E.iterator();
                while (it.hasNext()) {
                    ((z26) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h04 h04Var = this.z;
        h04Var.getClass();
        if (i >= 40) {
            h04Var.f(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (h04Var) {
                j = h04Var.a;
            }
            h04Var.f(j / 2);
        }
        this.y.j(i);
        c71 c71Var = this.B;
        synchronized (c71Var) {
            try {
                if (i >= 40) {
                    synchronized (c71Var) {
                        c71Var.d(0);
                    }
                } else if (i >= 20 || i == 15) {
                    c71Var.d(c71Var.a / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
