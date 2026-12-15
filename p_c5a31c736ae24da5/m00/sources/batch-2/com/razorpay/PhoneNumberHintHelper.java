package com.razorpay;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import defpackage.dz6;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.razorpay.o_$O$0$$, reason: from Kotlin metadata */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/razorpay/PhoneNumberHintHelper;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "triggerPhoneNumberHintApi", "(Landroid/app/Activity;)V", "", "resultCode", "Landroid/content/Intent;", "data", "Lcom/razorpay/PhoneNumberHintHelper$PhoneNumberResponse;", "onActivityResultReceived", "(Landroid/app/Activity;ILandroid/content/Intent;)Lcom/razorpay/PhoneNumberHintHelper$PhoneNumberResponse;", "Lvm2;", "request", "Lvm2;", "getRequest", "()Lvm2;", "PhoneNumberHintResponseStates", "PhoneNumberResponse", "checkout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PhoneNumberHintHelper {
    public static final PhoneNumberHintHelper INSTANCE = new PhoneNumberHintHelper();
    private static final vm2 request = new vm2(0);

    private PhoneNumberHintHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: triggerPhoneNumberHintApi$lambda-0, reason: not valid java name */
    public static final void m41triggerPhoneNumberHintApi$lambda0(Activity activity, PendingIntent pendingIntent) {
        activity.getClass();
        pendingIntent.getClass();
        try {
            AnalyticsUtil.trackEvent(AnalyticsEvent.PHONE_NUMBER_HINT_INTENT_LAUNCHED);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 102, null, 0, 0, 0, null);
        } catch (Exception unused) {
            AnalyticsUtil.trackEvent(AnalyticsEvent.PHONE_NUMBER_HINT_INTENT_LAUNCH_FAILED);
            Logger.e("Launching the PendingIntent failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: triggerPhoneNumberHintApi$lambda-1, reason: not valid java name */
    public static final void m42triggerPhoneNumberHintApi$lambda1(Exception exc) {
        exc.getClass();
        AnalyticsUtil.trackEvent(AnalyticsEvent.PHONE_NUMBER_HINT_INTENT_LAUNCH_FAILED);
        Logger.e("Phone Number Hint failed");
    }

    public final vm2 getRequest() {
        return request;
    }

    public final o_$O$0$$$_$O0_o onActivityResultReceived(Activity activity, int i, Intent intent) {
        activity.getClass();
        if (i != -1 || intent == null) {
            return new o_$O$0$$$_$O0_o(o_$O$0$$$O$$$__o0Oo.USER_DECLINED, null, "User declined the request");
        }
        try {
            new m98(activity, new ca8());
            String strC = m98.c(intent);
            Logger.d("Selected Phone Number: ".concat(strC));
            return !m17.s0(strC) ? new o_$O$0$$$_$O0_o(o_$O$0$$$O$$$__o0Oo.SUCCESS, strC, null) : new o_$O$0$$$_$O0_o(o_$O$0$$$O$$$__o0Oo.FAILED_TO_FETCH_NUMBER, null, "Unable to fetch contact details.");
        } catch (zd e) {
            Log.e("PhoneHint", "Error extracting phone number", e);
            o_$O$0$$$O$$$__o0Oo o__o_0___o_____o0oo = o_$O$0$$$O$$$__o0Oo.FAILED;
            String message = e.getMessage();
            if (message == null) {
                message = "Something went wrong.";
            }
            return new o_$O$0$$$_$O0_o(o__o_0___o_____o0oo, null, message);
        }
    }

    public final void triggerPhoneNumberHintApi(Activity activity) {
        activity.getClass();
        m98 m98Var = new m98(activity, new ca8());
        vm2 vm2Var = request;
        lq7.l(vm2Var);
        f40 f40Var = new f40(3);
        f40Var.c = true;
        f40Var.e = new v22[]{bj2.e};
        f40Var.d = new dz6(m98Var, vm2Var);
        f40Var.b = 1653;
        or8 or8VarB = m98Var.b(0, f40Var.a());
        k84 k84Var = new k84(25, activity);
        or8VarB.getClass();
        h30 h30Var = y77.a;
        or8VarB.c(h30Var, k84Var);
        or8VarB.b(h30Var, new of7(13));
    }
}
