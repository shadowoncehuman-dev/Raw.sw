package expo.modules.notifications.notifications.presentation;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.ih7;
import expo.modules.notifications.UtilsKt;
import expo.modules.notifications.notifications.NotificationSerializer;
import expo.modules.notifications.notifications.model.Notification;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\bH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lexpo/modules/notifications/notifications/presentation/ExpoNotificationPresentationModule;", "Lhf4;", "<init>", "()V", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "", "Lexpo/modules/notifications/ResultReceiverBody;", ExpoNotificationBuilder.EXTRAS_BODY_KEY, "Landroid/os/ResultReceiver;", "createResultReceiver", "(Lkotlin/jvm/functions/Function2;)Landroid/os/ResultReceiver;", "Lmf4;", "definition", "()Lmf4;", "", NotificationsService.IDENTIFIER_KEY, "Lcd5;", "promise", "dismissNotificationAsync", "(Ljava/lang/String;Lcd5;)V", "dismissAllNotificationsAsync", "(Lcd5;)V", "", "Lexpo/modules/notifications/notifications/model/Notification;", NotificationsService.NOTIFICATIONS_KEY, "", "serializeNotifications",
    "(Ljava/util/Collection;)Ljava/util/List;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class ExpoNotificationPresentationModule extends hf4 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dismissAllNotificationsAsync$lambda$4(cd5 cd5Var, int i, Bundle bundle) {
        if (i == 0) {
            cd5Var.resolve(null);
        } else {
            Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
            cd5Var.reject("ERR_NOTIFICATIONS_DISMISSAL_FAILED", "Notifications could not be dismissed.", serializable instanceof Exception ? (Exception) serializable : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dismissNotificationAsync$lambda$3(cd5 cd5Var, int i, Bundle bundle) {
        if (i == 0) {
            cd5Var.resolve(null);
        } else {
            Serializable serializable = bundle != null ? bundle.getSerializable(NotificationsService.EXCEPTION_KEY) : null;
            cd5Var.reject("ERR_NOTIFICATION_DISMISSAL_FAILED", "Notification could not be dismissed.", serializable instanceof Exception ? (Exception) serializable : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final ResultReceiver createResultReceiver(Function2 body) {
        body.getClass();
        return UtilsKt.createDefaultResultReceiver(null, body);
    }

    public mf4 definition() {
        lf4 lf4Var;
        Class cls;
        Class cls2;
        Object obj;
        Class cls3;
        im imVar;
        j30 j30Var;
        Object z46Var;
        Object z46Var2;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var3;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoNotificationPresenter";
            boolean zEquals = cd5.class.equals(cd5.class);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            Class cls7 = Integer.TYPE;
            if (zEquals) {
                imVar = new im("getPresentedNotificationsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunction$1
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        NotificationsService.Companion companion = NotificationsService.INSTANCE;
                        Context context = this.this$0.getContext();
                        ExpoNotificationPresentationModule expoNotificationPresentationModule = this.this$0;
                        companion.getAllPresented(context, expoNotificationPresentationModule.createResultReceiver(new ExpoNotificationPresentationModule$definition$1$1$1(cd5Var, expoNotificationPresentationModule)));
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                lf4Var = lf4Var2;
                cls = cls6;
                cls2 = cls7;
                obj = Unit.class;
                cls3 = String.class;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m46invoke() {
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
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunction$3
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        NotificationsService.Companion companion = NotificationsService.INSTANCE;
                        Context context = this.this$0.getContext();
                        ExpoNotificationPresentationModule expoNotificationPresentationModule = this.this$0;
                        companion.getAllPresented(context, expoNotificationPresentationModule.createResultReceiver(new ExpoNotificationPresentationModule$definition$1$1$1(cd5Var, expoNotificationPresentationModule)));
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(cls7)) {
                    cls = cls6;
                    cls2 = cls7;
                    obj = Unit.class;
                    lf4Var = lf4Var2;
                    cls3 = String.class;
                    j30Var = new j30("getPresentedNotificationsAsync", kdVarArr, function1, false, 3);
                    imVar = j30Var;
                } else {
                    lf4Var = lf4Var2;
                    cls = cls6;
                    cls2 = cls7;
                    obj = Unit.class;
                    cls3 = String.class;
                    if (obj.equals(cls)) {
                        j30Var = new j30("getPresentedNotificationsAsync", kdVarArr, function1, false, 0);
                        imVar = j30Var;
                    } else if (obj.equals(cls5)) {
                        j30Var = new j30("getPresentedNotificationsAsync", kdVarArr, function1, false, 1);
                        imVar = j30Var;
                    } else if (obj.equals(cls4)) {
                        j30Var = new j30("getPresentedNotificationsAsync", kdVarArr, function1, false, 2);
                        imVar = j30Var;
                    } else if (obj.equals(cls3)) {
                        j30Var = new j30("getPresentedNotificationsAsync", kdVarArr, function1, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("getPresentedNotificationsAsync", kdVarArr, function1, 1);
                    }
                }
            }
            linkedHashMap.put("getPresentedNotificationsAsync", imVar);
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(cls3), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$1
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m48invoke() {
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
                    lh7VarG2 = x78.G(iz5.d(cls3));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            linkedHashMap.put("dismissNotificationAsync", new im("dismissNotificationAsync", new kd[]{kdVar2}, new Function2() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$2
                public final void invoke(Object[] objArr, cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    this.$receiver$inlined.dismissNotificationAsync((String) objArr[0], cd5Var);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            if (cd5.class.equals(cd5.class)) {
                imVar2 = new im("dismissAllNotificationsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunction$4
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        this.$receiver$inlined.dismissAllNotificationsAsync(cd5Var);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "dismissAllNotificationsAsync";
            } else {
                Map map3 = od.a;
                kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar3 == null) {
                    Object obj2 = null;
                    try {
                        z46Var3 = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunction$5
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m47invoke() {
                                return iz5.d(cd5.class);
                            }
                        });
                    } catch (Throwable th3) {
                        z46Var3 = new z46(th3);
                    }
                    if (!(z46Var3 instanceof z46)) {
                        obj2 = z46Var3;
                    }
                    lh7 lh7VarG3 = (lh7) obj2;
                    if (lh7VarG3 == null) {
                        lh7VarG3 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar3 = new kd(lh7VarG3, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar3};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.notifications.presentation.ExpoNotificationPresentationModule$definition$lambda$2$$inlined$AsyncFunction$6
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        this.$receiver$inlined.dismissAllNotificationsAsync((cd5) objArr[0]);
                        return Unit.INSTANCE;
                    }
                };
                if (obj.equals(cls2)) {
                    str = "dismissAllNotificationsAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "dismissAllNotificationsAsync";
                    if (obj.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls5)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls3)) {
                        str2 = str;
                        imVar2 = new j30(str, kdVarArr2, function2, false, 4);
                    } else {
                        str2 = str;
                        imVar2 = new im(str2, kdVarArr2, function2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar2);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public void dismissAllNotificationsAsync(cd5 promise) {
        promise.getClass();
        NotificationsService.INSTANCE.dismissAll(getContext(), createResultReceiver(new zz1(promise, 2)));
    }

    public void dismissNotificationAsync(String identifier, cd5 promise) {
        identifier.getClass();
        promise.getClass();
        NotificationsService.INSTANCE.dismiss(getContext(), new String[]{identifier}, createResultReceiver(new zz1(promise, 1)));
    }

    public List<Bundle> serializeNotifications(Collection<? extends Notification> notifications) {
        notifications.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(notifications, 10));
        Iterator<T> it = notifications.iterator();
        while (it.hasNext()) {
            arrayList.add(NotificationSerializer.toBundle((Notification) it.next()));
        }
        return arrayList;
    }
}
