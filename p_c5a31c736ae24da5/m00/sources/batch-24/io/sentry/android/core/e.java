package io.sentry.android.core;

import io.sentry.e4;
import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e implements e4 {
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3) {
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
    }

    @Override // io.sentry.e4
    public void g(io.sentry.q1 q1Var) {
        ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) this.x;
        io.sentry.e1 e1Var = (io.sentry.e1) this.y;
        io.sentry.q1 q1Var2 = (io.sentry.q1) this.z;
        if (q1Var == null) {
            e1Var.R(q1Var2);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.A;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", q1Var2.getName());
        }
    }
}
