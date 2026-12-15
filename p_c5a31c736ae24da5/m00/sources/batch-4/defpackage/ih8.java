package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ih8 extends BroadcastReceiver {
    public final fp8 a;
    public boolean b;
    public boolean c;

    public ih8(fp8 fp8Var) {
        lq7.l(fp8Var);
        this.a = fp8Var;
    }

    public final void a() {
        fp8 fp8Var = this.a;
        fp8Var.k0();
        fp8Var.z().f1();
        fp8Var.z().f1();
        if (this.b) {
            fp8Var.q().L.b("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                fp8Var.I.x.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                fp8Var.q().D.c(e, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        fp8 fp8Var = this.a;
        fp8Var.k0();
        String action = intent.getAction();
        fp8Var.q().L.c(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            fp8Var.q().G.c(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        dh8 dh8Var = fp8Var.y;
        fp8.R(dh8Var);
        boolean zA1 = dh8Var.A1();
        if (this.c != zA1) {
            this.c = zA1;
            fp8Var.z().p1(new d97(this, zA1));
        }
    }
}
