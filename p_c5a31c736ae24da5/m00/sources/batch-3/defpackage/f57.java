package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f57 implements Runnable {
    public final /* synthetic */ int x;
    public final g57 y;

    public /* synthetic */ f57(g57 g57Var, int i) {
        this.x = i;
        this.y = g57Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 */
    @Override // java.lang.Runnable
    public final void run() {
        h30 h30Var;
        f57 f57Var;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                synchronized (this.y.D) {
                    g57 g57Var = this.y;
                    g57Var.E = (Intent) g57Var.D.get(0);
                    break;
                }
                Intent intent = this.y.E;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.y.E.getIntExtra("KEY_START_ID", 0);
                    fa2 fa2VarM = fa2.m();
                    String str = g57.H;
                    fa2VarM.a(str, "Processing command " + this.y.E + ", " + intExtra);
                    PowerManager.WakeLock wakeLockA = l08.a(this.y.x, action + " (" + intExtra + ")");
                    int i = 1;
                    try {
                        fa2.m().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.acquire();
                        g57 g57Var2 = this.y;
                        g57Var2.C.a(g57Var2.E, intExtra, g57Var2);
                        fa2.m().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        g57 g57Var3 = this.y;
                        h30Var = (h30) g57Var3.y.A;
                        f57Var = new f57(g57Var3, i);
                    } catch (Throwable th) {
                        try {
                            fa2 fa2VarM2 = fa2.m();
                            String str2 = g57.H;
                            fa2VarM2.l(str2, "Unexpected error in onHandleIntent", th);
                            fa2.m().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            g57 g57Var4 = this.y;
                            h30Var = (h30) g57Var4.y.A;
                            f57Var = new f57(g57Var4, i);
                        } catch (Throwable th2) {
                            fa2.m().a(g57.H, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            g57 g57Var5 = this.y;
                            ((h30) g57Var5.y.A).execute(new f57(g57Var5, i));
                            throw th2;
                        }
                    }
                    h30Var.execute(f57Var);
                    return;
                }
                return;
            default:
                g57 g57Var6 = this.y;
                fa2 fa2VarM3 = fa2.m();
                String str3 = g57.H;
                fa2VarM3.a(str3, "Checking if commands are complete.");
                g57.c();
                synchronized (g57Var6.D) {
                    try {
                        if (g57Var6.E != null) {
                            fa2.m().a(str3, "Removing command " + g57Var6.E);
                            if (!((Intent) g57Var6.D.remove(0)).equals(g57Var6.E)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            g57Var6.E = null;
                        }
                        tj6 tj6Var = (tj6) g57Var6.y.x;
                        mm0 mm0Var = g57Var6.C;
                        synchronized (mm0Var.z) {
                            zIsEmpty = mm0Var.y.isEmpty();
                            break;
                        }
                        if (zIsEmpty && g57Var6.D.isEmpty()) {
                            synchronized (tj6Var.B) {
                                zIsEmpty2 = tj6Var.z.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                fa2.m().a(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = g57Var6.F;
                                if (systemAlarmService != null) {
                                    systemAlarmService.b();
                                }
                            } else if (!g57Var6.D.isEmpty()) {
                                g57Var6.d();
                            }
                        } else if (!g57Var6.D.isEmpty()) {
                            g57Var6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
