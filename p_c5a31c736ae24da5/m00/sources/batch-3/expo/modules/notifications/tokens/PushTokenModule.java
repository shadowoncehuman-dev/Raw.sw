package expo.modules.notifications.tokens;

import android.os.Trace;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.fk3;
import defpackage.fv1;
import defpackage.fz;
import defpackage.ih7;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.notifications.service.delegates.FirebaseMessagingDelegate;
import expo.modules.notifications.tokens.interfaces.FirebaseTokenListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lexpo/modules/notifications/tokens/PushTokenModule;", "Lhf4;", "Lexpo/modules/notifications/tokens/interfaces/FirebaseTokenListener;", "<init>", "()V", "Lcd5;", "promise", "Lcom/google/firebase/messaging/FirebaseMessaging;", "getFirebaseMessagingInstance", "(Lcd5;)Lcom/google/firebase/messaging/FirebaseMessaging;", "", "token", "", "onNewToken", "(Ljava/lang/String;)V", "Lmf4;", "definition", "()Lmf4;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class PushTokenModule extends hf4 implements FirebaseTokenListener {
    /* JADX INFO: Access modifiers changed from: private */
    public final FirebaseMessaging getFirebaseMessagingInstance(cd5 promise) {
        try {
            return FirebaseMessaging.d();
        } catch (IllegalStateException e) {
            promise.reject("E_REGISTRATION_FAILED", "Unable to get Firebase Messaging instance. Did you configure `googleServicesFile` path in app config? Make sure to complete the guide at https://docs.expo.dev/push-notifications/fcm-credentials/ : " + e.getMessage(), e);
            return null;
        }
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
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", PushTokenModule.class);
        try {
            final lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            LinkedHashMap linkedHashMap2 = lf4Var2.n;
            lf4Var2.l = "ExpoPushTokenManager";
            lf4Var2.b(new String[]{"onDevicePushToken"});
            fv1 fv1Var = fv1.x;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new pj2() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$OnCreate$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m64invoke() {
                    FirebaseMessagingDelegate.INSTANCE.addTokenListener(this.this$0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m64invoke();
                    return Unit.INSTANCE;
                }
            }));
            fv1 fv1Var2 = fv1.y;
            linkedHashMap2.put(fv1Var2, new fz(fv1Var2, new pj2() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$OnDestroy$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m65invoke() {
                    FirebaseMessagingDelegate.INSTANCE.removeTokenListener(this.this$0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m65invoke();
                    return Unit.INSTANCE;
                }
            }));
            boolean zEquals = cd5.class.equals(cd5.class);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            Class cls7 = Integer.TYPE;
            if (zEquals) {
                imVar = new im("getDevicePushTokenAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$AsyncFunction$1
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        FirebaseMessaging firebaseMessagingInstance = this.this$0.getFirebaseMessagingInstance(cd5Var);
                        if (firebaseMessagingInstance == null) {
                            return;
                        }
                        firebaseMessagingInstance.g().h(new PushTokenModule$definition$1$3$1(cd5Var, lf4Var2, this.this$0));
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                lf4Var = lf4Var2;
                cls3 = cls5;
                cls = cls6;
                cls2 = cls7;
                obj = Unit.class;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m62invoke() {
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
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$AsyncFunction$3
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        FirebaseMessaging firebaseMessagingInstance = this.this$0.getFirebaseMessagingInstance(cd5Var);
                        if (firebaseMessagingInstance != null) {
                            firebaseMessagingInstance.g().h(new PushTokenModule$definition$1$3$1(cd5Var, lf4Var2, this.this$0));
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(cls7)) {
                    cls = cls6;
                    cls2 = cls7;
                    cls3 = cls5;
                    lf4Var = lf4Var2;
                    obj = Unit.class;
                    j30Var = new j30("getDevicePushTokenAsync", kdVarArr, function1, false, 3);
                    imVar = j30Var;
                } else {
                    lf4Var = lf4Var2;
                    cls = cls6;
                    cls2 = cls7;
                    obj = Unit.class;
                    cls3 = cls5;
                    if (obj.equals(cls)) {
                        j30Var = new j30("getDevicePushTokenAsync", kdVarArr, function1, false, 0);
                        imVar = j30Var;
                    } else if (obj.equals(cls3)) {
                        j30Var = new j30("getDevicePushTokenAsync", kdVarArr, function1, false, 1);
                        imVar = j30Var;
                    } else if (obj.equals(cls4)) {
                        j30Var = new j30("getDevicePushTokenAsync", kdVarArr, function1, false, 2);
                        imVar = j30Var;
                    } else if (obj.equals(String.class)) {
                        j30Var = new j30("getDevicePushTokenAsync", kdVarArr, function1, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("getDevicePushTokenAsync", kdVarArr, function1, 1);
                    }
                }
            }
            linkedHashMap.put("getDevicePushTokenAsync", imVar);
            if (cd5.class.equals(cd5.class)) {
                imVar2 = new im("unregisterForNotificationsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$AsyncFunction$4
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        FirebaseMessaging firebaseMessagingInstance = this.this$0.getFirebaseMessagingInstance(cd5Var);
                        if (firebaseMessagingInstance == null) {
                            return;
                        }
                        firebaseMessagingInstance.b().h(new PushTokenModule$definition$1$4$1(cd5Var));
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "unregisterForNotificationsAsync";
            } else {
                Map map2 = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar2 == null) {
                    try {
                        z46Var2 = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$AsyncFunction$5
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m63invoke() {
                                return iz5.d(cd5.class);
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
                        lh7VarG2 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar2 = new kd(lh7VarG2, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar2};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.tokens.PushTokenModule$definition$lambda$5$$inlined$AsyncFunction$6
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        FirebaseMessaging firebaseMessagingInstance = this.this$0.getFirebaseMessagingInstance(cd5Var);
                        if (firebaseMessagingInstance != null) {
                            firebaseMessagingInstance.b().h(new PushTokenModule$definition$1$4$1(cd5Var));
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (obj.equals(cls2)) {
                    str = "unregisterForNotificationsAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "unregisterForNotificationsAsync";
                    if (obj.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls3)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(String.class)) {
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
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    @Override // expo.modules.notifications.tokens.interfaces.FirebaseTokenListener
    public void onNewToken(String token) {
        token.getClass();
        try {
            sendEvent("onDevicePushToken", y14.R(new Pair("devicePushToken", token)));
        } catch (Throwable unused) {
        }
    }
}
