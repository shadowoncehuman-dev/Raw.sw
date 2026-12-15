package expo.modules.notifications.notifications.presentation.builders;

import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.provider.Settings;
import android.util.Log;
import expo.modules.notifications.notifications.SoundResolver;
import expo.modules.notifications.notifications.enums.NotificationPriority;
import expo.modules.notifications.notifications.interfaces.INotificationContent;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationAction;
import expo.modules.notifications.notifications.model.NotificationBehaviorRecord;
import expo.modules.notifications.notifications.model.NotificationCategory;
import expo.modules.notifications.notifications.model.NotificationRequest;
import expo.modules.notifications.notifications.model.NotificationResponse;
import expo.modules.notifications.notifications.model.TextInputNotificationAction;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.notifications.service.delegates.SharedPreferencesNotificationCategoriesStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u0005\b\u0016\u0018\u0000 82\u00020\u0001:\u00018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001eH\u0004¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b\"\u0010#J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020$H\u0004¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010-\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u00101\u001a\u0004\u0018\u00010.8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020*8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010,R\u0016\u00107\u001a\u0004\u0018\u0001048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"},
    d2 = {"Lexpo/modules/notifications/notifications/presentation/builders/ExpoNotificationBuilder;", "Lexpo/modules/notifications/notifications/presentation/builders/BaseNotificationBuilder;", "Landroid/content/Context;", "context", "Lexpo/modules/notifications/notifications/model/Notification;", NotificationsService.NOTIFICATION_KEY, "Lexpo/modules/notifications/service/delegates/SharedPreferencesNotificationCategoriesStore;", "store", "<init>", "(Landroid/content/Context;Lexpo/modules/notifications/notifications/model/Notification;Lexpo/modules/notifications/service/delegates/SharedPreferencesNotificationCategoriesStore;)V", "Lexpo/modules/notifications/notifications/interfaces/INotificationContent;", "content", "Lcq4;", "builder", "", "applySoundsAndVibrations", "(Lexpo/modules/notifications/notifications/interfaces/INotificationContent;Lcq4;)V", "", "shouldPlaySound", "()Z", "shouldVibrate", "", "categoryIdentifier", "addActionsToBuilder", "(Lcq4;Ljava/lang/String;)V", "Lexpo/modules/notifications/notifications/model/NotificationAction;", "action", "Lyp4;", "buildButtonAction", "(Lexpo/modules/notifications/notifications/model/NotificationAction;)Lyp4;", "Lexpo/modules/notifications/notifications/model/TextInputNotificationAction;", "buildTextInputAction", "(Lexpo/modules/notifications/notifications/model/TextInputNotificationAction;)Lyp4;", "Landroid/app/Notification;", "build", "(Lrt0;)Ljava/lang/Object;", "Lexpo/modules/notifications/notifications/model/NotificationRequest;", "request", "", "marshallNotificationRequest", "(Lexpo/modules/notifications/notifications/model/NotificationRequest;)[B", "Lexpo/modules/notifications/service/delegates/SharedPreferencesNotificationCategoriesStore;", "", "getPriority", "()I", "priority", "Landroid/graphics/Bitmap;", "getLargeIcon", "()Landroid/graphics/Bitmap;", "largeIcon", "getIcon", "icon", "", "getColor", "()Ljava/lang/Number;", "color", "Companion", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE},
    xi = 48)
