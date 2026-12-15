package expo.modules.notifications.notifications.background;

import android.os.Trace;
import defpackage.fk3;
import defpackage.ih7;
import expo.modules.notifications.ModuleNotFoundException;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lexpo/modules/notifications/notifications/background/ExpoBackgroundNotificationTasksModule;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "Lb87;", "taskManager$delegate", "Lkotlin/Lazy;", "getTaskManager", "()Lb87;", "taskManager", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ExpoBackgroundNotificationTasksModule extends hf4 {

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    private final Lazy taskManager = new z47(new jd(17, this));

    public static final /* synthetic */ b87 access$getTaskManager(ExpoBackgroundNotificationTasksModule expoBackgroundNotificationTasksModule) {
        expoBackgroundNotificationTasksModule.getTaskManager();
        return null;
    }

    private final b87 getTaskManager() {
        if (this.taskManager.getValue() == null) {
            return null;
        }
        q80.b();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b87 taskManager_delegate$lambda$0(ExpoBackgroundNotificationTasksModule expoBackgroundNotificationTasksModule) throws ModuleNotFoundException {
        Object obj;
        try {
            obj = expoBackgroundNotificationTasksModule.getAppContext().a.a.get(b87.class);
        } catch (Exception unused) {
            obj = null;
        }
        if (obj == null) {
            throw new ModuleNotFoundException(iz5.a.b(b87.class));
        }
        throw new ClassCastException();
    }

    public mf4 definition() {
        Object z46Var;
        lf4 lf4Var;
        Class cls;
        Class cls2;
        Class cls3;
        Object obj;
        im imVar;
        j30 j30Var;
        Object z46Var2;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", ExpoBackgroundNotificationTasksModule.class);
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoBackgroundNotificationTasksModule";
            boolean zEquals = String.class.equals(cd5.class);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            Class cls7 = Integer.TYPE;
            Object obj2 = null;
            if (zEquals) {
                imVar = new im("registerTaskAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule$definition$lambda$3$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        ExpoBackgroundNotificationTasksModule.access$getTaskManager(this.this$0);
                        throw null;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        invoke((Object[]) obj3, (cd5) obj4);
                        return Unit.INSTANCE;
                    }
                }, 0);
                lf4Var = lf4Var2;
                cls = cls5;
                cls2 = cls6;
                cls3 = cls7;
                obj = Unit.class;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule$definition$lambda$3$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m2invoke() {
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
                kd[] kdVarArr = {kdVar};
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule$definition$lambda$3$$inlined$AsyncFunction$3
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        ExpoBackgroundNotificationTasksModule.access$getTaskManager(this.this$0);
                        throw null;
                    }
                };
                if (Unit.class.equals(cls7)) {
                    cls = cls5;
                    cls2 = cls6;
                    cls3 = cls7;
                    lf4Var = lf4Var2;
                    obj = Unit.class;
                    j30Var = new j30("registerTaskAsync", kdVarArr, function1, false, 3);
                    imVar = j30Var;
                } else {
                    lf4Var = lf4Var2;
                    cls = cls5;
                    cls2 = cls6;
                    cls3 = cls7;
                    obj = Unit.class;
                    if (obj.equals(cls2)) {
                        j30Var = new j30("registerTaskAsync", kdVarArr, function1, false, 0);
                        imVar = j30Var;
                    } else if (obj.equals(cls)) {
                        j30Var = new j30("registerTaskAsync", kdVarArr, function1, false, 1);
                        imVar = j30Var;
                    } else if (obj.equals(cls4)) {
                        j30Var = new j30("registerTaskAsync", kdVarArr, function1, false, 2);
                        imVar = j30Var;
                    } else if (obj.equals(String.class)) {
                        j30Var = new j30("registerTaskAsync", kdVarArr, function1, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("registerTaskAsync", kdVarArr, function1, 1);
                    }
                }
            }
            linkedHashMap.put("registerTaskAsync", imVar);
            if (String.class.equals(cd5.class)) {
                imVar2 = new im("unregisterTaskAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule$definition$lambda$3$$inlined$AsyncFunction$4
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        ExpoBackgroundNotificationTasksModule.access$getTaskManager(this.this$0);
                        throw null;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        invoke((Object[]) obj3, (cd5) obj4);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "unregisterTaskAsync";
            } else {
                Map map2 = od.a;
                kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar2 == null) {
                    try {
                        z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule$definition$lambda$3$$inlined$AsyncFunction$5
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m3invoke() {
                                return iz5.d(String.class);
                            }
                        });
                    } catch (Throwable th2) {
                        z46Var2 = new z46(th2);
                    }
                    if (!(z46Var2 instanceof z46)) {
                        obj2 = z46Var2;
                    }
                    lh7 lh7VarG2 = (lh7) obj2;
                    if (lh7VarG2 == null) {
                        lh7VarG2 = x78.G(iz5.d(String.class));
                    }
                    kdVar2 = new kd(lh7VarG2, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar2};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule$definition$lambda$3$$inlined$AsyncFunction$6
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        ExpoBackgroundNotificationTasksModule.access$getTaskManager(this.this$0);
                        throw null;
                    }
                };
                if (obj.equals(cls3)) {
                    str = "unregisterTaskAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "unregisterTaskAsync";
                    if (obj.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls)) {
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
}
