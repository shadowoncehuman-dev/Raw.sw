package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k57 implements yw4, lw1 {
    public static final String G = fa2.r("SystemFgDispatcher");
    public m58 A;
    public final LinkedHashMap B;
    public final HashMap C;
    public final HashMap D;
    public final ki7 E;
    public SystemForegroundService F;
    public final o58 x;
    public final fk6 y;
    public final Object z = new Object();

    public k57(Context context) {
        o58 o58VarA = o58.a(context);
        this.x = o58VarA;
        this.y = o58VarA.d;
        this.A = null;
        this.B = new LinkedHashMap();
        this.D = new HashMap();
        this.C = new HashMap();
        this.E = new ki7(o58VarA.j);
        o58VarA.f.a(this);
    }

    public static Intent c(Context context, m58 m58Var, sd2 sd2Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", sd2Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", sd2Var.b);
        intent.putExtra("KEY_NOTIFICATION", sd2Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", m58Var.a);
        intent.putExtra("KEY_GENERATION", m58Var.b);
        return intent;
    }

    public static Intent d(Context context, m58 m58Var, sd2 sd2Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", m58Var.a);
        intent.putExtra("KEY_GENERATION", m58Var.b);
        intent.putExtra("KEY_NOTIFICATION_ID", sd2Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", sd2Var.b);
        intent.putExtra("KEY_NOTIFICATION", sd2Var.c);
        return intent;
    }

    public final void a(y58 y58Var, wr0 wr0Var) {
        if (wr0Var instanceof vr0) {
            String str = y58Var.a;
            fa2.m().a(G, "Constraints unmet for WorkSpec " + str);
            m58 m58VarR = hm5.R(y58Var);
            o58 o58Var = this.x;
            fk6 fk6Var = o58Var.d;
            sb5 sb5Var = o58Var.f;
            cz6 cz6Var = new cz6(m58VarR);
            sb5Var.getClass();
            fk6Var.w(new l07(sb5Var, cz6Var, true, -512));
        }
    }

    public final void b(m58 m58Var, boolean z) {
        Map.Entry entry;
        synchronized (this.z) {
            try {
                wb3 wb3Var = ((y58) this.C.remove(m58Var)) != null ? (wb3) this.D.remove(m58Var) : null;
                if (wb3Var != null) {
                    wb3Var.i(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sd2 sd2Var = (sd2) this.B.remove(m58Var);
        if (m58Var.equals(this.A)) {
            if (this.B.size() > 0) {
                Iterator it = this.B.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.A = (m58) entry.getKey();
                if (this.F != null) {
                    sd2 sd2Var2 = (sd2) entry.getValue();
                    SystemForegroundService systemForegroundService = this.F;
                    systemForegroundService.y.post(new l57(systemForegroundService, sd2Var2.a, sd2Var2.c, sd2Var2.b));
                    SystemForegroundService systemForegroundService2 = this.F;
                    systemForegroundService2.y.post(new rb0(sd2Var2.a, 4, systemForegroundService2));
                }
            } else {
                this.A = null;
            }
        }
        SystemForegroundService systemForegroundService3 = this.F;
        if (sd2Var == null || systemForegroundService3 == null) {
            return;
        }
        fa2.m().a(G, "Removing Notification (id: " + sd2Var.a + ", workSpecId: " + m58Var + ", notificationType: " + sd2Var.b);
        systemForegroundService3.y.post(new rb0(sd2Var.a, 4, systemForegroundService3));
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        m58 m58Var = new m58(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        fa2.m().a(G, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.F == null) {
            return;
        }
        sd2 sd2Var = new sd2(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.B;
        linkedHashMap.put(m58Var, sd2Var);
        if (this.A == null) {
            this.A = m58Var;
            SystemForegroundService systemForegroundService = this.F;
            systemForegroundService.y.post(new l57(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.F;
        systemForegroundService2.y.post(new tg(systemForegroundService2, intExtra, notification));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((sd2) ((Map.Entry) it.next()).getValue()).b;
        }
        sd2 sd2Var2 = (sd2) linkedHashMap.get(this.A);
        if (sd2Var2 != null) {
            SystemForegroundService systemForegroundService3 = this.F;
            systemForegroundService3.y.post(new l57(systemForegroundService3, sd2Var2.a, sd2Var2.c, i));
        }
    }

    public final void f() {
        this.F = null;
        synchronized (this.z) {
            try {
                Iterator it = this.D.values().iterator();
                while (it.hasNext()) {
                    ((wb3) it.next()).i(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.x.f.e(this);
    }
}
