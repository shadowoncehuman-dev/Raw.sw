package io.sentry.react;

import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.NdkIntegration;
import io.sentry.w1;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class o implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        w1 w1Var = (w1) obj;
        return (w1Var instanceof UncaughtExceptionHandlerIntegration) || (w1Var instanceof AnrIntegration) || (w1Var instanceof NdkIntegration);
    }
}
