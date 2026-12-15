package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import defpackage.b57;
import defpackage.c82;
import defpackage.lw1;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SystemJobService extends JobService implements lw1 {
    public static final String B = fa2.r("SystemJobService");
    public b57 A;
    public o58 x;
    public final HashMap y = new HashMap();
    public final dz6 z = new dz6(0);

    public static m58 a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new m58(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.lw1
    public final void b(m58 m58Var, boolean z) {
        JobParameters jobParameters;
        fa2.m().a(B, m58Var.a + " executed on JobScheduler");
        synchronized (this.y) {
            jobParameters = (JobParameters) this.y.remove(m58Var);
        }
        this.z.i(m58Var);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            o58 o58VarA = o58.a(getApplicationContext());
            this.x = o58VarA;
            sb5 sb5Var = o58VarA.f;
            this.A = new b57(sb5Var, o58VarA.d);
            sb5Var.a(this);
        } catch (IllegalStateException e) {
            if (Application.class.equals(getApplication().getClass())) {
                fa2.m().s(B, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
            } else {
                c82.m("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        o58 o58Var = this.x;
        if (o58Var != null) {
            o58Var.f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.x == null) {
            fa2.m().a(B, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        m58 m58VarA = a(jobParameters);
        if (m58VarA == null) {
            fa2.m().k(B, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.y) {
            try {
                if (this.y.containsKey(m58VarA)) {
                    fa2.m().a(B, "Job is already being executed by SystemJobService: " + m58VarA);
                    return false;
                }
                fa2.m().a(B, "onStartJob for " + m58VarA);
                this.y.put(m58VarA, jobParameters);
                dz6 dz6Var = new dz6(4);
                if (u57.b(jobParameters) != null) {
                    dz6Var.y = Arrays.asList(u57.b(jobParameters));
                }
                if (u57.a(jobParameters) != null) {
                    dz6Var.x = Arrays.asList(u57.a(jobParameters));
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    v57.a(jobParameters);
                }
                this.A.z(this.z.p(m58VarA), dz6Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.x == null) {
            fa2.m().a(B, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        m58 m58VarA = a(jobParameters);
        if (m58VarA == null) {
            fa2.m().k(B, "WorkSpec id not found!");
            return false;
        }
        fa2.m().a(B, "onStopJob for " + m58VarA);
        synchronized (this.y) {
            this.y.remove(m58VarA);
        }
        cz6 cz6VarI = this.z.i(m58VarA);
        if (cz6VarI != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? w57.a(jobParameters) : -512;
            b57 b57Var = this.A;
            b57Var.getClass();
            b57Var.A(cz6VarI, iA);
        }
        sb5 sb5Var = this.x.f;
        String str = m58VarA.a;
        synchronized (sb5Var.k) {
            zContains = sb5Var.i.contains(str);
        }
        return !zContains;
    }
}
