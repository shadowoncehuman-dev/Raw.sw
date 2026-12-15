package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.akvelon.reactnativesmsuserconsent.ReactNativeSmsUserConsentModule;
import com.facebook.react.bridge.BaseActivityEventListener;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cs6 extends BaseActivityEventListener {
    public ReactNativeSmsUserConsentModule x;

    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        ReactNativeSmsUserConsentModule reactNativeSmsUserConsentModule = this.x;
        super.onActivityResult(activity, i, i2, intent);
        if (i != 2) {
            return;
        }
        if (i2 == -1) {
            reactNativeSmsUserConsentModule.handleSms(intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE"));
        } else {
            reactNativeSmsUserConsentModule.handleError(new hl5(5, "Consent was canceled"));
        }
    }
}
