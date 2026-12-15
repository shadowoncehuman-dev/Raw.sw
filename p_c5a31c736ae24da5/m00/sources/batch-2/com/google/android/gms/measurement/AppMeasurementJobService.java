package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import defpackage.cr0;
import defpackage.e98;
import defpackage.fn8;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AppMeasurementJobService extends JobService implements fn8 {
    public ax5 x;

    @Override // defpackage.fn8
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.fn8
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final ax5 d() {
        if (this.x == null) {
            this.x = new ax5(this);
        }
        return this.x;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().x).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) d().x).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        ax5 ax5VarD = d();
        Service service = (Service) ax5VarD.x;
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            lq7.l(string);
            fp8 fp8VarY = fp8.y(service);
            yg8 yg8VarQ = fp8VarY.q();
            xe4 xe4Var = fp8VarY.I.z;
            yg8VarQ.L.c(string, "Local AppMeasurementJobService called. action");
            fp8VarY.z().p1(new e98(ax5VarD, fp8VarY, new cr0(ax5VarD, yg8VarQ, jobParameters, 21)));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        lq7.l(string);
        hf8 hf8VarC = hf8.c(service, null);
        e98 e98Var = new e98(ax5VarD, jobParameters, 22, false);
        hf8VarC.getClass();
        hf8VarC.a(new re8(hf8VarC, e98Var));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    @Override // defpackage.fn8
    public final void b(Intent intent) {
    }
}
