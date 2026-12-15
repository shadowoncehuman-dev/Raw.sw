package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.akvelon.reactnativesmsuserconsent.ReactNativeSmsUserConsentModule;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bs6 extends BroadcastReceiver {
    public Activity a;
    public ReactNativeSmsUserConsentModule b;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ReactNativeSmsUserConsentModule reactNativeSmsUserConsentModule = this.b;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            reactNativeSmsUserConsentModule.handleError(new hl5(3, "Intent extras are null"));
            return;
        }
        Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
        if (status == null) {
            reactNativeSmsUserConsentModule.handleError(new hl5(3, "SMS retriever status is null"));
            return;
        }
        Intent intent2 = (Intent) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT");
        int i = status.x;
        if (i != 0) {
            if (i != 15) {
                return;
            }
            reactNativeSmsUserConsentModule.handleError(new hl5(4, "SMS was not retrieved in 5 minutes"));
        } else {
            try {
                this.a.startActivityForResult(intent2, 2);
            } catch (Exception unused) {
                reactNativeSmsUserConsentModule.handleError(new hl5(3, "'startActivityForResult' failed"));
            }
        }
    }
}
