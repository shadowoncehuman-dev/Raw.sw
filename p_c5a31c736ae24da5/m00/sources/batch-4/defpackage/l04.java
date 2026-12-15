package defpackage;

import com.razorpay.MagicXActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class l04 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ MagicXActivity y;

    public /* synthetic */ l04(MagicXActivity magicXActivity, int i) {
        this.x = i;
        this.y = magicXActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        MagicXActivity magicXActivity = this.y;
        switch (i) {
            case 0:
                MagicXActivity.a(magicXActivity);
                break;
            case 1:
                MagicXActivity.b(magicXActivity);
                break;
            default:
                MagicXActivity._.O0_o.a(magicXActivity);
                break;
        }
    }
}
