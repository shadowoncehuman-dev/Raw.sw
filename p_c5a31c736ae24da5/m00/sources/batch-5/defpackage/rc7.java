package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class rc7 implements Callable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ScheduledThreadPoolExecutor b;
    public final /* synthetic */ FirebaseMessaging c;
    public final /* synthetic */ hd4 d;
    public final /* synthetic */ sa6 e;

    public /* synthetic */ rc7(Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, FirebaseMessaging firebaseMessaging, hd4 hd4Var, sa6 sa6Var) {
        this.a = context;
        this.b = scheduledThreadPoolExecutor;
        this.c = firebaseMessaging;
        this.d = hd4Var;
        this.e = sa6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        qc7 qc7Var;
        Context context = this.a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.b;
        FirebaseMessaging firebaseMessaging = this.c;
        hd4 hd4Var = this.d;
        sa6 sa6Var = this.e;
        synchronized (qc7.class) {
            try {
                WeakReference weakReference = qc7.b;
                qc7 qc7Var2 = weakReference != null ? (qc7) weakReference.get() : null;
                if (qc7Var2 == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                    qc7Var = new qc7();
                    synchronized (qc7Var) {
                        qc7Var.a = nc1.i(sharedPreferences, scheduledThreadPoolExecutor);
                    }
                    qc7.b = new WeakReference(qc7Var);
                } else {
                    qc7Var = qc7Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new sc7(firebaseMessaging, hd4Var, qc7Var, sa6Var, context, scheduledThreadPoolExecutor);
    }
}
