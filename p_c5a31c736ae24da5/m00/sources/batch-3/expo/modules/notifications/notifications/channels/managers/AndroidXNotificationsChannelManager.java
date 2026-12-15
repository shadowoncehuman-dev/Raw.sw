package expo.modules.notifications.notifications.channels.managers;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import expo.modules.notifications.notifications.SoundResolver;
import expo.modules.notifications.notifications.channels.InvalidVibrationPatternException;
import expo.modules.notifications.notifications.enums.AudioContentType;
import expo.modules.notifications.notifications.enums.AudioUsage;
import expo.modules.notifications.notifications.enums.NotificationVisibility;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AndroidXNotificationsChannelManager implements NotificationsChannelManager {
    private final kq4 mNotificationManager;
    private NotificationsChannelGroupManager mNotificationsChannelGroupManager;
    private final SoundResolver mSoundResolver;

    public AndroidXNotificationsChannelManager(Context context, NotificationsChannelGroupManager notificationsChannelGroupManager) {
        this.mNotificationManager = new kq4(context);
        this.mSoundResolver = new SoundResolver(context);
        this.mNotificationsChannelGroupManager = notificationsChannelGroupManager;
    }

    public void configureChannelWithOptions(Object obj, ev5 ev5Var) {
        if (a.B(obj)) {
            NotificationChannel notificationChannelC = lo4.c(obj);
            if (((d14) ev5Var).a.containsKey("bypassDnd")) {
                a.D(notificationChannelC, ev5Var.getBoolean("bypassDnd"));
            }
            Map map = ((d14) ev5Var).a;
            if (map.containsKey("description")) {
                a.o(notificationChannelC, ev5Var.getString("description"));
            }
            if (map.containsKey("lightColor")) {
                a.m(notificationChannelC, Color.parseColor(ev5Var.getString("lightColor")));
            }
            if (map.containsKey("groupId")) {
                String string = ev5Var.getString("groupId");
                NotificationChannelGroup notificationChannelGroup = this.mNotificationsChannelGroupManager.getNotificationChannelGroup(string);
                if (notificationChannelGroup == null) {
                    NotificationsChannelGroupManager notificationsChannelGroupManager = this.mNotificationsChannelGroupManager;
                    d14 d14Var = new d14();
                    d14Var.a = new HashMap();
                    notificationChannelGroup = notificationsChannelGroupManager.createNotificationChannelGroup(string, string, d14Var);
                }
                a.z(notificationChannelC, a.i(notificationChannelGroup));
            }
            if (map.containsKey("lockscreenVisibility")) {
                Object obj2 = map.get("lockscreenVisibility");
                NotificationVisibility notificationVisibilityFromEnumValue = NotificationVisibility.fromEnumValue(obj2 instanceof Number ? ((Number) obj2).intValue() : 0);
                if (notificationVisibilityFromEnumValue != null) {
                    a.y(notificationChannelC, notificationVisibilityFromEnumValue.getNativeValue());
                }
            }
            if (map.containsKey("showBadge")) {
                a.p(notificationChannelC, ev5Var.getBoolean("showBadge"));
            }
            if (map.containsKey("sound") || map.containsKey("audioAttributes")) {
                Uri uriCreateSoundUriFromArguments = createSoundUriFromArguments(ev5Var);
                Object obj3 = map.get("audioAttributes");
                a.n(notificationChannelC, uriCreateSoundUriFromArguments, createAttributesFromArguments(obj3 instanceof Map ? new d14((Map) obj3) : null));
            }
            if (map.containsKey("vibrationPattern")) {
                Object obj4 = map.get("vibrationPattern");
                a.q(notificationChannelC, createVibrationPatternFromList(obj4 instanceof List ? (List) obj4 : null));
            }
            if (map.containsKey("enableLights")) {
                a.A(notificationChannelC, ev5Var.getBoolean("enableLights"));
            }
            if (map.containsKey("enableVibrate")) {
                a.C(notificationChannelC, ev5Var.getBoolean("enableVibrate"));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioAttributes createAttributesFromArguments(ev5 ev5Var) {
        if (ev5Var == null) {
            return null;
        }
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        Map map = ((d14) ev5Var).a;
        if (map.containsKey("usage")) {
            Object obj = map.get("usage");
            builder.setUsage(AudioUsage.fromEnumValue(obj instanceof Number ? ((Number) obj).intValue() : 0).getNativeValue());
        }
        if (map.containsKey("contentType")) {
            Object obj2 = map.get("contentType");
            builder.setContentType(AudioContentType.fromEnumValue(obj2 instanceof Number ? ((Number) obj2).intValue() : 0).getNativeValue());
        }
        if (map.containsKey("flags")) {
            Object obj3 = map.get("flags");
            d14 d14Var = obj3 instanceof Map ? new d14((Map) obj3) : null;
            d14Var.getClass();
            boolean zA = d14Var.a("enforceAudibility", false);
            int i = zA;
            if (d14Var.a("requestHardwareAudioVideoSynchronization", false)) {
                i = (zA ? 1 : 0) | 16;
            }
            builder.setFlags(i);
        }
        return builder.build();
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelManager
    public NotificationChannel createNotificationChannel(String str, CharSequence charSequence, int i, ev5 ev5Var) {
        NotificationChannel notificationChannelC = a.c(i, charSequence, str);
        configureChannelWithOptions(notificationChannelC, ev5Var);
        kq4 kq4Var = this.mNotificationManager;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            wd.c(kq4Var.b, notificationChannelC);
        } else {
            kq4Var.getClass();
        }
        kq4 kq4Var2 = this.mNotificationManager;
        if (i2 >= 26) {
            return wd.k(kq4Var2.b, str);
        }
        kq4Var2.getClass();
        return null;
    }

    public Uri createSoundUriFromArguments(ev5 ev5Var) {
        if (!((d14) ev5Var).a.containsKey("sound")) {
            return Settings.System.DEFAULT_NOTIFICATION_URI;
        }
        String string = ev5Var.getString("sound");
        if (string == null) {
            return null;
        }
        return this.mSoundResolver.resolve(string);
    }

    public long[] createVibrationPatternFromList(List list) {
        if (list == null) {
            return null;
        }
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            if (!(list.get(i) instanceof Number)) {
                throw new InvalidVibrationPatternException(i, list.get(i));
            }
            jArr[i] = ((Number) list.get(i)).longValue();
        }
        return jArr;
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelManager
    public boolean customSoundExists(ev5 ev5Var) {
        String string;
        if (((d14) ev5Var).a.containsKey("sound") && (string = ev5Var.getString("sound")) != null) {
            return this.mSoundResolver.resourceExists(string);
        }
        return true;
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelManager
    public void deleteNotificationChannel(String str) {
        kq4 kq4Var = this.mNotificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            wd.f(kq4Var.b, str);
        } else {
            kq4Var.getClass();
        }
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelManager
    public NotificationChannel getNotificationChannel(String str) {
        kq4 kq4Var = this.mNotificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            return wd.k(kq4Var.b, str);
        }
        kq4Var.getClass();
        return null;
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelManager
    public List<NotificationChannel> getNotificationChannels() {
        kq4 kq4Var = this.mNotificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            return wd.m(kq4Var.b);
        }
        kq4Var.getClass();
        return Collections.EMPTY_LIST;
    }
}
