package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yc1 implements yw4 {
    public static final String L = fa2.r("DelayMetCommandHandler");
    public final g57 A;
    public final ki7 B;
    public final Object C;
    public int D;
    public final tj6 E;
    public final h30 F;
    public PowerManager.WakeLock G;
    public boolean H;
    public final cz6 I;
    public final hv0 J;
    public volatile yb3 K;
    public final Context x;
    public final int y;
    public final m58 z;

    public yc1(Context context, int i, g57 g57Var, cz6 cz6Var) {
        this.x = context;
        this.y = i;
        this.A = g57Var;
        this.z = cz6Var.a;
        this.I = cz6Var;
        r57 r57Var = g57Var.B.j;
        fk6 fk6Var = g57Var.y;
        this.E = (tj6) fk6Var.x;
        this.F = (h30) fk6Var.A;
        this.J = (hv0) fk6Var.y;
        this.B = new ki7(r57Var);
        this.H = false;
        this.D = 0;
        this.C = new Object();
    }

    public static void b(yc1 yc1Var) {
        boolean z;
        int i = yc1Var.y;
        h30 h30Var = yc1Var.F;
        Context context = yc1Var.x;
        String str = L;
        g57 g57Var = yc1Var.A;
        m58 m58Var = yc1Var.z;
        String str2 = m58Var.a;
        if (yc1Var.D >= 2) {
            fa2.m().a(str, "Already stopped work for " + str2);
            return;
        }
        yc1Var.D = 2;
        fa2.m().a(str, "Stopping work for WorkSpec " + str2);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        mm0.d(intent, m58Var);
        h30Var.execute(new tg(g57Var, intent, i, 2));
        sb5 sb5Var = g57Var.A;
        String str3 = m58Var.a;
        synchronized (sb5Var.k) {
            z = sb5Var.c(str3) != null;
        }
        if (!z) {
            fa2.m().a(str, "Processor does not have WorkSpec " + str2 + ". No need to reschedule");
            return;
        }
        fa2.m().a(str, "WorkSpec " + str2 + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        mm0.d(intent2, m58Var);
        h30Var.execute(new tg(g57Var, intent2, i, 2));
    }

    public static void c(yc1 yc1Var) {
        if (yc1Var.D != 0) {
            fa2.m().a(L, "Already started work for " + yc1Var.z);
            return;
        }
        yc1Var.D = 1;
        fa2.m().a(L, "onAllConstraintsMet for " + yc1Var.z);
        if (!yc1Var.A.A.g(yc1Var.I, null)) {
            yc1Var.d();
            return;
        }
        f68 f68Var = yc1Var.A.z;
        m58 m58Var = yc1Var.z;
        synchronized (f68Var.d) {
            fa2.m().a(f68.e, "Starting timer for " + m58Var);
            f68Var.a(m58Var);
            e68 e68Var = new e68(f68Var, m58Var);
            f68Var.b.put(m58Var, e68Var);
            f68Var.c.put(m58Var, yc1Var);
            ((Handler) f68Var.a.y).postDelayed(e68Var, 600000L);
        }
    }

    public final void a(y58 y58Var, wr0 wr0Var) {
        boolean z = wr0Var instanceof ur0;
        tj6 tj6Var = this.E;
        if (z) {
            tj6Var.execute(new xc1(this, 1));
        } else {
            tj6Var.execute(new xc1(this, 0));
        }
    }

    public final void d() {
        synchronized (this.C) {
            try {
                if (this.K != null) {
                    this.K.i(null);
                }
                this.A.z.a(this.z);
                PowerManager.WakeLock wakeLock = this.G;
                if (wakeLock != null && wakeLock.isHeld()) {
                    fa2.m().a(L, "Releasing wakelock " + this.G + "for WorkSpec " + this.z);
                    this.G.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        String str = this.z.a;
        Context context = this.x;
        StringBuilder sbO = pa3.o(str, " (");
        sbO.append(this.y);
        sbO.append(")");
        this.G = l08.a(context, sbO.toString());
        fa2 fa2VarM = fa2.m();
        String str2 = L;
        fa2VarM.a(str2, "Acquiring wakelock " + this.G + "for WorkSpec " + str);
        this.G.acquire();
        y58 y58VarH = this.A.B.c.B().h(str);
        if (y58VarH == null) {
            this.E.execute(new xc1(this, 0));
            return;
        }
        boolean zB = y58VarH.b();
        this.H = zB;
        if (zB) {
            this.K = h58.a(this.B, y58VarH, this.J, this);
            return;
        }
        fa2.m().a(str2, "No constraints for " + str);
        this.E.execute(new xc1(this, 1));
    }

    public final void f(boolean z) {
        fa2 fa2VarM = fa2.m();
        StringBuilder sb = new StringBuilder("onExecuted ");
        m58 m58Var = this.z;
        sb.append(m58Var);
        sb.append(", ");
        sb.append(z);
        fa2VarM.a(L, sb.toString());
        d();
        int i = this.y;
        g57 g57Var = this.A;
        h30 h30Var = this.F;
        Context context = this.x;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            mm0.d(intent, m58Var);
            h30Var.execute(new tg(g57Var, intent, i, 2));
        }
        if (this.H) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            h30Var.execute(new tg(g57Var, intent2, i, 2));
        }
    }
}
