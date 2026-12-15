package defpackage;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hz6 extends t78 {
    public final Context A;
    public final bo7 B;
    public final UpdatesDatabase C;
    public final File D;
    public final bo0 E;
    public final zu4 F;
    public final ax5 G;
    public final jm4 H;
    public final nt0 I;
    public cj2 J;
    public lo3 K;
    public Exception L;
    public final mt1 M;
    public nt1 N;
    public final fv3 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz6(Context context, bo7 bo7Var, UpdatesDatabase updatesDatabase, File file, bo0 bo0Var, zu4 zu4Var, ax5 ax5Var, jm4 jm4Var, nt0 nt0Var) {
        super(16);
        context.getClass();
        this.A = context;
        this.B = bo7Var;
        this.C = updatesDatabase;
        this.D = file;
        this.E = bo0Var;
        this.F = zu4Var;
        this.G = ax5Var;
        this.H = jm4Var;
        this.I = nt0Var;
        this.M = new mt1(ax5Var);
        this.N = nt1.x;
        this.O = new fv3(context, bo7Var, updatesDatabase, file, bo0Var, zu4Var, ax5Var, new fv6(this), nt0Var);
    }

    public static final void Q(hz6 hz6Var) {
        synchronized (hz6Var) {
            try {
                if (hz6Var.K == null) {
                    throw new AssertionError("UpdatesController.notifyController was called with a null launcher, which is an error. This method should only be called when an update is ready to launch.");
                }
                nr1 nr1Var = (nr1) hz6Var.H.y;
                synchronized (nr1Var) {
                    qj8.q(nr1Var.g, null, null, new xl(8, null, nr1Var), 3);
                    nr1Var.q = Long.valueOf(System.currentTimeMillis());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object O(cj2 cj2Var, rt0 rt0Var) {
        this.J = cj2Var;
        cj2Var.t(new op7(16, qp7.y));
        bo7 bo7Var = this.B;
        if (!bo7Var.s) {
            Map map = t60.a;
            String str = bo7Var.a;
            str.getClass();
            UpdatesDatabase updatesDatabase = this.C;
            o93 o93VarX = updatesDatabase.x();
            String strD = o93VarX != null ? o93VarX.d(m93.y, str) : null;
            JSONObject jSONObject = strD != null ? new JSONObject(strD) : null;
            if (jSONObject == null) {
                t60.b(updatesDatabase, bo7Var);
            } else {
                Map map2 = t60.a;
                if (!x14.W(map2, tn2.G(t60.a(bo7Var))).equals(x14.W(map2, tn2.G(jSONObject)))) {
                    updatesDatabase.y().a(updatesDatabase.y().c());
                    int i = hj7.g;
                    o93 o93VarX2 = updatesDatabase.x();
                    o93VarX2.getClass();
                    List listT = hl0.T(m93.z, m93.A, m93.B);
                    e66 e66Var = o93VarX2.a;
                    e66Var.c();
                    try {
                        o93VarX2.b(listT);
                        e66Var.u();
                        e66Var.h();
                        t60.b(updatesDatabase, bo7Var);
                    } catch (Throwable th) {
                        e66Var.h();
                        throw th;
                    }
                }
            }
        }
        hq6 hq6Var = new hq6(this);
        mt1 mt1Var = this.M;
        HandlerThread handlerThread = mt1Var.b;
        if (mt1Var.c == null) {
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            looper.getClass();
            mt1Var.c = new qt1(looper, hq6Var, mt1Var.a);
        }
        Object objF = this.O.f((tt0) rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final rn7 R() {
        lo3 lo3Var = this.K;
        if (lo3Var != null) {
            return lo3Var.c();
        }
        return null;
    }

    public final String y() {
        return "timer-startup";
    }
}
