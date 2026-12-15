package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int x = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        pf7.b(getApplicationContext());
        n21 n21VarA = pu.a();
        n21VarA.G(string);
        n21VarA.z = kb5.b(i);
        if (string2 != null) {
            n21VarA.y = Base64.decode(string2, 0);
        }
        yh yhVar = pf7.a().d;
        ((Executor) yhVar.e).execute(new u74(yhVar, n21VarA.q(), i2, new j03(this, 1, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
