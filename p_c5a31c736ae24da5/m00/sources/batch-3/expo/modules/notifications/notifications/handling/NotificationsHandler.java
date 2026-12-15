package expo.modules.notifications.notifications.handling;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.fv1;
import defpackage.fz;
import defpackage.ih7;
import expo.modules.notifications.NotificationWasAlreadyHandledException;
import expo.modules.notifications.notifications.NotificationManager;
import expo.modules.notifications.notifications.interfaces.INotificationContent;
import expo.modules.notifications.notifications.interfaces.NotificationListener;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.model.NotificationBehaviorRecord;
import expo.modules.notifications.notifications.model.NotificationResponse;
import expo.modules.notifications.notifications.model.RemoteNotificationContent;
import expo.modules.notifications.service.NotificationsService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lexpo/modules/notifications/notifications/handling/NotificationsHandler;", "Lhf4;", "Lexpo/modules/notifications/notifications/interfaces/NotificationListener;", "<init>", "()V", "", NotificationsService.IDENTIFIER_KEY, "Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;", "behavior", "Lcd5;", "promise", "", "handleNotificationAsync", "(Ljava/lang/String;Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;Lcd5;)V", "Lmf4;", "definition", "()Lmf4;", "Lexpo/modules/notifications/notifications/model/Notification;", NotificationsService.NOTIFICATION_KEY, "onNotificationReceived", "(Lexpo/modules/notifications/notifications/model/Notification;)V", "Lexpo/modules/notifications/notifications/handling/SingleNotificationHandlerTask;",
    "task", "onTaskFinished", "(Lexpo/modules/notifications/notifications/handling/SingleNotificationHandlerTask;)V", "Landroid/os/HandlerThread;", "notificationsHandlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "", "tasksMap", "Ljava/util/Map;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class NotificationsHandler extends hf4 implements NotificationListener {
    private Handler handler;
    private HandlerThread notificationsHandlerThread;
    private final Map<String, SingleNotificationHandlerTask> tasksMap = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNotificationAsync(String identifier, NotificationBehaviorRecord behavior, cd5 promise) throws NotificationWasAlreadyHandledException {
        SingleNotificationHandlerTask singleNotificationHandlerTask = this.tasksMap.get(identifier);
        if (singleNotificationHandlerTask == null) {
            throw new NotificationWasAlreadyHandledException(identifier);
        }
        singleNotificationHandlerTask.processNotificationWithBehavior(behavior, promise);
    }

    public mf4 definition() {
        Object z46Var;
        Object z46Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            final lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = lf4Var.n;
            lf4Var.l = "ExpoNotificationsHandlerModule";
            lf4Var.b(new String[]{"onHandleNotification", "onHandleNotificationTimeout"});
            lf4Var.c("onHandleNotification", new pj2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$1$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m19invoke() {
                    NotificationManager.INSTANCE.addListener(this.this$0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m19invoke();
                    return Unit.INSTANCE;
                }
            });
            lf4Var.d("onHandleNotification", new pj2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$1$2
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m20invoke() {
                    NotificationManager.INSTANCE.removeListener(this.this$0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m20invoke();
                    return Unit.INSTANCE;
                }
            });
            fv1 fv1Var = fv1.x;
            linkedHashMap.put(fv1Var, new fz(fv1Var, new pj2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$lambda$3$$inlined$OnCreate$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m23invoke() {
                    this.this$0.notificationsHandlerThread = new HandlerThread(pa3.i("NotificationsHandlerThread - ", lf4Var.getClass()));
                    HandlerThread handlerThread = this.this$0.notificationsHandlerThread;
                    if (handlerThread == null) {
                        t73.J("notificationsHandlerThread");
                        throw null;
                    }
                    handlerThread.start();
                    NotificationsHandler notificationsHandler = this.this$0;
                    HandlerThread handlerThread2 = this.this$0.notificationsHandlerThread;
                    if (handlerThread2 != null) {
                        notificationsHandler.handler = new Handler(handlerThread2.getLooper());
                    } else {
                        t73.J("notificationsHandlerThread");
                        throw null;
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m23invoke();
                    return Unit.INSTANCE;
                }
            }));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap.put(fv1Var2, new fz(fv1Var2, new pj2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$lambda$3$$inlined$OnDestroy$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m24invoke() {
                    NotificationManager.INSTANCE.removeListener(this.this$0);
                    Iterator it = this.this$0.tasksMap.values().iterator();
                    while (it.hasNext()) {
                        ((SingleNotificationHandlerTask) it.next()).stop();
                    }
                    HandlerThread handlerThread = this.this$0.notificationsHandlerThread;
                    if (handlerThread != null) {
                        handlerThread.quit();
                    } else {
                        t73.J("notificationsHandlerThread");
                        throw null;
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m24invoke();
                    return Unit.INSTANCE;
                }
            }));
            ih7 ih7Var = ((ru4) lf4Var).a;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            Object obj = null;
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$lambda$3$$inlined$AsyncFunctionWithPromise$1
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m21invoke() {
                            return iz5.d(String.class);
                        }
                    });
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(String.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(NotificationBehaviorRecord.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.a(NotificationBehaviorRecord.class, false, NotificationBehaviorRecord.__Pika.__pika$IntrospectionData)), new pj2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$lambda$3$$inlined$AsyncFunctionWithPromise$2
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m22invoke() {
                            return iz5.d(NotificationBehaviorRecord.class);
                        }
                    });
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (!(z46Var2 instanceof z46)) {
                    obj = z46Var2;
                }
                lh7 lh7VarG2 = (lh7) obj;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(NotificationBehaviorRecord.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            ((ru4) lf4Var).f.put("handleNotificationAsync", new im("handleNotificationAsync", new kd[]{kdVar, kdVar2}, new Function2() { // from class: expo.modules.notifications.notifications.handling.NotificationsHandler$definition$lambda$3$$inlined$AsyncFunctionWithPromise$3
                public final void invoke(Object[] objArr, cd5 cd5Var) throws NotificationWasAlreadyHandledException {
                    objArr.getClass();
                    cd5Var.getClass();
                    Object obj2 = objArr[0];
                    NotificationBehaviorRecord notificationBehaviorRecord = (NotificationBehaviorRecord) objArr[1];
                    this.$receiver$inlined.handleNotificationAsync((String) obj2, notificationBehaviorRecord, cd5Var);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws NotificationWasAlreadyHandledException {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public void onNotificationReceived(Notification notification) {
        notification.getClass();
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF == null) {
            return;
        }
        INotificationContent content = notification.getNotificationRequest().getContent();
        if ((content instanceof RemoteNotificationContent) && ((RemoteNotificationContent) content).getIsDataOnly()) {
            return;
        }
        oi3 oi3VarA = getAppContext().a(this);
        Handler handler = this.handler;
        if (handler == null) {
            t73.J("handler");
            throw null;
        }
        SingleNotificationHandlerTask singleNotificationHandlerTask = new SingleNotificationHandlerTask(reactApplicationContextF, oi3VarA, handler, notification, this);
        this.tasksMap.put(singleNotificationHandlerTask.getIdentifier(), singleNotificationHandlerTask);
        singleNotificationHandlerTask.start();
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public boolean onNotificationResponseIntentReceived(Bundle bundle) {
        return super.onNotificationResponseIntentReceived(bundle);
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public boolean onNotificationResponseReceived(NotificationResponse notificationResponse) {
        return super.onNotificationResponseReceived(notificationResponse);
    }

    @Override // expo.modules.notifications.notifications.interfaces.NotificationListener
    public void onNotificationsDropped() {
        super.onNotificationsDropped();
    }

    public final void onTaskFinished(SingleNotificationHandlerTask task) {
        task.getClass();
        this.tasksMap.remove(task.getIdentifier());
    }
}
