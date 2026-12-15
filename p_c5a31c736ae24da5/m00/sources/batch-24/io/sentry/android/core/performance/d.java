package io.sentry.android.core.performance;

import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.MessageQueue;
import android.os.SystemClock;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.i;
import io.sentry.android.core.s0;
import io.sentry.android.core.w;
import io.sentry.g4;
import io.sentry.i7;
import io.sentry.j7;
import io.sentry.n7;
import io.sentry.o7;
import io.sentry.protocol.h0;
import io.sentry.q1;
import io.sentry.w5;
import io.sentry.z6;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class d implements MessageQueue.IdleHandler {
    public final /* synthetic */ f a;

    public /* synthetic */ d(f fVar) {
        this.a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0098 */
    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        w5 w5Var;
        long jA;
        f fVar = this.a;
        fVar.z = SystemClock.uptimeMillis();
        fVar.M.set(false);
        if (fVar.K.get() == 0 && (fVar.O == null || !s0.k())) {
            fVar.y = Boolean.FALSE;
            if (fVar.x == e.UNKNOWN) {
                fVar.x = e.COLD;
            }
            w wVar = fVar.F;
            if (wVar != null && wVar.F.get()) {
                fVar.F.close();
                fVar.F = null;
            }
            i iVar = fVar.G;
            if (iVar != null && iVar.F) {
                iVar.a(true);
                fVar.G = null;
            }
            z6 z6Var = fVar.O;
            if (z6Var != null && fVar.N.compareAndSet(false, true)) {
                g gVar = fVar.C;
                if (gVar.e()) {
                    fVar.g(gVar.a() + gVar.z);
                } else {
                    ApplicationStartInfo applicationStartInfo = fVar.T;
                    if (applicationStartInfo == null || Build.VERSION.SDK_INT < 35) {
                        fVar.g(f.V);
                    } else {
                        try {
                            Long l = (Long) applicationStartInfo.getStartupTimestamps().get(2);
                            if (l != null) {
                                fVar.g(l.longValue() / 1000000);
                            } else {
                                fVar.g(f.V);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) z6Var.y;
                if (activityLifecycleIntegration.z != null && activityLifecycleIntegration.A != null && activityLifecycleIntegration.B) {
                    f fVarC = f.c();
                    fVarC.H = null;
                    g gVar2 = fVarC.A;
                    if (!gVar2.d() || !gVar2.e()) {
                        gVar2 = fVarC.B;
                    }
                    if (gVar2.d() && gVar2.e()) {
                        w5 w5VarB = gVar2.b();
                        if (gVar2.e()) {
                            if (gVar2.d()) {
                                jA = gVar2.a() + gVar2.y;
                            } else {
                                jA = 0;
                            }
                            w5Var = new w5(jA * 1000000);
                        } else {
                            w5Var = null;
                        }
                        if (w5VarB != null && w5Var != null) {
                            fVarC.S = w5Var;
                            io.sentry.util.a aVar = (io.sentry.util.a) fVarC.U.y;
                            aVar.e();
                            aVar.close();
                            if (fVarC.J) {
                                f fVarC2 = f.c();
                                o7 o7Var = new o7();
                                ((i7) o7Var).b = g4.OFF;
                                ((i7) o7Var).a = w5VarB;
                                ((i7) o7Var).d = "auto.app.start";
                                o7Var.e = false;
                                q1 q1VarI = activityLifecycleIntegration.z.i(new n7("App Start", h0.COMPONENT, "app.start", null), o7Var);
                                String strA = fVarC2.a();
                                if (strA != null) {
                                    q1VarI.j(strA, "app.vitals.start.reason");
                                }
                                fVarC2.P = q1VarI.s().x;
                                fVarC2.Q = q1VarI.c().a();
                                io.sentry.d dVarK = q1VarI.k();
                                fVarC2.R = dVarK != null ? (String) dVarK.x : null;
                                q1VarI.u(j7.OK, w5Var);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
