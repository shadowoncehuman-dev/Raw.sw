package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qn8 extends fc8 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qn8(Object obj, nj8 nj8Var, int i) {
        super(nj8Var);
        this.e = i;
        this.f = obj;
    }

    public final void a() {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case 0:
                x40 x40Var = (x40) obj;
                wn8 wn8Var = (wn8) x40Var.A;
                wn8Var.f1();
                ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
                ni8Var.H.getClass();
                x40Var.a(false, false, SystemClock.elapsedRealtime());
                fe8 fe8Var = ni8Var.K;
                ni8.d(fe8Var);
                ni8Var.H.getClass();
                fe8Var.j1(SystemClock.elapsedRealtime());
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                do8 do8Var = (do8) obj;
                do8Var.k1();
                yg8 yg8Var = ((ni8) ((ko8) do8Var).y).C;
                ni8.g(yg8Var);
                yg8Var.L.b("Starting upload from DelayedRunnable");
                ((eo8) do8Var).z.l();
                break;
            default:
                fp8 fp8Var = (fp8) obj;
                fp8Var.z().f1();
                String str = (String) fp8Var.N.pollFirst();
                if (str != null) {
                    fp8Var.h0().getClass();
                    fp8Var.f0 = SystemClock.elapsedRealtime();
                    fp8Var.q().L.c(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    Context context = fp8Var.I.x;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        a44.k(context, intent, a44.d(a44.c(a44.b())));
                    }
                }
                fp8Var.E();
                break;
        }
    }
}
