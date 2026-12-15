package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.testranker.android.R;
import com.truecaller.android.sdk.PartnerInformation;
import com.truecaller.android.sdk.legacy.ITrueCallback;
import com.truecaller.android.sdk.legacy.TrueError;
import com.truecaller.android.sdk.legacy.a;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bg7 extends h87 {
    public final qv4 h;

    public bg7(Context context, String str, ITrueCallback iTrueCallback, qv4 qv4Var) {
        super(context, str, iTrueCallback, 1);
        this.h = qv4Var;
    }

    public final Intent h(xf2 xf2Var) {
        Intent intentA;
        Intent intentA2;
        String strJ = qj8.j(xf2Var);
        if (strJ == null) {
            of7.n("Could not fetch application's signature");
            return null;
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = UUID.randomUUID().toString();
        }
        PartnerInformation partnerInformation = new PartnerInformation("2.9.0", this.d, xf2Var.getPackageName(), strJ, this.e, this.f, this.g, xf2Var.getString(R.string.sdk_variant), xf2Var.getString(R.string.sdk_variant_version));
        qv4 qv4Var = this.h;
        int i = qv4Var.x;
        if ((i & 8) == 8) {
            intentA = gn6.a(xf2Var, "com.truecaller.android.sdk.intent.action.v2.SHARE_PROFILE");
        } else {
            intentA = (i & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128 ? gn6.a(xf2Var, "com.truecaller.android.sdk.intent.action.v3.SHARE_PROFILE") : null;
        }
        if (intentA != null) {
            ArrayList arrayList = gn6.a;
            intentA2 = intentA;
        } else {
            intentA2 = gn6.a(xf2Var, "com.truecaller.android.sdk.intent.action.v1.SHARE_PROFILE");
        }
        if (intentA2 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        partnerInformation.writeToBundle(bundle);
        bundle.putParcelable("PARTNER_INFO_EXTRA", partnerInformation);
        intentA2.putExtra("PARTNERINFO_OTHER_NUMBER", true);
        intentA2.putExtra("truesdk flags", i);
        intentA2.putExtra("truesdk_consent_title", qv4Var.y);
        yy0 yy0Var = (yy0) qv4Var.z;
        if (yy0Var != null) {
            bundle.putInt("CUSTOMDATA_BTN_COLOR", yy0Var.x);
            bundle.putInt("CUSTOMDATA_BTN_TEXT_COLOR", yy0Var.y);
            bundle.putString("CUSTOMDATA_PRIVACY_URL", yy0Var.z);
            bundle.putString("CUSTOMDATA_TERMS_URL", yy0Var.A);
            bundle.putInt("CUSTOMDATA_CTA_TEXT_PREFIX_OPTION", yy0Var.D);
            bundle.putInt("CUSTOMDATA_LOGIN_TEXT_PREFIX_OPTION", yy0Var.B);
            bundle.putInt("CUSTOMDATA_LOGIN_TEXT_SUFFIX_OPTION", yy0Var.C);
        }
        intentA2.putExtras(bundle);
        return intentA2;
    }

    public final void i(xf2 xf2Var, int i) {
        if ((this.h.x & 32) != 32) {
            this.b.onFailureProfileShared(new TrueError(i));
            return;
        }
        a aVar = a.b;
        if (TextUtils.isEmpty(this.e)) {
            this.e = UUID.randomUUID().toString();
        }
        String str = this.e;
        ITrueCallback iTrueCallback = this.b;
        aVar.getClass();
        ws7 ws7Var = new ws7(this.a, this.d, iTrueCallback, true);
        sg6.c(xf2Var);
        iTrueCallback.onVerificationRequired(new TrueError(i));
        aVar.a = ws7Var;
        ws7Var.e = str;
    }
}
