package expo.modules.notifications.topics;

import android.os.Trace;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.fk3;
import defpackage.gh8;
import defpackage.h30;
import defpackage.ih7;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/notifications/topics/TopicSubscriptionModule;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class TopicSubscriptionModule extends hf4 {
    public mf4 definition() {
        Object z46Var;
        Object z46Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", TopicSubscriptionModule.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoTopicSubscriptionModule";
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            Object obj = null;
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.topics.TopicSubscriptionModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$1
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m66invoke() {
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
            linkedHashMap.put("subscribeToTopicAsync", new im("subscribeToTopicAsync", new kd[]{kdVar}, new Function2() { // from class: expo.modules.notifications.topics.TopicSubscriptionModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$2
                public final void invoke(Object[] objArr, final cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    final String str = (String) objArr[0];
                    or8 or8Var = FirebaseMessaging.d().h;
                    t92 t92Var = new t92(str, 0);
                    or8Var.getClass();
                    h30 h30Var = y77.a;
                    or8 or8Var2 = new or8();
                    or8Var.b.e(new gh8(h30Var, t92Var, or8Var2));
                    or8Var.p();
                    or8Var2.h(new xw4() { // from class: expo.modules.notifications.topics.TopicSubscriptionModule$definition$1$1$1
                        public final void onComplete(p77 p77Var) {
                            String message;
                            p77Var.getClass();
                            if (p77Var.g()) {
                                cd5Var.resolve(null);
                                return;
                            }
                            Exception excD = p77Var.d();
                            cd5 cd5Var2 = cd5Var;
                            String str2 = str;
                            if (excD == null || (message = excD.getMessage()) == null) {
                                message = "unknown";
                            }
                            cd5Var2.reject("E_TOPIC_SUBSCRIBE_FAILED", pa3.l("Subscribing to the topic '", str2, "' failed: ", message), excD);
                        }
                    });
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.topics.TopicSubscriptionModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$3
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m67invoke() {
                            return iz5.d(String.class);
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
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            linkedHashMap.put("unsubscribeFromTopicAsync", new im("unsubscribeFromTopicAsync", new kd[]{kdVar2}, new Function2() { // from class: expo.modules.notifications.topics.TopicSubscriptionModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$4
                public final void invoke(Object[] objArr, final cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    final String str = (String) objArr[0];
                    or8 or8Var = FirebaseMessaging.d().h;
                    t92 t92Var = new t92(str, 1);
                    or8Var.getClass();
                    h30 h30Var = y77.a;
                    or8 or8Var2 = new or8();
                    or8Var.b.e(new gh8(h30Var, t92Var, or8Var2));
                    or8Var.p();
                    or8Var2.h(new xw4() { // from class: expo.modules.notifications.topics.TopicSubscriptionModule$definition$1$2$1
                        public final void onComplete(p77 p77Var) {
                            String message;
                            p77Var.getClass();
                            if (p77Var.g()) {
                                cd5Var.resolve(null);
                                return;
                            }
                            Exception excD = p77Var.d();
                            cd5 cd5Var2 = cd5Var;
                            String str2 = str;
                            if (excD == null || (message = excD.getMessage()) == null) {
                                message = "unknown";
                            }
                            cd5Var2.reject("E_TOPIC_UNSUBSCRIBE_FAILED", pa3.l("Unsubscribing from the topic '", str2, "' failed: ", message), excD);
                        }
                    });
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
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
}
