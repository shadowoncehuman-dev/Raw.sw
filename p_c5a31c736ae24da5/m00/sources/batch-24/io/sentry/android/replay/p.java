package io.sentry.android.replay;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.s0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ReplayIntegration y;
    public final /* synthetic */ Object z;

    public /* synthetic */ p(ReplayIntegration replayIntegration, Object obj, int i) {
        this.x = i;
        this.y = replayIntegration;
        this.z = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        ReplayIntegration replayIntegration = this.y;
        Object obj = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                n nVar = (n) obj;
                ReplayIntegration.D0(replayIntegration, nVar.a, nVar.c, q.y);
                break;
            case 1:
                s0 s0Var = (s0) obj;
                replayIntegration.z = s0Var;
                if (((n) replayIntegration.M.get()).d instanceof io.sentry.android.replay.capture.o) {
                    if (s0Var != s0.DISCONNECTED) {
                        ReplayIntegration.E0(replayIntegration);
                    } else {
                        replayIntegration.K0();
                    }
                    break;
                }
                break;
            default:
                io.sentry.transport.p pVar = (io.sentry.transport.p) obj;
                if (((n) replayIntegration.M.get()).d instanceof io.sentry.android.replay.capture.o) {
                    if (pVar.i(io.sentry.p.All) || pVar.i(io.sentry.p.Replay)) {
                        replayIntegration.K0();
                    } else {
                        ReplayIntegration.E0(replayIntegration);
                    }
                    break;
                }
                break;
        }
    }
}
