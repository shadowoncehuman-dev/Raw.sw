package defpackage;

import android.util.Log;
import expo.modules.appmetrics.storage.SessionSharedObject;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ti implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wi y;

    public /* synthetic */ ti(wi wiVar, int i) {
        this.x = i;
        this.y = wiVar;
    }

    public final Object invoke() throws Throwable {
        String strC;
        io7 io7Var;
        gj gjVar;
        io7 io7Var2;
        String string;
        String lowerCase;
        switch (this.x) {
            case 0:
                wo7 wo7Var = this.y.c;
                if (wo7Var != null) {
                    wo7Var.remove();
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                synchronized (dj.a) {
                    dj.d = true;
                }
                qj8.q(this.y.getAppContext().g, null, null, new ji(3, this.y, null), 3);
                return Unit.INSTANCE;
            case 2:
                wi wiVar = this.y;
                wiVar.d = new sk6(wiVar.b());
                zd4 zd4Var = (zd4) gl0.D0(dj.b);
                if (zd4Var == null || (strC = zd4Var.c) == null) {
                    strC = eb7.c();
                }
                String str = strC;
                wi wiVar2 = this.y;
                wiVar2.e = new SessionSharedObject(wiVar2.d(), this.y.getAppContext().g, str, (fi) this.y.g.getValue(), this.y.getAppContext().b);
                AtomicBoolean atomicBoolean = vf3.B;
                vf3.D = this.y.c().D;
                qj8.q(this.y.getAppContext().g, null, null, new ji(1, this.y, null), 3);
                qj8.q(this.y.getAppContext().g, null, null, new mi(this.y, str, null, 0), 3);
                qj8.q(this.y.getAppContext().g, null, null, new ji(2, this.y, null), 3);
                wi wiVar3 = this.y;
                wiVar3.a = new d68(wiVar3.b(), 21, this.y.d());
                wi wiVar4 = this.y;
                wiVar4.b = new u77(wiVar4.c());
                wi wiVar5 = this.y;
                if (wiVar5.b == null) {
                    t73.J("updatesMonitoring");
                    throw null;
                }
                fi fiVar = (fi) wiVar5.g.getValue();
                if (fiVar != null) {
                    WeakReference weakReference = yh7.d;
                    if (weakReference == null || (io7Var2 = (io7) weakReference.get()) == null) {
                        gjVar = new gj(null, null, null);
                    } else {
                        UUID uuidW = io7Var2.w();
                        if (t73.d(uuidW, io7Var2.u()) || uuidW == null || (string = uuidW.toString()) == null) {
                            lowerCase = null;
                        } else {
                            lowerCase = string.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        }
                        gjVar = new gj(lowerCase, io7Var2.getRequestHeaders(), io7Var2.n());
                    }
                    if (gjVar.a != null || gjVar.b != null) {
                        gj gjVar2 = fiVar.e;
                        if ((gjVar2 != null ? gjVar2.a : null) == null) {
                            Log.d("ExpoAppMetrics", "OTA update info found, patching AppMetadata");
                        }
                    }
                }
                WeakReference weakReference2 = yh7.d;
                if (weakReference2 != null && (io7Var = (io7) weakReference2.get()) != null) {
                    wi wiVar6 = this.y;
                    wiVar6.c = io7Var.s(wiVar6);
                }
                qj8.q(this.y.getAppContext().g, null, null, new oi(this.y, null), 3);
                return Unit.INSTANCE;
            default:
                jn4 jn4Var = this.y.f;
                if (jn4Var != null) {
                    in4 in4Var = in4.f;
                    in4Var.getClass();
                    synchronized (in4Var.a) {
                        if (in4Var.d == jn4Var) {
                            in4Var.d = null;
                        }
                        break;
                    }
                }
                qj8.y(ar1.x, new ji(4, this.y, null));
                AtomicBoolean atomicBoolean2 = vf3.B;
                if (t73.d(vf3.D, this.y.c().D)) {
                    vf3.D = null;
                }
                return Unit.INSTANCE;
        }
    }
}
