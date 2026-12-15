package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g57 implements lw1 {
    public static final String H = fa2.r("SystemAlarmDispatcher");
    public final sb5 A;
    public final o58 B;
    public final mm0 C;
    public final ArrayList D;
    public Intent E;
    public SystemAlarmService F;
    public final b57 G;
    public final Context x;
    public final fk6 y;
    public final f68 z;

    public g57(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.x = applicationContext;
        dz6 dz6Var = new dz6(0);
        o58 o58VarA = o58.a(systemAlarmService);
        this.B = o58VarA;
        this.C = new mm0(applicationContext, (ck4) o58VarA.b.g, dz6Var);
        this.z = new f68((j18) o58VarA.b.j);
        sb5 sb5Var = o58VarA.f;
        this.A = sb5Var;
        fk6 fk6Var = o58VarA.d;
        this.y = fk6Var;
        this.G = new b57(sb5Var, fk6Var);
        sb5Var.a(this);
        this.D = new ArrayList();
        this.E = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        a66.m("Needs to be invoked on the main thread.");
    }

    public final void a(int i, Intent intent) {
        fa2 fa2VarM = fa2.m();
        String str = H;
        fa2VarM.a(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            fa2.m().s(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.D) {
                try {
                    Iterator it = this.D.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.D) {
            try {
                boolean zIsEmpty = this.D.isEmpty();
                this.D.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(m58 m58Var, boolean z) {
        h30 h30Var = (h30) this.y.A;
        String str = mm0.C;
        Intent intent = new Intent(this.x, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        mm0.d(intent, m58Var);
        h30Var.execute(new tg(this, intent, 0, 2));
    }

    public final void d() {
        c();
        PowerManager.WakeLock wakeLockA = l08.a(this.x, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.B.d.w(new f57(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
