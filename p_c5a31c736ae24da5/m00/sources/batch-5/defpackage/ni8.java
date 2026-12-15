package defpackage;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ni8 implements nj8 {
    public static volatile ni8 b0;
    public final qb8 A;
    public final ph8 B;
    public final yg8 C;
    public final ii8 D;
    public final wn8 E;
    public final qp8 F;
    public final qg8 G;
    public final s9 H;
    public final wl8 I;
    public final fl8 J;
    public final fe8 K;
    public final kl8 L;
    public final String M;
    public og8 N;
    public bn8 O;
    public qc8 P;
    public jg8 Q;
    public ll8 R;
    public Boolean T;
    public long U;
    public volatile Boolean V;
    public volatile boolean W;
    public int X;
    public int Y;
    public final long a0;
    public final Context x;
    public final boolean y;
    public final xe4 z;
    public boolean S = false;
    public final AtomicInteger Z = new AtomicInteger(0);

    public ni8(wb wbVar) {
        Context context;
        Context context2 = (Context) wbVar.c;
        xe4 xe4Var = new xe4(12);
        this.z = xe4Var;
        lq7.e = xe4Var;
        this.x = context2;
        this.y = wbVar.b;
        this.V = (Boolean) wbVar.d;
        this.M = (String) wbVar.g;
        this.W = true;
        if (nk8.h == null && context2 != null) {
            Object obj = nk8.g;
            synchronized (obj) {
                try {
                    if (nk8.h == null) {
                        synchronized (obj) {
                            try {
                                wj8 wj8Var = nk8.h;
                                final Context applicationContext = context2.getApplicationContext();
                                if (applicationContext == null) {
                                    applicationContext = context2;
                                }
                                if (wj8Var == null || wj8Var.a != applicationContext) {
                                    if (wj8Var != null) {
                                        yj8.c();
                                        rk8.a();
                                        synchronized (dk8.class) {
                                            try {
                                                dk8 dk8Var = dk8.B;
                                                if (dk8Var != null && (context = (Context) dk8Var.z) != null && ((ck8) dk8Var.A) != null && dk8Var.y) {
                                                    context.getContentResolver().unregisterContentObserver((ck8) dk8.B.A);
                                                }
                                                dk8.B = null;
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    nk8.h = new wj8(applicationContext, ua1.u(new j37() { // from class: qk8
                                        /* JADX WARN: Code duplicated, block: B:20:0x003c */
                                        public final Object get() {
                                            ey4 ra5Var;
                                            ey4 ra5Var2;
                                            char c;
                                            Object obj2 = nk8.g;
                                            Context contextCreateDeviceProtectedStorageContext = applicationContext;
                                            ey4 ey4Var = ek8.x;
                                            if (ey4Var != null) {
                                                return ey4Var;
                                            }
                                            synchronized (ek8.class) {
                                                try {
                                                    ra5Var = ek8.x;
                                                    if (ra5Var == null) {
                                                        String str = Build.TYPE;
                                                        String str2 = Build.TAGS;
                                                        ok okVar = lk8.a;
                                                        if (!str.equals("eng") && !str.equals("userdebug")) {
                                                            ra5Var = a1.x;
                                                        } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                                                            if (!contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                                                contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                                                            }
                                                            Context context3 = contextCreateDeviceProtectedStorageContext;
                                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                                            try {
                                                                StrictMode.allowThreadDiskWrites();
                                                                char c2 = 0;
                                                                try {
                                                                    File file = new File(context3.getDir("phenotype_hermetic", 0), "overrides.txt");
                                                                    ra5Var2 = file.exists() ? new ra5(file) : a1.x;
                                                                } catch (RuntimeException e) {
                                                                    Log.e("HermeticFileOverrides", "no data dir", e);
                                                                    ra5Var2 = a1.x;
                                                                }
                                                                if (ra5Var2.b()) {
                                                                    File file2 = (File) ra5Var2.a();
                                                                    try {
                                                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                                                        try {
                                                                            np6 np6Var = new np6(0);
                                                                            HashMap map = new HashMap();
                                                                            while (true) {
                                                                                String line = bufferedReader.readLine();
                                                                                if (line == null) {
                                                                                    break;
                                                                                }
                                                                                String[] strArrSplit = line.split(" ", 3);
                                                                                if (strArrSplit.length != 3) {
                                                                                    StringBuilder sb = new StringBuilder(line.length() + 9);
                                                                                    sb.append("Invalid: ");
                                                                                    sb.append(line);
                                                                                    Log.e("HermeticFileOverrides", sb.toString());
                                                                                } else {
                                                                                    String str3 = new String(strArrSplit[c2]);
                                                                                    String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                                                    String strDecode2 = (String) map.get(strArrSplit[2]);
                                                                                    if (strDecode2 == null) {
                                                                                        String str4 = new String(strArrSplit[2]);
                                                                                        strDecode2 = Uri.decode(str4);
                                                                                        if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                                                            map.put(str4, strDecode2);
                                                                                        }
                                                                                    }
                                                                                    np6 np6Var2 = (np6) np6Var.get(str3);
                                                                                    if (np6Var2 == null) {
                                                                                        c = 0;
                                                                                        np6Var2 = new np6(0);
                                                                                        np6Var.put(str3, np6Var2);
                                                                                    } else {
                                                                                        c = 0;
                                                                                    }
                                                                                    np6Var2.put(strDecode, strDecode2);
                                                                                    c2 = c;
                                                                                }
                                                                            }
                                                                            String string = file2.toString();
                                                                            String packageName = context3.getPackageName();
                                                                            StringBuilder sb2 = new StringBuilder(string.length() + 28 + String.valueOf(packageName).length());
                                                                            sb2.append("Parsed ");
                                                                            sb2.append(string);
                                                                            sb2.append(" for Android package ");
                                                                            sb2.append(packageName);
                                                                            Log.w("HermeticFileOverrides", sb2.toString());
                                                                            ak8 ak8Var = new ak8(np6Var);
                                                                            bufferedReader.close();
                                                                            ra5Var = new ra5(ak8Var);
                                                                        } catch (Throwable th2) {
                                                                            try {
                                                                                bufferedReader.close();
                                                                                throw th2;
                                                                            } catch (Throwable th3) {
                                                                                th2.addSuppressed(th3);
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                    } catch (IOException e2) {
                                                                        throw new RuntimeException(e2);
                                                                    }
                                                                } else {
                                                                    ra5Var = a1.x;
                                                                }
                                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                                            } catch (Throwable th4) {
                                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                                                throw th4;
                                                            }
                                                        } else {
                                                            ra5Var = a1.x;
                                                        }
                                                        ek8.x = ra5Var;
                                                    }
                                                } catch (Throwable th5) {
                                                    throw th5;
                                                }
                                            }
                                            return ra5Var;
                                        }
                                    }));
                                    nk8.i.incrementAndGet();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.H = s9.B;
        Long l = (Long) wbVar.f;
        this.a0 = l != null ? l.longValue() : System.currentTimeMillis();
        qb8 qb8Var = new qb8(this);
        qb8Var.B = ck4.y;
        this.A = qb8Var;
        ph8 ph8Var = new ph8(this);
        ph8Var.j1();
        this.B = ph8Var;
        yg8 yg8Var = new yg8(this);
        yg8Var.j1();
        this.C = yg8Var;
        qp8 qp8Var = new qp8(this);
        qp8Var.j1();
        this.F = qp8Var;
        hq6 hq6Var = new hq6();
        hq6Var.x = this;
        this.G = new qg8(hq6Var);
        this.K = new fe8(this);
        wl8 wl8Var = new wl8(this);
        wl8Var.i1();
        this.I = wl8Var;
        fl8 fl8Var = new fl8(this);
        fl8Var.i1();
        this.J = fl8Var;
        wn8 wn8Var = new wn8(this);
        wn8Var.i1();
        this.E = wn8Var;
        kl8 kl8Var = new kl8(this);
        kl8Var.j1();
        this.L = kl8Var;
        ii8 ii8Var = new ii8(this);
        ii8Var.j1();
        this.D = ii8Var;
        le8 le8Var = (le8) wbVar.e;
        boolean z = le8Var == null || le8Var.y == 0;
        if (context2.getApplicationContext() instanceof Application) {
            f(fl8Var);
            if (((ni8) ((ko8) fl8Var).y).x.getApplicationContext() instanceof Application) {
                Application application = (Application) ((ni8) ((ko8) fl8Var).y).x.getApplicationContext();
                if (fl8Var.A == null) {
                    fl8Var.A = new o22(2, fl8Var);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(fl8Var.A);
                    application.registerActivityLifecycleCallbacks(fl8Var.A);
                    yg8 yg8Var2 = ((ni8) ((ko8) fl8Var).y).C;
                    g(yg8Var2);
                    yg8Var2.L.b("Registered activity lifecycle callback");
                }
            }
        } else {
            g(yg8Var);
            yg8Var.G.b("Application context is not an Application");
        }
        ii8Var.p1(new e98(this, 7, wbVar));
    }

    public static final void d(gf8 gf8Var) {
        if (gf8Var != null) {
            return;
        }
        a66.m("Component not created");
    }

    public static final void e(ko8 ko8Var) {
        if (ko8Var != null) {
            return;
        }
        a66.m("Component not created");
    }

    public static final void f(ag8 ag8Var) {
        if (ag8Var == null) {
            a66.m("Component not created");
        } else {
            if (ag8Var.z) {
                return;
            }
            a66.m("Component not initialized: ".concat(String.valueOf(ag8Var.getClass())));
        }
    }

    public static final void g(lj8 lj8Var) {
        if (lj8Var == null) {
            a66.m("Component not created");
        } else {
            if (lj8Var.z) {
                return;
            }
            a66.m("Component not initialized: ".concat(String.valueOf(lj8Var.getClass())));
        }
    }

    public static ni8 m(Context context, le8 le8Var, Long l) {
        Bundle bundle;
        if (le8Var != null) {
            Bundle bundle2 = le8Var.A;
            le8Var = new le8(le8Var.x, le8Var.y, le8Var.z, bundle2, null);
        }
        lq7.l(context);
        lq7.l(context.getApplicationContext());
        if (b0 == null) {
            synchronized (ni8.class) {
                try {
                    if (b0 == null) {
                        b0 = new ni8(new wb(context, le8Var, l));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (le8Var != null && (bundle = le8Var.A) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            lq7.l(b0);
            b0.V = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        lq7.l(b0);
        return b0;
    }

    public final xe4 L() {
        return this.z;
    }

    public final boolean a() {
        return b() == 0;
    }

    public final int b() {
        ii8 ii8Var = this.D;
        g(ii8Var);
        ii8Var.f1();
        qb8 qb8Var = this.A;
        if (qb8Var.t1()) {
            return 1;
        }
        g(ii8Var);
        ii8Var.f1();
        if (!this.W) {
            return 8;
        }
        ph8 ph8Var = this.B;
        e(ph8Var);
        ph8Var.f1();
        Boolean boolValueOf = ph8Var.k1().contains("measurement_enabled") ? Boolean.valueOf(ph8Var.k1().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        xe4 xe4Var = ((ni8) ((ko8) qb8Var).y).z;
        Boolean boolS1 = qb8Var.s1("firebase_analytics_collection_enabled");
        if (boolS1 != null) {
            return boolS1.booleanValue() ? 0 : 4;
        }
        return (this.V == null || this.V.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035 */
    /* JADX WARN: Code duplicated, block: B:24:0x0074 */
    /* JADX WARN: Code duplicated, block: B:27:0x007d */
    public final boolean c() {
        qp8 qp8Var;
        Context context;
        boolean z = false;
        if (!this.S) {
            a66.m("AppMeasurement is not initialized");
            return false;
        }
        ii8 ii8Var = this.D;
        g(ii8Var);
        ii8Var.f1();
        Boolean bool = this.T;
        s9 s9Var = this.H;
        if (bool == null || this.U == 0) {
            s9Var.getClass();
            this.U = SystemClock.elapsedRealtime();
            qp8Var = this.F;
            e(qp8Var);
            if (qp8Var.D1("android.permission.INTERNET") && qp8Var.D1("android.permission.ACCESS_NETWORK_STATE")) {
                context = this.x;
                if (m68.a(context).d() || this.A.j1() || (qp8.W1(context) && qp8.z1(context))) {
                    z = true;
                }
            }
            this.T = Boolean.valueOf(z);
            if (z) {
                this.T = Boolean.valueOf(qp8Var.k1(l().n1()));
            }
        } else if (!bool.booleanValue()) {
            s9Var.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.U) > 1000) {
                s9Var.getClass();
                this.U = SystemClock.elapsedRealtime();
                qp8Var = this.F;
                e(qp8Var);
                if (qp8Var.D1("android.permission.INTERNET")) {
                    context = this.x;
                    if (m68.a(context).d()) {
                        z = true;
                    } else {
                        z = true;
                    }
                }
                this.T = Boolean.valueOf(z);
                if (z) {
                    this.T = Boolean.valueOf(qp8Var.k1(l().n1()));
                }
            }
        }
        return this.T.booleanValue();
    }

    public final Context d0() {
        return this.x;
    }

    public final qg8 h() {
        return this.G;
    }

    public final s9 h0() {
        return this.H;
    }

    public final og8 i() {
        f(this.N);
        return this.N;
    }

    public final bn8 j() {
        f(this.O);
        return this.O;
    }

    public final qc8 k() {
        g(this.P);
        return this.P;
    }

    public final jg8 l() {
        f(this.Q);
        return this.Q;
    }

    public final yg8 q() {
        yg8 yg8Var = this.C;
        g(yg8Var);
        return yg8Var;
    }

    public final ii8 z() {
        ii8 ii8Var = this.D;
        g(ii8Var);
        return ii8Var;
    }
}
