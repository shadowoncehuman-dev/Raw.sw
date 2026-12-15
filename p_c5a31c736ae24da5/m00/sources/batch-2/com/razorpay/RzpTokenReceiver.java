package com.razorpay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RzpTokenReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String deviceToken = _$O0_o.getDeviceToken(context);
        Bundle resultExtras = getResultExtras(true);
        int flags = intent.getFlags();
        try {
            Intent intent2 = (Intent) intent.getExtras().get("forward");
            if (intent2.getComponent().getPackageName().equalsIgnoreCase("com.razorpay") && intent2.getComponent().getClassName().equalsIgnoreCase("com.razorpay.CheckoutActivity") && (flags & 1) == 0 && (flags & 2) == 0 && !TextUtils.isEmpty(deviceToken)) {
                JSONArray jSONArray = new JSONArray();
                String string = resultExtras.getString("device_token_info_list");
                if (string != null) {
                    try {
                        jSONArray = new JSONArray(string);
                    } catch (Exception unused) {
                    }
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("rzp_device_token", deviceToken);
                    jSONObject.put("card_saving_token_source", context.getPackageName());
                    jSONArray.put(jSONObject);
                } catch (Throwable unused2) {
                }
                resultExtras.putString("device_token_info_list", jSONArray.toString());
            }
        } catch (Exception unused3) {
        }
    }
}
