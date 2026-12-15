package expo.modules.notifications.service.delegates;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.util.Pair;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.gl0;
import defpackage.hl0;
import expo.modules.notifications.notifications.SoundResolver;
import expo.modules.notifications.notifications.enums.NotificationPriority;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationBehaviorRecord;
import expo.modules.notifications.notifications.model.NotificationContent;
import expo.modules.notifications.notifications.model.NotificationRequest;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.notifications.service.interfaces.PresentationDelegate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 @2\u00020\u0001:\u0001@B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\u00122\u001c\b\u0002\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00170\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010!\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0080@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0)H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u00122\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0)H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u00100J\"\u00102\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\u001bH\u0094@¢\u0006\u0004\b2\u0010 J\u0019\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u000203H\u0014¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000207H\u0014¢\u0006\u0004\b:\u0010;R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?¨\u0006B²\u0006\u0012\u0010A\u001a\b\u0012\u0004\u0012\u00020\b0)8\nX\u008a\u0084\u0002"},
    d2 = {"Lexpo/modules/notifications/service/delegates/ExpoPresentationDelegate;", "Lexpo/modules/notifications/service/interfaces/PresentationDelegate;", "Landroid/content/Context;", "context", "Lkq4;", "notificationManager", "<init>", "(Landroid/content/Context;Lkq4;)V", "Lexpo/modules/notifications/notifications/model/Notification;", NotificationsService.NOTIFICATION_KEY, "Landroid/net/Uri;", "getNotificationSoundUri", "(Lexpo/modules/notifications/notifications/model/Notification;)Landroid/net/Uri;", "", "group", "childTag", "Landroid/app/Notification;", "childNotification", "", "postGroupSummary", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Notification;)V", "", "Lkotlin/Pair;", "", "cancelled", "cleanUpOrphanedGroupSummaries", "(Ljava/util/Set;)V", "Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;", "behavior", "presentNotification", "(Lexpo/modules/notifications/notifications/model/Notification;Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;)V", "presentNotificationInternal$expo_notifications_release", "(Lexpo/modules/notifications/notifications/model/Notification;Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;Lrt0;)Ljava/lang/Object;", "presentNotificationInternal", "dismissed", "removeOrphanedGroupSummaries", "(Lexpo/modules/notifications/notifications/model/Notification;)V", "Lexpo/modules/notifications/notifications/model/NotificationRequest;", "request", "getNotifyId", "(Lexpo/modules/notifications/notifications/model/NotificationRequest;)I", "", "getAllPresentedNotifications", "()Ljava/util/Collection;", NotificationsService.IDENTIFIERS_KEY, "dismissNotifications", "(Ljava/util/Collection;)V", "dismissAllNotifications", "()V", NotificationsService.NOTIFICATION_BEHAVIOR_KEY, "createNotification", "Landroid/service/notification/StatusBarNotification;", "statusBarNotification", "getNotification", "(Landroid/service/notification/StatusBarNotification;)Lexpo/modules/notifications/notifications/model/Notification;",
    "Landroid/os/Bundle;", "bundle", "Lorg/json/JSONObject;", "fromBundle", "(Landroid/os/Bundle;)Lorg/json/JSONObject;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkq4;", "Companion", "presentedNotifications", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, 0}, xi = 48)
public class ExpoPresentationDelegate implements PresentationDelegate {
    protected static final int ANDROID_NOTIFICATION_ID = 0;
    public static final String GROUP_SUMMARY_TAG_SUFFIX = ":expo-group-summary";
    protected static final String INTERNAL_IDENTIFIER_AUTHORITY = "foreign_notifications";
    protected static final String INTERNAL_IDENTIFIER_ID_KEY = "id";
    protected static final String INTERNAL_IDENTIFIER_SCHEME = "expo-notifications";
    protected static final String INTERNAL_IDENTIFIER_TAG_KEY = "tag";
    private final Context context;
    private final kq4 notificationManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int GROUP_SUMMARY_NOTIFICATION_ID = 24669629;
    private static final li4 presentationMutex = new ni4();

