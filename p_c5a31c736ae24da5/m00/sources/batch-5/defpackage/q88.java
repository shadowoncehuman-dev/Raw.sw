package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q88 extends nm5 {
    public final Context b;
    public final /* synthetic */ vo2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q88(vo2 vo2Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 1);
        this.c = vo2Var;
        this.b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = wo2.a;
        vo2 vo2Var = this.c;
        Context context = this.b;
        int iB = vo2Var.b(context, i2);
        if (vo2Var.d(iB)) {
            Intent intentA = vo2Var.a(iB, context, "n");
            vo2Var.h(context, iB, intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, 201326592));
        }
    }
}
