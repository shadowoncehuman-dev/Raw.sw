package io.sentry.android.replay;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.l4;
import io.sentry.s0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ReplayIntegration y;

    public /* synthetic */ r(ReplayIntegration replayIntegration, int i) {
        this.x = i;
        this.y = replayIntegration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l4 l4Var;
        l4 l4Var2;
        io.sentry.transport.p pVarC;
        io.sentry.transport.p pVarC2;
        int i = this.x;
        ReplayIntegration replayIntegration = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                n nVar = (n) replayIntegration.M.get();
                if (!nVar.b()) {
                    ReplayIntegration.F0(replayIntegration, true);
                } else {
                    ReplayIntegration.D0(replayIntegration, nVar.a, nVar.c, q.z);
                }
                break;
            case 1:
                int i2 = ReplayIntegration.N;
                replayIntegration.K0();
                break;
            case BinaryTag.INT /* 2 */:
                int i3 = ReplayIntegration.N;
                replayIntegration.N0(false);
                break;
            case BinaryTag.LONG /* 3 */:
                if (((n) replayIntegration.M.get()).d instanceof io.sentry.android.replay.capture.o) {
                    if (replayIntegration.z == s0.DISCONNECTED || (((l4Var = replayIntegration.B) != null && (pVarC2 = l4Var.c()) != null && pVarC2.i(io.sentry.p.All)) || ((l4Var2 = replayIntegration.B) != null && (pVarC = l4Var2.c()) != null && pVarC.i(io.sentry.p.Replay)))) {
                        replayIntegration.K0();
                    }
                }
                break;
            case BinaryTag.FLOAT /* 4 */:
                replayIntegration.J = true;
                replayIntegration.K0();
                break;
            case BinaryTag.DOUBLE /* 5 */:
                replayIntegration.J = false;
                ReplayIntegration.E0(replayIntegration);
                break;
            case BinaryTag.LIST /* 6 */:
                ReplayIntegration.F0(replayIntegration, true);
                break;
            case BinaryTag.MAP /* 7 */:
                ReplayIntegration.F0(replayIntegration, false);
                break;
            default:
                int i4 = ReplayIntegration.N;
                replayIntegration.N0(true);
                break;
        }
    }
}
