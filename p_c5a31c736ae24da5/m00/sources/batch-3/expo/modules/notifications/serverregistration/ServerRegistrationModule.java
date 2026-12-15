package expo.modules.notifications.serverregistration;

import android.content.Context;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.fk3;
import defpackage.ih7;
import defpackage.tw;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00020\n8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lexpo/modules/notifications/serverregistration/ServerRegistrationModule;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "", "getInstallationId", "()Ljava/lang/String;", "Lexpo/modules/notifications/serverregistration/InstallationId;", "installationId$delegate", "Lkotlin/Lazy;", "()Lexpo/modules/notifications/serverregistration/InstallationId;", "installationId", "Lexpo/modules/notifications/serverregistration/RegistrationInfo;", "mRegistrationInfo$delegate", "getMRegistrationInfo", "()Lexpo/modules/notifications/serverregistration/RegistrationInfo;", "mRegistrationInfo", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class ServerRegistrationModule extends hf4 {

    /* JADX INFO: renamed from: installationId$delegate, reason: from kotlin metadata */
    private final Lazy installationId = new z47(new bk6(this, 0));

    /* JADX INFO: renamed from: mRegistrationInfo$delegate, reason: from kotlin metadata */
    private final Lazy mRegistrationInfo = new z47(new bk6(this, 1));

    /* JADX INFO: Access modifiers changed from: private */
    public final RegistrationInfo getMRegistrationInfo() {
        return (RegistrationInfo) this.mRegistrationInfo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstallationId installationId_delegate$lambda$0(ServerRegistrationModule serverRegistrationModule) {
        return new InstallationId(serverRegistrationModule.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RegistrationInfo mRegistrationInfo_delegate$lambda$1(ServerRegistrationModule serverRegistrationModule) {
        return new RegistrationInfo(serverRegistrationModule.getContext());
    }

    public mf4 definition() {
        Class cls;
        tw j30Var;
        Object z46Var;
        String str;
        String str2;
        im imVar;
        j30 j30Var2;
        Class cls2 = Integer.TYPE;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            lf4Var.l = "NotificationsServerRegistrationModule";
            kd[] kdVarArr = new kd[0];
            Function1 function1 = new Function1() { // from class: expo.modules.notifications.serverregistration.ServerRegistrationModule$definition$lambda$4$$inlined$AsyncFunction$1
                public final String invoke(Object[] objArr) {
                    objArr.getClass();
                    return this.$receiver$inlined.m60getInstallationId();
                }
            };
            boolean zEquals = String.class.equals(cls2);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            if (zEquals) {
                cls = cls5;
                j30Var = new j30("getInstallationIdAsync", kdVarArr, function1, false, 3);
            } else {
                cls = cls5;
                if (String.class.equals(cls)) {
                    j30Var = new j30("getInstallationIdAsync", kdVarArr, function1, false, 0);
                } else if (String.class.equals(cls4)) {
                    j30Var = new j30("getInstallationIdAsync", kdVarArr, function1, false, 1);
                } else if (String.class.equals(cls3)) {
                    j30Var = new j30("getInstallationIdAsync", kdVarArr, function1, false, 2);
                } else {
                    j30Var = String.class.equals(String.class) ? new j30("getInstallationIdAsync", kdVarArr, function1, false, 4) : new im("getInstallationIdAsync", kdVarArr, function1, 1);
                }
            }
            linkedHashMap.put("getInstallationIdAsync", j30Var);
            linkedHashMap.put("getRegistrationInfoAsync", new im("getRegistrationInfoAsync", new kd[0], new Function1() { // from class: expo.modules.notifications.serverregistration.ServerRegistrationModule$definition$lambda$4$$inlined$AsyncFunction$2
                public final String invoke(Object[] objArr) {
                    objArr.getClass();
                    return this.this$0.getMRegistrationInfo().get();
                }
            }, 1));
            if (String.class.equals(cd5.class)) {
                imVar = new im("setRegistrationInfoAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.serverregistration.ServerRegistrationModule$definition$lambda$4$$inlined$AsyncFunction$3
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        this.this$0.getMRegistrationInfo().set((String) cd5Var);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Object[]) obj, (cd5) obj2);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "setRegistrationInfoAsync";
            } else {
                ih7 ih7Var = ((ru4) lf4Var).a;
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.j), new pj2() { // from class: expo.modules.notifications.serverregistration.ServerRegistrationModule$definition$lambda$4$$inlined$AsyncFunction$4
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m61invoke() {
                                return iz5.b(String.class);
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
                        lh7VarG = x78.G(iz5.b(String.class));
                    }
                    kdVar = new kd(lh7VarG, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.serverregistration.ServerRegistrationModule$definition$lambda$4$$inlined$AsyncFunction$5
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        this.this$0.getMRegistrationInfo().set((String) objArr[0]);
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(cls2)) {
                    str = "setRegistrationInfoAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar = j30Var2;
                    str2 = str;
                } else {
                    str = "setRegistrationInfoAsync";
                    if (Unit.class.equals(cls)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls4)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls3)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 2);
                        imVar = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(String.class)) {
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

    public final Context getContext() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    /* JADX INFO: renamed from: getInstallationId, reason: collision with other method in class */
    public String m60getInstallationId() {
        String orCreateUUID = getInstallationId().getOrCreateUUID();
        orCreateUUID.getClass();
        return orCreateUUID;
    }

    public final InstallationId getInstallationId() {
        return (InstallationId) this.installationId.getValue();
    }
}