public class ExpoNotificationBuilder extends BaseNotificationBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRAS_BODY_KEY = "body";
    public static final String EXTRAS_MARSHALLED_NOTIFICATION_REQUEST_KEY = "expo.notification_request";
    public static final String META_DATA_DEFAULT_COLOR_KEY = "expo.modules.notifications.default_notification_color";
    public static final String META_DATA_DEFAULT_ICON_KEY = "expo.modules.notifications.default_notification_icon";
    public static final String META_DATA_LARGE_ICON_KEY = "expo.modules.notifications.large_notification_icon";
    private final SharedPreferencesNotificationCategoriesStore store;

    /* JADX INFO: renamed from: expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder$build$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    @y41(c = "expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder", f = "ExpoNotificationBuilder.kt", l = {156}, m = "build$suspendImpl")
    public static final class AnonymousClass1 extends tt0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(rt0<? super AnonymousClass1> rt0Var) {
            super(rt0Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExpoNotificationBuilder.build$suspendImpl(ExpoNotificationBuilder.this, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoNotificationBuilder(Context context, Notification notification, SharedPreferencesNotificationCategoriesStore sharedPreferencesNotificationCategoriesStore) {
        super(context, notification);
        context.getClass();
        notification.getClass();
        sharedPreferencesNotificationCategoriesStore.getClass();
        this.store = sharedPreferencesNotificationCategoriesStore;
    }

    private final void applySoundsAndVibrations(INotificationContent content, cq4 builder) {
        boolean zShouldPlaySound = shouldPlaySound();
        boolean zShouldVibrate = shouldVibrate();
        if (!zShouldPlaySound && !zShouldVibrate) {
            builder.x = true;
        }
        if (Build.VERSION.SDK_INT < 26) {
            boolean z = false;
            boolean z2 = zShouldPlaySound && content.getShouldPlayDefaultSound();
            if (zShouldVibrate && content.getShouldUseDefaultVibrationPattern()) {
                z = true;
            }
            if (z && z2) {
                builder.c(-1);
                return;
            }
            if (zShouldPlaySound) {
                if (content.getSoundName() != null) {
                    builder.f(new SoundResolver(getContext()).resolve(content.getSoundName()));
                } else if (z2) {
                    builder.c(1);
                    builder.f(Settings.System.DEFAULT_NOTIFICATION_URI);
                }
            }
            if (zShouldVibrate) {
                long[] vibrationPattern = content.getVibrationPattern();
                if (vibrationPattern != null) {
                    builder.w.vibrate = vibrationPattern;
                } else if (z) {
                    builder.c(2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static Object build$suspendImpl(ExpoNotificationBuilder expoNotificationBuilder, rt0<? super android.app.Notification> rt0Var) {
        AnonymousClass1 anonymousClass1;
        cq4 cq4VarCreateBuilder;
        cq4 cq4Var;
        if (rt0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) rt0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = expoNotificationBuilder.new AnonymousClass1(rt0Var);
            }
        } else {
            anonymousClass1 = expoNotificationBuilder.new AnonymousClass1(rt0Var);
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            tn2.C(obj);
            cq4VarCreateBuilder = expoNotificationBuilder.createBuilder();
            cq4VarCreateBuilder.w.icon = expoNotificationBuilder.getIcon();
            cq4VarCreateBuilder.j = expoNotificationBuilder.getPriority();
            INotificationContent notificationContent = expoNotificationBuilder.getNotificationContent();
            cq4VarCreateBuilder.d(16, notificationContent.isAutoDismiss());
            cq4VarCreateBuilder.d(2, notificationContent.isSticky());
            cq4VarCreateBuilder.e = cq4.b(notificationContent.getTitle());
            cq4VarCreateBuilder.f = cq4.b(notificationContent.getText());
            cq4VarCreateBuilder.m = cq4.b(notificationContent.getSubText());
            bq4 bq4Var = new bq4(0);
            bq4Var.A = cq4.b(notificationContent.getText());
            cq4VarCreateBuilder.g(bq4Var);
            Number color = expoNotificationBuilder.getColor();
            if (color != null) {
                cq4VarCreateBuilder.r = color.intValue();
            }
            Number badgeCount = expoNotificationBuilder.getNotificationContent().getBadgeCount();
            if (badgeCount != null) {
                cq4VarCreateBuilder.i = badgeCount.intValue();
            }
            String categoryId = expoNotificationBuilder.getNotificationContent().getCategoryId();
            if (categoryId != null) {
                expoNotificationBuilder.addActionsToBuilder(cq4VarCreateBuilder, categoryId);
            }
            expoNotificationBuilder.applySoundsAndVibrations(notificationContent, cq4VarCreateBuilder);
            String group = notificationContent.getGroup();
            if (group != null) {
                cq4VarCreateBuilder.n = group;
                cq4VarCreateBuilder.w.deleteIntent = NotificationsService.INSTANCE.createGroupedNotificationDeletedIntent(expoNotificationBuilder.getContext(), expoNotificationBuilder.getNotification());
            }
            if (notificationContent.getBody() != null) {
                if (cq4VarCreateBuilder.q == null) {
                    cq4VarCreateBuilder.q = new Bundle();
                }
                Bundle bundle = cq4VarCreateBuilder.q;
                bundle.getClass();
                bundle.putString(EXTRAS_BODY_KEY, String.valueOf(notificationContent.getBody()));
                cq4VarCreateBuilder.q = bundle;
            }
            Bundle bundle2 = new Bundle();
            NotificationRequest notificationRequest = expoNotificationBuilder.getNotification().getNotificationRequest();
            notificationRequest.getClass();
            bundle2.putByteArray(EXTRAS_MARSHALLED_NOTIFICATION_REQUEST_KEY, expoNotificationBuilder.marshallNotificationRequest(notificationRequest));
            Bundle bundle3 = cq4VarCreateBuilder.q;
            if (bundle3 == null) {
                cq4VarCreateBuilder.q = new Bundle(bundle2);
            } else {
                bundle3.putAll(bundle2);
            }
            cq4VarCreateBuilder.g = NotificationsService.INSTANCE.createNotificationResponseIntent(expoNotificationBuilder.getContext(), expoNotificationBuilder.getNotification(), new NotificationAction(NotificationResponse.DEFAULT_ACTION_IDENTIFIER, null, true));
            if (expoNotificationBuilder.getNotificationContent().containsImage()) {
                INotificationContent notificationContent2 = expoNotificationBuilder.getNotificationContent();
                Context context = expoNotificationBuilder.getContext();
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = cq4VarCreateBuilder;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 1;
                Object image = notificationContent2.getImage(context, anonymousClass1);
                Object obj2 = ov0.x;
                if (image == obj2) {
                    return obj2;
                }
                obj = image;
                cq4Var = cq4VarCreateBuilder;
            } else {
                cq4VarCreateBuilder.e(expoNotificationBuilder.getLargeIcon());
            }
            android.app.Notification notificationA = cq4VarCreateBuilder.a();
            notificationA.getClass();
            return notificationA;
        }
        if (i2 != 1) {
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        cq4Var = (cq4) anonymousClass1.L$1;
        tn2.C(obj);
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            cq4Var.e(bitmap);
        }
        cq4VarCreateBuilder = cq4Var;
        android.app.Notification notificationA2 = cq4VarCreateBuilder.a();
        notificationA2.getClass();
        return notificationA2;
    }

    private final int getPriority() {
        NotificationPriority priority = getNotificationContent().getPriority();
        NotificationBehaviorRecord notificationBehavior = getNotificationBehavior();
        if (notificationBehavior == null) {
            if (priority != null) {
                return priority.getNativeValue();
            }
            return 1;
        }
        NotificationPriority priorityOverride = notificationBehavior.getPriorityOverride();
        if (priorityOverride != null) {
            return priorityOverride.getNativeValue();
        }
        if (priority == null) {
            priority = NotificationPriority.DEFAULT;
        }
        int nativeValue = priority.getNativeValue();
        return (int) (notificationBehavior.getShouldPresentAlert() ? Math.max(1.0d, nativeValue) : Math.min(0.0d, nativeValue));
    }

    public static final Bitmap largeIconFromManifest(Context context) {
        return INSTANCE.largeIconFromManifest(context);
    }

    private final boolean shouldPlaySound() {
        NotificationBehaviorRecord notificationBehavior = getNotificationBehavior();
        return (notificationBehavior != null ? notificationBehavior.getShouldPlaySound() : true) && (getNotificationContent().getShouldPlayDefaultSound() || getNotificationContent().getSoundName() != null);
    }

    private final boolean shouldVibrate() {
        NotificationBehaviorRecord notificationBehavior = getNotificationBehavior();
        return (notificationBehavior != null ? notificationBehavior.getShouldPlaySound() : true) && (getNotificationContent().getShouldUseDefaultVibrationPattern() || getNotificationContent().getVibrationPattern() != null);
    }

    public void addActionsToBuilder(cq4 builder, String categoryIdentifier) {
        List<NotificationAction> actions;
        builder.getClass();
        ArrayList arrayList = builder.b;
        categoryIdentifier.getClass();
        try {
            NotificationCategory notificationCategory = this.store.getNotificationCategory(categoryIdentifier);
            if (notificationCategory != null) {
                actions = notificationCategory.getActions();
                actions.getClass();
            } else {
                actions = dr1.x;
            }
        } catch (IOException e) {
            Log.e("expo-notifications", String.format("Could not read category with identifier: %s. %s", Arrays.copyOf(new Object[]{categoryIdentifier, e.getMessage()}, 2)));
        } catch (ClassNotFoundException e2) {
            Log.e("expo-notifications", String.format("Could not read category with identifier: %s. %s", Arrays.copyOf(new Object[]{categoryIdentifier, e2.getMessage()}, 2)));
        }
        for (NotificationAction notificationAction : actions) {
            if (notificationAction instanceof TextInputNotificationAction) {
                yp4 yp4VarBuildTextInputAction = buildTextInputAction((TextInputNotificationAction) notificationAction);
                if (yp4VarBuildTextInputAction != null) {
                    arrayList.add(yp4VarBuildTextInputAction);
                }
            } else {
                yp4 yp4VarBuildButtonAction = buildButtonAction(notificationAction);
                if (yp4VarBuildButtonAction != null) {
                    arrayList.add(yp4VarBuildButtonAction);
                }
            }
        }
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationBuilder
    public Object build(rt0<? super android.app.Notification> rt0Var) {
        return build$suspendImpl(this, rt0Var);
    }

    public final yp4 buildButtonAction(NotificationAction action) {
        action.getClass();
        return new ew1(getIcon(), NotificationsService.INSTANCE.createNotificationResponseIntent(getContext(), getNotification(), action), action.getTitle()).b();
    }

    public final yp4 buildTextInputAction(TextInputNotificationAction action) {
        action.getClass();
        PendingIntent pendingIntentCreateNotificationResponseIntent = NotificationsService.INSTANCE.createNotificationResponseIntent(getContext(), getNotification(), action);
        HashSet hashSet = new HashSet();
        d16 d16Var = new d16(action.getPlaceholder(), new Bundle(), hashSet);
        ew1 ew1Var = new ew1(getIcon(), pendingIntentCreateNotificationResponseIntent, action.getTitle());
        ArrayList arrayList = new ArrayList();
        ew1Var.g = arrayList;
        arrayList.add(d16Var);
        return ew1Var.b();
    }

    public Number getColor() {
        Number color = getNotificationContent().getColor();
        if (color == null) {
            color = null;
            try {
                ApplicationInfo applicationInfo = getContext().getPackageManager().getApplicationInfo(getContext().getPackageName(), 128);
                applicationInfo.getClass();
                if (applicationInfo.metaData.containsKey(META_DATA_DEFAULT_COLOR_KEY)) {
                    return Integer.valueOf(getContext().getResources().getColor(applicationInfo.metaData.getInt(META_DATA_DEFAULT_COLOR_KEY), null));
                }
            } catch (Exception e) {
                Log.e("expo-notifications", "Could not fetch default notification color.", e);
            }
        }
        return color;
    }

    public int getIcon() {
        try {
            ApplicationInfo applicationInfo = getContext().getPackageManager().getApplicationInfo(getContext().getPackageName(), 128);
            applicationInfo.getClass();
            if (applicationInfo.metaData.containsKey(META_DATA_DEFAULT_ICON_KEY)) {
                return applicationInfo.metaData.getInt(META_DATA_DEFAULT_ICON_KEY);
            }
        } catch (Exception e) {
            Log.e("expo-notifications", "Could not fetch default notification icon.", e);
        }
        return getContext().getApplicationInfo().icon;
    }

    public final Bitmap getLargeIcon() {
        return INSTANCE.largeIconFromManifest(getContext());
    }

    public final byte[] marshallNotificationRequest(NotificationRequest request) {
        request.getClass();
        try {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.getClass();
            request.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Exception e) {
            Log.e("expo-notifications", "Could not marshall notification request: " + request.getIdentifier() + ".", e);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lexpo/modules/notifications/notifications/presentation/builders/ExpoNotificationBuilder$Companion;", "", "<init>", "()V", "META_DATA_DEFAULT_ICON_KEY", "", "META_DATA_LARGE_ICON_KEY", "META_DATA_DEFAULT_COLOR_KEY", "EXTRAS_MARSHALLED_NOTIFICATION_REQUEST_KEY", "EXTRAS_BODY_KEY", "largeIconFromManifest", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bitmap largeIconFromManifest(Context context) {
            context.getClass();
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle == null || !bundle.containsKey(ExpoNotificationBuilder.META_DATA_LARGE_ICON_KEY)) {
                    return null;
                }
                return BitmapFactory.decodeResource(context.getResources(), bundle.getInt(ExpoNotificationBuilder.META_DATA_LARGE_ICON_KEY));
            } catch (Exception e) {
                Log.e("expo-notifications", "Could not fetch large notification icon.", e);
                return null;
            }
        }

        private Companion() {
        }
    }
}
