package defpackage;

import android.content.Context;
import com.razorpay.CoreInitializer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ru0 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ CoreInitializer y;
    public final /* synthetic */ Context z;

    public /* synthetic */ ru0(CoreInitializer coreInitializer, Context context, int i) {
        this.x = i;
        this.y = coreInitializer;
        this.z = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Context context = this.z;
        CoreInitializer coreInitializer = this.y;
        switch (i) {
            case 0:
                CoreInitializer.b(coreInitializer, context);
                break;
            default:
                CoreInitializer.a(coreInitializer, context);
                break;
        }
    }
}
