package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mr5 {
    public static final mr5 b;
    public JSONObject a;

    static {
        mr5 mr5Var = new mr5();
        try {
            mr5Var.a = new JSONObject("{\"analytics_auto_collection_enabled\":true,\"google_analytics_automatic_screen_reporting_enabled\":false,\"messaging_android_notification_channel_id\":\"default\",\"messaging_android_notification_color\":\"@color/notification_icon_color\"}");
        } catch (JSONException unused) {
        }
        b = mr5Var;
    }
}
