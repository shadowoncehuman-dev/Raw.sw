package expo.modules.notifications.notifications;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.util.Log;
import expo.modules.notifications.notifications.channels.InvalidVibrationPatternException;
import expo.modules.notifications.notifications.enums.NotificationPriority;
import expo.modules.notifications.notifications.model.NotificationContent;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ArgumentsNotificationContentBuilder extends NotificationContent.Builder {
    private static final String AUTO_DISMISS_KEY = "autoDismiss";
    private static final String BADGE_KEY = "badge";
    private static final String BODY_KEY = "data";
    private static final String CATEGORY_IDENTIFIER_KEY = "categoryIdentifier";
    private static final String COLOR_KEY = "color";
    private static final String PRIORITY_KEY = "priority";
    private static final String SOUND_KEY = "sound";
    private static final String STICKY_KEY = "sticky";
    private static final String SUBTITLE_KEY = "subtitle";
    private static final String TEXT_KEY = "body";
    private static final String THREAD_IDENTIFIER_KEY = "threadIdentifier";
    private static final String TITLE_KEY = "title";
    private static final String VIBRATE_KEY = "vibrate";
    private SoundResolver mSoundResolver;

    public ArgumentsNotificationContentBuilder(Context context) {
        this.mSoundResolver = new SoundResolver(context);
    }

    public boolean getAutoDismiss(ev5 ev5Var) {
        return ((d14) ev5Var).a(AUTO_DISMISS_KEY, true);
    }

    public Number getBadgeCount(ev5 ev5Var) {
        if (!((d14) ev5Var).a.containsKey(BADGE_KEY)) {
            return null;
        }
        Object obj = ((d14) ev5Var).a.get(BADGE_KEY);
        return Integer.valueOf(obj instanceof Number ? ((Number) obj).intValue() : 0);
    }

    public JSONObject getBody(ev5 ev5Var) {
        try {
            ev5Var.getClass();
            Object obj = ((d14) ev5Var).a.get(BODY_KEY);
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                return new JSONObject(map);
            }
        } catch (NullPointerException unused) {
        }
        return null;
    }

    public String getCategoryId(ev5 ev5Var) {
        return ((d14) ev5Var).b(CATEGORY_IDENTIFIER_KEY, null);
    }

    public Number getColor(ev5 ev5Var) {
        try {
            if (((d14) ev5Var).a.containsKey(COLOR_KEY)) {
                return Integer.valueOf(Color.parseColor(ev5Var.getString(COLOR_KEY)));
            }
            return null;
        } catch (IllegalArgumentException unused) {
            Log.e("expo-notifications", "Could not parse color passed in notification.");
            return null;
        }
    }

    public String getGroup(ev5 ev5Var) {
        return ((d14) ev5Var).b(THREAD_IDENTIFIER_KEY, null);
    }

    public NotificationPriority getPriority(ev5 ev5Var) {
        return NotificationPriority.fromEnumValue(ev5Var.getString(PRIORITY_KEY));
    }

    public Uri getSound(ev5 ev5Var) {
        return this.mSoundResolver.resolve(ev5Var.getString("sound"));
    }

    public boolean getSticky(ev5 ev5Var) {
        return ((d14) ev5Var).a(STICKY_KEY, false);
    }

    public long[] getVibrationPattern(ev5 ev5Var) {
        try {
            ev5Var.getClass();
            Object obj = ((d14) ev5Var).a.get(VIBRATE_KEY);
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                long[] jArr = new long[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    if (!(list.get(i) instanceof Number)) {
                        throw new InvalidVibrationPatternException(i, list.get(i));
                    }
                    jArr[i] = ((Number) list.get(i)).longValue();
                }
                return jArr;
            }
        } catch (InvalidVibrationPatternException e) {
            Log.w("expo-notifications", "Failed to set custom vibration pattern from the notification: " + e.getMessage());
        }
        return null;
    }

    public NotificationContent.Builder setPayload(ev5 ev5Var) {
        setTitle(ev5Var.getString(TITLE_KEY)).setSubtitle(ev5Var.getString(SUBTITLE_KEY)).setText(ev5Var.getString("body")).setBody(getBody(ev5Var)).setPriority(getPriority(ev5Var)).setBadgeCount(getBadgeCount(ev5Var)).setColor(getColor(ev5Var)).setAutoDismiss(getAutoDismiss(ev5Var)).setCategoryId(getCategoryId(ev5Var)).setSticky(getSticky(ev5Var)).setGroup(getGroup(ev5Var));
        if (shouldPlayDefaultSound(ev5Var)) {
            useDefaultSound();
        } else {
            setSound(getSound(ev5Var));
        }
        if (shouldUseDefaultVibrationPattern(ev5Var)) {
            useDefaultVibrationPattern();
            return this;
        }
        setVibrationPattern(getVibrationPattern(ev5Var));
        return this;
    }

    public boolean shouldPlayDefaultSound(ev5 ev5Var) {
        if (((d14) ev5Var).a.get("sound") instanceof Boolean) {
            return ev5Var.getBoolean("sound");
        }
        return getSound(ev5Var) == null;
    }

    public boolean shouldUseDefaultVibrationPattern(ev5 ev5Var) {
        return !((d14) ev5Var).a(VIBRATE_KEY, true);
    }
}
