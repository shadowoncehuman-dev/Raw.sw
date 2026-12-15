package io.sentry.android.replay;

import defpackage.go3;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.o0;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends go3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ReplayIntegration y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(ReplayIntegration replayIntegration, int i) {
        super(0);
        this.x = i;
        this.y = replayIntegration;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        ReplayIntegration replayIntegration = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new o0(3));
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
                SentryAndroidOptions sentryAndroidOptions = replayIntegration.A;
                if (sentryAndroidOptions != null) {
                    return new io.sentry.android.replay.util.h(scheduledExecutorServiceNewSingleThreadScheduledExecutor, sentryAndroidOptions);
                }
                t73.J("options");
                throw null;
            default:
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor2 = Executors.newSingleThreadScheduledExecutor(new o0(2));
                scheduledExecutorServiceNewSingleThreadScheduledExecutor2.getClass();
                SentryAndroidOptions sentryAndroidOptions2 = replayIntegration.A;
                if (sentryAndroidOptions2 != null) {
                    return new io.sentry.android.replay.util.h(scheduledExecutorServiceNewSingleThreadScheduledExecutor2, sentryAndroidOptions2);
                }
                t73.J("options");
                throw null;
        }
    }
}
