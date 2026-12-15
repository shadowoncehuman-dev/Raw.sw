package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sb5 {
    public static final String l = fa2.r("Processor");
    public final Context b;
    public final hp0 c;
    public final fk6 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    public sb5(Context context, hp0 hp0Var, fk6 fk6Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = hp0Var;
        this.d = fk6Var;
        this.e = workDatabase;
    }

    public static boolean d(String str, h68 h68Var, int i) {
        if (h68Var == null) {
            fa2.m().a(l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        h68Var.N = i;
        h68Var.h();
        h68Var.M.cancel(true);
        if (h68Var.A == null || !(h68Var.M.x instanceof w1)) {
            fa2.m().a(h68.O, "WorkSpec " + h68Var.z + " is already done. Not interrupting.");
        } else {
            h68Var.A.e(i);
        }
        fa2.m().a(l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(lw1 lw1Var) {
        synchronized (this.k) {
            this.j.add(lw1Var);
        }
    }

    public final h68 b(String str) {
        h68 h68Var = (h68) this.f.remove(str);
        boolean z = h68Var != null;
        if (!z) {
            h68Var = (h68) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (this.f.isEmpty()) {
                        Context context = this.b;
                        String str2 = k57.G;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.b.startService(intent);
                        } catch (Throwable th) {
                            fa2.m().l(l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return h68Var;
    }

    public final h68 c(String str) {
        h68 h68Var = (h68) this.f.get(str);
        return h68Var == null ? (h68) this.g.get(str) : h68Var;
    }

    public final void e(lw1 lw1Var) {
        synchronized (this.k) {
            this.j.remove(lw1Var);
        }
    }

    public final void f(String str, sd2 sd2Var) {
        synchronized (this.k) {
            try {
                fa2.m().p(l, "Moving WorkSpec (" + str + ") to the foreground");
                h68 h68Var = (h68) this.g.remove(str);
                if (h68Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockA = l08.a(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f.put(str, h68Var);
                    Intent intentD = k57.d(this.b, hm5.R(h68Var.z), sd2Var);
                    Context context = this.b;
                    if (Build.VERSION.SDK_INT >= 26) {
                        wd.E(context, intentD);
                    } else {
                        context.startService(intentD);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(cz6 cz6Var, dz6 dz6Var) {
        boolean z;
        m58 m58Var = cz6Var.a;
        String str = m58Var.a;
        ArrayList arrayList = new ArrayList();
        y58 y58Var = (y58) this.e.t(new j60(this, arrayList, str, 2));
        if (y58Var == null) {
            fa2.m().s(l, "Didn't find WorkSpec for id " + m58Var);
            ((h30) this.d.A).execute(new j03(this, 23, m58Var));
            return false;
        }
        synchronized (this.k) {
            try {
                synchronized (this.k) {
                    z = c(str) != null;
                }
                if (z) {
                    Set set = (Set) this.h.get(str);
                    if (((cz6) set.iterator().next()).a.b == m58Var.b) {
                        set.add(cz6Var);
                        fa2.m().a(l, "Work " + m58Var + " is already enqueued for processing");
                    } else {
                        ((h30) this.d.A).execute(new j03(this, 23, m58Var));
                    }
                    return false;
                }
                if (y58Var.t != m58Var.b) {
                    ((h30) this.d.A).execute(new j03(this, 23, m58Var));
                    return false;
                }
                h68 h68Var = new h68(new bo0(this.b, this.c, this.d, this, this.e, y58Var, arrayList));
                ol6 ol6Var = h68Var.L;
                ol6Var.h(new cs(this, ol6Var, h68Var, 19), (h30) this.d.A);
                this.g.put(str, h68Var);
                HashSet hashSet = new HashSet();
                hashSet.add(cz6Var);
                this.h.put(str, hashSet);
                ((tj6) this.d.x).execute(h68Var);
                fa2.m().a(l, sb5.class.getSimpleName() + ": processing " + m58Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
