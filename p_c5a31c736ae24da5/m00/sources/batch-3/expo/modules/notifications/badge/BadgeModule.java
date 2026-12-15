package expo.modules.notifications.badge;

import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.ih7;
import defpackage.tw;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/notifications/badge/BadgeModule;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class BadgeModule extends hf4 {
    public mf4 definition() {
        Class cls;
        Class cls2;
        tw j30Var;
        Object z46Var;
        String str;
        String str2;
        im imVar;
        j30 j30Var2;
        Class cls3 = Integer.TYPE;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", BadgeModule.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            lf4Var.l = "ExpoBadgeModule";
            kd[] kdVarArr = new kd[0];
            Function1 function1 = new Function1() { // from class: expo.modules.notifications.badge.BadgeModule$definition$lambda$2$$inlined$AsyncFunction$1
                public final Integer invoke(Object[] objArr) {
                    objArr.getClass();
                    return Integer.valueOf(BadgeHelper.INSTANCE.getBadgeCount());
                }
            };
            boolean zEquals = Integer.class.equals(cls3);
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            if (zEquals) {
                cls = cls5;
                cls2 = cls6;
                j30Var = new j30("getBadgeCountAsync", kdVarArr, function1, false, 3);
            } else {
                cls = cls5;
                cls2 = cls6;
                if (Integer.class.equals(cls2)) {
                    j30Var = new j30("getBadgeCountAsync", kdVarArr, function1, false, 0);
                } else if (Integer.class.equals(cls)) {
                    j30Var = new j30("getBadgeCountAsync", kdVarArr, function1, false, 1);
                } else if (Integer.class.equals(cls4)) {
                    j30Var = new j30("getBadgeCountAsync", kdVarArr, function1, false, 2);
                } else {
                    j30Var = Integer.class.equals(String.class) ? new j30("getBadgeCountAsync", kdVarArr, function1, false, 4) : new im("getBadgeCountAsync", kdVarArr, function1, 1);
                }
            }
            linkedHashMap.put("getBadgeCountAsync", j30Var);
            if (Integer.class.equals(cd5.class)) {
                imVar = new im("setBadgeCountAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.badge.BadgeModule$definition$lambda$2$$inlined$AsyncFunction$2
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        int iIntValue = ((Integer) cd5Var).intValue();
                        BadgeHelper badgeHelper = BadgeHelper.INSTANCE;
                        ReactApplicationContext reactApplicationContextF = this.this$0.getAppContext().b.f();
                        if (reactApplicationContextF != null) {
                            badgeHelper.setBadgeCount(reactApplicationContextF, iIntValue);
                        } else {
                            of7.o();
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Object[]) obj, (cd5) obj2);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "setBadgeCountAsync";
            } else {
                ih7 ih7Var = ((ru4) lf4Var).a;
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(Integer.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a), new pj2() { // from class: expo.modules.notifications.badge.BadgeModule$definition$lambda$2$$inlined$AsyncFunction$3
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m1invoke() {
                                return iz5.d(Integer.TYPE);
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
                        lh7VarG = x78.G(iz5.d(cls3));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.badge.BadgeModule$definition$lambda$2$$inlined$AsyncFunction$4
                    public final Boolean invoke(Object[] objArr) {
                        objArr.getClass();
                        int iIntValue = ((Number) objArr[0]).intValue();
                        BadgeHelper badgeHelper = BadgeHelper.INSTANCE;
                        ReactApplicationContext reactApplicationContextF = this.this$0.getAppContext().b.f();
                        if (reactApplicationContextF != null) {
                            return Boolean.valueOf(badgeHelper.setBadgeCount(reactApplicationContextF, iIntValue));
                        }
                        of7.o();
                        return null;
                    }
                };
                if (Boolean.class.equals(cls3)) {
                    str = "setBadgeCountAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar = j30Var2;
                    str2 = str;
                } else {
                    str = "setBadgeCountAsync";
                    if (Boolean.class.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Boolean.class.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Boolean.class.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 2);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Boolean.class.equals(String.class)) {
                        str2 = str;
                        imVar = new j30(str, kdVarArr2, function2, false, 4);
                    } else {
                        str2 = str;
                        imVar = new im(str2, kdVarArr2, function2, 1);
                    }
                }
            }
            linkedHashMap.put(str2, imVar);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
