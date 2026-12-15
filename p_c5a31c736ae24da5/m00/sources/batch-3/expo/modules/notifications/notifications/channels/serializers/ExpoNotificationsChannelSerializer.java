package expo.modules.notifications.notifications.channels.serializers;

import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import expo.modules.notifications.notifications.enums.AudioContentType;
import expo.modules.notifications.notifications.enums.AudioUsage;
import expo.modules.notifications.notifications.enums.NotificationImportance;
import expo.modules.notifications.notifications.enums.NotificationVisibility;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ExpoNotificationsChannelSerializer implements NotificationsChannelSerializer {
    private String toString(Uri uri) {
        if (uri == null) {
            return null;
        }
        return Settings.System.DEFAULT_NOTIFICATION_URI.equals(uri) ? "default" : "custom";
    }

    public String getChannelId(NotificationChannel notificationChannel) {
        return ja1.z(notificationChannel);
    }

    public String getGroupId(NotificationChannel notificationChannel) {
        return ja1.m(notificationChannel);
    }

    @Override // expo.modules.notifications.notifications.channels.serializers.NotificationsChannelSerializer
    public Bundle toBundle(NotificationChannel notificationChannel) {
        Bundle bundle = new Bundle();
        bundle.putString("id", getChannelId(notificationChannel));
        bundle.putString("name", ja1.k(notificationChannel).toString());
        bundle.putInt("importance", NotificationImportance.fromNativeValue(b02.a(notificationChannel)).getEnumValue());
        bundle.putBoolean("bypassDnd", b02.A(notificationChannel));
        bundle.putString("description", b02.i(notificationChannel));
        bundle.putString("groupId", getGroupId(notificationChannel));
        bundle.putString("lightColor", String.format("#%08x", Integer.valueOf(ja1.b(yx.i(b02.D(notificationChannel))))).toUpperCase());
        bundle.putInt("lockscreenVisibility", NotificationVisibility.fromNativeValue(ja1.a(notificationChannel)).getEnumValue());
        bundle.putBoolean("showBadge", ja1.u(notificationChannel));
        bundle.putString("sound", toString(ja1.i(notificationChannel)));
        bundle.putBundle("audioAttributes", toBundle(ja1.h(notificationChannel)));
        bundle.putLongArray("vibrationPattern", ja1.x(notificationChannel));
        bundle.putBoolean("enableLights", ja1.B(notificationChannel));
        bundle.putBoolean("enableVibrate", ja1.D(notificationChannel));
        return bundle;
    }

    private Bundle toBundle(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("usage", AudioUsage.fromNativeValue(audioAttributes.getUsage()).getEnumValue());
        bundle.putInt("contentType", AudioContentType.fromNativeValue(audioAttributes.getContentType()).getEnumValue());
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("requestHardwareAudioVideoSynchronization", (audioAttributes.getFlags() & 16) > 0);
        bundle2.putBoolean("enforceAudibility", (audioAttributes.getFlags() & 1) > 0);
        bundle.putBundle("flags", bundle2);
        return bundle;
    }
}
