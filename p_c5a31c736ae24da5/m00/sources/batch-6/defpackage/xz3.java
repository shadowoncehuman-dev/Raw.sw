package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xz3 {
    public static final Executor e;
    public final LinkedHashSet a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile vz3 d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            e = new wj(2);
        } else {
            e = Executors.newCachedThreadPool(new yz3());
        }
    }

    public xz3(Callable callable, boolean z) {
        if (z) {
            try {
                d((vz3) callable.call());
                return;
            } catch (Throwable th) {
                d(new vz3(th));
                return;
            }
        }
        Executor executor = e;
        wz3 wz3Var = new wz3(callable);
        wz3Var.y = this;
        executor.execute(wz3Var);
    }

    public final synchronized void a(sz3 sz3Var) {
        Throwable th;
        try {
            vz3 vz3Var = this.d;
            if (vz3Var != null && (th = vz3Var.b) != null) {
                sz3Var.onResult(th);
            }
            this.b.add(sz3Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(sz3 sz3Var) {
        zy3 zy3Var;
        try {
            vz3 vz3Var = this.d;
            if (vz3Var != null && (zy3Var = vz3Var.a) != null) {
                sz3Var.onResult(zy3Var);
            }
            this.a.add(sz3Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        vz3 vz3Var = this.d;
        if (vz3Var == null) {
            return;
        }
        zy3 zy3Var = vz3Var.a;
        if (zy3Var != null) {
            synchronized (this) {
                Iterator it = new ArrayList(this.a).iterator();
                while (it.hasNext()) {
                    ((sz3) it.next()).onResult(zy3Var);
                }
            }
            return;
        }
        Throwable th = vz3Var.b;
        synchronized (this) {
            ArrayList arrayList = new ArrayList(this.b);
            if (arrayList.isEmpty()) {
                mx3.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((sz3) it2.next()).onResult(th);
            }
        }
    }

    public final void d(vz3 vz3Var) {
        if (this.d != null) {
            a66.m("A task may only be set once.");
            return;
        }
        this.d = vz3Var;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new lt1(18, this));
        }
    }

    public xz3(zy3 zy3Var) {
        d(new vz3(zy3Var));
    }
}
