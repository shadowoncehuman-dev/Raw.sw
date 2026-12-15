package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.kr3;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SystemAlarmService extends kr3 {
    public static final String A = fa2.r("SystemAlarmService");
    public g57 y;
    public boolean z;

    public final void b() {
        this.z = true;
        fa2.m().a(A, "All commands completed in dispatcher");
        String str = l08.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (m08.a) {
            linkedHashMap.putAll(m08.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                fa2.m().s(l08.a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // defpackage.kr3, android.app.Service
    public final void onCreate() {
        super.onCreate();
        g57 g57Var = new g57(this);
        this.y = g57Var;
        if (g57Var.F != null) {
            fa2.m().k(g57.H, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            g57Var.F = this;
        }
        this.z = false;
    }

    @Override // defpackage.kr3, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.z = true;
        g57 g57Var = this.y;
        g57Var.getClass();
        fa2.m().a(g57.H, "Destroying SystemAlarmDispatcher");
        g57Var.A.e(g57Var);
        g57Var.F = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.z) {
            fa2.m().p(A, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            g57 g57Var = this.y;
            g57Var.getClass();
            fa2 fa2VarM = fa2.m();
            String str = g57.H;
            fa2VarM.a(str, "Destroying SystemAlarmDispatcher");
            g57Var.A.e(g57Var);
            g57Var.F = null;
            g57 g57Var2 = new g57(this);
            this.y = g57Var2;
            if (g57Var2.F != null) {
                fa2.m().k(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                g57Var2.F = this;
            }
            this.z = false;
        }
        if (intent == null) {
            return 3;
        }
        this.y.a(i2, intent);
        return 3;
    }
}
