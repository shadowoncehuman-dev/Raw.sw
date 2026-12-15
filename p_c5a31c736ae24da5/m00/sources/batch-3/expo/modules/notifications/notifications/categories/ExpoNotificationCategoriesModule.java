package expo.modules.notifications.notifications.categories;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.ih7;
import expo.modules.notifications.UtilsKt;
import expo.modules.notifications.notifications.categories.serializers.ExpoNotificationsCategoriesSerializer;
import expo.modules.notifications.notifications.model.NotificationAction;
import expo.modules.notifications.notifications.model.NotificationCategory;
import expo.modules.notifications.notifications.model.TextInputNotificationAction;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Arrays;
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
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014¢\u0006\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lexpo/modules/notifications/notifications/categories/ExpoNotificationCategoriesModule;", "Lhf4;", "<init>", "()V", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "", "Lexpo/modules/notifications/ResultReceiverBody;", ExpoNotificationBuilder.EXTRAS_BODY_KEY, "Landroid/os/ResultReceiver;", "createResultReceiver", "(Lkotlin/jvm/functions/Function2;)Landroid/os/ResultReceiver;",
    "Lmf4;", "definition", "()Lmf4;", "", NotificationsService.IDENTIFIER_KEY, "", "Lexpo/modules/notifications/notifications/categories/NotificationActionRecord;", "actionArguments", "", "", "categoryOptions", "Lcd5;", "promise", "setNotificationCategoryAsync", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lcd5;)V", "deleteNotificationCategoryAsync", "(Ljava/lang/String;Lcd5;)V", "", "Lexpo/modules/notifications/notifications/model/NotificationCategory;", "categories", "serializeCategories", "(Ljava/util/Collection;)Ljava/util/List;", "Lexpo/modules/notifications/notifications/categories/serializers/ExpoNotificationsCategoriesSerializer;", "serializer", "Lexpo/modules/notifications/notifications/categories/serializers/ExpoNotificationsCategoriesSerializer;", "getSerializer", "()Lexpo/modules/notifications/notifications/categories/serializers/ExpoNotificationsCategoriesSerializer;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class ExpoNotificationCategoriesModule extends hf4 {
    private final ExpoNotificationsCategoriesSerializer serializer = new ExpoNotificationsCategoriesSerializer();

    /* JADX INFO: Access modifiers changed from: private */
    public final ResultReceiver createResultReceiver(Function2 body) {
        return UtilsKt.createDefaultResultReceiver(null, body);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteNotificationCategoryAsync$lambda$4(cd5 cd5Var, int i, Bundle bundle) {
        if (i == 0) {
            cd5Var.resolve(bundle != null ? Boolean.valueOf(bundle.getBoolean(NotificationsService.SUCCEEDED_KEY)) : null);
        } else {
            cd5Var.reject("ERR_CATEGORY_DELETE_FAILED", "The category could not be deleted.", null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setNotificationCategoryAsync$lambda$3(cd5 cd5Var, ExpoNotificationCategoriesModule expoNotificationCategoriesModule, int i, Bundle bundle) {
        NotificationCategory notificationCategory = bundle != null ? (NotificationCategory) bundle.getParcelable(NotificationsService.NOTIFICATION_CATEGORY_KEY) : null;
        if (i != 0 || notificationCategory == null) {
            cd5Var.reject("ERR_CATEGORY_SET_FAILED", "The provided category could not be set.", null);
        } else {
            cd5Var.resolve(expoNotificationCategoriesModule.serializer.toBundle(notificationCategory));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public mf4 definition() {
        Object z46Var;
        Class cls;
        int i;
        im imVar;
        j30 j30Var;
        boolean z;
        Object z46Var2;
        Object z46Var3;
        Object obj;
        Object z46Var4;
        Object z46Var5;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoNotificationCategoriesModule";
            if (cd5.class.equals(cd5.class)) {
                imVar = new im("getNotificationCategoriesAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunction$1
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        NotificationsService.Companion companion = NotificationsService.INSTANCE;
                        Context context = this.this$0.getContext();
                        ExpoNotificationCategoriesModule expoNotificationCategoriesModule = this.this$0;
                        companion.getCategories(context, expoNotificationCategoriesModule.createResultReceiver(new ExpoNotificationCategoriesModule$definition$1$1$1(cd5Var, expoNotificationCategoriesModule)));
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                cls = String.class;
                i = 1;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m4invoke() {
                                return iz5.d(cd5.class);
                            }
                        });
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    boolean z2 = z46Var instanceof z46;
                    Object obj2 = z46Var;
                    if (z2) {
                        obj2 = null;
                    }
                    lh7 lh7VarG = (lh7) obj2;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(cd5.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr = {kdVar};
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunction$3
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        NotificationsService.Companion companion = NotificationsService.INSTANCE;
                        Context context = this.this$0.getContext();
                        ExpoNotificationCategoriesModule expoNotificationCategoriesModule = this.this$0;
                        companion.getCategories(context, expoNotificationCategoriesModule.createResultReceiver(new ExpoNotificationCategoriesModule$definition$1$1$1(cd5Var, expoNotificationCategoriesModule)));
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(Integer.TYPE)) {
                    cls = String.class;
                    z = true;
                    j30Var = new j30("getNotificationCategoriesAsync", kdVarArr, function1, false, 3);
                    imVar = j30Var;
                    i = z;
                } else {
                    cls = String.class;
                    i = 1;
                    z = true;
                    z = true;
                    z = true;
                    z = true;
                    if (Unit.class.equals(Boolean.TYPE)) {
                        j30Var = new j30("getNotificationCategoriesAsync", kdVarArr, function1, false, 0);
                        imVar = j30Var;
                        i = z;
                    } else if (Unit.class.equals(Double.TYPE)) {
                        j30Var = new j30("getNotificationCategoriesAsync", kdVarArr, function1, false, 1);
                        imVar = j30Var;
                        i = z;
                    } else if (Unit.class.equals(Float.TYPE)) {
                        j30Var = new j30("getNotificationCategoriesAsync", kdVarArr, function1, false, 2);
                        imVar = j30Var;
                        i = z;
                    } else if (Unit.class.equals(cls)) {
                        j30Var = new j30("getNotificationCategoriesAsync", kdVarArr, function1, false, 4);
                        imVar = j30Var;
                        i = z;
                    } else {
                        imVar = new im("getNotificationCategoriesAsync", kdVarArr, function1, 1);
                    }
                }
            }
            linkedHashMap.put("getNotificationCategoriesAsync", imVar);
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(cls), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$1
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m5invoke() {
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
                    lh7VarG2 = x78.G(iz5.d(cls));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            kd kdVar3 = kdVar2;
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(List.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    hz4[] hz4VarArr = new hz4[i];
                    hz4VarArr[0] = kz4.a(NotificationActionRecord.class, false, NotificationActionRecord.__Pika.__pika$IntrospectionData);
                    z46Var3 = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(hz4VarArr))), new pj2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$2
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m6invoke() {
                            lk3 lk3Var = lk3.c;
                            return iz5.e(List.class, ek8.s(iz5.d(NotificationActionRecord.class)));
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
                    lk3 lk3Var = lk3.c;
                    lh7VarG3 = x78.G(iz5.e(List.class, ek8.s(iz5.d(NotificationActionRecord.class))));
                }
                kdVar4 = new kd(lh7VarG3, ih7Var);
            }
            kd kdVar5 = kdVar4;
            Map map4 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(Map.class), Boolean.TRUE));
            if (kdVar6 != null) {
                obj = null;
            } else {
                obj = null;
                try {
                    fz4 fz4VarA = kz4.a(Object.class, i, null);
                    hz4[] hz4VarArr2 = new hz4[2];
                    hz4VarArr2[0] = kz4.i;
                    hz4VarArr2[i] = fz4VarA;
                    z46Var4 = new lh7(q40.H(kz4.b(Map.class, i, Arrays.asList(hz4VarArr2))), new pj2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$3
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m7invoke() {
                            lk3 lk3Var2 = lk3.c;
                            return iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.b(Object.class)));
                        }
                    });
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                boolean z3 = z46Var4 instanceof z46;
                Object obj3 = z46Var4;
                if (z3) {
                    obj3 = null;
                }
                lh7 lh7VarG4 = (lh7) obj3;
                if (lh7VarG4 == null) {
                    lk3 lk3Var2 = lk3.c;
                    lh7VarG4 = x78.G(iz5.c(Map.class, ek8.s(iz5.d(cls)), ek8.s(iz5.b(Object.class))));
                }
                kdVar6 = new kd(lh7VarG4, ih7Var);
            }
            linkedHashMap.put("setNotificationCategoryAsync", new im("setNotificationCategoryAsync", new kd[]{kdVar3, kdVar5, kdVar6}, new Function2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$4
                public final void invoke(Object[] objArr, cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    Object obj4 = objArr[0];
                    Object obj5 = objArr[1];
                    Map<String, ? extends Object> map5 = (Map) objArr[2];
                    ExpoNotificationCategoriesModule expoNotificationCategoriesModule = this.$receiver$inlined;
                    expoNotificationCategoriesModule.setNotificationCategoryAsync((String) obj4, (List) obj5, map5, cd5Var);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((Object[]) obj4, (cd5) obj5);
                    return Unit.INSTANCE;
                }
            }, 0));
            Map map5 = od.a;
            kd kdVar7 = (kd) od.a.get(new Pair(iz5.a.b(cls), Boolean.FALSE));
            if (kdVar7 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$5
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m8invoke() {
                            return iz5.d(String.class);
                        }
                    });
                } catch (Throwable th5) {
                    z46Var5 = new z46(th5);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = obj;
                }
                lh7 lh7VarG5 = (lh7) z46Var5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(cls));
                }
                kdVar7 = new kd(lh7VarG5, ih7Var);
            }
            linkedHashMap.put("deleteNotificationCategoryAsync", new im("deleteNotificationCategoryAsync", new kd[]{kdVar7}, new Function2() { // from class: expo.modules.notifications.notifications.categories.ExpoNotificationCategoriesModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$6
                public final void invoke(Object[] objArr, cd5 cd5Var) {
                    objArr.getClass();
                    cd5Var.getClass();
                    this.$receiver$inlined.deleteNotificationCategoryAsync((String) objArr[0], cd5Var);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((Object[]) obj4, (cd5) obj5);
                    return Unit.INSTANCE;
                }
            }, 0));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th6) {
            Trace.endSection();
            throw th6;
        }
    }

    public void deleteNotificationCategoryAsync(String identifier, cd5 promise) {
        identifier.getClass();
        promise.getClass();
        NotificationsService.INSTANCE.deleteCategory(getContext(), identifier, createResultReceiver(new zz1(promise, 0)));
    }

    public final ExpoNotificationsCategoriesSerializer getSerializer() {
        return this.serializer;
    }

    public List<Bundle> serializeCategories(Collection<? extends NotificationCategory> categories) {
        categories.getClass();
        ExpoNotificationsCategoriesSerializer expoNotificationsCategoriesSerializer = this.serializer;
        ArrayList arrayList = new ArrayList(il0.j0(categories, 10));
        Iterator<T> it = categories.iterator();
        while (it.hasNext()) {
            arrayList.add(expoNotificationsCategoriesSerializer.toBundle((NotificationCategory) it.next()));
        }
        return arrayList;
    }

    public void setNotificationCategoryAsync(String identifier, List<NotificationActionRecord> actionArguments, Map<String, ? extends Object> categoryOptions, cd5 promise) {
        identifier.getClass();
        actionArguments.getClass();
        promise.getClass();
        ArrayList arrayList = new ArrayList();
        for (NotificationActionRecord notificationActionRecord : actionArguments) {
            NotificationActionRecord.TextInput textInput = notificationActionRecord.getTextInput();
            if (textInput != null) {
                arrayList.add(new TextInputNotificationAction(notificationActionRecord.getIdentifier(), notificationActionRecord.getButtonTitle(), notificationActionRecord.getOptions().getOpensAppToForeground(), textInput.getPlaceholder()));
            } else {
                arrayList.add(new NotificationAction(notificationActionRecord.getIdentifier(), notificationActionRecord.getButtonTitle(), notificationActionRecord.getOptions().getOpensAppToForeground()));
            }
        }
        if (arrayList.isEmpty()) {
            throw new a83("Invalid arguments provided for notification category. Must provide at least one action.");
        }
        NotificationsService.INSTANCE.setCategory(getContext(), new NotificationCategory(identifier, arrayList), createResultReceiver(new a02(promise, 0, this)));
    }
}
