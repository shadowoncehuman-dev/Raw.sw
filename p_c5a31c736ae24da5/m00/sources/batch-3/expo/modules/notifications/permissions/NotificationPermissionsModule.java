package expo.modules.notifications.permissions;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.fv1;
import defpackage.fz;
import defpackage.gl0;
import defpackage.ih7;
import expo.modules.notifications.ExactAlarmPermissionNotDeclaredException;
import expo.modules.notifications.ModuleNotFoundException;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Arrays;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lexpo/modules/notifications/permissions/NotificationPermissionsModule;", "Lhf4;", "<init>", "()V", "", "canScheduleExactAlarms", "()Z", "isScheduleExactAlarmDeclared", "Lexpo/modules/notifications/permissions/ExactAlarmPermissionResponse;", "getExactAlarmPermissionsResponse", "()Lexpo/modules/notifications/permissions/ExactAlarmPermissionResponse;", "Lcd5;", "promise", "", "getPermissionsWithPromiseImplApi33", "(Lcd5;)V", "getPermissionsWithPromiseImplClassic", "Lkq4;", "managerCompat", "Lexpo/modules/notifications/permissions/AndroidNotificationPermissionDetails;",
    "getAndroidDetails", "(Lkq4;)Lexpo/modules/notifications/permissions/AndroidNotificationPermissionDetails;", "requestPermissionsWithPromiseImplApi33", "Lmf4;", "definition", "()Lmf4;", "", "pendingExactAlarmPromises", "Ljava/util/List;", "Lp25;", "getPermissions", "()Lp25;", "permissions", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NotificationPermissionsModule extends hf4 {
    private final List<cd5> pendingExactAlarmPromises = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canScheduleExactAlarms() {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        AlarmManager alarmManager = (AlarmManager) getContext().getSystemService(AlarmManager.class);
        if (alarmManager != null) {
            return alarmManager.canScheduleExactAlarms();
        }
        return false;
    }

    private final AndroidNotificationPermissionDetails getAndroidDetails(kq4 managerCompat) {
        return new AndroidNotificationPermissionDetails(managerCompat.b.getImportance(), managerCompat.b.getCurrentInterruptionFilter());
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
    public final ExactAlarmPermissionResponse getExactAlarmPermissionsResponse() {
        boolean zCanScheduleExactAlarms = canScheduleExactAlarms();
        return new ExactAlarmPermissionResponse(pa3.c(zCanScheduleExactAlarms ? 1 : 3), null, zCanScheduleExactAlarms || isScheduleExactAlarmDeclared(), zCanScheduleExactAlarms, 2, null);
    }

    private final p25 getPermissions() throws ModuleNotFoundException {
        p25 p25VarG = getAppContext().g();
        if (p25VarG != null) {
            return p25VarG;
        }
        throw new ModuleNotFoundException(iz5.a.b(p25.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPermissionsWithPromiseImplApi33(cd5 promise) throws ModuleNotFoundException {
        p25 permissions = getPermissions();
        mq4 mq4Var = new mq4(this, promise, 0);
        String[] strArr = NotificationPermissionsModuleKt.PERMISSIONS;
        ((y25) permissions).j(mq4Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPermissionsWithPromiseImplApi33$lambda$10(NotificationPermissionsModule notificationPermissionsModule, cd5 cd5Var, Map map) {
        boolean z;
        boolean z2;
        boolean z3;
        map.getClass();
        kq4 kq4Var = new kq4(notificationPermissionsModule.getContext());
        boolean zAreNotificationsEnabled = kq4Var.b.areNotificationsEnabled();
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                } else if (((t25) ((Map.Entry) it.next()).getValue()).a != 1) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (!map.isEmpty()) {
            Iterator it2 = map.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                } else if (((t25) ((Map.Entry) it2.next()).getValue()).a != 3) {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = true;
            break;
        }
        if (!map.isEmpty()) {
            Iterator it3 = map.entrySet().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = true;
                    break;
                } else if (!((t25) ((Map.Entry) it3.next()).getValue()).b) {
                    z3 = false;
                    break;
                }
            }
        } else {
            z3 = true;
            break;
        }
        String str = "denied";
        if (!z2 && zAreNotificationsEnabled) {
            str = z ? "granted" : "undetermined";
        }
        cd5Var.resolve(new NotificationPermissionResponse(str, null, z3, z, notificationPermissionsModule.getAndroidDetails(kq4Var), 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPermissionsWithPromiseImplClassic(cd5 promise) {
        kq4 kq4Var = new kq4(getContext());
        boolean zAreNotificationsEnabled = kq4Var.b.areNotificationsEnabled();
        int i = zAreNotificationsEnabled ? 1 : 3;
        promise.resolve(new NotificationPermissionResponse(pa3.c(i), null, zAreNotificationsEnabled, i == 1, getAndroidDetails(kq4Var), 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isScheduleExactAlarmDeclared() {
        String[] strArr = Build.VERSION.SDK_INT >= 33 ? o5.z(getContext().getPackageManager(), getContext().getPackageName(), o5.A()).requestedPermissions : getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 4096).requestedPermissions;
        return strArr != null && zk.R("android.permission.SCHEDULE_EXACT_ALARM", strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestPermissionsWithPromiseImplApi33(cd5 promise) throws ModuleNotFoundException {
        p25 permissions = getPermissions();
        mq4 mq4Var = new mq4(this, promise, 1);
        String[] strArr = NotificationPermissionsModuleKt.PERMISSIONS;
        ((y25) permissions).h(mq4Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public mf4 definition() {
        lf4 lf4Var;
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        Class cls5;
        Object obj;
        im imVar;
        j30 j30Var;
        Object z46Var;
        String str;
        im imVar2;
        j30 j30Var2;
        Object z46Var2;
        Object z46Var3;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", NotificationPermissionsModule.class);
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoNotificationPermissionsModule";
            boolean zEquals = cd5.class.equals(cd5.class);
            Class cls6 = Float.TYPE;
            Class cls7 = Double.TYPE;
            Class cls8 = Boolean.TYPE;
            Class cls9 = Integer.TYPE;
            if (zEquals) {
                imVar = new im("getPermissionsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunction$1
                    public final void invoke(Object[] objArr, cd5 cd5Var) throws ModuleNotFoundException {
                        objArr.getClass();
                        cd5Var.getClass();
                        if (this.this$0.getContext().getApplicationContext().getApplicationInfo().targetSdkVersion < 33 || Build.VERSION.SDK_INT < 33) {
                            this.this$0.getPermissionsWithPromiseImplClassic(cd5Var);
                        } else {
                            this.this$0.getPermissionsWithPromiseImplApi33(cd5Var);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws ModuleNotFoundException {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                cls3 = cd5.class;
                cls4 = cls7;
                cls5 = cls9;
                obj = Unit.class;
                cls2 = cls6;
                lf4Var = lf4Var2;
                cls = cls8;
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(cd5.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.a(cd5.class, false, null)), new pj2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m56invoke() {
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
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunction$3
                    public final Unit invoke(Object[] objArr) throws ModuleNotFoundException {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        if (this.this$0.getContext().getApplicationContext().getApplicationInfo().targetSdkVersion < 33 || Build.VERSION.SDK_INT < 33) {
                            this.this$0.getPermissionsWithPromiseImplClassic(cd5Var);
                        } else {
                            this.this$0.getPermissionsWithPromiseImplApi33(cd5Var);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(cls9)) {
                    cls3 = cd5.class;
                    obj = Unit.class;
                    lf4Var = lf4Var2;
                    cls = cls8;
                    cls2 = cls6;
                    cls5 = cls9;
                    cls4 = cls7;
                    j30Var = new j30("getPermissionsAsync", kdVarArr, function1, false, 3);
                    imVar = j30Var;
                } else {
                    lf4Var = lf4Var2;
                    cls = cls8;
                    cls2 = cls6;
                    cls3 = cd5.class;
                    cls4 = cls7;
                    cls5 = cls9;
                    obj = Unit.class;
                    if (obj.equals(cls)) {
                        j30Var = new j30("getPermissionsAsync", kdVarArr, function1, false, 0);
                        imVar = j30Var;
                    } else if (obj.equals(cls4)) {
                        j30Var = new j30("getPermissionsAsync", kdVarArr, function1, false, 1);
                        imVar = j30Var;
                    } else if (obj.equals(cls2)) {
                        j30Var = new j30("getPermissionsAsync", kdVarArr, function1, false, 2);
                        imVar = j30Var;
                    } else if (obj.equals(String.class)) {
                        j30Var = new j30("getPermissionsAsync", kdVarArr, function1, false, 4);
                        imVar = j30Var;
                    } else {
                        imVar = new im("getPermissionsAsync", kdVarArr, function1, 1);
                    }
                }
            }
            linkedHashMap.put("getPermissionsAsync", imVar);
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(ev5.class), Boolean.TRUE));
            if (kdVar2 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(ev5.class, true, null)), new pj2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunctionWithPromise$1
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m58invoke() {
                            return iz5.b(ev5.class);
                        }
                    });
                } catch (Throwable th2) {
                    z46Var3 = new z46(th2);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var3;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.b(ev5.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            linkedHashMap.put("requestPermissionsAsync", new im("requestPermissionsAsync", new kd[]{kdVar2}, new Function2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunctionWithPromise$2
                public final void invoke(Object[] objArr, cd5 cd5Var) throws ModuleNotFoundException {
                    objArr.getClass();
                    cd5Var.getClass();
                    if (this.this$0.getContext().getApplicationContext().getApplicationInfo().targetSdkVersion < 33 || Build.VERSION.SDK_INT < 33) {
                        this.this$0.getPermissionsWithPromiseImplClassic(cd5Var);
                    } else {
                        this.this$0.requestPermissionsWithPromiseImplApi33(cd5Var);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws ModuleNotFoundException {
                    invoke((Object[]) obj2, (cd5) obj3);
                    return Unit.INSTANCE;
                }
            }, 0));
            linkedHashMap.put("getExactAlarmPermissionsAsync", new im("getExactAlarmPermissionsAsync", new kd[0], new Function1() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunctionWithoutArgs$1
                public final Object invoke(Object[] objArr) {
                    objArr.getClass();
                    return this.this$0.getExactAlarmPermissionsResponse();
                }
            }, 1));
            String str2 = "requestExactAlarmPermissionsAsync";
            Class cls10 = cls3;
            if (cls10.equals(cls10)) {
                imVar2 = new im("requestExactAlarmPermissionsAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunction$4
                    public final void invoke(Object[] objArr, cd5 cd5Var) throws vv1, ExactAlarmPermissionNotDeclaredException {
                        objArr.getClass();
                        cd5Var.getClass();
                        if (Build.VERSION.SDK_INT < 31 || this.this$0.canScheduleExactAlarms()) {
                            cd5Var.resolve(this.this$0.getExactAlarmPermissionsResponse());
                            return;
                        }
                        if (!this.this$0.isScheduleExactAlarmDeclared()) {
                            throw new ExactAlarmPermissionNotDeclaredException();
                        }
                        Activity activityD = this.this$0.getAppContext().d();
                        if (activityD == null) {
                            throw new vv1();
                        }
                        this.this$0.pendingExactAlarmPromises.add(cd5Var);
                        try {
                            activityD.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + this.this$0.getContext().getPackageName())));
                        } catch (Throwable th3) {
                            this.this$0.pendingExactAlarmPromises.remove(cd5Var);
                            throw th3;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws vv1, ExactAlarmPermissionNotDeclaredException {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
            } else {
                Map map3 = od.a;
                kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(cls10), Boolean.FALSE));
                if (kdVar3 == null) {
                    Object obj2 = null;
                    try {
                        z46Var2 = new lh7(q40.H(kz4.a(cls10, false, null)), new pj2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunction$5
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m57invoke() {
                                return iz5.d(cd5.class);
                            }
                        });
                    } catch (Throwable th3) {
                        z46Var2 = new z46(th3);
                    }
                    if (!(z46Var2 instanceof z46)) {
                        obj2 = z46Var2;
                    }
                    lh7 lh7VarG3 = (lh7) obj2;
                    if (lh7VarG3 == null) {
                        lh7VarG3 = x78.G(iz5.d(cls10));
                    }
                    kdVar3 = new kd(lh7VarG3, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar3};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$AsyncFunction$6
                    public final Unit invoke(Object[] objArr) throws vv1, ExactAlarmPermissionNotDeclaredException {
                        objArr.getClass();
                        cd5 cd5Var = (cd5) objArr[0];
                        if (Build.VERSION.SDK_INT < 31 || this.this$0.canScheduleExactAlarms()) {
                            cd5Var.resolve(this.this$0.getExactAlarmPermissionsResponse());
                        } else {
                            if (!this.this$0.isScheduleExactAlarmDeclared()) {
                                throw new ExactAlarmPermissionNotDeclaredException();
                            }
                            Activity activityD = this.this$0.getAppContext().d();
                            if (activityD == null) {
                                throw new vv1();
                            }
                            this.this$0.pendingExactAlarmPromises.add(cd5Var);
                            try {
                                activityD.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + this.this$0.getContext().getPackageName())));
                            } catch (Throwable th4) {
                                this.this$0.pendingExactAlarmPromises.remove(cd5Var);
                                throw th4;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (obj.equals(cls5)) {
                    str = "requestExactAlarmPermissionsAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "requestExactAlarmPermissionsAsync";
                    if (obj.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (obj.equals(cls2)) {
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
            imVar2.g = rh5.x;
            lf4 lf4Var3 = lf4Var;
            LinkedHashMap linkedHashMap2 = lf4Var3.n;
            fv1 fv1Var = fv1.z;
            linkedHashMap2.put(fv1Var, new fz(fv1Var, new pj2() { // from class: expo.modules.notifications.permissions.NotificationPermissionsModule$definition$lambda$6$$inlined$OnActivityEntersForeground$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m59invoke() {
                    if (this.this$0.pendingExactAlarmPromises.isEmpty()) {
                        return;
                    }
                    List listB1 = gl0.b1(this.this$0.pendingExactAlarmPromises);
                    this.this$0.pendingExactAlarmPromises.clear();
                    ExactAlarmPermissionResponse exactAlarmPermissionsResponse = this.this$0.getExactAlarmPermissionsResponse();
                    Iterator it = listB1.iterator();
                    while (it.hasNext()) {
                        ((cd5) it.next()).resolve(exactAlarmPermissionsResponse);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m59invoke();
                    return Unit.INSTANCE;
                }
            }));
            mf4 mf4VarM = lf4Var3.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }
}
