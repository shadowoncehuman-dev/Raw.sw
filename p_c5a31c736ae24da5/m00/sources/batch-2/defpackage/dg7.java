package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.truecaller.android.sdk.common.VerificationCallback;
import java.lang.ref.WeakReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dg7 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final WeakReference b;

    public dg7(VerificationCallback verificationCallback, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new WeakReference(verificationCallback);
                break;
            default:
                verificationCallback.getClass();
                this.b = new WeakReference(verificationCallback);
                break;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = this.a;
        WeakReference weakReference = this.b;
        switch (i) {
            case 0:
                context.getClass();
                intent.getClass();
                context.unregisterReceiver(this);
                Bundle extras = intent.getExtras();
                String string = extras != null ? extras.getString("tc-im-otp") : null;
                if (string != null) {
                    ys7 ys7Var = new ys7();
                    ys7Var.a(string, "otp");
                    VerificationCallback verificationCallback = (VerificationCallback) weakReference.get();
                    if (verificationCallback != null) {
                        verificationCallback.onRequestSuccess(10, ys7Var);
                    }
                }
                break;
            default:
                context.unregisterReceiver(this);
                if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                    Bundle extras2 = intent.getExtras();
                    if (((Status) extras2.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).x == 0) {
                        Matcher matcher = Pattern.compile("\\b\\d{6,}\\b").matcher((String) extras2.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE"));
                        ys7 ys7Var2 = new ys7();
                        if (matcher.find()) {
                            ys7Var2.a(matcher.group(), "otp");
                        }
                        if (weakReference.get() != null) {
                            ((VerificationCallback) weakReference.get()).onRequestSuccess(2, ys7Var2);
                        }
                    }
                }
                break;
        }
    }
}
