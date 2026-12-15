package expo.modules.notifications.notifications.channels;

import android.os.Trace;
import expo.modules.notifications.notifications.channels.managers.AndroidXNotificationsChannelGroupManager;
import expo.modules.notifications.notifications.channels.managers.AndroidXNotificationsChannelManager;
import expo.modules.notifications.notifications.channels.serializers.ExpoNotificationsChannelGroupSerializer;
import expo.modules.notifications.notifications.channels.serializers.ExpoNotificationsChannelSerializer;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lexpo/modules/notifications/notifications/channels/AndroidXNotificationsChannelsProvider;", "Lhf4;", "Lexpo/modules/notifications/notifications/channels/NotificationsChannelsProvider;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "Lexpo/modules/notifications/notifications/channels/managers/AndroidXNotificationsChannelGroupManager;", "groupManager$delegate", "Lkotlin/Lazy;", "getGroupManager", "()Lexpo/modules/notifications/notifications/channels/managers/AndroidXNotificationsChannelGroupManager;", "groupManager", "Lexpo/modules/notifications/notifications/channels/managers/AndroidXNotificationsChannelManager;", "channelManager$delegate", "getChannelManager", "()Lexpo/modules/notifications/notifications/channels/managers/AndroidXNotificationsChannelManager;", "channelManager", "Lexpo/modules/notifications/notifications/channels/serializers/ExpoNotificationsChannelSerializer;", "channelSerializer$delegate", "getChannelSerializer", "()Lexpo/modules/notifications/notifications/channels/serializers/ExpoNotificationsChannelSerializer;", "channelSerializer", "Lexpo/modules/notifications/notifications/channels/serializers/ExpoNotificationsChannelGroupSerializer;",
    "groupSerializer$delegate", "getGroupSerializer", "()Lexpo/modules/notifications/notifications/channels/serializers/ExpoNotificationsChannelGroupSerializer;", "groupSerializer", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class AndroidXNotificationsChannelsProvider extends hf4 implements NotificationsChannelsProvider {

    /* JADX INFO: renamed from: groupManager$delegate, reason: from kotlin metadata */
    private final Lazy groupManager = new z47(new va(this, 0));

    /* JADX INFO: renamed from: channelManager$delegate, reason: from kotlin metadata */
    private final Lazy channelManager = new z47(new va(this, 1));

    /* JADX INFO: renamed from: channelSerializer$delegate, reason: from kotlin metadata */
    private final Lazy channelSerializer = new z47(new u7(2));

    /* JADX INFO: renamed from: groupSerializer$delegate, reason: from kotlin metadata */
    private final Lazy groupSerializer = new z47(new va(this, 2));

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidXNotificationsChannelManager channelManager_delegate$lambda$2(AndroidXNotificationsChannelsProvider androidXNotificationsChannelsProvider) {
        return new AndroidXNotificationsChannelManager(androidXNotificationsChannelsProvider.getAppContext().b.f(), androidXNotificationsChannelsProvider.getGroupManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExpoNotificationsChannelSerializer channelSerializer_delegate$lambda$3() {
        return new ExpoNotificationsChannelSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidXNotificationsChannelGroupManager groupManager_delegate$lambda$1(AndroidXNotificationsChannelsProvider androidXNotificationsChannelsProvider) {
        return new AndroidXNotificationsChannelGroupManager(androidXNotificationsChannelsProvider.getAppContext().b.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExpoNotificationsChannelGroupSerializer groupSerializer_delegate$lambda$4(AndroidXNotificationsChannelsProvider androidXNotificationsChannelsProvider) {
        return new ExpoNotificationsChannelGroupSerializer(androidXNotificationsChannelsProvider.getChannelSerializer());
    }

    public mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", AndroidXNotificationsChannelsProvider.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = AndroidXNotificationsChannelsProviderKt.NotificationsChannelsProviderName;
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }

    @Override // expo.modules.notifications.notifications.channels.NotificationsChannelsProvider
    public AndroidXNotificationsChannelManager getChannelManager() {
        return (AndroidXNotificationsChannelManager) this.channelManager.getValue();
    }

    @Override // expo.modules.notifications.notifications.channels.NotificationsChannelsProvider
    public ExpoNotificationsChannelSerializer getChannelSerializer() {
        return (ExpoNotificationsChannelSerializer) this.channelSerializer.getValue();
    }

    @Override // expo.modules.notifications.notifications.channels.NotificationsChannelsProvider
    public AndroidXNotificationsChannelGroupManager getGroupManager() {
        return (AndroidXNotificationsChannelGroupManager) this.groupManager.getValue();
    }

    @Override // expo.modules.notifications.notifications.channels.NotificationsChannelsProvider
    public ExpoNotificationsChannelGroupSerializer getGroupSerializer() {
        return (ExpoNotificationsChannelGroupSerializer) this.groupSerializer.getValue();
    }
}
