package expo.modules.notifications.notifications.channels;

import android.app.NotificationChannelGroup;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import defpackage.fk3;
import defpackage.ih7;
import expo.modules.notifications.notifications.channels.managers.NotificationsChannelGroupManager;
import expo.modules.notifications.notifications.channels.serializers.NotificationsChannelGroupSerializer;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lexpo/modules/notifications/notifications/channels/NotificationChannelGroupManagerModule;", "Lhf4;", "Lexpo/modules/notifications/notifications/channels/NotificationsChannelProviderAccessor;", "<init>", "()V", "Lev5;", "groupOptions", "", "getNameFromOptions", "(Lev5;)Ljava/lang/String;", "Lmf4;", "definition", "()Lmf4;", "Lexpo/modules/notifications/notifications/channels/managers/NotificationsChannelGroupManager;", "groupManager$delegate", "Lkotlin/Lazy;", "getGroupManager", "()Lexpo/modules/notifications/notifications/channels/managers/NotificationsChannelGroupManager;", "groupManager", "Lexpo/modules/notifications/notifications/channels/serializers/NotificationsChannelGroupSerializer;", "groupSerializer$delegate", "getGroupSerializer", "()Lexpo/modules/notifications/notifications/channels/serializers/NotificationsChannelGroupSerializer;", "groupSerializer", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class NotificationChannelGroupManagerModule extends hf4 implements NotificationsChannelProviderAccessor {

    /* JADX INFO: renamed from: groupManager$delegate, reason: from kotlin metadata */
    private final Lazy groupManager = new z47(new wp4(this, 0));

    /* JADX INFO: renamed from: groupSerializer$delegate, reason: from kotlin metadata */
    private final Lazy groupSerializer = new z47(new wp4(this, 1));

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationsChannelGroupManager getGroupManager() {
        return (NotificationsChannelGroupManager) this.groupManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationsChannelGroupSerializer getGroupSerializer() {
        return (NotificationsChannelGroupSerializer) this.groupSerializer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getNameFromOptions(ev5 groupOptions) {
        String string = groupOptions.getString("name");
        string.getClass();
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationsChannelGroupManager groupManager_delegate$lambda$0(NotificationChannelGroupManagerModule notificationChannelGroupManagerModule) {
        return notificationChannelGroupManagerModule.getChannelProvider(notificationChannelGroupManagerModule.getAppContext().i).getGroupManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationsChannelGroupSerializer groupSerializer_delegate$lambda$1(NotificationChannelGroupManagerModule notificationChannelGroupManagerModule) {
        return notificationChannelGroupManagerModule.getChannelProvider(notificationChannelGroupManagerModule.getAppContext().i).getGroupSerializer();
    }

    public mf4 definition() {
        Object z46Var;
        im imVar;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        im imVar2;
        j30 j30Var;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).f;
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoNotificationChannelGroupManager";
            Object obj = null;
            if (String.class.equals(cd5.class)) {
                imVar = new im("getNotificationChannelGroupAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        NotificationChannelGroup notificationChannelGroup;
                        objArr.getClass();
                        cd5Var.getClass();
                        String str = (String) cd5Var;
                        if (Build.VERSION.SDK_INT < 26 || (notificationChannelGroup = this.this$0.getGroupManager().getNotificationChannelGroup(str)) == null) {
                            return;
                        }
                        this.this$0.getGroupSerializer().toBundle(notificationChannelGroup);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
            } else {
                Map map = od.a;
                kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar == null) {
                    try {
                        z46Var = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$2
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m9invoke() {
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
                imVar = new im("getNotificationChannelGroupAsync", new kd[]{kdVar}, new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$3
                    public final Bundle invoke(Object[] objArr) {
                        NotificationChannelGroup notificationChannelGroup;
                        objArr.getClass();
                        String str = (String) objArr[0];
                        if (Build.VERSION.SDK_INT < 26 || (notificationChannelGroup = this.this$0.getGroupManager().getNotificationChannelGroup(str)) == null) {
                            return null;
                        }
                        return this.this$0.getGroupSerializer().toBundle(notificationChannelGroup);
                    }
                }, 1);
            }
            linkedHashMap.put("getNotificationChannelGroupAsync", imVar);
            linkedHashMap.put("getNotificationChannelGroupsAsync", new im("getNotificationChannelGroupsAsync", new kd[0], new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$4
                public final List<? extends Bundle> invoke(Object[] objArr) {
                    objArr.getClass();
                    if (Build.VERSION.SDK_INT < 26) {
                        return null;
                    }
                    List<NotificationChannelGroup> notificationChannelGroups = this.this$0.getGroupManager().getNotificationChannelGroups();
                    notificationChannelGroups.getClass();
                    NotificationsChannelGroupSerializer groupSerializer = this.this$0.getGroupSerializer();
                    ArrayList arrayList = new ArrayList(il0.j0(notificationChannelGroups, 10));
                    Iterator<T> it = notificationChannelGroups.iterator();
                    while (it.hasNext()) {
                        arrayList.add(groupSerializer.toBundle(lo4.d(it.next())));
                    }
                    return arrayList;
                }
            }, 1));
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$5
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m10invoke() {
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
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            kd kdVar3 = kdVar2;
            Map map3 = od.a;
            kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(ev5.class), Boolean.FALSE));
            if (kdVar4 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(ev5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$6
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m11invoke() {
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
            linkedHashMap.put("setNotificationChannelGroupAsync", new im("setNotificationChannelGroupAsync", new kd[]{kdVar3, kdVar4}, new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$7
                public final Bundle invoke(Object[] objArr) {
                    objArr.getClass();
                    Object obj2 = objArr[0];
                    ev5 ev5Var = (ev5) objArr[1];
                    String str = (String) obj2;
                    if (Build.VERSION.SDK_INT < 26) {
                        return null;
                    }
                    NotificationChannelGroup notificationChannelGroupCreateNotificationChannelGroup = this.this$0.getGroupManager().createNotificationChannelGroup(str, this.this$0.getNameFromOptions(ev5Var), ev5Var);
                    NotificationsChannelGroupSerializer groupSerializer = this.this$0.getGroupSerializer();
                    notificationChannelGroupCreateNotificationChannelGroup.getClass();
                    return groupSerializer.toBundle(notificationChannelGroupCreateNotificationChannelGroup);
                }
            }, 1));
            if (String.class.equals(cd5.class)) {
                imVar2 = new im("deleteNotificationChannelGroupAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$8
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        String str = (String) cd5Var;
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.this$0.getGroupManager().deleteNotificationChannelGroup(str);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
            } else {
                Map map4 = od.a;
                kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar5 == null) {
                    try {
                        z46Var4 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$9
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m12invoke() {
                                return iz5.d(String.class);
                            }
                        });
                    } catch (Throwable th4) {
                        z46Var4 = new z46(th4);
                    }
                    if (!(z46Var4 instanceof z46)) {
                        obj = z46Var4;
                    }
                    lh7 lh7VarG4 = (lh7) obj;
                    if (lh7VarG4 == null) {
                        lh7VarG4 = x78.G(iz5.d(String.class));
                    }
                    kdVar5 = new kd(lh7VarG4, ih7Var);
                }
                kd[] kdVarArr = {kdVar5};
                Function1 function1 = new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelGroupManagerModule$definition$lambda$7$$inlined$AsyncFunction$10
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        String str = (String) objArr[0];
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.this$0.getGroupManager().deleteNotificationChannelGroup(str);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(Integer.TYPE)) {
                    j30Var = new j30("deleteNotificationChannelGroupAsync", kdVarArr, function1, false, 3);
                    imVar2 = j30Var;
                } else if (Unit.class.equals(Boolean.TYPE)) {
                    j30Var = new j30("deleteNotificationChannelGroupAsync", kdVarArr, function1, false, 0);
                    imVar2 = j30Var;
                } else if (Unit.class.equals(Double.TYPE)) {
                    j30Var = new j30("deleteNotificationChannelGroupAsync", kdVarArr, function1, false, 1);
                    imVar2 = j30Var;
                } else if (Unit.class.equals(Float.TYPE)) {
                    j30Var = new j30("deleteNotificationChannelGroupAsync", kdVarArr, function1, false, 2);
                    imVar2 = j30Var;
                } else if (Unit.class.equals(String.class)) {
                    j30Var = new j30("deleteNotificationChannelGroupAsync", kdVarArr, function1, false, 4);
                    imVar2 = j30Var;
                } else {
                    imVar2 = new im("deleteNotificationChannelGroupAsync", kdVarArr, function1, 1);
                }
            }
            linkedHashMap.put("deleteNotificationChannelGroupAsync", imVar2);
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }

    @Override // expo.modules.notifications.notifications.channels.NotificationsChannelProviderAccessor
    public NotificationsChannelsProvider getChannelProvider(tf4 tf4Var) {
        return super.getChannelProvider(tf4Var);
    }
}
