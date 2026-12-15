package defpackage;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zn implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ cj2 y;

    public /* synthetic */ zn(cj2 cj2Var, int i) {
        this.x = i;
        this.y = cj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        cj2 cj2Var = this.y;
        switch (i) {
            case 0:
                ((Context) cj2Var.z).registerReceiver((ao) cj2Var.A, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                break;
            default:
                ((Context) cj2Var.z).unregisterReceiver((ao) cj2Var.A);
                break;
        }
    }
}
