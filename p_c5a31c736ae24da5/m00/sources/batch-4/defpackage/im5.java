package defpackage;

import android.content.Context;
import android.os.MessageQueue;
import com.razorpay.RazorpayInitializer$O$$;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class im5 implements MessageQueue.IdleHandler {
    public final /* synthetic */ Context a;

    public /* synthetic */ im5(Context context) {
        this.a = context;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return RazorpayInitializer$O$$.__o0Oo.c(this.a);
    }
}
