package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.view.View;
import expo.modules.image.ExpoImageViewWrapper;
import io.sentry.android.replay.viewhierarchy.h;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class qx1 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    public /* synthetic */ qx1(df1 df1Var, View view, h hVar, boolean z) {
        this.x = 3;
        this.z = df1Var;
        this.A = view;
        this.B = hVar;
        this.y = z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        q64 q64Var;
        switch (this.x) {
            case 0:
                Context context = (Context) this.z;
                boolean z = this.y;
                wx1 wx1Var = (wx1) this.A;
                g75 g75Var = (g75) this.B;
                MediaMetricsManager mediaMetricsManagerJ = n82.j(context.getSystemService("media_metrics"));
                i64 i64Var = mediaMetricsManagerJ == null ? null : new i64(context, g64.l(mediaMetricsManagerJ));
                if (i64Var == null) {
                    q40.I("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z) {
                    y61 y61Var = wx1Var.t;
                    y61Var.getClass();
                    y61Var.C.a(i64Var);
                }
                LogSessionId logSessionIdA = g64.a(i64Var.d);
                synchronized (g75Var) {
                    k66 k66Var = g75Var.b;
                    k66Var.getClass();
                    LogSessionId logSessionId = (LogSessionId) k66Var.x;
                    h64.g();
                    t78.s(h64.A(logSessionId));
                    k66Var.x = logSessionIdA;
                }
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ExpoImageViewWrapper.a(this.y, (r23) this.z, (ExpoImageViewWrapper) this.A, (Drawable) this.B);
                return;
            case 2:
                l74 l74Var = (l74) this.z;
                boolean z2 = this.y;
                r64 r64Var = (r64) this.A;
                Runnable runnable = (Runnable) this.B;
                x84 x84Var = l74Var.g;
                if (z2) {
                    jk6 jk6Var = new jk6("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY);
                    try {
                        f40 f40VarD = x84Var.h.D(r64Var);
                        if (f40VarD != null) {
                            i = f40VarD.c(l74.B).E;
                            q64Var = r64Var.d;
                            if (q64Var != null) {
                                q64Var.a(i, jk6Var);
                            }
                        } else if (l74Var.h(r64Var)) {
                            vv.w(new vk6(0));
                            i = 0;
                            q64Var = r64Var.d;
                            if (q64Var != null) {
                                q64Var.a(i, jk6Var);
                            }
                        } else {
                            vv.w(new vk6(-100));
                        }
                    } catch (DeadObjectException unused) {
                        x84Var.h.Q(r64Var);
                        vv.w(new vk6(-100));
                    } catch (RemoteException e) {
                        q40.J("MediaSessionImpl", "Exception in " + r64Var, e);
                        vv.w(new vk6(-1));
                    }
                }
                runnable.run();
                x84Var.h.p(r64Var);
                return;
            default:
                df1 df1Var = (df1) this.z;
                try {
                    df1Var.d((View) this.A, (h) this.B, !this.y);
                    return;
                } finally {
                    df1Var.h();
                }
        }
    }

    public /* synthetic */ qx1(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.x = i;
        this.z = obj;
        this.y = z;
        this.A = obj2;
        this.B = obj3;
    }

    public /* synthetic */ qx1(boolean z, r23 r23Var, ExpoImageViewWrapper expoImageViewWrapper, Drawable drawable) {
        this.x = 1;
        this.y = z;
        this.z = r23Var;
        this.A = expoImageViewWrapper;
        this.B = drawable;
    }
}
