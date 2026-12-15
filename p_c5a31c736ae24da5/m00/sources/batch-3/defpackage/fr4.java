package defpackage;

import android.content.Context;
import android.content.Intent;
import com.truecaller.android.sdk.oAuth.SdkOptionsDataBundle;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import com.truecaller.android.sdk.oAuth.TcOAuthError;
import com.truecaller.android.sdk.oAuth.a;
import com.truecaller.android.sdk.oAuth.clients.PartnerInformationV2;
import expo.modules.notifications.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fr4 extends yw {
    public final sw j;

    public fr4(Context context, String str, TcOAuthCallback tcOAuthCallback, sw swVar) {
        super(context, str, tcOAuthCallback, 1);
        this.j = swVar;
    }

    public final Intent h(xf2 xf2Var) {
        String strL = to.l(xf2Var);
        if (strL == null) {
            of7.n("Could not fetch application's signature");
            return null;
        }
        PartnerInformationV2 partnerInformationV2 = new PartnerInformationV2("3.2.1", this.d, xf2Var.getPackageName(), strL, this.e, xf2Var.getString(R.string.sdk_variant), xf2Var.getString(R.string.sdk_variant_version), this.i, this.g, this.h, this.f);
        sw swVar = this.j;
        int i = swVar.y;
        Intent intentA = (i & 2048) == 2048 ? kn6.a(xf2Var, "com.truecaller.android.sdk.intent.action.v2.oAuth") : null;
        if (intentA != null) {
            ArrayList arrayList = kn6.a;
        } else {
            intentA = kn6.a(xf2Var, "com.truecaller.android.sdk.intent.action.v1.oAuth");
        }
        if (intentA == null) {
            return null;
        }
        intentA.putExtra("truesdk_partner_info", partnerInformationV2);
        intentA.putExtra("truesdk_flags", i);
        SdkOptionsDataBundle sdkOptionsDataBundle = (SdkOptionsDataBundle) swVar.z;
        if (sdkOptionsDataBundle != null) {
            intentA.putExtra("truesdk_options_info", sdkOptionsDataBundle);
        }
        return intentA;
    }

    public final void i(xf2 xf2Var, TcOAuthError tcOAuthError) {
        int i = this.j.y & 64;
        TcOAuthCallback tcOAuthCallback = this.b;
        if (i != 64) {
            tcOAuthCallback.onFailure(tcOAuthError);
            return;
        }
        a aVar = a.b;
        String str = this.h;
        aVar.getClass();
        xs7 xs7Var = new xs7(this.a, this.d, tcOAuthCallback, true);
        sg6.c(xf2Var);
        tcOAuthCallback.onVerificationRequired(tcOAuthError);
        aVar.a = xs7Var;
        xs7Var.h = str;
    }
}
