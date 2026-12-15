package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kr3 extends Service implements gr3 {
    public final aw4 x;

    public kr3() {
        aw4 aw4Var = new aw4();
        aw4Var.x = new ir3(this);
        aw4Var.y = new Handler();
        this.x = aw4Var;
    }

    @Override // defpackage.gr3
    public final ir3 j() {
        return (ir3) this.x.x;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        aw4 aw4Var = this.x;
        aw4Var.getClass();
        aw4Var.g(uq3.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        aw4 aw4Var = this.x;
        aw4Var.getClass();
        aw4Var.g(uq3.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        aw4 aw4Var = this.x;
        aw4Var.getClass();
        aw4Var.g(uq3.ON_STOP);
        aw4Var.g(uq3.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        aw4 aw4Var = this.x;
        aw4Var.getClass();
        aw4Var.g(uq3.ON_START);
        super.onStart(intent, i);
    }
}
