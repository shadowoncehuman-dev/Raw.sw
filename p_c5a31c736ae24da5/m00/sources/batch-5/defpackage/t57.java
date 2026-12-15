package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t57 implements qd6 {
    public static final String C = fa2.r("SystemJobScheduler");
    public final WorkDatabase A;
    public final hp0 B;
    public final Context x;
    public final JobScheduler y;
    public final s57 z;

    public t57(Context context, WorkDatabase workDatabase, hp0 hp0Var) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        s57 s57Var = new s57(context, (ck4) hp0Var.g);
        this.x = context;
        this.y = jobScheduler;
        this.z = s57Var;
        this.A = workDatabase;
        this.B = hp0Var;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            fa2.m().l(C, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList b(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            fa2.m().l(C, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static m58 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new m58(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.qd6
    public final boolean c() {
        return true;
    }

    @Override // defpackage.qd6
    public final void d(String str) {
        ArrayList arrayList;
        Context context = this.x;
        JobScheduler jobScheduler = this.y;
        ArrayList<JobInfo> arrayListB = b(context, jobScheduler);
        if (arrayListB == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListB) {
                m58 m58VarF = f(jobInfo);
                if (m58VarF != null && str.equals(m58VarF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a(jobScheduler, ((Integer) it.next()).intValue());
        }
        r57 r57VarY = this.A.y();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) r57VarY.y;
        workDatabase_Impl.b();
        ml mlVar = (ml) r57VarY.B;
        aj2 aj2VarA = mlVar.a();
        if (str == null) {
            aj2VarA.k(1);
        } else {
            aj2VarA.u(1, str);
        }
        workDatabase_Impl.c();
        try {
            aj2VarA.i();
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
            mlVar.d(aj2VarA);
        }
    }

    @Override // defpackage.qd6
    public final void e(y58... y58VarArr) {
        int iIntValue;
        hp0 hp0Var = this.B;
        WorkDatabase workDatabase = this.A;
        no2 no2Var = new no2(workDatabase);
        for (y58 y58Var : y58VarArr) {
            workDatabase.c();
            try {
                b68 b68VarB = workDatabase.B();
                String str = y58Var.a;
                y58 y58VarH = b68VarB.h(str);
                String str2 = C;
                if (y58VarH == null) {
                    fa2.m().s(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.u();
                } else if (y58VarH.b != 1) {
                    fa2.m().s(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.u();
                } else {
                    m58 m58VarR = hm5.R(y58Var);
                    q57 q57VarF = workDatabase.y().F(m58VarR);
                    if (q57VarF != null) {
                        iIntValue = q57VarF.c;
                    } else {
                        hp0Var.getClass();
                        Object objT = ((WorkDatabase) no2Var.x).t(new vy2(hp0Var.b, 0, no2Var));
                        objT.getClass();
                        iIntValue = ((Number) objT).intValue();
                    }
                    if (q57VarF == null) {
                        workDatabase.y().I(new q57(m58VarR.a, m58VarR.b, iIntValue));
                    }
                    g(y58Var, iIntValue);
                    workDatabase.u();
                }
                workDatabase.h();
            } catch (Throwable th) {
                workDatabase.h();
                throw th;
            }
        }
    }

    public final void g(y58 y58Var, int i) {
        int i2;
        IllegalStateException e;
        int i3;
        JobScheduler jobScheduler = this.y;
        s57 s57Var = this.z;
        s57Var.getClass();
        rr0 rr0Var = y58Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = y58Var.a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", y58Var.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", y58Var.c());
        JobInfo.Builder builder = new JobInfo.Builder(i, s57Var.a);
        boolean z = rr0Var.b;
        Set<qr0> set = rr0Var.h;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = rr0Var.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        int i4 = rr0Var.a;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 || i4 != 6) {
            int iY = bv0.y(i4);
            if (iY == 0) {
                i2 = 0;
            } else if (iY == 1) {
                i2 = 1;
            } else if (iY != 2) {
                i2 = 3;
                if (iY != 3) {
                    i2 = 4;
                    if (iY != 4 || i5 < 26) {
                        fa2.m().a(s57.c, "API version too low. Cannot convert network type value ".concat(pa3.t(i4)));
                        i2 = 1;
                    }
                }
            } else {
                i2 = 2;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            vv3.q(extras, new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(y58Var.m, y58Var.l == 2 ? 0 : 1);
        }
        long jA = y58Var.a();
        s57Var.b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i5 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!y58Var.q) {
            vv3.p(extras);
        }
        if (!set.isEmpty()) {
            for (qr0 qr0Var : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(qr0Var.a, qr0Var.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(rr0Var.f);
            extras.setTriggerContentMaxDelay(rr0Var.g);
        }
        extras.setPersisted(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            gu5.m(extras, rr0Var.d);
            gu5.C(extras, rr0Var.e);
        }
        boolean z3 = y58Var.k > 0;
        boolean z4 = jMax > 0;
        if (i6 >= 31 && y58Var.q && !z3 && !z4) {
            y66.o(extras);
        }
        JobInfo jobInfoBuild = extras.build();
        String str2 = C;
        fa2.m().a(str2, "Scheduling work ID " + str + "Job ID " + i);
        try {
            try {
                if (jobScheduler.schedule(jobInfoBuild) != 0) {
                    return;
                }
                fa2.m().s(str2, "Unable to schedule work ID " + str);
                if (!y58Var.q || y58Var.r != 1) {
                    return;
                }
                i3 = 0;
                try {
                    y58Var.q = false;
                    fa2.m().a(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    g(y58Var, i);
                    return;
                } catch (IllegalStateException e2) {
                    e = e2;
                }
            } catch (IllegalStateException e3) {
                e = e3;
                i3 = 0;
            }
        } catch (Throwable th) {
            fa2.m().l(str2, "Unable to schedule " + y58Var, th);
            return;
        }
        ArrayList arrayListB = b(this.x, jobScheduler);
        String str3 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(arrayListB != null ? arrayListB.size() : i3), Integer.valueOf(this.A.B().e().size()), Integer.valueOf(this.B.d));
        fa2.m().k(str2, str3);
        c82.m(str3, e);
    }
}
