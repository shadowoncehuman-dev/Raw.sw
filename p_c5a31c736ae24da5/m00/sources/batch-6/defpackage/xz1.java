package defpackage;

import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.appmetrics.AppMetricsPackage;
import expo.modules.constants.ConstantsService;
import expo.modules.core.BasePackage;
import expo.modules.imageloader.ImageLoaderService;
import expo.modules.kotlin.edgeToEdge.EdgeToEdgePackage;
import expo.modules.kotlin.services.Service;
import expo.modules.linking.ExpoLinkingPackage;
import expo.modules.localization.LocalizationPackage;
import expo.modules.logbox.ExpoLogBoxPackage;
import expo.modules.notifications.NotificationsPackage;
import expo.modules.notifications.badge.BadgeModule;
import expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule;
import expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule;
import expo.modules.notifications.notifications.channels.AndroidXNotificationsChannelsProvider;
import expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule;
import expo.modules.notifications.notifications.channels.NotificationChannelManagerModule;
import expo.modules.notifications.notifications.emitting.NotificationsEmitter;
import expo.modules.notifications.notifications.handling.NotificationsHandler;
import expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule;
import expo.modules.notifications.notifications.scheduling.NotificationScheduler;
import expo.modules.notifications.permissions.NotificationPermissionsModule;
import expo.modules.notifications.serverregistration.ServerRegistrationModule;
import expo.modules.notifications.tokens.PushTokenModule;
import expo.modules.notifications.topics.TopicSubscriptionModule;
import expo.modules.sharing.SharingPackage;
import expo.modules.statusbar.StatusBarPackage;
import expo.modules.updates.UpdatesModule;
import expo.modules.updates.UpdatesPackage;
import expo.modules.webbrowser.WebBrowserPackage;
import io.sentry.react.expo.SentryExpoPackage;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xz1 implements yf4 {
    public static final wz1 Companion = new wz1();
    public static final List a = hl0.T(new nz4[]{new ExpoLogBoxPackage(), new SentryExpoPackage(), new AppMetricsPackage(), new ExpoLinkingPackage(), new LocalizationPackage(), new ReactAdapterPackage(), new BasePackage(), new EdgeToEdgePackage(), new NotificationsPackage(), new SharingPackage(), new StatusBarPackage(), new UpdatesPackage(), new WebBrowserPackage()});
    public static final Map b = x14.U(new Pair[]{new Pair(vk1.class, null), new Pair(ai.class, null), new Pair(wy1.class, null), new Pair(wi.class, null), new Pair(zl.class, null), new Pair(bq.class, null), new Pair(t20.class, null), new Pair(lj0.class, null), new Pair(qq0.class, null), new Pair(d9.class, null), new Pair(bh1.class, null), new Pair(vo1.class, null), new Pair(d72.class, null), new Pair(n62.class, null), new Pair(uc2.class, null), new Pair(od2.class, null), new Pair(kz1.class, null), new Pair(y03.class, null), new Pair(n13.class, null), new Pair(qk3.class, null), new Pair(tr3.class, null), new Pair(sz1.class, null), new Pair(xv3.class, null), new Pair(um4.class, null), new Pair(BadgeModule.class, null), new Pair(ExpoBackgroundNotificationTasksModule.class, null), new Pair(ExpoNotificationCategoriesModule.class, null), new Pair(NotificationChannelGroupManagerModule.class, null), new Pair(NotificationChannelManagerModule.class, null), new Pair(NotificationsEmitter.class, null), new Pair(NotificationsHandler.class, null), new Pair(NotificationPermissionsModule.class, null), new Pair(ExpoNotificationPresentationModule.class, null), new Pair(NotificationScheduler.class, null), new Pair(ServerRegistrationModule.class, null), new Pair(PushTokenModule.class, null), new Pair(TopicSubscriptionModule.class, null), new Pair(AndroidXNotificationsChannelsProvider.class, null), new Pair(fv4.class, null), new Pair(g02.class, null), new Pair(ne6.class, null), new Pair(ef6.class, null), new Pair(wh6.class, null), new Pair(jo6.class, null), new Pair(ku6.class, null), new Pair(yu6.class, null), new Pair(UpdatesModule.class, null), new Pair(su7.class, null), new Pair(g18.class, null), new Pair(fq4.class, null), new Pair(a55.class, null)});

    public static final List<nz4> getPackageList() {
        Companion.getClass();
        return a;
    }

    public Map<Class<? extends hf4>, String> getModulesMap() {
        return b;
    }

    public List<Class<? extends Service>> getServices() {
        return hl0.T(new Class[]{ConstantsService.class, ImageLoaderService.class});
    }
}
