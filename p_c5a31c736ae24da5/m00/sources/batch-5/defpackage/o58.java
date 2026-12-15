package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.testranker.android.MainApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o58 {
    public static o58 k;
    public static o58 l;
    public static final Object m;
    public final Context a;
    public final hp0 b;
    public final WorkDatabase c;
    public final fk6 d;
    public final List e;
    public final sb5 f;
    public final jm4 g;
    public boolean h = false;
    public BroadcastReceiver.PendingResult i;
    public final r57 j;

    static {
        fa2.r("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public o58(Context context, final hp0 hp0Var, fk6 fk6Var, final WorkDatabase workDatabase, final List list, sb5 sb5Var, r57 r57Var) {
        Context applicationContext = context.getApplicationContext();
        if (n58.a(applicationContext)) {
            a66.m("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        fa2 fa2Var = new fa2(hp0Var.a, false);
        synchronized (fa2.y) {
            fa2.z = fa2Var;
        }
        this.a = applicationContext;
        this.d = fk6Var;
        this.c = workDatabase;
        this.f = sb5Var;
        this.j = r57Var;
        this.b = hp0Var;
        this.e = list;
        this.g = new jm4(26, workDatabase);
        final tj6 tj6Var = (tj6) fk6Var.x;
        String str = td6.a;
        sb5Var.a(new lw1() { // from class: sd6
            public final void b(m58 m58Var, boolean z) {
                tj6Var.execute(new np0(list, m58Var, hp0Var, workDatabase, 9));
            }
        });
        fk6Var.w(new rd2(applicationContext, this));
    }

    public static o58 a(Context context) {
        o58 o58VarA;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        o58VarA = k;
                        if (o58VarA == null) {
                            o58VarA = l;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return o58VarA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (o58VarA == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof MainApplication)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            b(applicationContext, new hp0(new vo4(17)));
            o58VarA = a(applicationContext);
        }
        return o58VarA;
    }

    public static void b(Context context, hp0 hp0Var) {
        synchronized (m) {
            try {
                o58 o58Var = k;
                if (o58Var != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (o58Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (l == null) {
                        l = q58.F(applicationContext, hp0Var);
                    }
                    k = l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayListB;
        String str = t57.C;
        Context context = this.a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListB = t57.b(context, jobScheduler)) != null && !arrayListB.isEmpty()) {
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                t57.a(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.c;
        b68 b68VarB = workDatabase.B();
        WorkDatabase_Impl workDatabase_Impl = b68VarB.a;
        workDatabase_Impl.b();
        ml mlVar = b68VarB.m;
        aj2 aj2VarA = mlVar.a();
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
            td6.b(this.b, workDatabase, this.e);
        } catch (Throwable th) {
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
            throw th;
        }
    }
}
