package io.sentry.android.replay;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t implements Runnable {
    public final /* synthetic */ ReplayIntegration x;
    public final /* synthetic */ boolean y;

    public t(ReplayIntegration replayIntegration, boolean z) {
        this.x = replayIntegration;
        this.y = z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a */
    @Override // java.lang.Runnable
    public final void run() {
        ReplayIntegration replayIntegration = this.x;
        if (replayIntegration.I.get()) {
            if (this.y) {
                boolean z = replayIntegration.J;
                replayIntegration.N0(true);
                SentryAndroidOptions sentryAndroidOptions = replayIntegration.A;
                if (sentryAndroidOptions == null) {
                    t73.J("options");
                    throw null;
                }
                boolean zL0 = replayIntegration.L0(sentryAndroidOptions.getSessionReplay().f);
                if (zL0) {
                    ReplayIntegration.F0(replayIntegration, zL0);
                } else {
                    SentryAndroidOptions sentryAndroidOptions2 = replayIntegration.A;
                    if (sentryAndroidOptions2 == null) {
                        t73.J("options");
                        throw null;
                    }
                    Double d = sentryAndroidOptions2.getSessionReplay().g;
                    if (d == null || d.doubleValue() <= 0.0d) {
                        SentryAndroidOptions sentryAndroidOptions3 = replayIntegration.A;
                        if (sentryAndroidOptions3 == null) {
                            t73.J("options");
                            throw null;
                        }
                        sentryAndroidOptions3.getLogger().t(r5.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", new Object[0]);
                    } else {
                        ReplayIntegration.F0(replayIntegration, zL0);
                    }
                }
                replayIntegration.J = z;
                if (z) {
                    replayIntegration.K0();
                }
            }
            ReplayIntegration.E0(replayIntegration);
        }
    }
}
