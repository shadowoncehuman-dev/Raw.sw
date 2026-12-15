package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class do8 extends oo8 {
    public final AlarmManager B;
    public qn8 C;
    public Integer D;

    public do8(fp8 fp8Var) {
        super(fp8Var);
        this.B = (AlarmManager) ((ni8) ((ko8) this).y).x.getSystemService("alarm");
    }

    public final void j1() {
        AlarmManager alarmManager = this.B;
        if (alarmManager != null) {
            Context context = ((ni8) ((ko8) this).y).x;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), nd8.a));
        }
        m1();
    }

    public final void k1() {
        h1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.L.b("Unscheduling upload");
        AlarmManager alarmManager = this.B;
        if (alarmManager != null) {
            Context context = ni8Var.x;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), nd8.a));
        }
        l1().c();
        m1();
    }

    public final fc8 l1() {
        if (this.C == null) {
            this.C = new qn8(this, ((eo8) this).z.I, 1);
        }
        return this.C;
    }

    public final void m1() {
        JobScheduler jobScheduler = (JobScheduler) ((ni8) ((ko8) this).y).x.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(n1());
        }
    }

    public final int n1() {
        if (this.D == null) {
            this.D = Integer.valueOf("measurement".concat(String.valueOf(((ni8) ((ko8) this).y).x.getPackageName())).hashCode());
        }
        return this.D.intValue();
    }
}
