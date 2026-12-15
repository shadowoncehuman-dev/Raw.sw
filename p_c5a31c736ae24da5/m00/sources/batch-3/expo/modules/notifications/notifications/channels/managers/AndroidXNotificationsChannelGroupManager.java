package expo.modules.notifications.notifications.channels.managers;

import android.app.NotificationChannelGroup;
import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AndroidXNotificationsChannelGroupManager implements NotificationsChannelGroupManager {
    private final kq4 mNotificationManager;

    public AndroidXNotificationsChannelGroupManager(Context context) {
        this.mNotificationManager = new kq4(context);
    }

    public void configureGroupWithOptions(Object obj, ev5 ev5Var) {
        if (a.x(obj)) {
            NotificationChannelGroup notificationChannelGroupD = lo4.d(obj);
            if (Build.VERSION.SDK_INT < 28 || !((d14) ev5Var).a.containsKey("description")) {
                return;
            }
            l5.j(notificationChannelGroupD, ev5Var.getString("description"));
        }
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelGroupManager
    public NotificationChannelGroup createNotificationChannelGroup(String str, CharSequence charSequence, ev5 ev5Var) {
        NotificationChannelGroup notificationChannelGroupD = a.d(str, charSequence);
        configureGroupWithOptions(notificationChannelGroupD, ev5Var);
        kq4 kq4Var = this.mNotificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            wd.d(kq4Var.b, notificationChannelGroupD);
            return notificationChannelGroupD;
        }
        kq4Var.getClass();
        return notificationChannelGroupD;
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelGroupManager
    public void deleteNotificationChannelGroup(String str) {
        kq4 kq4Var = this.mNotificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            wd.g(kq4Var.b, str);
        } else {
            kq4Var.getClass();
        }
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelGroupManager
    public NotificationChannelGroup getNotificationChannelGroup(String str) {
        List listL;
        kq4 kq4Var = this.mNotificationManager;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return lt0.f(kq4Var.b, str);
        }
        if (i < 26) {
            kq4Var.getClass();
            return null;
        }
        if (i >= 26) {
            listL = wd.l(kq4Var.b);
        } else {
            kq4Var.getClass();
            listL = Collections.EMPTY_LIST;
        }
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            NotificationChannelGroup notificationChannelGroupD = lo4.d(it.next());
            if (wd.j(notificationChannelGroupD).equals(str)) {
                return notificationChannelGroupD;
            }
        }
        return null;
    }

    @Override // expo.modules.notifications.notifications.channels.managers.NotificationsChannelGroupManager
    public List<NotificationChannelGroup> getNotificationChannelGroups() {
        kq4 kq4Var = this.mNotificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            return wd.l(kq4Var.b);
        }
        kq4Var.getClass();
        return Collections.EMPTY_LIST;
    }
}
