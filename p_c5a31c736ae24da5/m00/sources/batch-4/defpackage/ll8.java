package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ll8 extends ag8 {
    public JobScheduler A;

    public final boolean j1() {
        return true;
    }

    public final void k1(long j) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        h1();
        f1();
        JobScheduler jobScheduler = this.A;
        if (jobScheduler != null && jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(ni8Var.x.getPackageName())).hashCode()) != null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.b("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        int iL1 = l1();
        if (iL1 != 2) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.L.c(d37.p(iL1), "[sgtm] Not eligible for Scion upload");
            return;
        }
        yg8 yg8Var3 = ni8Var.C;
        ni8.g(yg8Var3);
        yg8Var3.L.c(Long.valueOf(j), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder("measurement-client".concat(String.valueOf(ni8Var.x.getPackageName())).hashCode(), new ComponentName(ni8Var.x, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.A;
        lq7.l(jobScheduler2);
        int iSchedule = jobScheduler2.schedule(jobInfoBuild);
        yg8 yg8Var4 = ni8Var.C;
        ni8.g(yg8Var4);
        yg8Var4.L.c(iSchedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final int l1() {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        h1();
        f1();
        if (this.A == null) {
            return 7;
        }
        Boolean boolS1 = ni8Var.A.s1("google_analytics_sgtm_upload_enabled");
        if (!(boolS1 == null ? false : boolS1.booleanValue())) {
            return 8;
        }
        if (ni8Var.l().H < 119000) {
            return 6;
        }
        if (qp8.z1(ni8Var.x)) {
            return !ni8Var.j().n1() ? 5 : 2;
        }
        return 3;
    }
}
