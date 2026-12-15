package expo.modules.notifications.notifications.emitting;

import android.os.Bundle;
import android.os.Trace;
import defpackage.fv1;
import defpackage.fz;
import defpackage.h56;
import expo.modules.notifications.notifications.NotificationManager;
import expo.modules.notifications.notifications.NotificationSerializer;
import expo.modules.notifications.notifications.debug.DebugLogging;
import expo.modules.notifications.notifications.interfaces.NotificationListener;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationResponse;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0004R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lexpo/modules/notifications/notifications/emitting/NotificationsEmitter;", "Lhf4;", "Lexpo/modules/notifications/notifications/interfaces/NotificationListener;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "Lexpo/modules/notifications/notifications/model/Notification;", NotificationsService.NOTIFICATION_KEY, "", "onNotificationReceived", "(Lexpo/modules/notifications/notifications/model/Notification;)V", "Lexpo/modules/notifications/notifications/model/NotificationResponse;", "response", "", "onNotificationResponseReceived", "(Lexpo/modules/notifications/notifications/model/NotificationResponse;)Z", "Landroid/os/Bundle;", "extras", "onNotificationResponseIntentReceived", "(Landroid/os/Bundle;)Z", "onNotificationsDropped", "lastNotificationResponseBundle", "Landroid/os/Bundle;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class NotificationsEmitter extends hf4 implements NotificationListener {
    private Bundle lastNotificationResponseBundle;

    public mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            LinkedHashMap linkedHashMap2 = lf4Var.n;
            lf4Var.l = "ExpoNotificationsEmitter";
            lf4Var.b(new String[]{"onDidReceiveNotification", "onNotificationsDeleted", "onDidReceiveNotificationResponse"});
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new pj2() { // from class: expo.modules.notifications.notifications.emitting.NotificationsEmitter$definition$lambda$4$$inlined$OnCreate$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m17invoke() {
                    NotificationManager.INSTANCE.addListener(this.this$0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m17invoke();
                    return Unit.INSTANCE;
                }
            }));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new pj2() { // from class: expo.modules.notifications.notifications.emitting.NotificationsEmitter$definition$lambda$4$$inlined$OnDestroy$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m18invoke() {
                    NotificationManager.INSTANCE.removeListener(this.this$0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m18invoke();
                    return Unit.INSTANCE;
                }
            }));
            kd[] kdVarArr = new kd[0];
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var = (h56) linkedHashMap3.get(Bundle.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Bundle.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Bundle.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap3.put(Bundle.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("getLastNotificationResponse", new u47("getLastNotificationResponse", kdVarArr, h56Var, new Function1() { // from class: expo.modules.notifications.notifications.emitting.NotificationsEmitter$definition$lambda$4$$inlined$Function$1
                public final Object invoke(Object[] objArr) {
                    objArr.getClass();
                    return this.this$0.lastNotificationResponseBundle;
                }
            }));
            kd[] kdVarArr2 = new kd[0];
            h56 h56Var3 = (h56) linkedHashMap3.get(Object.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Object.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Object.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap3.put(Object.class, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap.put("clearLastNotificationResponse", new u47("clearLastNotificationResponse", kdVarArr2, h56Var3, new Function1() { // from class: expo.modules.notifications.notifications.emitting.NotificationsEmitter$definition$lambda$4$$inlined$FunctionWithoutArgs$1
                public final Object invoke(Object[] objArr) {
                    objArr.getClass();
                    this.this$0.lastNotificationResponseBundle = null;
                    return null;
                }
            }));
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public void onNotificationReceived(Notification notification) {
        notification.getClass();
        Bundle bundle = NotificationSerializer.toBundle(notification);
        bundle.getClass();
        DebugLogging.logBundle("NotificationsEmitter.onNotificationReceived", bundle);
        sendEvent("onDidReceiveNotification", bundle);
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public boolean onNotificationResponseIntentReceived(Bundle extras) {
        extras.getClass();
        Bundle responseBundleFromExtras = NotificationSerializer.toResponseBundleFromExtras(extras);
        responseBundleFromExtras.getClass();
        DebugLogging.logBundle("NotificationsEmitter.onNotificationResponseIntentReceived", responseBundleFromExtras);
        this.lastNotificationResponseBundle = responseBundleFromExtras;
        sendEvent("onDidReceiveNotificationResponse", responseBundleFromExtras);
        return true;
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public boolean onNotificationResponseReceived(NotificationResponse response) {
        response.getClass();
        Bundle bundle = NotificationSerializer.toBundle(response);
        bundle.getClass();
        DebugLogging.logBundle("NotificationsEmitter.onNotificationResponseReceived", bundle);
        this.lastNotificationResponseBundle = bundle;
        sendEvent("onDidReceiveNotificationResponse", bundle);
        return true;
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public void onNotificationsDropped() {
        sendEvent("onNotificationsDeleted", Bundle.EMPTY);
    }
}
