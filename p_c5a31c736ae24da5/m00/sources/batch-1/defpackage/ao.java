package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ao extends BroadcastReceiver {
    public final rx1 a;
    public final p57 b;
    public final /* synthetic */ cj2 c;

    public ao(cj2 cj2Var, p57 p57Var, rx1 rx1Var) {
        this.c = cj2Var;
        this.b = p57Var;
        this.a = rx1Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.c(new ta(3, this));
        }
    }
}
