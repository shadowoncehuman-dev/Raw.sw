package io.sentry.react;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.core.app.FrameMetricsAggregator;
import com.facebook.react.bridge.ReactApplicationContext;
import io.sentry.a5;
import io.sentry.android.core.e2;
import io.sentry.android.core.f1;
import io.sentry.android.core.internal.util.s;
import io.sentry.android.core.k2;
import io.sentry.android.core.o0;
import io.sentry.d7;
import io.sentry.f5;
import io.sentry.j5;
import io.sentry.l0;
import io.sentry.p4;
import io.sentry.p7;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h {
    public static final b q;
    public static final b r;
    public static final o0 s;
    public static final Charset t;
    public static long u;
    public final ReactApplicationContext a;
    public final PackageInfo b;
    public boolean f;
    public final p4 m;
    public k2 n;
    public final e2 p;
    public FrameMetricsAggregator c = null;
    public s d = null;
    public String e = null;
    public final AtomicReference g = new AtomicReference();
    public final AtomicBoolean h = new AtomicBoolean(false);
    public boolean i = false;
    public String j = null;
    public String k = null;
    public j5 l = null;
    public final long o = 5242880L;

    static {
        b bVar = new b();
        q = bVar;
        r = bVar;
        s = new o0(bVar);
        t = Charset.forName("UTF-8");
        u = -1L;
    }

    public h(ReactApplicationContext reactApplicationContext) {
        PackageInfo packageInfo = null;
        try {
            packageInfo = reactApplicationContext.getPackageManager().getPackageInfo(reactApplicationContext.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            r.t(r5.WARNING, "Error getting package info.", new Object[0]);
        }
        this.b = packageInfo;
        this.a = reactApplicationContext;
        this.m = new p4(20, this);
        this.p = new e2();
    }

    public static boolean b(byte[] bArr) {
        Throwable th;
        boolean zQ;
        b bVar = r;
        r6 r6VarL = r4.c().l();
        io.sentry.cache.d envelopeDiskCache = r6VarL.getEnvelopeDiskCache();
        String cacheDirPath = r6VarL.getCacheDirPath();
        if (r4.g() && cacheDirPath != null && !(envelopeDiskCache instanceof io.sentry.transport.i)) {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    io.sentry.internal.debugmeta.c cVarA = r6VarL.getEnvelopeReader().a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    if (cVarA != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((Iterable) cVarA.z).iterator();
                        while (it.hasNext()) {
                            arrayList.add((f5) it.next());
                        }
                        AtomicReference atomicReference = new AtomicReference();
                        r4.b(null, new f1(atomicReference, 1));
                        d7 d7Var = (d7) atomicReference.get();
                        if (d7Var != null) {
                            try {
                                arrayList.add(f5.e(r6VarL.getSerializer(), d7Var));
                            } catch (IOException e) {
                                bVar.m(r5.ERROR, "Failed to add the crashed session to the envelope", e);
                            }
                        }
                        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c((a5) cVarA.y, arrayList);
                        try {
                            zQ = envelopeDiskCache.q(cVar, io.sentry.util.c.f(new p7(r6VarL.getFlushTimeoutMillis(), r6VarL.getLogger())));
                            if (!zQ) {
                                try {
                                    envelopeDiskCache.u0(cVar);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bVar.m(r5.ERROR, "Failed to store the hard crash envelope on disk", th);
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            zQ = false;
                        }
                        if (d7Var != null) {
                            Charset charset = io.sentry.cache.c.F;
                            File file = new File(cacheDirPath, "session.json");
                            if (file.exists() && !file.delete()) {
                                bVar.t(r5.WARNING, "Failed to delete the current session file.", new Object[0]);
                            }
                        }
                        if (!zQ) {
                            bVar.t(r5.ERROR, "The hard crash envelope is not on disk; queueing it", new Object[0]);
                            r4.c().g(cVar, new l0());
                        }
                        return true;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                bVar.m(r5.ERROR, "Failed to read the hard crash envelope", th6);
            }
        }
        return false;
    }

    public final String a() {
        if (this.i) {
            return this.j;
        }
        this.i = true;
        ReactApplicationContext reactApplicationContext = this.a;
        b bVar = r;
        List listP = new io.sentry.internal.debugmeta.c(reactApplicationContext, bVar).p();
        if (listP == null) {
            return null;
        }
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            String property = ((Properties) it.next()).getProperty("io.sentry.ProguardUuids");
            this.j = property;
            if (property != null) {
                bVar.t(r5.INFO, "Proguard uuid found: " + this.j, new Object[0]);
                return this.j;
            }
        }
        bVar.t(r5.WARNING, "No proguard uuid found in debug meta properties file!", new Object[0]);
        return null;
    }
}
