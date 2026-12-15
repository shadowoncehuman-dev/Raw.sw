package expo.modules.notifications.service;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Log;
import defpackage.gl0;
import defpackage.hl0;
import expo.modules.notifications.notifications.interfaces.INotificationContent;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationAction;
import expo.modules.notifications.notifications.model.NotificationBehaviorRecord;
import expo.modules.notifications.notifications.model.NotificationCategory;
import expo.modules.notifications.notifications.model.NotificationRequest;
import expo.modules.notifications.notifications.model.NotificationResponse;
import expo.modules.notifications.notifications.model.TextInputNotificationAction;
import expo.modules.notifications.notifications.model.TextInputNotificationResponse;
import expo.modules.notifications.service.delegates.ExpoCategoriesDelegate;
import expo.modules.notifications.service.delegates.ExpoHandlingDelegate;
import expo.modules.notifications.service.delegates.ExpoPresentationDelegate;
import expo.modules.notifications.service.delegates.ExpoSchedulingDelegate;
import expo.modules.notifications.service.interfaces.CategoriesDelegate;
import expo.modules.notifications.service.interfaces.HandlingDelegate;
import expo.modules.notifications.service.interfaces.PresentationDelegate;
import expo.modules.notifications.service.interfaces.SchedulingDelegate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010$\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010%\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006'"},
    d2 = {"Lexpo/modules/notifications/service/NotificationsService;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "getPresentationDelegate", "Lexpo/modules/notifications/service/interfaces/PresentationDelegate;", "context", "Landroid/content/Context;", "getHandlingDelegate", "Lexpo/modules/notifications/service/interfaces/HandlingDelegate;", "getCategoriesDelegate", "Lexpo/modules/notifications/service/interfaces/CategoriesDelegate;", "getSchedulingDelegate", "Lexpo/modules/notifications/service/interfaces/SchedulingDelegate;", "onReceive", "", "intent", "Landroid/content/Intent;", "handleIntent", "onPresentNotification", "onGetAllPresentedNotifications", "Landroid/os/Bundle;", "onDismissNotifications", "onDismissAllNotifications", "onReceiveNotification", "onReceiveNotificationResponse", "onNotificationsDropped", "onGroupedNotificationDeleted", "onGetCategories", "onSetCategory", "onDeleteCategory", "onGetAllScheduledNotifications", "onGetScheduledNotification", "onScheduleNotification", "onNotificationTriggered", "onRemoveScheduledNotifications", "onRemoveAllScheduledNotifications", "onSetupScheduledNotifications", "Companion", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class NotificationsService extends BroadcastReceiver {
    private static final String DELETE_CATEGORY_TYPE = "deleteCategory";
    private static final String DISMISS_ALL_TYPE = "dismissAll";
    private static final String DISMISS_SELECTED_TYPE = "dismissSelected";
    private static final String DROPPED_TYPE = "dropped";
    public static final int ERROR_CODE = 1;
    public static final String EVENT_TYPE_KEY = "type";
    public static final String EXCEPTION_KEY = "exception";
    private static final String GET_ALL_DISPLAYED_TYPE = "getAllDisplayed";
    private static final String GET_ALL_SCHEDULED_TYPE = "getAllScheduled";
    private static final String GET_CATEGORIES_TYPE = "getCategories";
    private static final String GET_SCHEDULED_TYPE = "getScheduled";
    public static final String GOOGLE_MESSAGE_ID_KEY = "google.message_id";
    private static final String GROUPED_NOTIFICATION_DELETED_TYPE = "groupedNotificationDeleted";
    public static final String IDENTIFIERS_KEY = "identifiers";
    public static final String IDENTIFIER_KEY = "identifier";
    public static final String NOTIFICATIONS_KEY = "notifications";
    public static final String NOTIFICATION_ACTION_BYTES_KEY = "notificationActionBytes";
    public static final String NOTIFICATION_ACTION_KEY = "notificationAction";
    public static final String NOTIFICATION_BEHAVIOR_KEY = "notificationBehavior";
    public static final String NOTIFICATION_BYTES_KEY = "notificationBytes";
    public static final String NOTIFICATION_CATEGORIES_KEY = "notificationCategories";
    public static final String NOTIFICATION_CATEGORY_KEY = "notificationCategory";
    public static final String NOTIFICATION_EVENT_ACTION = "expo.modules.notifications.NOTIFICATION_EVENT";
    public static final String NOTIFICATION_KEY = "notification";
    public static final String NOTIFICATION_REQUESTS_KEY = "notificationRequests";
    public static final String NOTIFICATION_REQUEST_KEY = "notificationRequest";
    public static final String NOTIFICATION_RESPONSE_KEY = "notificationResponse";
    private static final String PRESENT_TYPE = "present";
    public static final String RECEIVER_KEY = "receiver";
    private static final String RECEIVE_RESPONSE_TYPE = "receiveResponse";
    private static final String RECEIVE_TYPE = "receive";
    private static final String REMOVE_ALL_TYPE = "removeAll";
    private static final String REMOVE_SELECTED_TYPE = "removeSelected";
    private static final String SCHEDULE_TYPE = "schedule";
    private static final String SET_CATEGORY_TYPE = "setCategory";
    public static final String SUCCEEDED_KEY = "succeeded";
    public static final int SUCCESS_CODE = 0;
    public static final String TEXT_INPUT_NOTIFICATION_RESPONSE_KEY = "textInputNotificationResponse";
    private static final String TRIGGER_TYPE = "trigger";
    public static final String USER_TEXT_RESPONSE_KEY = "userTextResponse";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> SETUP_ACTIONS = hl0.T("android.intent.action.BOOT_COMPLETED", "android.intent.action.REBOOT", "android.intent.action.MY_PACKAGE_REPLACED", "android.intent.action.QUICKBOOT_POWERON", "com.htc.intent.action.QUICKBOOT_POWERON");

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onReceive$lambda$1(Intent intent, BroadcastReceiver.PendingResult pendingResult, NotificationsService notificationsService, Context context) {
        if (intent != null) {
            try {
                notificationsService.handleIntent(context, intent);
            } finally {
                pendingResult.finish();
            }
        }
        return Unit.INSTANCE;
    }

    public CategoriesDelegate getCategoriesDelegate(Context context) {
        context.getClass();
        return new ExpoCategoriesDelegate(context);
    }

    public HandlingDelegate getHandlingDelegate(Context context) {
        context.getClass();
        return new ExpoHandlingDelegate(context);
    }

    public PresentationDelegate getPresentationDelegate(Context context) {
        context.getClass();
        return new ExpoPresentationDelegate(context, null, 2, null);
    }

    public SchedulingDelegate getSchedulingDelegate(Context context) {
        context.getClass();
        return new ExpoSchedulingDelegate(context);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0128 */
    /* JADX WARN: Code duplicated, block: B:86:? */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void handleIntent(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (gl0.w0(SETUP_ACTIONS, intent.getAction())) {
            onSetupScheduledNotifications(context, intent);
            return;
        }
        if (intent.getAction() != NOTIFICATION_EVENT_ACTION) {
            p70.s(dr0.j("Received intent of unrecognized action: ", intent.getAction(), ". Ignoring."));
            return;
        }
        Bundle extras = intent.getExtras();
        Bundle bundleOnDeleteCategory = null;
        Object obj = extras != null ? extras.get(RECEIVER_KEY) : null;
        ResultReceiver resultReceiver = obj instanceof ResultReceiver ? (ResultReceiver) obj : null;
        try {
            String stringExtra = intent.getStringExtra(EVENT_TYPE_KEY);
            if (stringExtra != null) {
                switch (stringExtra.hashCode()) {
                    case -2144315324:
                        if (stringExtra.equals(RECEIVE_RESPONSE_TYPE)) {
                            onReceiveNotificationResponse(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -2002465847:
                        if (stringExtra.equals(DELETE_CATEGORY_TYPE)) {
                            bundleOnDeleteCategory = onDeleteCategory(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -1734918526:
                        if (stringExtra.equals(GET_ALL_SCHEDULED_TYPE)) {
                            bundleOnDeleteCategory = onGetAllScheduledNotifications(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -1326613834:
                        if (stringExtra.equals(GET_ALL_DISPLAYED_TYPE)) {
                            bundleOnDeleteCategory = onGetAllPresentedNotifications(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -1059891784:
                        if (stringExtra.equals(TRIGGER_TYPE)) {
                            onNotificationTriggered(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -697920873:
                        if (stringExtra.equals(SCHEDULE_TYPE)) {
                            onScheduleNotification(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -577380539:
                        if (stringExtra.equals(DISMISS_SELECTED_TYPE)) {
                            onDismissNotifications(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -402879681:
                        if (stringExtra.equals(REMOVE_SELECTED_TYPE)) {
                            onRemoveScheduledNotifications(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -318277445:
                        if (stringExtra.equals(PRESENT_TYPE)) {
                            onPresentNotification(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -170315273:
                        if (stringExtra.equals(GET_SCHEDULED_TYPE)) {
                            bundleOnDeleteCategory = onGetScheduledNotification(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case -58445712:
                        if (stringExtra.equals(GROUPED_NOTIFICATION_DELETED_TYPE)) {
                            onGroupedNotificationDeleted(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case 648465079:
                        if (stringExtra.equals(DISMISS_ALL_TYPE)) {
                            onDismissAllNotifications(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case 998768146:
                        if (stringExtra.equals(GET_CATEGORIES_TYPE)) {
                            bundleOnDeleteCategory = onGetCategories(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1082290915:
                        if (stringExtra.equals(RECEIVE_TYPE)) {
                            onReceiveNotification(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1282345597:
                        if (stringExtra.equals(REMOVE_ALL_TYPE)) {
                            onRemoveAllScheduledNotifications(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1925736384:
                        if (stringExtra.equals(DROPPED_TYPE)) {
                            onNotificationsDropped(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    case 2039831424:
                        if (stringExtra.equals(SET_CATEGORY_TYPE)) {
                            bundleOnDeleteCategory = onSetCategory(context, intent);
                            if (resultReceiver != null) {
                                resultReceiver.send(0, bundleOnDeleteCategory);
                                return;
                            }
                            return;
                        }
                        break;
                    default:
                        break;
                }
            }
            throw new IllegalArgumentException("Received event of unrecognized type: " + stringExtra + ". Ignoring.");
        } catch (Exception e) {
            Log.e("expo-notifications", "Action " + intent.getAction() + " failed: " + e.getMessage());
            e.printStackTrace();
            if (resultReceiver != null) {
                Bundle bundle = new Bundle();
                bundle.putSerializable(EXCEPTION_KEY, e);
                resultReceiver.send(1, bundle);
            }
        }
    }

    public Bundle onDeleteCategory(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        CategoriesDelegate categoriesDelegate = getCategoriesDelegate(context);
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString(IDENTIFIER_KEY) : null;
        string.getClass();
        bundle.putBoolean(SUCCEEDED_KEY, categoriesDelegate.deleteCategory(string));
        return bundle;
    }

    public void onDismissAllNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        getPresentationDelegate(context).dismissAllNotifications();
    }

    public void onDismissNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        PresentationDelegate presentationDelegate = getPresentationDelegate(context);
        Bundle extras = intent.getExtras();
        String[] stringArray = extras != null ? extras.getStringArray(IDENTIFIERS_KEY) : null;
        stringArray.getClass();
        List listAsList = Arrays.asList(stringArray);
        listAsList.getClass();
        presentationDelegate.dismissNotifications(listAsList);
    }

    public Bundle onGetAllPresentedNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(NOTIFICATIONS_KEY, new ArrayList<>(getPresentationDelegate(context).getAllPresentedNotifications()));
        return bundle;
    }

    public Bundle onGetAllScheduledNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(NOTIFICATION_REQUESTS_KEY, new ArrayList<>(getSchedulingDelegate(context).getAllScheduledNotifications()));
        return bundle;
    }

    public Bundle onGetCategories(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(NOTIFICATION_CATEGORIES_KEY, new ArrayList<>(getCategoriesDelegate(context).getCategories()));
        return bundle;
    }

    public Bundle onGetScheduledNotification(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        SchedulingDelegate schedulingDelegate = getSchedulingDelegate(context);
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString(IDENTIFIER_KEY) : null;
        string.getClass();
        bundle.putParcelable(NOTIFICATION_REQUEST_KEY, schedulingDelegate.getScheduledNotification(string));
        return bundle;
    }

    public void onGroupedNotificationDeleted(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Notification notification = (Notification) intent.getParcelableExtra(NOTIFICATION_KEY);
        if (notification == null) {
            Companion companion = INSTANCE;
            Parcelable.Creator<Notification> creator = Notification.CREATOR;
            creator.getClass();
            notification = (Notification) companion.unmarshalObject(creator, intent.getByteArrayExtra(NOTIFICATION_BYTES_KEY));
            if (notification == null) {
                p70.s("notification not found in the intent extras.");
                return;
            }
        }
        getPresentationDelegate(context).removeOrphanedGroupSummaries(notification);
    }

    public void onNotificationTriggered(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        SchedulingDelegate schedulingDelegate = getSchedulingDelegate(context);
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString(IDENTIFIER_KEY) : null;
        string.getClass();
        schedulingDelegate.triggerNotification(string);
    }

    public void onNotificationsDropped(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        getHandlingDelegate(context).handleNotificationsDropped();
    }

    public void onPresentNotification(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        PresentationDelegate presentationDelegate = getPresentationDelegate(context);
        Bundle extras = intent.getExtras();
        Notification notification = extras != null ? (Notification) extras.getParcelable(NOTIFICATION_KEY) : null;
        notification.getClass();
        Bundle extras2 = intent.getExtras();
        presentationDelegate.presentNotification(notification, extras2 != null ? (NotificationBehaviorRecord) extras2.getParcelable(NOTIFICATION_BEHAVIOR_KEY) : null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        new i93(2, new so0(intent, goAsync(), this, context, 1)).start();
    }

    public void onReceiveNotification(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        HandlingDelegate handlingDelegate = getHandlingDelegate(context);
        Parcelable parcelableExtra = intent.getParcelableExtra(NOTIFICATION_KEY);
        parcelableExtra.getClass();
        handlingDelegate.handleNotification((Notification) parcelableExtra);
    }

    public void onReceiveNotificationResponse(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        NotificationResponse notificationResponseFromBroadcastIntent = INSTANCE.getNotificationResponseFromBroadcastIntent(intent);
        getHandlingDelegate(context).handleNotificationResponse(notificationResponseFromBroadcastIntent);
        INotificationContent content = notificationResponseFromBroadcastIntent.getNotification().getNotificationRequest().getContent();
        if (t73.d(notificationResponseFromBroadcastIntent.getActionIdentifier(), NotificationResponse.DEFAULT_ACTION_IDENTIFIER) && content.isAutoDismiss() && content.getGroup() != null) {
            PresentationDelegate presentationDelegate = getPresentationDelegate(context);
            Notification notification = notificationResponseFromBroadcastIntent.getNotification();
            notification.getClass();
            presentationDelegate.removeOrphanedGroupSummaries(notification);
        }
    }

    public void onRemoveAllScheduledNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        getSchedulingDelegate(context).removeAllScheduledNotifications();
    }

    public void onRemoveScheduledNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        SchedulingDelegate schedulingDelegate = getSchedulingDelegate(context);
        Bundle extras = intent.getExtras();
        String[] stringArray = extras != null ? extras.getStringArray(IDENTIFIERS_KEY) : null;
        stringArray.getClass();
        List listAsList = Arrays.asList(stringArray);
        listAsList.getClass();
        schedulingDelegate.removeScheduledNotifications(listAsList);
    }

    public void onScheduleNotification(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        SchedulingDelegate schedulingDelegate = getSchedulingDelegate(context);
        Bundle extras = intent.getExtras();
        NotificationRequest notificationRequest = extras != null ? (NotificationRequest) extras.getParcelable(NOTIFICATION_REQUEST_KEY) : null;
        notificationRequest.getClass();
        schedulingDelegate.scheduleNotification(notificationRequest);
    }

    public Bundle onSetCategory(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Bundle bundle = new Bundle();
        CategoriesDelegate categoriesDelegate = getCategoriesDelegate(context);
        Parcelable parcelableExtra = intent.getParcelableExtra(NOTIFICATION_CATEGORY_KEY);
        parcelableExtra.getClass();
        bundle.putParcelable(NOTIFICATION_CATEGORY_KEY, categoriesDelegate.setCategory((NotificationCategory) parcelableExtra));
        return bundle;
    }

    public void onSetupScheduledNotifications(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        getSchedulingDelegate(context).setupScheduledNotifications();
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u000107J.\u00108\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00109\u001a\u00020:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\n\b\u0002\u00106\u001a\u0004\u0018\u000107J\"\u0010=\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00109\u001a\u00020:2\n\b\u0002\u00106\u001a\u0004\u0018\u000107J-\u0010>\u001a\u0002032\u0006\u00104\u001a\u0002052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@2\n\b\u0002\u00106\u001a\u0004\u0018\u000107¢\u0006\u0002\u0010AJ\u001a\u0010B\u001a\u0002032\u0006\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u000107J\u000e\u0010C\u001a\u0002032\u0006\u00104\u001a\u000205J\u001a\u0010D\u001a\u0002032\u0006\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u000107J\"\u0010E\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010F\u001a\u00020G2\n\b\u0002\u00106\u001a\u0004\u0018\u000107J\"\u0010H\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010I\u001a\u00020\u00052\n\b\u0002\u00106\u001a\u0004\u0018\u000107J\u001a\u0010J\u001a\u0002032\u0006\u00104\u001a\u0002052\n\b\u0002\u0010K\u001a\u0004\u0018\u000107J$\u0010L\u001a\u0002032\u0006\u00104" +
        "\u001a\u0002052\u0006\u0010I\u001a\u00020\u00052\n\b\u0002\u0010K\u001a\u0004\u0018\u000107H\u0007J\"\u0010M\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010N\u001a\u00020O2\n\b\u0002\u0010K\u001a\u0004\u0018\u000107J\"\u0010P\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010I\u001a\u00020\u00052\n\b\u0002\u0010K\u001a\u0004\u0018\u000107J(\u0010Q\u001a\u0002032\u0006\u00104\u001a\u0002052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050R2\n\b\u0002\u0010K\u001a\u0004\u0018\u000107J\u001a\u0010S\u001a\u0002032\u0006\u00104\u001a\u0002052\n\b\u0002\u0010K\u001a\u0004\u0018\u000107J\u0016\u0010T\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010U\u001a\u00020VJ\b\u0010W\u001a\u00020XH\u0004J\u0010\u0010Y\u001a\u00020X2\u0006\u0010I\u001a\u00020\u0005H\u0004J\u0018\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u00104\u001a\u0002052\u0006\u0010U\u001a\u00020VJ\u0016\u0010\\\u001a\u00020]2\u0006\u00104\u001a\u0002052\u0006\u0010I\u001a\u00020\u0005J\u0016\u0010^\u001a\u00020]2\u0006\u00104\u001a\u0002052\u0006\u00109\u001a\u00020:J\u001e\u0010_\u001a\u00020]2\u0006\u00104\u001a\u0002052\u0006\u00109\u001a\u00020:2\u0006\u0010`\u001a\u00020aJ\u0018\u0010b\u001a\u00020V2\u0006\u00104\u001a\u0002052\b\u0010U\u001a\u0004\u0018\u00010VJ\u000e\u0010c\u001a\u00020d2\u0006\u0010U\u001a\u00020VJ\u0012\u0010e\u001a\u0004\u0018\u00010d2\u0006\u0010U\u001a\u00020VH\u0007J\u0016\u0010f\u001a\u0002032\u0006\u0010U\u001a\u00020V2\u0006\u0010g\u001a\u00020dJ\u0012\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010j\u001a\u00020kH\u0002J-\u0010l\u001a\u0004\u0018\u0001Hm\"\u0004\b\u0000\u0010m2\f\u0010n\u001a\b\u0012\u0004\u0012\u0002Hm0o2\b\u0010p\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0002\u0010qR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005" +
        "X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e" +
        "\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006r"}, d2 = {"Lexpo/modules/notifications/service/NotificationsService$Companion;", "", "<init>", "()V", "NOTIFICATION_EVENT_ACTION", "", "SETUP_ACTIONS", "", "getSETUP_ACTIONS", "()Ljava/util/List;", "USER_TEXT_RESPONSE_KEY", "GET_ALL_DISPLAYED_TYPE", "PRESENT_TYPE", "DISMISS_SELECTED_TYPE", "DISMISS_ALL_TYPE", "RECEIVE_TYPE", "RECEIVE_RESPONSE_TYPE", "DROPPED_TYPE", "GET_CATEGORIES_TYPE", "SET_CATEGORY_TYPE", "DELETE_CATEGORY_TYPE", "SCHEDULE_TYPE", "TRIGGER_TYPE", "GET_ALL_SCHEDULED_TYPE", "GET_SCHEDULED_TYPE", "REMOVE_SELECTED_TYPE", "REMOVE_ALL_TYPE", "GROUPED_NOTIFICATION_DELETED_TYPE", "SUCCESS_CODE", "", "ERROR_CODE", "EVENT_TYPE_KEY", "EXCEPTION_KEY", "RECEIVER_KEY", "GOOGLE_MESSAGE_ID_KEY", "NOTIFICATION_KEY", "NOTIFICATION_RESPONSE_KEY", "TEXT_INPUT_NOTIFICATION_RESPONSE_KEY", "SUCCEEDED_KEY", "IDENTIFIERS_KEY", "IDENTIFIER_KEY", "NOTIFICATION_BEHAVIOR_KEY", "NOTIFICATIONS_KEY", "NOTIFICATION_CATEGORY_KEY", "NOTIFICATION_CATEGORIES_KEY", "NOTIFICATION_REQUEST_KEY", "NOTIFICATION_REQUESTS_KEY", "NOTIFICATION_ACTION_KEY", "NOTIFICATION_BYTES_KEY", "NOTIFICATION_ACTION_BYTES_KEY", "getAllPresented", "", "context", "Landroid/content/Context;", NotificationsService.RECEIVER_KEY, "Landroid/os/ResultReceiver;", NotificationsService.PRESENT_TYPE, NotificationsService.NOTIFICATION_KEY, "Lexpo/modules/notifications/notifications/model/Notification;", "behavior", "Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;", NotificationsService.RECEIVE_TYPE, "dismiss", NotificationsService.IDENTIFIERS_KEY, "", "(Landroid/content/Context;[Ljava/lang/String;Landroid/os/ResultReceiver;)V", NotificationsService.DISMISS_ALL_TYPE, "handleDropped", NotificationsService.GET_CATEGORIES_TYPE, NotificationsService.SET_CATEGORY_TYPE,
        "category", "Lexpo/modules/notifications/notifications/model/NotificationCategory;", NotificationsService.DELETE_CATEGORY_TYPE, NotificationsService.IDENTIFIER_KEY, "getAllScheduledNotifications", "resultReceiver", "getScheduledNotification", NotificationsService.SCHEDULE_TYPE, NotificationsService.NOTIFICATION_REQUEST_KEY, "Lexpo/modules/notifications/notifications/model/NotificationRequest;", "removeScheduledNotification", "removeScheduledNotifications", "", "removeAllScheduledNotifications", "doWork", "intent", "Landroid/content/Intent;", "getUriBuilder", "Landroid/net/Uri$Builder;", "getUriBuilderForIdentifier", "findDesignatedBroadcastReceiver", "Landroid/content/pm/ActivityInfo;", "createNotificationTrigger", "Landroid/app/PendingIntent;", "createGroupedNotificationDeletedIntent", "createNotificationResponseIntent", "action", "Lexpo/modules/notifications/notifications/model/NotificationAction;", "createNotificationResponseBroadcastIntent", "getNotificationResponseFromBroadcastIntent", "Lexpo/modules/notifications/notifications/model/NotificationResponse;", "getNotificationResponseFromOpenIntent", "setNotificationResponseToIntent", NotificationsService.NOTIFICATION_RESPONSE_KEY, "marshalObject", "", "objectToMarshal", "Landroid/os/Parcelable;", "unmarshalObject", "T", "creator", "Landroid/os/Parcelable$Creator;", "byteArray", "(Landroid/os/Parcelable$Creator;[B)Ljava/lang/Object;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void deleteCategory$default(Companion companion, Context context, String str, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.deleteCategory(context, str, resultReceiver);
        }

        public static /* synthetic */ void dismiss$default(Companion companion, Context context, String[] strArr, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.dismiss(context, strArr, resultReceiver);
        }

        public static /* synthetic */ void dismissAll$default(Companion companion, Context context, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 2) != 0) {
                resultReceiver = null;
            }
            companion.dismissAll(context, resultReceiver);
        }

        public static /* synthetic */ void getAllPresented$default(Companion companion, Context context, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 2) != 0) {
                resultReceiver = null;
            }
            companion.getAllPresented(context, resultReceiver);
        }

        public static /* synthetic */ void getAllScheduledNotifications$default(Companion companion, Context context, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 2) != 0) {
                resultReceiver = null;
            }
            companion.getAllScheduledNotifications(context, resultReceiver);
        }

        public static /* synthetic */ void getCategories$default(Companion companion, Context context, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 2) != 0) {
                resultReceiver = null;
            }
            companion.getCategories(context, resultReceiver);
        }

        public static /* synthetic */ void getScheduledNotification$default(Companion companion, Context context, String str, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.getScheduledNotification(context, str, resultReceiver);
        }

        private final byte[] marshalObject(Parcelable objectToMarshal) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.getClass();
            objectToMarshal.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            bArrMarshall.getClass();
            parcelObtain.recycle();
            return bArrMarshall;
        }

        public static /* synthetic */ void present$default(Companion companion, Context context, Notification notification, NotificationBehaviorRecord notificationBehaviorRecord, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                notificationBehaviorRecord = null;
            }
            if ((i & 8) != 0) {
                resultReceiver = null;
            }
            companion.present(context, notification, notificationBehaviorRecord, resultReceiver);
        }

        public static /* synthetic */ void receive$default(Companion companion, Context context, Notification notification, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.receive(context, notification, resultReceiver);
        }

        public static /* synthetic */ void removeAllScheduledNotifications$default(Companion companion, Context context, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 2) != 0) {
                resultReceiver = null;
            }
            companion.removeAllScheduledNotifications(context, resultReceiver);
        }

        public static /* synthetic */ void removeScheduledNotification$default(Companion companion, Context context, String str, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.removeScheduledNotification(context, str, resultReceiver);
        }

        public static /* synthetic */ void removeScheduledNotifications$default(Companion companion, Context context, Collection collection, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.removeScheduledNotifications(context, collection, resultReceiver);
        }

        public static /* synthetic */ void schedule$default(Companion companion, Context context, NotificationRequest notificationRequest, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.schedule(context, notificationRequest, resultReceiver);
        }

        public static /* synthetic */ void setCategory$default(Companion companion, Context context, NotificationCategory notificationCategory, ResultReceiver resultReceiver, int i, Object obj) {
            if ((i & 4) != 0) {
                resultReceiver = null;
            }
            companion.setCategory(context, notificationCategory, resultReceiver);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> T unmarshalObject(Parcelable.Creator<T> creator, byte[] byteArray) {
            if (byteArray == null) {
                return null;
            }
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                T tCreateFromParcel = creator.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                return tCreateFromParcel;
            } catch (Exception e) {
                Log.e("expo-notifications", "Could not unmarshall NotificationResponse from Intent.extra.", e);
                return null;
            }
        }

        public final PendingIntent createGroupedNotificationDeletedIntent(Context context, Notification notification) {
            context.getClass();
            notification.getClass();
            String identifier = notification.getNotificationRequest().getIdentifier();
            identifier.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilderForIdentifier(identifier).appendPath("groupedDeleted").build());
            Companion companion = NotificationsService.INSTANCE;
            ActivityInfo activityInfoFindDesignatedBroadcastReceiver = companion.findDesignatedBroadcastReceiver(context, intent);
            if (activityInfoFindDesignatedBroadcastReceiver != null) {
                intent.setComponent(new ComponentName(activityInfoFindDesignatedBroadcastReceiver.packageName, activityInfoFindDesignatedBroadcastReceiver.name));
            }
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.GROUPED_NOTIFICATION_DELETED_TYPE);
            intent.putExtra(NotificationsService.NOTIFICATION_KEY, notification);
            byte[] bArrMarshalObject = companion.marshalObject(notification);
            if (bArrMarshalObject != null) {
                intent.putExtra(NotificationsService.NOTIFICATION_BYTES_KEY, bArrMarshalObject);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
            broadcast.getClass();
            return broadcast;
        }

        public final Intent createNotificationResponseBroadcastIntent(Context context, Intent intent) {
            Notification notification;
            NotificationAction notificationAction;
            NotificationAction notificationAction2;
            int i;
            String string;
            Bundle resultsFromIntent;
            context.getClass();
            Map mapH = null;
            Bundle extras = intent != null ? intent.getExtras() : null;
            if (extras == null || (notification = (Notification) extras.getParcelable(NotificationsService.NOTIFICATION_KEY)) == null) {
                Parcelable.Creator<Notification> creator = Notification.CREATOR;
                creator.getClass();
                notification = (Notification) unmarshalObject(creator, extras != null ? extras.getByteArray(NotificationsService.NOTIFICATION_BYTES_KEY) : null);
            }
            if (extras == null || (notificationAction = (NotificationAction) extras.getParcelable(NotificationsService.NOTIFICATION_ACTION_KEY)) == null) {
                Parcelable.Creator<NotificationAction> creator2 = NotificationAction.CREATOR;
                creator2.getClass();
                notificationAction = (NotificationAction) unmarshalObject(creator2, extras != null ? extras.getByteArray(NotificationsService.NOTIFICATION_ACTION_BYTES_KEY) : null);
            }
            if (notification == null || notificationAction == null) {
                p70.t("notification (", notification, ") and action (", notificationAction, ") should not be null");
                return null;
            }
            String string2 = (intent == null || (resultsFromIntent = RemoteInput.getResultsFromIntent(intent)) == null) ? null : resultsFromIntent.getString(NotificationsService.USER_TEXT_RESPONSE_KEY);
            boolean z = string2 != null && (notificationAction instanceof TextInputNotificationAction);
            if (z) {
                TextInputNotificationAction textInputNotificationAction = (TextInputNotificationAction) notificationAction;
                notificationAction2 = new TextInputNotificationAction(textInputNotificationAction.getIdentifier(), textInputNotificationAction.getTitle(), false, textInputNotificationAction.getPlaceholder());
            } else {
                notificationAction2 = new NotificationAction(notificationAction.getIdentifier(), notificationAction.getTitle(), false);
            }
            Intent intent2 = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath(notification.getNotificationRequest().getIdentifier()).appendPath("actions").appendPath(notificationAction2.getIdentifier()).build());
            ActivityInfo activityInfoFindDesignatedBroadcastReceiver = NotificationsService.INSTANCE.findDesignatedBroadcastReceiver(context, intent2);
            if (activityInfoFindDesignatedBroadcastReceiver != null) {
                intent2.setComponent(new ComponentName(activityInfoFindDesignatedBroadcastReceiver.packageName, activityInfoFindDesignatedBroadcastReceiver.name));
            }
            intent2.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.RECEIVE_RESPONSE_TYPE);
            intent2.putExtra(NotificationsService.NOTIFICATION_KEY, notification);
            intent2.putExtra(NotificationsService.NOTIFICATION_ACTION_KEY, (Parcelable) notificationAction2);
            if (z) {
                d16 d16Var = new d16(null, new Bundle(), new HashSet());
                Bundle bundle = new Bundle();
                bundle.putString(NotificationsService.USER_TEXT_RESPONSE_KEY, string2);
                d16[] d16VarArr = {d16Var};
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 26) {
                    RemoteInput.addResultsToIntent(d16.b(d16VarArr), intent2, bundle);
                    return intent2;
                }
                Bundle resultsFromIntent2 = RemoteInput.getResultsFromIntent(intent2);
                if (i2 >= 28) {
                    i = lt0.i(intent2);
                } else {
                    Intent intentC = d16.c(intent2);
                    i = intentC == null ? 0 : intentC.getExtras().getInt("android.remoteinput.resultsSource", 0);
                }
                if (resultsFromIntent2 != null) {
                    resultsFromIntent2.putAll(bundle);
                    bundle = resultsFromIntent2;
                }
                d16 d16Var2 = d16VarArr[0];
                d16Var2.getClass();
                if (i2 >= 26) {
                    mapH = wd.h(intent2);
                } else {
                    Intent intentC2 = d16.c(intent2);
                    if (intentC2 != null) {
                        HashMap map = new HashMap();
                        for (String str : intentC2.getExtras().keySet()) {
                            if (str.startsWith("android.remoteinput.dataTypeResultsData")) {
                                String strSubstring = str.substring(39);
                                if (!strSubstring.isEmpty() && (string = intentC2.getBundleExtra(str).getString(NotificationsService.USER_TEXT_RESPONSE_KEY)) != null && !string.isEmpty()) {
                                    map.put(strSubstring, Uri.parse(string));
                                }
                            }
                        }
                        if (!map.isEmpty()) {
                            mapH = map;
                        }
                    }
                }
                RemoteInput.addResultsToIntent(d16.b(new d16[]{d16Var2}), intent2, bundle);
                if (mapH != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        wd.a(d16Var2, intent2, mapH);
                    } else {
                        Intent intentC3 = d16.c(intent2);
                        if (intentC3 == null) {
                            intentC3 = new Intent();
                        }
                        for (Map.Entry entry : mapH.entrySet()) {
                            String str2 = (String) entry.getKey();
                            Uri uri = (Uri) entry.getValue();
                            if (str2 != null) {
                                Bundle bundleExtra = intentC3.getBundleExtra("android.remoteinput.dataTypeResultsData".concat(str2));
                                if (bundleExtra == null) {
                                    bundleExtra = new Bundle();
                                }
                                bundleExtra.putString(NotificationsService.USER_TEXT_RESPONSE_KEY, uri.toString());
                                intentC3.putExtra("android.remoteinput.dataTypeResultsData".concat(str2), bundleExtra);
                            }
                        }
                        intent2.setClipData(ClipData.newIntent("android.remoteinput.results", intentC3));
                    }
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    lt0.s(i, intent2);
                    return intent2;
                }
                Intent intentC4 = d16.c(intent2);
                if (intentC4 == null) {
                    intentC4 = new Intent();
                }
                intentC4.putExtra("android.remoteinput.resultsSource", i);
                intent2.setClipData(ClipData.newIntent("android.remoteinput.results", intentC4));
            }
            return intent2;
        }

        public final PendingIntent createNotificationResponseIntent(Context context, Notification notification, NotificationAction action) {
            String className;
            context.getClass();
            notification.getClass();
            action.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath(notification.getNotificationRequest().getIdentifier()).appendPath("actions").appendPath(action.getIdentifier()).build());
            Companion companion = NotificationsService.INSTANCE;
            ActivityInfo activityInfoFindDesignatedBroadcastReceiver = companion.findDesignatedBroadcastReceiver(context, intent);
            if (activityInfoFindDesignatedBroadcastReceiver != null) {
                intent.setComponent(new ComponentName(activityInfoFindDesignatedBroadcastReceiver.packageName, activityInfoFindDesignatedBroadcastReceiver.name));
            }
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.RECEIVE_RESPONSE_TYPE);
            intent.putExtra(NotificationsService.NOTIFICATION_KEY, notification);
            intent.putExtra(NotificationsService.NOTIFICATION_ACTION_KEY, (Parcelable) action);
            byte[] bArrMarshalObject = companion.marshalObject(notification);
            if (bArrMarshalObject != null) {
                intent.putExtra(NotificationsService.NOTIFICATION_BYTES_KEY, bArrMarshalObject);
            }
            byte[] bArrMarshalObject2 = companion.marshalObject(action);
            if (bArrMarshalObject2 != null) {
                intent.putExtra(NotificationsService.NOTIFICATION_ACTION_BYTES_KEY, bArrMarshalObject2);
            }
            if (action.opensAppToForeground() && Build.VERSION.SDK_INT >= 31) {
                return ExpoHandlingDelegate.INSTANCE.createPendingIntentForOpeningApp(context, intent);
            }
            int i = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
            ComponentName component = intent.getComponent();
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (component == null || (className = component.getClassName()) == null) ? NotificationsService.class.hashCode() : className.hashCode(), intent, i | 134217728);
            broadcast.getClass();
            return broadcast;
        }

        public final PendingIntent createNotificationTrigger(Context context, String identifier) {
            String className;
            context.getClass();
            identifier.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("scheduled").appendPath(identifier).appendPath(NotificationsService.TRIGGER_TYPE).build());
            ActivityInfo activityInfoFindDesignatedBroadcastReceiver = NotificationsService.INSTANCE.findDesignatedBroadcastReceiver(context, intent);
            if (activityInfoFindDesignatedBroadcastReceiver != null) {
                intent.setComponent(new ComponentName(activityInfoFindDesignatedBroadcastReceiver.packageName, activityInfoFindDesignatedBroadcastReceiver.name));
            }
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.TRIGGER_TYPE);
            intent.putExtra(NotificationsService.IDENTIFIER_KEY, identifier);
            int i = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
            ComponentName component = intent.getComponent();
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (component == null || (className = component.getClassName()) == null) ? NotificationsService.class.hashCode() : className.hashCode(), intent, i | 134217728);
            broadcast.getClass();
            return broadcast;
        }

        public final void deleteCategory(Context context, String identifier, ResultReceiver receiver) {
            context.getClass();
            identifier.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("categories").appendPath(identifier).build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.DELETE_CATEGORY_TYPE);
            intent.putExtra(NotificationsService.IDENTIFIER_KEY, identifier);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void dismiss(Context context, String[] identifiers, ResultReceiver receiver) {
            context.getClass();
            identifiers.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("dismiss").build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.DISMISS_SELECTED_TYPE);
            intent.putExtra(NotificationsService.IDENTIFIERS_KEY, identifiers);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void dismissAll(Context context, ResultReceiver receiver) {
            context.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("dismiss").build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.DISMISS_ALL_TYPE);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void doWork(Context context, Intent intent) {
            context.getClass();
            intent.getClass();
            ActivityInfo activityInfoFindDesignatedBroadcastReceiver = findDesignatedBroadcastReceiver(context, intent);
            if (activityInfoFindDesignatedBroadcastReceiver != null) {
                intent.setComponent(new ComponentName(activityInfoFindDesignatedBroadcastReceiver.packageName, activityInfoFindDesignatedBroadcastReceiver.name));
                context.sendBroadcast(intent);
                return;
            }
            Log.e("expo-notifications", "No service capable of handling notifications found (intent = " + intent.getAction() + "). Ensure that you have configured your AndroidManifest.xml properly.");
        }

        public final ActivityInfo findDesignatedBroadcastReceiver(Context context, Intent intent) {
            context.getClass();
            intent.getClass();
            Intent intent2 = new Intent(intent.getAction()).setPackage(context.getPackageName());
            intent2.getClass();
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent2, 0);
            listQueryBroadcastReceivers.getClass();
            ResolveInfo resolveInfo = (ResolveInfo) gl0.D0(listQueryBroadcastReceivers);
            if (resolveInfo != null) {
                return resolveInfo.activityInfo;
            }
            return null;
        }

        public final void getAllPresented(Context context, ResultReceiver receiver) {
            context.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.GET_ALL_DISPLAYED_TYPE);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void getAllScheduledNotifications(Context context, ResultReceiver resultReceiver) {
            context.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION);
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.GET_ALL_SCHEDULED_TYPE);
            intent.putExtra(NotificationsService.RECEIVER_KEY, resultReceiver);
            doWork(context, intent);
        }

        public final void getCategories(Context context, ResultReceiver receiver) {
            context.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("categories").build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.GET_CATEGORIES_TYPE);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final NotificationResponse getNotificationResponseFromBroadcastIntent(Intent intent) {
            String string;
            intent.getClass();
            Notification notification = (Notification) intent.getParcelableExtra(NotificationsService.NOTIFICATION_KEY);
            if (notification == null) {
                Parcelable.Creator<Notification> creator = Notification.CREATOR;
                creator.getClass();
                notification = (Notification) unmarshalObject(creator, intent.getByteArrayExtra(NotificationsService.NOTIFICATION_BYTES_KEY));
                if (notification == null) {
                    p70.s("notification not found in the intent extras.");
                    return null;
                }
            }
            NotificationAction notificationAction = (NotificationAction) intent.getParcelableExtra(NotificationsService.NOTIFICATION_ACTION_KEY);
            if (notificationAction == null) {
                Parcelable.Creator<NotificationAction> creator2 = NotificationAction.CREATOR;
                creator2.getClass();
                notificationAction = (NotificationAction) unmarshalObject(creator2, intent.getByteArrayExtra(NotificationsService.NOTIFICATION_ACTION_BYTES_KEY));
                if (notificationAction == null) {
                    p70.s("notificationAction not found in the intent extras.");
                    return null;
                }
            }
            if (!(notificationAction instanceof TextInputNotificationAction)) {
                return new NotificationResponse(notificationAction, notification);
            }
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            if (resultsFromIntent == null || (string = resultsFromIntent.getString(NotificationsService.USER_TEXT_RESPONSE_KEY)) == null) {
                string = "";
            }
            return new TextInputNotificationResponse(notificationAction, notification, string);
        }

        public final NotificationResponse getNotificationResponseFromOpenIntent(Intent intent) {
            intent.getClass();
            byte[] byteArrayExtra = intent.getByteArrayExtra(NotificationsService.NOTIFICATION_RESPONSE_KEY);
            if (byteArrayExtra != null) {
                Companion companion = NotificationsService.INSTANCE;
                Parcelable.Creator<NotificationResponse> creator = NotificationResponse.CREATOR;
                creator.getClass();
                return (NotificationResponse) companion.unmarshalObject(creator, byteArrayExtra);
            }
            byte[] byteArrayExtra2 = intent.getByteArrayExtra(NotificationsService.TEXT_INPUT_NOTIFICATION_RESPONSE_KEY);
            if (byteArrayExtra2 == null) {
                return null;
            }
            Companion companion2 = NotificationsService.INSTANCE;
            Parcelable.Creator<TextInputNotificationResponse> creator2 = TextInputNotificationResponse.CREATOR;
            creator2.getClass();
            return (NotificationResponse) companion2.unmarshalObject(creator2, byteArrayExtra2);
        }

        public final List<String> getSETUP_ACTIONS() {
            return NotificationsService.SETUP_ACTIONS;
        }

        public final void getScheduledNotification(Context context, String identifier, ResultReceiver resultReceiver) {
            context.getClass();
            identifier.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("scheduled").appendPath(identifier).build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.GET_SCHEDULED_TYPE);
            intent.putExtra(NotificationsService.IDENTIFIER_KEY, identifier);
            intent.putExtra(NotificationsService.RECEIVER_KEY, resultReceiver);
            doWork(context, intent);
        }

        public final Uri.Builder getUriBuilder() {
            Uri.Builder builderBuildUpon = Uri.parse("expo-notifications://notifications/").buildUpon();
            builderBuildUpon.getClass();
            return builderBuildUpon;
        }

        public final Uri.Builder getUriBuilderForIdentifier(String identifier) {
            identifier.getClass();
            Uri.Builder builderAppendPath = getUriBuilder().appendPath(identifier);
            builderAppendPath.getClass();
            return builderAppendPath;
        }

        public final void handleDropped(Context context) {
            context.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION);
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.DROPPED_TYPE);
            doWork(context, intent);
        }

        public final void present(Context context, Notification notification, NotificationBehaviorRecord behavior, ResultReceiver receiver) {
            context.getClass();
            notification.getClass();
            String identifier = notification.getNotificationRequest().getIdentifier();
            identifier.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilderForIdentifier(identifier).appendPath(NotificationsService.PRESENT_TYPE).build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.PRESENT_TYPE);
            intent.putExtra(NotificationsService.NOTIFICATION_KEY, notification);
            intent.putExtra(NotificationsService.NOTIFICATION_BEHAVIOR_KEY, behavior);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void receive(Context context, Notification notification, ResultReceiver receiver) {
            context.getClass();
            notification.getClass();
            String identifier = notification.getNotificationRequest().getIdentifier();
            identifier.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilderForIdentifier(identifier).appendPath(NotificationsService.RECEIVE_TYPE).build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.RECEIVE_TYPE);
            intent.putExtra(NotificationsService.NOTIFICATION_KEY, notification);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void removeAllScheduledNotifications(Context context, ResultReceiver resultReceiver) {
            context.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION);
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.REMOVE_ALL_TYPE);
            intent.putExtra(NotificationsService.RECEIVER_KEY, resultReceiver);
            doWork(context, intent);
        }

        public final void removeScheduledNotification(Context context, String identifier, ResultReceiver resultReceiver) {
            context.getClass();
            identifier.getClass();
            removeScheduledNotifications(context, hl0.S(identifier), resultReceiver);
        }

        public final void removeScheduledNotifications(Context context, Collection<String> identifiers, ResultReceiver resultReceiver) {
            context.getClass();
            identifiers.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("scheduled").build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.REMOVE_SELECTED_TYPE);
            intent.putExtra(NotificationsService.IDENTIFIERS_KEY, (String[]) identifiers.toArray(new String[0]));
            intent.putExtra(NotificationsService.RECEIVER_KEY, resultReceiver);
            doWork(context, intent);
        }

        public final void schedule(Context context, NotificationRequest notificationRequest, ResultReceiver resultReceiver) {
            context.getClass();
            notificationRequest.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("scheduled").appendPath(notificationRequest.getIdentifier()).build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.SCHEDULE_TYPE);
            intent.putExtra(NotificationsService.NOTIFICATION_REQUEST_KEY, (Parcelable) notificationRequest);
            intent.putExtra(NotificationsService.RECEIVER_KEY, resultReceiver);
            doWork(context, intent);
        }

        public final void setCategory(Context context, NotificationCategory category, ResultReceiver receiver) {
            context.getClass();
            category.getClass();
            Intent intent = new Intent(NotificationsService.NOTIFICATION_EVENT_ACTION, getUriBuilder().appendPath("categories").appendPath(category.getIdentifier()).build());
            intent.putExtra(NotificationsService.EVENT_TYPE_KEY, NotificationsService.SET_CATEGORY_TYPE);
            intent.putExtra(NotificationsService.NOTIFICATION_CATEGORY_KEY, (Parcelable) category);
            intent.putExtra(NotificationsService.RECEIVER_KEY, receiver);
            doWork(context, intent);
        }

        public final void setNotificationResponseToIntent(Intent intent, NotificationResponse notificationResponse) {
            intent.getClass();
            notificationResponse.getClass();
            try {
                intent.putExtra(notificationResponse instanceof TextInputNotificationResponse ? NotificationsService.TEXT_INPUT_NOTIFICATION_RESPONSE_KEY : NotificationsService.NOTIFICATION_RESPONSE_KEY, marshalObject(notificationResponse)).getClass();
            } catch (Exception e) {
                Log.e("expo-notifications", "Could not marshal notification response: " + notificationResponse.getActionIdentifier() + ".");
                e.printStackTrace();
            }
        }

        private Companion() {
        }
    }
}
