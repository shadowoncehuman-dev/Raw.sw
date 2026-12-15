package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.kr3;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SystemForegroundService extends kr3 {
    public static final String C = fa2.r("SystemFgService");
    public k57 A;
    public NotificationManager B;
    public Handler y;
    public boolean z;

    public final void b() {
        this.y = new Handler(Looper.getMainLooper());
        this.B = (NotificationManager) getApplicationContext().getSystemService("notification");
        k57 k57Var = new k57(getApplicationContext());
        this.A = k57Var;
        if (k57Var.F != null) {
            fa2.m().k(k57.G, "A callback already exists.");
        } else {
            k57Var.F = this;
        }
    }

    @Override // defpackage.kr3, android.app.Service
    public final void onCreate() {
        super.onCreate();
        b();
    }

    @Override // defpackage.kr3, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.A.f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.z;
        String str = C;
        if (z) {
            fa2.m().p(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.A.f();
            b();
            this.z = false;
        }
        if (intent == null) {
            return 3;
        }
        k57 k57Var = this.A;
        k57Var.getClass();
        String str2 = k57.G;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            fa2.m().p(str2, "Started foreground service " + intent);
            k57Var.y.w(new jl2(k57Var, intent.getStringExtra("KEY_WORKSPEC_ID"), 21, false));
            k57Var.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            k57Var.e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            fa2.m().p(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = k57Var.F;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.z = true;
            fa2.m().a(str, "All commands completed.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
        fa2.m().p(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        o58 o58Var = k57Var.x;
        UUID uuidFromString = UUID.fromString(stringExtra);
        o58Var.getClass();
        o58Var.d.w(new rc0(o58Var, uuidFromString, 0));
        return 3;
    }
}
