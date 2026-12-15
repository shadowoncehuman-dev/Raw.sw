package expo.modules.notifications.notifications.channels;

import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lexpo/modules/notifications/notifications/channels/NotificationsChannelProviderAccessor;", "", "Ltf4;", "registry", "Lexpo/modules/notifications/notifications/channels/NotificationsChannelsProvider;", "getChannelProvider", "(Ltf4;)Lexpo/modules/notifications/notifications/channels/NotificationsChannelsProvider;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public interface NotificationsChannelProviderAccessor {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static NotificationsChannelsProvider getChannelProvider(NotificationsChannelProviderAccessor notificationsChannelProviderAccessor, tf4 tf4Var) {
            tf4Var.getClass();
            return NotificationsChannelProviderAccessor.super.getChannelProvider(tf4Var);
        }
    }

    default NotificationsChannelsProvider getChannelProvider(tf4 registry) {
        registry.getClass();
        qf4 qf4Var = (qf4) registry.y.get(AndroidXNotificationsChannelsProviderKt.NotificationsChannelsProviderName);
        Object obj = qf4Var != null ? qf4Var.a : null;
        obj.getClass();
        return (NotificationsChannelsProvider) obj;
    }
}
