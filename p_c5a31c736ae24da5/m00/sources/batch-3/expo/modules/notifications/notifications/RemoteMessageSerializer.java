package expo.modules.notifications.notifications;

import android.net.Uri;
import android.os.Bundle;
import defpackage.h16;
import defpackage.i16;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RemoteMessageSerializer {
    private static Bundle toBundle(h16 h16Var) {
        if (h16Var == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(ExpoNotificationBuilder.EXTRAS_BODY_KEY, h16Var.d);
        bundle.putStringArray("bodyLocalizationArgs", h16Var.f);
        bundle.putString("bodyLocalizationKey", h16Var.e);
        bundle.putString("channelId", h16Var.m);
        bundle.putString("clickAction", h16Var.l);
        bundle.putString("color", h16Var.k);
        bundle.putBoolean("usesDefaultLightSettings", h16Var.y);
        bundle.putBoolean("usesDefaultSound", h16Var.w);
        bundle.putBoolean("usesDefaultVibrateSettings", h16Var.x);
        Long l = h16Var.t;
        if (l != null) {
            bundle.putLong("eventTime", l.longValue());
        } else {
            bundle.putString("eventTime", null);
        }
        bundle.putString("icon", h16Var.g);
        if (h16Var.a() != null) {
            bundle.putString("imageUrl", h16Var.a().toString());
        } else {
            bundle.putString("imageUrl", null);
        }
        bundle.putIntArray("lightSettings", h16Var.s);
        Uri uri = h16Var.n;
        if (uri != null) {
            bundle.putString("link", uri.toString());
        } else {
            bundle.putString("link", null);
        }
        bundle.putBoolean("localOnly", h16Var.v);
        Integer num = h16Var.r;
        if (num != null) {
            bundle.putInt("notificationCount", num.intValue());
        } else {
            bundle.putString("notificationCount", null);
        }
        Integer num2 = h16Var.p;
        if (num2 != null) {
            bundle.putInt("notificationPriority", num2.intValue());
        } else {
            bundle.putString("notificationPriority", null);
        }
        bundle.putString("sound", h16Var.i);
        bundle.putBoolean("sticky", h16Var.u);
        bundle.putString("tag", h16Var.j);
        bundle.putString("ticker", h16Var.o);
        bundle.putString("title", h16Var.a);
        bundle.putStringArray("titleLocalizationArgs", h16Var.c);
        bundle.putString("titleLocalizationKey", h16Var.b);
        long[] jArr = h16Var.z;
        if (jArr != null) {
            bundle.putLongArray("vibrateTimings", jArr);
        }
        Integer num3 = h16Var.q;
        if (num3 != null) {
            bundle.putInt("visibility", num3.intValue());
            return bundle;
        }
        bundle.putString("visibility", null);
        return bundle;
    }

    private static Bundle toBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        bundle.putString("dataString", map.getOrDefault(ExpoNotificationBuilder.EXTRAS_BODY_KEY, null));
        return bundle;
    }

    public static Bundle toBundle(i16 i16Var) {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("collapseKey", i16Var.x.getString("collapse_key"));
        bundle.putBundle("data", toBundle((Map<String, String>) i16Var.b()));
        Bundle bundle2 = i16Var.x;
        bundle.putString("from", bundle2.getString("from"));
        bundle.putString("messageId", i16Var.c());
        bundle.putString("messageType", bundle2.getString("message_type"));
        bundle.putBundle(NotificationsService.NOTIFICATION_KEY, toBundle(i16Var.d()));
        String string = bundle2.getString("google.original_priority");
        if (string == null) {
            string = bundle2.getString("google.priority");
        }
        if ("high".equals(string)) {
            i = 1;
        } else {
            i = "normal".equals(string) ? 2 : 0;
        }
        bundle.putInt("originalPriority", i);
        bundle.putInt("priority", i16Var.f());
        bundle.putLong("sentTime", i16Var.g());
        bundle.putString("to", bundle2.getString("google.to"));
        bundle.putInt("ttl", i16Var.h());
        return bundle;
    }
}
