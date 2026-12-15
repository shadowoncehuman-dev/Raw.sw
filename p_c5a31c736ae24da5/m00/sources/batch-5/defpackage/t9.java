package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t9 extends BroadcastReceiver {
    public boolean a = false;
    public Boolean b;
    public final /* synthetic */ u9 c;

    public t9(u9 u9Var) {
        this.c = u9Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        String action = intent == null ? null : intent.getAction();
        if ("com.amazon.tv.networkmonitor.INTERNET_DOWN".equals(action)) {
            z = false;
        } else if (!"com.amazon.tv.networkmonitor.INTERNET_UP".equals(action)) {
            return;
        } else {
            z = true;
        }
        Boolean bool = this.b;
        if (bool == null || bool.booleanValue() != z) {
            this.b = Boolean.valueOf(z);
            lm4 lm4Var = ((fm4) this.c.A).a;
            ((gq0) lm4Var).i = Boolean.valueOf(z);
            lm4Var.c(((gq0) lm4Var).f, ((gq0) lm4Var).g, ((gq0) lm4Var).h);
        }
    }
}