    /* JADX INFO: renamed from: expo.modules.notifications.service.delegates.ExpoPresentationDelegate$dismissAllNotifications$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lnv0;", "", "<anonymous>", "(Lnv0;)V"}, k = 3, mv = {2, 2, 0})
    @y41(c = "expo.modules.notifications.service.delegates.ExpoPresentationDelegate$dismissAllNotifications$1", f = "ExpoPresentationDelegate.kt", l = {347}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i47 implements Function2 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(rt0<? super AnonymousClass1> rt0Var) {
            super(2, rt0Var);
        }

        public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
            return ExpoPresentationDelegate.this.new AnonymousClass1(rt0Var);
        }

        public final Object invoke(nv0 nv0Var, rt0<? super Unit> rt0Var) {
            return ((AnonymousClass1) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ExpoPresentationDelegate expoPresentationDelegate;
            li4 li4Var;
            int i = this.label;
            if (i == 0) {
                tn2.C(obj);
                li4 li4Var2 = ExpoPresentationDelegate.presentationMutex;
                expoPresentationDelegate = ExpoPresentationDelegate.this;
                this.L$0 = li4Var2;
                this.L$1 = expoPresentationDelegate;
                this.I$0 = 0;
                this.label = 1;
                Object objE = li4Var2.e(this);
                ov0 ov0Var = ov0.x;
                if (objE == ov0Var) {
                    return ov0Var;
                }
                li4Var = li4Var2;
            } else {
                if (i != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                expoPresentationDelegate = (ExpoPresentationDelegate) this.L$1;
                li4Var = (li4) this.L$0;
                tn2.C(obj);
            }
            try {
                expoPresentationDelegate.notificationManager.b.cancelAll();
                return Unit.INSTANCE;
            } finally {
                li4Var.i(null);
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.notifications.service.delegates.ExpoPresentationDelegate$dismissNotifications$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lnv0;", "", "<anonymous>", "(Lnv0;)V"}, k = 3, mv = {2, 2, 0})
    @y41(c = "expo.modules.notifications.service.delegates.ExpoPresentationDelegate$dismissNotifications$1", f = "ExpoPresentationDelegate.kt", l = {347}, m = "invokeSuspend")
    public static final class C00011 extends i47 implements Function2 {
        final /* synthetic */ Collection<String> $identifiers;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ExpoPresentationDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00011(Collection<String> collection, ExpoPresentationDelegate expoPresentationDelegate, rt0<? super C00011> rt0Var) {
            super(2, rt0Var);
            this.$identifiers = collection;
            this.this$0 = expoPresentationDelegate;
        }

        private static final Collection<Notification> invokeSuspend$lambda$4$lambda$1(Lazy lazy) {
            return (Collection) lazy.getValue();
        }

