package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l92 {
    public static final Object k = new Object();
    public static final ok l = new ok(0);
    public final Context a;
    public final String b;
    public final y92 c;
    public final bo0 d;
    public final ro3 g;
    public final wg5 h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public l92(y92 y92Var, Context context, String str) {
        ?? arrayList;
        this.a = context;
        lq7.i(str);
        this.b = str;
        this.c = y92Var;
        nu nuVar = FirebaseInitProvider.x;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new xn0(0, (String) it.next()));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        ok7 ok7Var = ok7.x;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        arrayList3.add(new xn0(1, new FirebaseCommonRegistrar()));
        arrayList3.add(new xn0(1, new ExecutorsRegistrar()));
        arrayList4.add(kn0.c(context, Context.class, new Class[0]));
        arrayList4.add(kn0.c(this, l92.class, new Class[0]));
        arrayList4.add(kn0.c(y92Var, y92.class, new Class[0]));
        to4 to4Var = new to4(17);
        if (xq7.C(context) && FirebaseInitProvider.y.get()) {
            arrayList4.add(kn0.c(nuVar, nu.class, new Class[0]));
        }
        bo0 bo0Var = new bo0(arrayList3, arrayList4, to4Var);
        this.d = bo0Var;
        Trace.endSection();
        this.g = new ro3(new ao0(this, 2, context));
        this.h = bo0Var.e(x81.class);
        i92 i92Var = new i92(this);
        a();
        if (this.e.get()) {
            tv.B.x.get();
        }
        this.i.add(i92Var);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (k) {
            try {
                for (l92 l92Var : (mk) l.values()) {
                    l92Var.a();
                    arrayList.add(l92Var.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static l92 d() {
        l92 l92Var;
        synchronized (k) {
            try {
                l92Var = (l92) l.get("[DEFAULT]");
                if (l92Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + vj8.m() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((x81) l92Var.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return l92Var;
    }

    public static l92 e(String str) {
        l92 l92Var;
        String str2;
        synchronized (k) {
            try {
                l92Var = (l92) l.get(str.trim());
                if (l92Var == null) {
                    ArrayList arrayListC = c();
                    if (arrayListC.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListC);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((x81) l92Var.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return l92Var;
    }

    public static l92 h(y92 y92Var, Context context, String str) {
        l92 l92Var;
        AtomicReference atomicReference = j92.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = j92.a;
            if (atomicReference2.get() == null) {
                j92 j92Var = new j92();
                do {
                    if (atomicReference2.compareAndSet(null, j92Var)) {
                        tv.a(application);
                        tv tvVar = tv.B;
                        tvVar.getClass();
                        synchronized (tvVar) {
                            tvVar.z.add(j92Var);
                        }
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            ok okVar = l;
            lq7.o("FirebaseApp name " + strTrim + " already exists!", !okVar.containsKey(strTrim));
            lq7.m(context, "Application context cannot be null.");
            l92Var = new l92(y92Var, context, strTrim);
            okVar.put(strTrim, l92Var);
        }
        l92Var.g();
        return l92Var;
    }

    public static l92 i(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return d();
                }
                y92 y92VarA = y92.a(context);
                if (y92VarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return h(y92VarA, context, "[DEFAULT]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        lq7.o("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l92)) {
            return false;
        }
        l92 l92Var = (l92) obj;
        l92Var.a();
        return this.b.equals(l92Var.b);
    }

    public final String f() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void g() {
        HashMap map;
        if (!xq7.C(this.a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.a;
            AtomicReference atomicReference = k92.b;
            if (atomicReference.get() == null) {
                k92 k92Var = new k92(context);
                while (!atomicReference.compareAndSet(null, k92Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(k92Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.b);
        Log.i("FirebaseApp", sb2.toString());
        bo0 bo0Var = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        AtomicReference atomicReference2 = (AtomicReference) bo0Var.C;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                ((x81) this.h.get()).b();
            }
        }
        synchronized (bo0Var) {
            map = new HashMap((HashMap) bo0Var.x);
        }
        bo0Var.s(map, zEquals);
        ((x81) this.h.get()).b();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final boolean j() {
        boolean z;
        a();
        e21 e21Var = (e21) this.g.get();
        synchronized (e21Var) {
            z = e21Var.d;
        }
        return z;
    }

    public final void k(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            l92 l92Var = ((i92) it.next()).a;
            if (!z) {
                ((x81) l92Var.h.get()).b();
            }
        }
    }

    public final void l(Boolean bool) {
        a();
        e21 e21Var = (e21) this.g.get();
        synchronized (e21Var) {
            try {
                if (bool == null) {
                    e21Var.b.edit().remove("firebase_data_collection_default_enabled").apply();
                    e21Var.b(e21Var.a());
                } else {
                    boolean zEquals = Boolean.TRUE.equals(bool);
                    e21Var.b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                    e21Var.b(zEquals);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        be1 be1Var = new be1(25, this);
        be1Var.d(this.b, "name");
        be1Var.d(this.c, "options");
        return be1Var.toString();
    }
}
