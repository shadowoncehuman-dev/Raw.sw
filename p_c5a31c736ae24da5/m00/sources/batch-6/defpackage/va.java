package defpackage;

import expo.modules.notifications.notifications.channels.AndroidXNotificationsChannelsProvider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class va implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ AndroidXNotificationsChannelsProvider y;

    public /* synthetic */ va(AndroidXNotificationsChannelsProvider androidXNotificationsChannelsProvider, int i) {
        this.x = i;
        this.y = androidXNotificationsChannelsProvider;
    }

    public final Object invoke() {
        int i = this.x;
        AndroidXNotificationsChannelsProvider androidXNotificationsChannelsProvider = this.y;
        switch (i) {
            case 0:
                return AndroidXNotificationsChannelsProvider.d(androidXNotificationsChannelsProvider);
            case 1:
                return AndroidXNotificationsChannelsProvider.c(androidXNotificationsChannelsProvider);
            default:
                return AndroidXNotificationsChannelsProvider.b(androidXNotificationsChannelsProvider);
        }
    }
}
