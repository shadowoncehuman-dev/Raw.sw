package expo.modules.notifications.notifications.scheduling;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.ih7;
import expo.modules.notifications.UtilsKt;
import expo.modules.notifications.notifications.ArgumentsNotificationContentBuilder;
import expo.modules.notifications.notifications.NotificationSerializer;
import expo.modules.notifications.notifications.interfaces.NotificationTrigger;
import expo.modules.notifications.notifications.interfaces.SchedulableNotificationTrigger;
import expo.modules.notifications.notifications.model.NotificationContent;
import expo.modules.notifications.notifications.model.NotificationRequest;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.notifications.triggers.ChannelAwareTrigger;
import expo.modules.notifications.notifications.triggers.DailyTrigger;
import expo.modules.notifications.notifications.triggers.DateTrigger;
import expo.modules.notifications.notifications.triggers.MonthlyTrigger;
import expo.modules.notifications.notifications.triggers.TimeIntervalTrigger;
import expo.modules.notifications.notifications.triggers.WeeklyTrigger;
import expo.modules.notifications.notifications.triggers.YearlyTrigger;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\tj\u0002`\rH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010$\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0&H\u0014¢\u0006\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lexpo/modules/notifications/notifications/scheduling/NotificationScheduler;",
    "Lhf4;", "<init>", "()V", "Lev5;", "params", "", "usesAlarmClock", "(Lev5;)Z", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "", "Lexpo/modules/notifications/ResultReceiverBody;", ExpoNotificationBuilder.EXTRAS_BODY_KEY, "Landroid/os/ResultReceiver;", "createResultReceiver", "(Lkotlin/jvm/functions/Function2;)Landroid/os/ResultReceiver;", "Lmf4;", "definition", "()Lmf4;", "", NotificationsService.IDENTIFIER_KEY, "Lcd5;", "promise", "cancelScheduledNotificationAsync", "(Ljava/lang/String;Lcd5;)V", "cancelAllScheduledNotificationsAsync", "(Lcd5;)V", "Lexpo/modules/notifications/notifications/interfaces/NotificationTrigger;", "triggerFromParams", "(Lev5;)Lexpo/modules/notifications/notifications/interfaces/NotificationTrigger;", "Lexpo/modules/notifications/notifications/model/NotificationContent;", "content", "notificationTrigger", "Lexpo/modules/notifications/notifications/model/NotificationRequest;", "createNotificationRequest", "(Ljava/lang/String;Lexpo/modules/notifications/notifications/model/NotificationContent;Lexpo/modules/notifications/notifications/interfaces/NotificationTrigger;)Lexpo/modules/notifications/notifications/model/NotificationRequest;", "", "requests", "", "serializeScheduledNotificationRequests", "(Ljava/util/Collection;)Ljava/util/List;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/content/Context;", "getSchedulingContext", "()Landroid/content/Context;", "schedulingContext", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class NotificationScheduler extends hf4 {
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelAllScheduledNotificationsAsync$lambda$6(cd5 cd5Var, int i, Bundle bundle) {
        if (i == 0) {
            cd5Var.resolve(null);
        } else {
            Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
            cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_CANCEL", "Failed to cancel all notifications.", serializable instanceof Exception ? (Exception) serializable : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelScheduledNotificationAsync$lambda$5(cd5 cd5Var, int i, Bundle bundle) {
        if (i == 0) {
            cd5Var.resolve(null);
        } else {
            Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
            cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_CANCEL", "Failed to cancel notification.", serializable instanceof Exception ? (Exception) serializable : null);
        }
        return Unit.INSTANCE;
    }

    private final boolean usesAlarmClock(ev5 params) {
        String strB = ((d14) params).b("delivery", "bestEffort");
        if (t73.d(strB, "bestEffort")) {
            return false;
        }
        if (t73.d(strB, "alarmClock")) {
            return true;
        }
        throw new a83(dr0.j("Unsupported trigger delivery \"", strB, "\". Use \"bestEffort\" or \"alarmClock\"."));
    }

    public void cancelAllScheduledNotificationsAsync(cd5 promise) {
        promise.getClass();
        NotificationsService.INSTANCE.removeAllScheduledNotifications(getSchedulingContext(), createResultReceiver(new zz1(promise, 4)));
    }

    public void cancelScheduledNotificationAsync(String identifier, cd5 promise) {
        identifier.getClass();
        promise.getClass();
        NotificationsService.INSTANCE.removeScheduledNotification(getSchedulingContext(), identifier, createResultReceiver(new zz1(promise, 3)));
    }

    public NotificationRequest createNotificationRequest(String identifier, NotificationContent content, NotificationTrigger notificationTrigger) {
        identifier.getClass();
        content.getClass();
        return new NotificationRequest(identifier, content, notificationTrigger);
    }

    public final ResultReceiver createResultReceiver(Function2 body) {
        body.getClass();
        return UtilsKt.createDefaultResultReceiver(this.handler, body);
    }

    public mf4 definition() {
        lf4 lf4Var;
        Class cls;
        Class cls2;
        Class cls3;
        Object obj;
        Class cls4;
        Class cls5;
        im imVar;
        j30 j30Var;
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var5;
        Object z46Var6;
        Object z46Var7;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoNotificationScheduler";
            boolean zEquals = cd5.class.equals(cd5.class);
            Class cls6 = Float.TYPE;
            Class cls7 = Double.TYPE;
            Class cls8 = Boolean.TYPE;
            Class cls9 = Integer.TYPE;
            if (zEquals) {
                lf4Var = lf4Var2;
                imVar = new im("getAllScheduledNotificationsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunction$1
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        NotificationsService.Companion companion = NotificationsService.INSTANCE;
                        Context schedulingContext = this.this$0.getSchedulingContext();
                        NotificationScheduler notificationScheduler = this.this$0;
                        companion.getAllScheduledNotifications(schedulingContext, notificationScheduler.createResultReceiver(new NotificationScheduler$definition$1$1$1(cd5Var, notificationScheduler)));
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                cls = cd5.class;
                cls2 = cls7;
                cls5 = cls8;
                cls3 = cls9;
                obj = Unit.class;
                cls4 = String.class;
            } else {
                lf4Var = lf4Var2;
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m49invoke() {
                                return iz5.d(cd5.class);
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
                        lh7VarG = x78.G(iz5.d(cd5.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunction$3
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        NotificationsService.Companion companion = NotificationsService.INSTANCE;
                        Context schedulingContext = this.this$0.getSchedulingContext();
                        NotificationScheduler notificationScheduler = this.this$0;
                        companion.getAllScheduledNotifications(schedulingContext, notificationScheduler.createResultReceiver(new NotificationScheduler$definition$1$1$1(cd5Var, notificationScheduler)));
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(cls9)) {
                    cls2 = cls7;
                    obj = Unit.class;
                    cls = cd5.class;
                    cls4 = String.class;
                    cls3 = cls9;
                    cls5 = cls8;
                    j30Var = new j30("getAllScheduledNotificationsAsync", kdVarArr, function1, false, 3);
                    imVar = j30Var;
                } else {
                    cls = cd5.class;
                    cls2 = cls7;
                    cls3 = cls9;
                    obj = Unit.class;
                    cls4 = String.class;
                    cls5 = cls8;
                    if (obj.equals(cls5)) {
                        j30Var = new j30("getAllScheduledNotificationsAsync", kdVarArr, function1, false, 0);
                        imVar = j30Var;
                    } else if (obj.equals(cls2)) {
                        j30Var = new j30("getAllScheduledNotificationsAsync", kdVarArr, function1, false, 1);
                        imVar = j30Var;
                    } else if (obj.equals(cls6)) {
                        j30Var = new j30("getAllScheduledNotificationsAsync", kdVarArr, function1, false, 2);
                        imVar = j30Var;
                    } else if (obj.equals(cls4)) {
                        j30Var = new j30("getAllScheduledNotificationsAsync", kdVarArr, function1, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("getAllScheduledNotificationsAsync", kdVarArr, function1, 1);
                    }
                }
            }
            linkedHashMap.put("getAllScheduledNotificationsAsync", imVar);
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(cls4), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$1
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m51invoke() {
                            return iz5.d(String.class);
                        }
                    });
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(cls4));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            kd kdVar3 = kdVar2;
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(ev5.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(ev5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$2
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m52invoke() {
                            return iz5.d(ev5.class);
                        }
                    });
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(ev5.class));
                }
                kdVar4 = new kd(lh7VarG3, ih7Var);
            }
            kd kdVar5 = kdVar4;
            Map map4 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(ev5.class), Boolean.TRUE));
            if (kdVar6 == null) {
                try {
                    z46Var7 = new lh7(q40.H(kz4.a(ev5.class, true, null)), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$3
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m53invoke() {
                            return iz5.b(ev5.class);
                        }
                    });
                } catch (Throwable th4) {
                    z46Var7 = new z46(th4);
                }
                if (z46Var7 instanceof z46) {
                    z46Var7 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var7;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.b(ev5.class));
                }
                kdVar6 = new kd(lh7VarG4, ih7Var);
            }
            linkedHashMap.put("scheduleNotificationAsync", new im("scheduleNotificationAsync", new kd[]{kdVar3, kdVar5, kdVar6}, new Function2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$4
                public final void invoke(Object[] objArr, final cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    ev5 ev5Var = (ev5) objArr[2];
                    final String str3 = (String) obj2;
                    try {
                        NotificationContent notificationContentBuild = new ArgumentsNotificationContentBuilder(this.this$0.getSchedulingContext()).setPayload((ev5) obj3).build();
                        NotificationScheduler notificationScheduler = this.this$0;
                        notificationContentBuild.getClass();
                        NotificationsService.INSTANCE.schedule(this.this$0.getSchedulingContext(), notificationScheduler.createNotificationRequest(str3, notificationContentBuild, this.this$0.triggerFromParams(ev5Var)), this.this$0.createResultReceiver(new Function2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$1$2$1
                            public final void invoke(int i, Bundle bundle) {
                                if (i == 0) {
                                    cd5Var.resolve(str3);
                                    return;
                                }
                                Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
                                Exception exc = serializable instanceof Exception ? (Exception) serializable : null;
                                cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_SCHEDULE", "Failed to schedule the notification. " + (exc != null ? exc.getMessage() : null), exc);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                                invoke(((Number) obj4).intValue(), (Bundle) obj5);
                                return Unit.INSTANCE;
                            }
                        }));
                    } catch (a83 e) {
                        cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_SCHEDULE", "Failed to schedule the notification. " + e.getMessage(), e);
                    } catch (NullPointerException e2) {
                        cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_SCHEDULE", "Failed to schedule the notification. Encountered unexpected null value. " + e2.getMessage(), e2);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            Map map5 = od.a;
            kd kdVar7 = (kd) od.a.get(new Pair(iz5.a.b(cls4), Boolean.FALSE));
            if (kdVar7 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$5
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m54invoke() {
                            return iz5.d(String.class);
                        }
                    });
                } catch (Throwable th5) {
                    z46Var4 = new z46(th5);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var4;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(cls4));
                }
                kdVar7 = new kd(lh7VarG5, ih7Var);
            }
            linkedHashMap.put("cancelScheduledNotificationAsync", new im("cancelScheduledNotificationAsync", new kd[]{kdVar7}, new Function2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$6
                public final void invoke(Object[] objArr, cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    this.$receiver$inlined.cancelScheduledNotificationAsync((String) objArr[0], cd5Var);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            Class cls10 = cls;
            if (cls10.equals(cls10)) {
                imVar2 = new im("cancelAllScheduledNotificationsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunction$4
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        this.$receiver$inlined.cancelAllScheduledNotificationsAsync(cd5Var);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "cancelAllScheduledNotificationsAsync";
            } else {
                Map map6 = od.a;
                kd kdVar8 = (kd) od.a.get(new Pair(iz5.a.b(cls10), Boolean.FALSE));
                if (kdVar8 == null) {
                    try {
                        z46Var5 = new lh7(q40.H(kz4.a(cls10, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunction$5
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m50invoke() {
                                return iz5.d(cd5.class);
                            }
                        });
                    } catch (Throwable th6) {
                        z46Var5 = new z46(th6);
                    }
                    if (z46Var5 instanceof z46) {
                        z46Var5 = null;
                    }
                    lh7 lh7VarG6 = (lh7) z46Var5;
                    if (lh7VarG6 == null) {
                        lh7VarG6 = x78.G(iz5.d(cls10));
                    }
                    kdVar8 = new kd(lh7VarG6, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar8};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunction$6
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        this.$receiver$inlined.cancelAllScheduledNotificationsAsync((cd5) objArr[0]);
                        return Unit.INSTANCE;
                    }
                };
                if (obj.equals(cls3)) {
                    str = "cancelAllScheduledNotificationsAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "cancelAllScheduledNotificationsAsync";
                    if (obj.equals(cls5)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls6)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls4)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, function2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, function2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar2);
            Map map7 = od.a;
            kd kdVar9 = (kd) od.a.get(new Pair(iz5.a.b(ev5.class), Boolean.TRUE));
            if (kdVar9 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.a(ev5.class, true, null)), new pj2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$7
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m55invoke() {
                            return iz5.b(ev5.class);
                        }
                    });
                } catch (Throwable th7) {
                    z46Var6 = new z46(th7);
                }
                lh7 lh7VarG7 = (lh7) (z46Var6 instanceof z46 ? null : z46Var6);
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.b(ev5.class));
                }
                kdVar9 = new kd(lh7VarG7, ih7Var);
            }
            linkedHashMap.put("getNextTriggerDateAsync", new im("getNextTriggerDateAsync", new kd[]{kdVar9}, new Function2() { // from class: expo.modules.notifications.notifications.scheduling.NotificationScheduler$definition$lambda$4$$inlined$AsyncFunctionWithPromise$8
                public final void invoke(Object[] objArr, cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    try {
                        NotificationTrigger notificationTriggerTriggerFromParams = this.this$0.triggerFromParams((ev5) objArr[0]);
                        if (!(notificationTriggerTriggerFromParams instanceof SchedulableNotificationTrigger)) {
                            cd5Var.reject("ERR_NOTIFICATIONS_INVALID_CALENDAR_TRIGGER", String.format("It is not possible to get next trigger date for triggers other than calendar-based. Provided trigger resulted in %s trigger.", Arrays.copyOf(new Object[]{notificationTriggerTriggerFromParams == null ? "null" : notificationTriggerTriggerFromParams.getClass().getName()}, 1)), null);
                            return;
                        }
                        Date dateNextTriggerDate = ((SchedulableNotificationTrigger) notificationTriggerTriggerFromParams).nextTriggerDate();
                        if (dateNextTriggerDate == null) {
                            cd5Var.resolve(null);
                        } else {
                            cd5Var.c(dateNextTriggerDate.getTime());
                        }
                    } catch (a83 e) {
                        cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_GET_NEXT_TRIGGER_DATE", "Failed to get next trigger date for the trigger. " + e.getMessage(), e);
                    } catch (NullPointerException e2) {
                        cd5Var.reject("ERR_NOTIFICATIONS_FAILED_TO_GET_NEXT_TRIGGER_DATE", "Failed to get next trigger date for the trigger. Encountered unexpected null value. " + e2.getMessage(), e2);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }

    public Context getSchedulingContext() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public List<Bundle> serializeScheduledNotificationRequests(Collection<? extends NotificationRequest> requests) {
        requests.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(requests, 10));
        Iterator<T> it = requests.iterator();
        while (it.hasNext()) {
            arrayList.add(NotificationSerializer.toBundle((NotificationRequest) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final NotificationTrigger triggerFromParams(ev5 params) {
        Number number;
        if (params == null) {
            return null;
        }
        d14 d14Var = (d14) params;
        Map map = d14Var.a;
        String strB = d14Var.b("channelId", null);
        String string = params.getString(NotificationsService.EVENT_TYPE_KEY);
        if (string != null) {
            switch (string.hashCode()) {
                case -791707519:
                    if (string.equals("weekly")) {
                        Object obj = map.get("weekday");
                        Number number2 = obj instanceof Number ? (Number) obj : null;
                        Object obj2 = map.get("hour");
                        Number number3 = obj2 instanceof Number ? (Number) obj2 : null;
                        Object obj3 = map.get("minute");
                        number = obj3 instanceof Number ? (Number) obj3 : null;
                        if (number2 == null || number3 == null || number == null) {
                            throw new a83("Invalid value(s) provided for weekly trigger.");
                        }
                        return new WeeklyTrigger(strB, number2.intValue(), number3.intValue(), number.intValue(), usesAlarmClock(params));
                    }
                    break;
                case -734561654:
                    if (string.equals("yearly")) {
                        Object obj4 = map.get("day");
                        Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
                        Object obj5 = map.get("month");
                        Number number5 = obj5 instanceof Number ? (Number) obj5 : null;
                        Object obj6 = map.get("hour");
                        Number number6 = obj6 instanceof Number ? (Number) obj6 : null;
                        Object obj7 = map.get("minute");
                        number = obj7 instanceof Number ? (Number) obj7 : null;
                        if (number4 == null || number5 == null || number6 == null || number == null) {
                            throw new a83("Invalid value(s) provided for yearly trigger.");
                        }
                        return new YearlyTrigger(strB, number4.intValue(), number5.intValue(), number6.intValue(), number.intValue(), usesAlarmClock(params));
                    }
                    break;
                case 3076014:
                    if (string.equals("date")) {
                        Object obj8 = map.get("timestamp");
                        number = obj8 instanceof Number ? (Number) obj8 : null;
                        if (number != null) {
                            return new DateTrigger(strB, number.longValue(), usesAlarmClock(params));
                        }
                        throw new a83("Invalid value provided as date of trigger.");
                    }
                    break;
                case 95346201:
                    if (string.equals("daily")) {
                        Object obj9 = map.get("hour");
                        Number number7 = obj9 instanceof Number ? (Number) obj9 : null;
                        Object obj10 = map.get("minute");
                        number = obj10 instanceof Number ? (Number) obj10 : null;
                        if (number7 == null || number == null) {
                            throw new a83("Invalid value(s) provided for daily trigger.");
                        }
                        return new DailyTrigger(strB, number7.intValue(), number.intValue(), usesAlarmClock(params));
                    }
                    break;
                case 738950403:
                    if (string.equals("channel")) {
                        return new ChannelAwareTrigger(strB);
                    }
                    break;
                case 913014450:
                    if (string.equals("timeInterval")) {
                        Object obj11 = map.get("seconds");
                        number = obj11 instanceof Number ? (Number) obj11 : null;
                        if (number != null) {
                            return new TimeIntervalTrigger(strB, number.longValue(), params.getBoolean("repeats"), null, 8, null);
                        }
                        throw new a83("Invalid value provided as interval of trigger.");
                    }
                    break;
                case 1236635661:
                    if (string.equals("monthly")) {
                        Object obj12 = map.get("day");
                        Number number8 = obj12 instanceof Number ? (Number) obj12 : null;
                        Object obj13 = map.get("hour");
                        Number number9 = obj13 instanceof Number ? (Number) obj13 : null;
                        Object obj14 = map.get("minute");
                        number = obj14 instanceof Number ? (Number) obj14 : null;
                        if (number8 == null || number9 == null || number == null) {
                            throw new a83("Invalid value(s) provided for yearly trigger.");
                        }
                        return new MonthlyTrigger(strB, number8.intValue(), number9.intValue(), number.intValue(), usesAlarmClock(params));
                    }
                    break;
            }
        }
        throw new a83(dr0.j("Trigger of type: ", string, " is not supported on Android."));
    }
}