        public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
            return new C00011(this.$identifiers, this.this$0, rt0Var);
        }

        public final Object invoke(nv0 nv0Var, rt0<? super Unit> rt0Var) {
            return ((C00011) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            li4 li4Var;
            Collection<String> collection;
            final ExpoPresentationDelegate expoPresentationDelegate;
            Object next;
            int i = this.label;
            if (i == 0) {
                tn2.C(obj);
                li4 li4Var2 = ExpoPresentationDelegate.presentationMutex;
                Collection<String> collection2 = this.$identifiers;
                ExpoPresentationDelegate expoPresentationDelegate2 = this.this$0;
                this.L$0 = li4Var2;
                this.L$1 = collection2;
                this.L$2 = expoPresentationDelegate2;
                this.I$0 = 0;
                this.label = 1;
                Object objE = li4Var2.e(this);
                ov0 ov0Var = ov0.x;
                if (objE == ov0Var) {
                    return ov0Var;
                }
                li4Var = li4Var2;
                collection = collection2;
                expoPresentationDelegate = expoPresentationDelegate2;
            } else {
                if (i != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                expoPresentationDelegate = (ExpoPresentationDelegate) this.L$2;
                collection = (Collection) this.L$1;
                li4Var = (li4) this.L$0;
                tn2.C(obj);
            }
            try {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                z47 z47Var = new z47(new pj2() { // from class: expo.modules.notifications.service.delegates.a
                    public final Object invoke() {
                        return expoPresentationDelegate.getAllPresentedNotifications();
                    }
                });
                for (String str : collection) {
                    Pair<String, Integer> notificationIdentifier = ExpoPresentationDelegate.INSTANCE.parseNotificationIdentifier(str);
                    if (notificationIdentifier != null) {
                        kq4 kq4Var = expoPresentationDelegate.notificationManager;
                        String str2 = (String) notificationIdentifier.first;
                        Object obj2 = notificationIdentifier.second;
                        obj2.getClass();
                        kq4Var.b.cancel(str2, ((Number) obj2).intValue());
                        linkedHashSet.add(new kotlin.Pair(notificationIdentifier.first, notificationIdentifier.second));
                    } else {
                        Iterator<T> it = invokeSuspend$lambda$4$lambda$1(z47Var).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!t73.d(((Notification) next).getNotificationRequest().getIdentifier(), str));
                        Notification notification = (Notification) next;
                        int notifyId = expoPresentationDelegate.getNotifyId(notification != null ? notification.getNotificationRequest() : null);
                        expoPresentationDelegate.notificationManager.b.cancel(str, notifyId);
                        linkedHashSet.add(new kotlin.Pair(str, new Integer(notifyId)));
                    }
                }
                expoPresentationDelegate.cleanUpOrphanedGroupSummaries(linkedHashSet);
                return Unit.INSTANCE;
            } finally {
                li4Var.i(null);
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.notifications.service.delegates.ExpoPresentationDelegate$presentNotification$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lnv0;", "", "<anonymous>", "(Lnv0;)V"}, k = 3, mv = {2, 2, 0})
    @y41(c = "expo.modules.notifications.service.delegates.ExpoPresentationDelegate$presentNotification$1", f = "ExpoPresentationDelegate.kt", l = {120}, m = "invokeSuspend")
    public static final class C00021 extends i47 implements Function2 {
        final /* synthetic */ NotificationBehaviorRecord $behavior;
        final /* synthetic */ Notification $notification;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00021(Notification notification, NotificationBehaviorRecord notificationBehaviorRecord, rt0<? super C00021> rt0Var) {
            super(2, rt0Var);
            this.$notification = notification;
            this.$behavior = notificationBehaviorRecord;
        }

        public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
            return ExpoPresentationDelegate.this.new C00021(this.$notification, this.$behavior, rt0Var);
        }

        public final Object invoke(nv0 nv0Var, rt0<? super Unit> rt0Var) {
            return ((C00021) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                tn2.C(obj);
                ExpoPresentationDelegate expoPresentationDelegate = ExpoPresentationDelegate.this;
                Notification notification = this.$notification;
                NotificationBehaviorRecord notificationBehaviorRecord = this.$behavior;
                this.label = 1;
                Object objPresentNotificationInternal$expo_notifications_release = expoPresentationDelegate.presentNotificationInternal$expo_notifications_release(notification, notificationBehaviorRecord, this);
                ov0 ov0Var = ov0.x;
                if (objPresentNotificationInternal$expo_notifications_release == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: expo.modules.notifications.service.delegates.ExpoPresentationDelegate$removeOrphanedGroupSummaries$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnv0;", "La56;", "", "<anonymous>", "(Lnv0;)La56;"}, k = 3, mv = {2, 2, 0})
    @y41(c = "expo.modules.notifications.service.delegates.ExpoPresentationDelegate$removeOrphanedGroupSummaries$1", f = "ExpoPresentationDelegate.kt", l = {347}, m = "invokeSuspend")
    public static final class C00031 extends i47 implements Function2 {
        final /* synthetic */ NotificationRequest $request;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00031(NotificationRequest notificationRequest, rt0<? super C00031> rt0Var) {
            super(2, rt0Var);
            this.$request = notificationRequest;
        }

        public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
            C00031 c00031 = ExpoPresentationDelegate.this.new C00031(this.$request, rt0Var);
            c00031.L$0 = obj;
            return c00031;
        }

        public final Object invoke(nv0 nv0Var, rt0<? super a56> rt0Var) {
            return ((C00031) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            ExpoPresentationDelegate expoPresentationDelegate;
            li4 li4Var;
            NotificationRequest notificationRequest;
            Object z46Var;
            nv0 nv0Var = (nv0) this.L$0;
            int i = this.label;
            if (i == 0) {
                tn2.C(obj);
                li4 li4Var2 = ExpoPresentationDelegate.presentationMutex;
                expoPresentationDelegate = ExpoPresentationDelegate.this;
                NotificationRequest notificationRequest2 = this.$request;
                this.L$0 = nv0Var;
                this.L$1 = li4Var2;
                this.L$2 = expoPresentationDelegate;
                this.L$3 = notificationRequest2;
                this.I$0 = 0;
                this.label = 1;
                Object objE = li4Var2.e(this);
                ov0 ov0Var = ov0.x;
                if (objE == ov0Var) {
                    return ov0Var;
                }
                li4Var = li4Var2;
                notificationRequest = notificationRequest2;
            } else {
                if (i != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                notificationRequest = (NotificationRequest) this.L$3;
                expoPresentationDelegate = (ExpoPresentationDelegate) this.L$2;
                li4Var = (li4) this.L$1;
                tn2.C(obj);
            }
            try {
                try {
                    expoPresentationDelegate.cleanUpOrphanedGroupSummaries(ml6.O(new kotlin.Pair(notificationRequest.getIdentifier(), new Integer(expoPresentationDelegate.getNotifyId(notificationRequest)))));
                    z46Var = Unit.INSTANCE;
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                Throwable thA = a56.a(z46Var);
                if (thA != null) {
                    Log.e(ExpoPresentationDelegate.INTERNAL_IDENTIFIER_SCHEME, "Failed to clean up group summary notifications.", thA);
                }
                return new a56(z46Var);
            } finally {
                li4Var.i(null);
            }
        }
    }

    public ExpoPresentationDelegate(Context context, kq4 kq4Var) {
        context.getClass();
        kq4Var.getClass();
        this.context = context;
        this.notificationManager = kq4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanUpOrphanedGroupSummaries(Set<kotlin.Pair<String, Integer>> cancelled) {
        List listA = this.notificationManager.a();
        listA.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
            if (!cancelled.contains(new kotlin.Pair(statusBarNotification.getTag(), Integer.valueOf(statusBarNotification.getId())))) {
                arrayList.add(obj);
            }
        }
        ArrayList<StatusBarNotification> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            StatusBarNotification statusBarNotification2 = (StatusBarNotification) obj2;
            Companion companion = INSTANCE;
            statusBarNotification2.getClass();
            if (companion.isGroupSummary(statusBarNotification2)) {
                arrayList2.add(obj2);
            }
        }
        for (StatusBarNotification statusBarNotification3 : arrayList2) {
            String group = statusBarNotification3.getNotification().getGroup();
            if (group != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            StatusBarNotification statusBarNotification4 = (StatusBarNotification) it.next();
                            Companion companion2 = INSTANCE;
                            statusBarNotification4.getClass();
                            if (!companion2.isGroupSummary(statusBarNotification4) && t73.d(statusBarNotification4.getNotification().getGroup(), group)) {
                                break;
                            }
                        }
                    }
                }
                kq4 kq4Var = this.notificationManager;
                kq4Var.b.cancel(statusBarNotification3.getTag(), statusBarNotification3.getId());
                break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void cleanUpOrphanedGroupSummaries$default(ExpoPresentationDelegate expoPresentationDelegate, Set set, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: cleanUpOrphanedGroupSummaries");
            return;
        }
        if ((i & 1) != 0) {
            set = ir1.x;
        }
        expoPresentationDelegate.cleanUpOrphanedGroupSummaries(set);
    }

    public static /* synthetic */ Object createNotification$suspendImpl(ExpoPresentationDelegate expoPresentationDelegate, Notification notification, NotificationBehaviorRecord notificationBehaviorRecord, rt0<? super android.app.Notification> rt0Var) {
        ExpoNotificationBuilder expoNotificationBuilder = new ExpoNotificationBuilder(expoPresentationDelegate.context, notification, new SharedPreferencesNotificationCategoriesStore(expoPresentationDelegate.context));
        expoNotificationBuilder.setAllowedBehavior(notificationBehaviorRecord);
        return expoNotificationBuilder.build(rt0Var);
    }

    private final Uri getNotificationSoundUri(Notification notification) {
        NotificationChannel notificationChannelK;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return new SoundResolver(this.context).resolve(notification.getNotificationRequest().getContent().getSoundName());
        }
        String notificationChannel = notification.getNotificationRequest().getTrigger().getNotificationChannel();
        if (notificationChannel != null) {
            kq4 kq4Var = this.notificationManager;
            if (i >= 26) {
                notificationChannelK = wd.k(kq4Var.b, notificationChannel);
            } else {
                kq4Var.getClass();
                notificationChannelK = null;
            }
            if (notificationChannelK != null) {
                return ja1.i(notificationChannelK);
            }
        }
        return null;
    }

    private final void postGroupSummary(String group, String childTag, android.app.Notification childNotification) {
        IconCompat iconCompat;
        IconCompat iconCompatB = null;
        String strH = Build.VERSION.SDK_INT >= 26 ? b02.h(childNotification) : null;
        Context context = this.context;
        cq4 cq4Var = strH != null ? new cq4(context, strH) : new cq4(context, null);
        Icon smallIcon = childNotification.getSmallIcon();
        if (smallIcon != null) {
            Context context2 = this.context;
            PorterDuff.Mode mode = IconCompat.k;
            int iV = hj7.v(smallIcon);
            if (iV == 2) {
                String strU = hj7.u(smallIcon);
                try {
                    iconCompatB = IconCompat.b(IconCompat.d(context2, strU), strU, hj7.t(smallIcon));
                } catch (Resources.NotFoundException unused) {
                    p70.s("Icon resource cannot be found");
                    return;
                }
            } else if (iV == 4) {
                Uri uriW = hj7.w(smallIcon);
                uriW.getClass();
                String string = uriW.toString();
                string.getClass();
                iconCompat = new IconCompat(4);
                iconCompat.b = string;
                iconCompatB = iconCompat;
            } else if (iV != 6) {
                iconCompatB = new IconCompat(-1);
                iconCompatB.b = smallIcon;
            } else {
                Uri uriW2 = hj7.w(smallIcon);
                uriW2.getClass();
                String string2 = uriW2.toString();
                string2.getClass();
                iconCompat = new IconCompat(6);
                iconCompat.b = string2;
                iconCompatB = iconCompat;
            }
        }
        if (iconCompatB != null) {
            cq4Var.y = iconCompatB.f(cq4Var.a);
        } else {
            cq4Var.w.icon = this.context.getApplicationInfo().icon;
        }
        List listA = this.notificationManager.a();
        listA.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
            Companion companion = INSTANCE;
            statusBarNotification.getClass();
            if (!companion.isGroupSummary(statusBarNotification) && t73.d(statusBarNotification.getNotification().getGroup(), group) && !t73.d(statusBarNotification.getTag(), childTag)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = ((StatusBarNotification) it.next()).getNotification().extras.getCharSequence("android.title");
            if (charSequence != null) {
                arrayList2.add(charSequence);
            }
        }
        bq4 bq4Var = new bq4(1);
        bq4Var.A = new ArrayList();
        for (CharSequence charSequence2 : gl0.N0(arrayList2, hl0.U(childNotification.extras.getCharSequence("android.title")))) {
            if (charSequence2 != null) {
                ((ArrayList) bq4Var.A).add(cq4.b(charSequence2));
            }
        }
        cq4Var.e = cq4.b(this.context.getApplicationInfo().loadLabel(this.context.getPackageManager()));
        cq4Var.g(bq4Var);
        cq4Var.n = group;
        cq4Var.o = true;
        cq4Var.u = 2;
        android.app.Notification notificationA = cq4Var.a();
        notificationA.getClass();
        this.notificationManager.b(dr0.t(group, GROUP_SUMMARY_TAG_SUFFIX), GROUP_SUMMARY_NOTIFICATION_ID, notificationA);
    }

    public Object createNotification(Notification notification, NotificationBehaviorRecord notificationBehaviorRecord, rt0<? super android.app.Notification> rt0Var) {
        return createNotification$suspendImpl(this, notification, notificationBehaviorRecord, rt0Var);
    }

    @Override // expo.modules.notifications.service.interfaces.PresentationDelegate
    public void dismissAllNotifications() {
        qj8.z(new AnonymousClass1(null));
    }

    @Override // expo.modules.notifications.service.interfaces.PresentationDelegate
    public void dismissNotifications(Collection<String> identifiers) {
        identifiers.getClass();
        qj8.z(new C00011(identifiers, this, null));
    }

    public JSONObject fromBundle(Bundle bundle) {
        bundle.getClass();
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, JSONObject.wrap(bundle.get(str)));
            } catch (JSONException e) {
                Log.d(INTERNAL_IDENTIFIER_SCHEME, "Error encountered while serializing Android notification extras: " + str + " -> " + bundle.get(str), e);
            }
        }
        return jSONObject;
    }

    @Override // expo.modules.notifications.service.interfaces.PresentationDelegate
    public Collection<Notification> getAllPresentedNotifications() {
        List listA = this.notificationManager.a();
        listA.getClass();
        ArrayList<StatusBarNotification> arrayList = new ArrayList();
        for (Object obj : listA) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
            Companion companion = INSTANCE;
            statusBarNotification.getClass();
            if (!companion.isGroupSummary(statusBarNotification)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (StatusBarNotification statusBarNotification2 : arrayList) {
            statusBarNotification2.getClass();
            Notification notification = getNotification(statusBarNotification2);
            if (notification != null) {
                arrayList2.add(notification);
            }
        }
        return arrayList2;
    }

    public final Context getContext() {
        return this.context;
    }

    public Notification getNotification(StatusBarNotification statusBarNotification) {
        statusBarNotification.getClass();
        android.app.Notification notification = statusBarNotification.getNotification();
        byte[] byteArray = notification.extras.getByteArray(ExpoNotificationBuilder.EXTRAS_MARSHALLED_NOTIFICATION_REQUEST_KEY);
        if (byteArray != null) {
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                NotificationRequest notificationRequestCreateFromParcel = NotificationRequest.CREATOR.createFromParcel(parcelObtain);
                notificationRequestCreateFromParcel.getClass();
                parcelObtain.recycle();
                return new Notification(notificationRequestCreateFromParcel, new Date(statusBarNotification.getPostTime()));
            } catch (Exception unused) {
                Log.e(INTERNAL_IDENTIFIER_SCHEME, "Could not unmarshall NotificationRequest from (" + statusBarNotification.getTag() + ", " + statusBarNotification.getId() + ").");
            }
        }
        NotificationContent.Builder builder = new NotificationContent.Builder();
        CharSequence charSequence = notification.extras.getCharSequence("android.title");
        NotificationContent.Builder title = builder.setTitle(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = notification.extras.getCharSequence("android.text");
        NotificationContent.Builder text = title.setText(charSequence2 != null ? charSequence2.toString() : null);
        CharSequence charSequence3 = notification.extras.getCharSequence("android.subText");
        NotificationContent.Builder sticky = text.setSubtitle(charSequence3 != null ? charSequence3.toString() : null).setAutoDismiss((notification.flags & 16) != 0).setSticky((notification.flags & 2) != 0);
        String group = notification.getGroup();
        if (group == null || group.equals("silent")) {
            group = null;
        }
        NotificationContent.Builder sound = sticky.setGroup(group).setPriority(NotificationPriority.fromNativeValue(notification.priority)).setVibrationPattern(notification.vibrate).setSound(notification.sound);
        Bundle bundle = notification.extras;
        bundle.getClass();
        return new Notification(new NotificationRequest(INSTANCE.getInternalIdentifierKey(statusBarNotification), sound.setBody(fromBundle(bundle)).build(), null), new Date(statusBarNotification.getPostTime()));
    }

    public int getNotifyId(NotificationRequest request) {
        return 0;
    }

    @Override // expo.modules.notifications.service.interfaces.PresentationDelegate
    public void presentNotification(Notification notification, NotificationBehaviorRecord behavior) {
        notification.getClass();
        if (behavior == null || behavior.getShouldPresentAlert()) {
            ra1 ra1Var = xj1.a;
            qj8.q(zj4.c(m91.x), null, null, new C00021(notification, behavior, null), 3);
        } else if (behavior.getShouldPlaySound()) {
            Uri notificationSoundUri = getNotificationSoundUri(notification);
            if (notificationSoundUri == null) {
                notificationSoundUri = Settings.System.DEFAULT_NOTIFICATION_URI;
            }
            RingtoneManager.getRingtone(this.context, notificationSoundUri).play();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef */
    /* JADX WARN: Code duplicated, block: B:48:0x0105 */
    /* JADX WARN: Code duplicated, block: B:57:0x012f */
    /* JADX WARN: Code duplicated, block: B:64:0x0119 */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object presentNotificationInternal$expo_notifications_release(Notification notification, NotificationBehaviorRecord notificationBehaviorRecord, rt0<? super Unit> rt0Var) {
        ExpoPresentationDelegate$presentNotificationInternal$1 expoPresentationDelegate$presentNotificationInternal$1;
        android.app.Notification notification2;
        String identifier;
        NotificationRequest notificationRequest;
        int i;
        li4 li4Var;
        Iterator it;
        Object next;
        StatusBarNotification statusBarNotification;
        Object z46Var;
        Throwable thA;
        String group;
        Object z46Var2;
        Throwable thA2;
        Set<kotlin.Pair<String, Integer>> setO;
        StatusBarNotification statusBarNotification2;
        if (rt0Var instanceof ExpoPresentationDelegate$presentNotificationInternal$1) {
            expoPresentationDelegate$presentNotificationInternal$1 = (ExpoPresentationDelegate$presentNotificationInternal$1) rt0Var;
            int i2 = expoPresentationDelegate$presentNotificationInternal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                expoPresentationDelegate$presentNotificationInternal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                expoPresentationDelegate$presentNotificationInternal$1 = new ExpoPresentationDelegate$presentNotificationInternal$1(this, rt0Var);
            }
        } else {
            expoPresentationDelegate$presentNotificationInternal$1 = new ExpoPresentationDelegate$presentNotificationInternal$1(this, rt0Var);
        }
        Object objCreateNotification = expoPresentationDelegate$presentNotificationInternal$1.result;
        int i3 = expoPresentationDelegate$presentNotificationInternal$1.label;
        Object obj = ov0.x;
        if (i3 == 0) {
            tn2.C(objCreateNotification);
            expoPresentationDelegate$presentNotificationInternal$1.L$0 = notification;
            expoPresentationDelegate$presentNotificationInternal$1.L$1 = null;
            expoPresentationDelegate$presentNotificationInternal$1.label = 1;
            objCreateNotification = createNotification(notification, notificationBehaviorRecord, expoPresentationDelegate$presentNotificationInternal$1);
            if (objCreateNotification != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            notification = (Notification) expoPresentationDelegate$presentNotificationInternal$1.L$0;
            tn2.C(objCreateNotification);
        } else {
            if (i3 != 2) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = expoPresentationDelegate$presentNotificationInternal$1.I$0;
            li4Var = (li4) expoPresentationDelegate$presentNotificationInternal$1.L$5;
            identifier = (String) expoPresentationDelegate$presentNotificationInternal$1.L$4;
            notificationRequest = (NotificationRequest) expoPresentationDelegate$presentNotificationInternal$1.L$3;
            notification2 = (android.app.Notification) expoPresentationDelegate$presentNotificationInternal$1.L$2;
            tn2.C(objCreateNotification);
        }
        try {
            List listA = this.notificationManager.a();
            listA.getClass();
            it = listA.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                statusBarNotification2 = (StatusBarNotification) next;
                if (!t73.d(statusBarNotification2.getTag(), identifier) && statusBarNotification2.getId() == i) {
                    break;
                }
            }
            statusBarNotification = (StatusBarNotification) next;
            try {
                if (statusBarNotification != null || t73.d(statusBarNotification.getNotification().getGroup(), notificationRequest.getContent().getGroup())) {
                    setO = ir1.x;
                } else {
                    setO = ml6.O(new kotlin.Pair(identifier, new Integer(i)));
                }
                cleanUpOrphanedGroupSummaries(setO);
                z46Var = Unit.INSTANCE;
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            thA = a56.a(z46Var);
            if (thA != null) {
                Log.e(INTERNAL_IDENTIFIER_SCHEME, "Failed to clean up group summary notifications.", thA);
            }
            this.notificationManager.b(identifier, i, notification2);
            group = notificationRequest.getContent().getGroup();
            if (group != null) {
                try {
                    identifier.getClass();
                    postGroupSummary(group, identifier, notification2);
                    z46Var2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                thA2 = a56.a(z46Var2);
                if (thA2 != null) {
                    Log.e(INTERNAL_IDENTIFIER_SCHEME, "Failed to post a group summary notification.", thA2);
                }
            }
            li4Var.i(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            li4Var.i(null);
            throw th3;
        }
        notification2 = (android.app.Notification) objCreateNotification;
        NotificationRequest notificationRequest2 = notification.getNotificationRequest();
        identifier = notificationRequest2.getIdentifier();
        int notifyId = getNotifyId(notificationRequest2);
        li4 li4Var2 = presentationMutex;
        expoPresentationDelegate$presentNotificationInternal$1.L$0 = null;
        expoPresentationDelegate$presentNotificationInternal$1.L$1 = null;
        expoPresentationDelegate$presentNotificationInternal$1.L$2 = notification2;
        expoPresentationDelegate$presentNotificationInternal$1.L$3 = notificationRequest2;
        expoPresentationDelegate$presentNotificationInternal$1.L$4 = identifier;
        expoPresentationDelegate$presentNotificationInternal$1.L$5 = li4Var2;
        expoPresentationDelegate$presentNotificationInternal$1.I$0 = notifyId;
        expoPresentationDelegate$presentNotificationInternal$1.I$1 = 0;
        expoPresentationDelegate$presentNotificationInternal$1.label = 2;
        if (li4Var2.e(expoPresentationDelegate$presentNotificationInternal$1) != obj) {
            notificationRequest = notificationRequest2;
            i = notifyId;
            li4Var = li4Var2;
            try {
                List listA2 = this.notificationManager.a();
                listA2.getClass();
                it = listA2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    statusBarNotification2 = (StatusBarNotification) next;
                    if (!t73.d(statusBarNotification2.getTag(), identifier)) {
                    }
                }
                statusBarNotification = (StatusBarNotification) next;
                try {
                    if (statusBarNotification != null) {
                        setO = ir1.x;
                    } else {
                        setO = ir1.x;
                    }
                    cleanUpOrphanedGroupSummaries(setO);
                    z46Var = Unit.INSTANCE;
                } catch (Throwable th4) {
                    z46Var = new z46(th4);
                }
                thA = a56.a(z46Var);
                if (thA != null) {
                    Log.e(INTERNAL_IDENTIFIER_SCHEME, "Failed to clean up group summary notifications.", thA);
                }
                this.notificationManager.b(identifier, i, notification2);
                group = notificationRequest.getContent().getGroup();
                if (group != null) {
                    try {
                        identifier.getClass();
                        postGroupSummary(group, identifier, notification2);
                        z46Var2 = Unit.INSTANCE;
                    } catch (Throwable th5) {
                        z46Var2 = new z46(th5);
                    }
                    thA2 = a56.a(z46Var2);
                    if (thA2 != null) {
                        Log.e(INTERNAL_IDENTIFIER_SCHEME, "Failed to post a group summary notification.", thA2);
                    }
                }
                li4Var.i(null);
                return Unit.INSTANCE;
            } catch (Throwable th6) {
                li4Var.i(null);
                throw th6;
            }
        }
        return obj;
    }

    @Override // expo.modules.notifications.service.interfaces.PresentationDelegate
    public void removeOrphanedGroupSummaries(Notification dismissed) {
        dismissed.getClass();
        qj8.z(new C00031(dismissed.getNotificationRequest(), null));
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\f8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\t8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\t8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\t8\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, d2 = {"Lexpo/modules/notifications/service/delegates/ExpoPresentationDelegate$Companion;", "", "<init>", "()V", "Landroid/service/notification/StatusBarNotification;", NotificationsService.NOTIFICATION_KEY, "", "isGroupSummary", "(Landroid/service/notification/StatusBarNotification;)Z", "", NotificationsService.IDENTIFIER_KEY, "Landroid/util/Pair;", "", "parseNotificationIdentifier", "(Ljava/lang/String;)Landroid/util/Pair;", "getInternalIdentifierKey", "(Landroid/service/notification/StatusBarNotification;)Ljava/lang/String;",
        "GROUP_SUMMARY_NOTIFICATION_ID", "I", "getGROUP_SUMMARY_NOTIFICATION_ID$expo_notifications_release", "()I", "ANDROID_NOTIFICATION_ID", "GROUP_SUMMARY_TAG_SUFFIX", "Ljava/lang/String;", "Lli4;", "presentationMutex", "Lli4;", "INTERNAL_IDENTIFIER_SCHEME", "INTERNAL_IDENTIFIER_AUTHORITY", "INTERNAL_IDENTIFIER_TAG_KEY", "INTERNAL_IDENTIFIER_ID_KEY", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isGroupSummary(StatusBarNotification notification) {
            String tag;
            return ((notification.getNotification().flags & 512) == 0 || (tag = notification.getTag()) == null || !u17.a0(tag, ExpoPresentationDelegate.GROUP_SUMMARY_TAG_SUFFIX, false)) ? false : true;
        }

        public final int getGROUP_SUMMARY_NOTIFICATION_ID$expo_notifications_release() {
            return ExpoPresentationDelegate.GROUP_SUMMARY_NOTIFICATION_ID;
        }

        public final String getInternalIdentifierKey(StatusBarNotification notification) {
            notification.getClass();
            Uri.Builder builderBuildUpon = Uri.parse("expo-notifications://foreign_notifications").buildUpon();
            String tag = notification.getTag();
            if (tag != null) {
                builderBuildUpon.appendQueryParameter(ExpoPresentationDelegate.INTERNAL_IDENTIFIER_TAG_KEY, tag);
            }
            builderBuildUpon.appendQueryParameter("id", String.valueOf(notification.getId()));
            String string = builderBuildUpon.toString();
            string.getClass();
            return string;
        }

        public final Pair<String, Integer> parseNotificationIdentifier(String identifier) {
            identifier.getClass();
            try {
                Uri uri = Uri.parse(identifier);
                if (!ExpoPresentationDelegate.INTERNAL_IDENTIFIER_SCHEME.equals(uri.getScheme()) || !ExpoPresentationDelegate.INTERNAL_IDENTIFIER_AUTHORITY.equals(uri.getAuthority())) {
                    return null;
                }
                String queryParameter = uri.getQueryParameter(ExpoPresentationDelegate.INTERNAL_IDENTIFIER_TAG_KEY);
                String queryParameter2 = uri.getQueryParameter("id");
                queryParameter2.getClass();
                return new Pair<>(queryParameter, Integer.valueOf(Integer.parseInt(queryParameter2)));
            } catch (NullPointerException e) {
                Log.e(ExpoPresentationDelegate.INTERNAL_IDENTIFIER_SCHEME, "Malformed foreign notification identifier: ".concat(identifier), e);
                return null;
            } catch (NumberFormatException e2) {
                Log.e(ExpoPresentationDelegate.INTERNAL_IDENTIFIER_SCHEME, "Malformed foreign notification identifier: ".concat(identifier), e2);
                return null;
            } catch (UnsupportedOperationException e3) {
                Log.e(ExpoPresentationDelegate.INTERNAL_IDENTIFIER_SCHEME, "Malformed foreign notification identifier: ".concat(identifier), e3);
                return null;
            }
        }

        private Companion() {
        }
    }

    public ExpoPresentationDelegate(Context context, kq4 kq4Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new kq4(context) : kq4Var);
    }
}
