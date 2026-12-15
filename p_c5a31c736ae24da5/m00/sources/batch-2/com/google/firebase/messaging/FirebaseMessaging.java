package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FirebaseMessaging {
    public static g36 k;
    public static wg5 l = new zn0(5);
    public static ScheduledThreadPoolExecutor m;
    public final l92 a;
    public final Context b;
    public final sa6 c;
    public final ba5 d;
    public final hb e;
    public final ScheduledThreadPoolExecutor f;
    public final ThreadPoolExecutor g;
    public final or8 h;
    public final hd4 i;
    public boolean j;

    public FirebaseMessaging(l92 l92Var, wg5 wg5Var, wg5 wg5Var2, q92 q92Var, wg5 wg5Var3, i27 i27Var) {
        l92Var.a();
        Context context = l92Var.a;
        hd4 hd4Var = new hd4(context);
        sa6 sa6Var = new sa6(l92Var, hd4Var, wg5Var, wg5Var2, q92Var);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new zi4("Firebase-Messaging-Task", 0));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zi4("Firebase-Messaging-Init", 0));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zi4("Firebase-Messaging-File-Io", 0));
        this.j = false;
        l = wg5Var3;
        this.a = l92Var;
        this.e = new hb(this, i27Var);
        l92Var.a();
        Context context2 = l92Var.a;
        this.b = context2;
        o22 o22Var = new o22();
        this.i = hd4Var;
        this.c = sa6Var;
        ba5 ba5Var = new ba5();
        ba5Var.y = new ok(0);
        ba5Var.x = executorServiceNewSingleThreadExecutor;
        this.d = ba5Var;
        this.f = scheduledThreadPoolExecutor;
        this.g = threadPoolExecutor;
        l92Var.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(o22Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        scheduledThreadPoolExecutor.execute(new w92(this, 0));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new zi4("Firebase-Messaging-Topics-Io", 0));
        or8 or8VarG = q23.g(new rc7(context2, scheduledThreadPoolExecutor2, this, hd4Var, sa6Var), scheduledThreadPoolExecutor2);
        this.h = or8VarG;
        or8VarG.c(scheduledThreadPoolExecutor, new u92(this, 1));
        scheduledThreadPoolExecutor.execute(new w92(this, 1));
    }

    public static void c(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (m == null) {
                    m = new ScheduledThreadPoolExecutor(1, new zi4("TAG", 0));
                }
                m.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized FirebaseMessaging d() {
        return getInstance(l92.d());
    }

    public static synchronized g36 e(Context context) {
        try {
            if (k == null) {
                k = new g36(context, 4);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k;
    }

    public static synchronized FirebaseMessaging getInstance(l92 l92Var) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) l92Var.b(FirebaseMessaging.class);
        lq7.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() throws IOException {
        p77 p77VarJ;
        i62 i62VarH = h();
        if (!m(i62VarH)) {
            return (String) i62VarH.b;
        }
        String strB = hd4.b(this.a);
        ba5 ba5Var = this.d;
        synchronized (ba5Var) {
            p77VarJ = (p77) ((ok) ba5Var.y).get(strB);
            if (p77VarJ == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strB);
                }
                sa6 sa6Var = this.c;
                p77VarJ = sa6Var.P(sa6Var.I0(hd4.b((l92) sa6Var.y), "*", new Bundle())).k(this.g, new fm(3, this, i62VarH, strB)).j((Executor) ba5Var.x, new m60(ba5Var, 18, strB));
                ((ok) ba5Var.y).put(strB, p77VarJ);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strB);
            }
        }
        try {
            return (String) q23.d(p77VarJ);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    public final or8 b() {
        if (h() == null) {
            return q23.r(null);
        }
        t77 t77Var = new t77();
        Executors.newSingleThreadExecutor(new zi4("Firebase-Messaging-Network-Io", 0)).execute(new v92(this, t77Var, 1));
        return t77Var.a;
    }

    public final String f() {
        l92 l92Var = this.a;
        l92Var.a();
        return "[DEFAULT]".equals(l92Var.b) ? "" : l92Var.f();
    }

    public final or8 g() {
        t77 t77Var = new t77();
        this.f.execute(new v92(this, t77Var, 0));
        return t77Var.a;
    }

    public final i62 h() {
        i62 i62VarB;
        g36 g36VarE = e(this.b);
        String strF = f();
        String strB = hd4.b(this.a);
        synchronized (g36VarE) {
            i62VarB = i62.b(((SharedPreferences) g36VarE.x).getString(g36.c(strF, strB), null));
        }
        return i62VarB;
    }

    public final void i() {
        or8 or8VarQ;
        int i;
        k76 k76Var = (k76) this.c.A;
        if (k76Var.c.f() >= 241100000) {
            mr8 mr8VarE = mr8.e(k76Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (mr8VarE) {
                i = mr8VarE.a;
                mr8VarE.a = i + 1;
            }
            or8VarQ = mr8VarE.f(new vq8(i, 5, bundle, 1)).i(af8.z, lp1.K);
        } else {
            or8VarQ = q23.q(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        or8VarQ.c(this.f, new u92(this, 2));
    }

    public final boolean j() {
        Context context = this.b;
        ua1.n(context);
        if (!ua1.o(context)) {
            return false;
        }
        if (this.a.b(w9.class) != null) {
            return true;
        }
        return u53.n() && l != null;
    }

    public final void k() {
        if (m(h())) {
            synchronized (this) {
                if (!this.j) {
                    l(0L);
                }
            }
        }
    }

    public final synchronized void l(long j) {
        c(new w47(this, Math.min(Math.max(30L, 2 * j), 28800L)), j);
        this.j = true;
    }

    public final boolean m(i62 i62Var) {
        if (i62Var != null) {
            return System.currentTimeMillis() > i62Var.a + 604800000 || !this.i.a().equals((String) i62Var.c);
        }
        return true;
    }
}
