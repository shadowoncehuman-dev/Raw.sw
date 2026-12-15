package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mt1 {
    public final ax5 a;
    public final HandlerThread b = new HandlerThread("expo-updates-error-recovery");
    public qt1 c;
    public boolean d;
    public final kt1 e;

    /* JADX WARN: Type inference failed for: r2v2, types: [kt1] */
    public mt1(ax5 ax5Var) {
        this.a = ax5Var;
        final int i = 0;
        this.e = new ReactMarker.MarkerListener() { // from class: kt1
            public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i2) {
                int i3 = i;
                Object obj = this;
                switch (i3) {
                    case 0:
                        mt1 mt1Var = (mt1) obj;
                        reactMarkerConstants.getClass();
                        if (reactMarkerConstants == ReactMarkerConstants.CONTENT_APPEARED) {
                            mt1Var.a().sendMessage(mt1Var.a().obtainMessage(1));
                            ReactMarker.removeListener(mt1Var.e);
                            mt1Var.a().postDelayed(new lt1(0, mt1Var), 10000L);
                        }
                        break;
                    default:
                        w06 w06Var = (w06) obj;
                        reactMarkerConstants.getClass();
                        if (reactMarkerConstants == ReactMarkerConstants.RUN_JS_BUNDLE_END && w06Var.c) {
                            qj8.q(w06Var.d, null, null, new aq(7, null, w06Var), 3);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public final Handler a() {
        qt1 qt1Var = this.c;
        if (qt1Var != null) {
            return qt1Var;
        }
        t73.J("handler");
        throw null;
    }

    public final void b(nt1 nt1Var) {
        nt1Var.getClass();
        this.a.c("ErrorRecovery: remote load status changed: " + nt1Var, ho7.y, null, null);
        a().sendMessage(a().obtainMessage(2, nt1Var));
    }
}
