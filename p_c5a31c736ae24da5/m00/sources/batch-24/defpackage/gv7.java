package defpackage;

import android.content.res.Configuration;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.AppComponentsBreadcrumbsIntegration;
import io.sentry.android.replay.capture.a;
import io.sentry.android.replay.capture.b;
import io.sentry.android.replay.capture.c;
import io.sentry.android.replay.capture.f;
import io.sentry.android.replay.j;
import io.sentry.android.replay.u;
import io.sentry.android.replay.util.i;
import io.sentry.l0;
import io.sentry.p2;
import io.sentry.protocol.g;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.rrweb.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class gv7 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ Object z;

    public /* synthetic */ gv7(AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long j, Configuration configuration) {
        this.x = 1;
        this.z = appComponentsBreadcrumbsIntegration;
        this.y = j;
        this.A = configuration;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int i = this.x;
        g gVar = null;
        long j = this.y;
        Object obj = this.A;
        Object obj2 = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                rx1 rx1Var = (rx1) ((hv7) obj2).y;
                String str = sq7.a;
                wx1 wx1Var = rx1Var.x;
                y61 y61Var = wx1Var.t;
                y9 y9VarV = y61Var.V();
                y61Var.W(y9VarV, 26, new in0(y9VarV, obj, j));
                if (wx1Var.V == obj) {
                    wx1Var.n.f(26, new x61(25));
                    return;
                }
                return;
            case 1:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) obj2;
                Configuration configuration = (Configuration) obj;
                if (appComponentsBreadcrumbsIntegration.y != null) {
                    int i2 = appComponentsBreadcrumbsIntegration.x.getResources().getConfiguration().orientation;
                    if (i2 == 1) {
                        gVar = g.PORTRAIT;
                    } else if (i2 == 2) {
                        gVar = g.LANDSCAPE;
                    }
                    String lowerCase = gVar != null ? gVar.name().toLowerCase(Locale.ROOT) : "undefined";
                    io.sentry.g gVar2 = new io.sentry.g(j);
                    gVar2.B = "navigation";
                    gVar2.D = "device.orientation";
                    gVar2.d(lowerCase, "position");
                    gVar2.F = r5.INFO;
                    l0 l0Var = new l0();
                    l0Var.d(configuration, "android:configuration");
                    appComponentsBreadcrumbsIntegration.y.f(gVar2, l0Var);
                    return;
                }
                return;
            default:
                f fVar = (f) obj2;
                u uVar = (u) obj;
                j jVar = fVar.h;
                if (jVar != null) {
                    uVar.invoke(jVar, Long.valueOf(j));
                }
                long jD = fVar.x.d() - fVar.v.getSessionReplay().j;
                j jVar2 = fVar.h;
                String strW = jVar2 != null ? jVar2.w(jD) : null;
                b bVar = fVar.l;
                wj3 wj3Var = c.u[2];
                bVar.getClass();
                wj3Var.getClass();
                Object andSet = bVar.b.getAndSet(strW);
                if (!t73.d(andSet, strW)) {
                    a aVar = new a(andSet, strW, bVar.d, 3);
                    c cVar = bVar.c;
                    r6 r6Var = cVar.a;
                    if (r6Var.getThreadChecker().c()) {
                        cVar.e.submit(new i(new p2(7, aVar), "CaptureStrategy.runInBackground"));
                    } else {
                        try {
                            aVar.invoke();
                        } catch (Throwable th) {
                            r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                        }
                    }
                    break;
                }
                ArrayList arrayList = fVar.y;
                vx5 vx5Var = new vx5();
                ml0.p0(arrayList, new io.sentry.android.replay.i(jD, fVar, vx5Var, 1));
                if (vx5Var.x) {
                    int i3 = 0;
                    for (Object obj3 : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            hl0.c0();
                            throw null;
                        }
                        io.sentry.android.replay.capture.i iVar = (io.sentry.android.replay.capture.i) obj3;
                        iVar.a.Q = i3;
                        List<io.sentry.rrweb.b> list = iVar.b.y;
                        if (list != null) {
                            for (io.sentry.rrweb.b bVar2 : list) {
                                if (bVar2 instanceof m) {
                                    ((m) bVar2).A = i3;
                                }
                            }
                        }
                        i3 = i4;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ gv7(Object obj, Object obj2, long j, int i) {
        this.x = i;
        this.z = obj;
        this.A = obj2;
        this.y = j;
    }
}
