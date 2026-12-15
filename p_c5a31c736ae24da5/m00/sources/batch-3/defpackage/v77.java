package defpackage;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class v77 {
    public static int VERSION;
    private WeakReference<Context> mContextRef;
    private c87 mTaskManagerUtils;

    public v77(Context context) {
        this.mContextRef = new WeakReference<>(context);
    }

    public boolean canReceiveCustomBroadcast(String str) {
        return false;
    }

    public boolean didCancelJob(JobService jobService, JobParameters jobParameters) {
        return false;
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public c87 getTaskManagerUtils() {
        return null;
    }

    public void didReceiveBroadcast(Intent intent) {
    }

    public void setOptions(Map<String, Object> map) {
    }
}
