package expo.modules.notifications.notifications.channels;

import android.app.NotificationChannel;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import defpackage.fk3;
import defpackage.ih7;
import defpackage.tw;
import expo.modules.notifications.notifications.channels.managers.NotificationsChannelManager;
import expo.modules.notifications.notifications.channels.serializers.NotificationsChannelSerializer;
import expo.modules.notifications.notifications.enums.NotificationImportance;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lexpo/modules/notifications/notifications/channels/NotificationChannelManagerModule;", "Lhf4;", "Lexpo/modules/notifications/notifications/channels/NotificationsChannelProviderAccessor;", "<init>", "()V", "Lev5;", "channelOptions", "", "getNameFromOptions", "(Lev5;)Ljava/lang/CharSequence;", "", "getImportanceFromOptions", "(Lev5;)I", "Lmf4;", "definition", "()Lmf4;", "Lexpo/modules/notifications/notifications/channels/managers/NotificationsChannelManager;", "channelManager$delegate", "Lkotlin/Lazy;", "getChannelManager", "()Lexpo/modules/notifications/notifications/channels/managers/NotificationsChannelManager;", "channelManager", "Lexpo/modules/notifications/notifications/channels/serializers/NotificationsChannelSerializer;", "channelSerializer$delegate", "getChannelSerializer", "()Lexpo/modules/notifications/notifications/channels/serializers/NotificationsChannelSerializer;", "channelSerializer", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public class NotificationChannelManagerModule extends hf4 implements NotificationsChannelProviderAccessor {

    /* JADX INFO: renamed from: channelManager$delegate, reason: from kotlin metadata */
    private final Lazy channelManager = new z47(new xp4(this, 0));

    /* JADX INFO: renamed from: channelSerializer$delegate, reason: from kotlin metadata */
    private final Lazy channelSerializer = new z47(new xp4(this, 1));

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationsChannelManager channelManager_delegate$lambda$0(NotificationChannelManagerModule notificationChannelManagerModule) {
        return notificationChannelManagerModule.getChannelProvider(notificationChannelManagerModule.getAppContext().i).getChannelManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationsChannelSerializer channelSerializer_delegate$lambda$1(NotificationChannelManagerModule notificationChannelManagerModule) {
        return notificationChannelManagerModule.getChannelProvider(notificationChannelManagerModule.getAppContext().i).getChannelSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationsChannelManager getChannelManager() {
        return (NotificationsChannelManager) this.channelManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationsChannelSerializer getChannelSerializer() {
        return (NotificationsChannelSerializer) this.channelSerializer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getImportanceFromOptions(ev5 channelOptions) {
        int enumValue = NotificationImportance.DEFAULT.getEnumValue();
        Object obj = ((d14) channelOptions).a.get("importance");
        if (obj instanceof Number) {
            enumValue = ((Number) obj).intValue();
        }
        NotificationImportance notificationImportanceFromEnumValue = NotificationImportance.fromEnumValue(enumValue);
        Objects.requireNonNull(notificationImportanceFromEnumValue);
        return notificationImportanceFromEnumValue.getNativeValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence getNameFromOptions(ev5 channelOptions) {
        String string = channelOptions.getString("name");
        string.getClass();
        return string;
    }

    public mf4 definition() {
        Class cls;
        lf4 lf4Var;
        Class cls2;
        Class cls3;
        tw j30Var;
        Object z46Var;
        im imVar;
        Object z46Var2;
        Object z46Var3;
        String str;
        String str2;
        im imVar2;
        j30 j30Var2;
        Object z46Var4;
        Class cls4 = Integer.TYPE;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var2 = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var2).f;
            ih7 ih7Var = ((ru4) lf4Var2).a;
            lf4Var2.l = "ExpoNotificationChannelManager";
            kd[] kdVarArr = new kd[0];
            Function1 function1 = new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$1
                public final List<? extends Bundle> invoke(Object[] objArr) {
                    objArr.getClass();
                    if (Build.VERSION.SDK_INT < 26) {
                        return dr1.x;
                    }
                    List<NotificationChannel> notificationChannels = this.this$0.getChannelManager().getNotificationChannels();
                    notificationChannels.getClass();
                    NotificationsChannelSerializer channelSerializer = this.this$0.getChannelSerializer();
                    ArrayList arrayList = new ArrayList(il0.j0(notificationChannels, 10));
                    Iterator<T> it = notificationChannels.iterator();
                    while (it.hasNext()) {
                        arrayList.add(channelSerializer.toBundle(lo4.c(it.next())));
                    }
                    return arrayList;
                }
            };
            boolean zEquals = List.class.equals(cls4);
            Class cls5 = Float.TYPE;
            Class cls6 = Double.TYPE;
            Class cls7 = Boolean.TYPE;
            if (zEquals) {
                lf4Var = lf4Var2;
                cls2 = cls5;
                cls = cls4;
                cls3 = cls6;
                j30Var = new j30("getNotificationChannelsAsync", kdVarArr, function1, false, 3);
            } else {
                cls = cls4;
                lf4Var = lf4Var2;
                cls2 = cls5;
                cls3 = cls6;
                if (List.class.equals(cls7)) {
                    j30Var = new j30("getNotificationChannelsAsync", kdVarArr, function1, false, 0);
                } else if (List.class.equals(cls3)) {
                    j30Var = new j30("getNotificationChannelsAsync", kdVarArr, function1, false, 1);
                } else if (List.class.equals(cls2)) {
                    j30Var = new j30("getNotificationChannelsAsync", kdVarArr, function1, false, 2);
                } else {
                    j30Var = List.class.equals(String.class) ? new j30("getNotificationChannelsAsync", kdVarArr, function1, false, 4) : new im("getNotificationChannelsAsync", kdVarArr, function1, 1);
                }
            }
            linkedHashMap.put("getNotificationChannelsAsync", j30Var);
            Object obj = null;
            if (String.class.equals(cd5.class)) {
                imVar = new im("getNotificationChannelAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$2
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        NotificationChannel notificationChannel;
                        objArr.getClass();
                        cd5Var.getClass();
                        String str3 = (String) cd5Var;
                        if (Build.VERSION.SDK_INT < 26 || (notificationChannel = this.this$0.getChannelManager().getNotificationChannel(str3)) == null) {
                            return;
                        }
                        this.this$0.getChannelSerializer().toBundle(notificationChannel);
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
                        z46Var = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$3
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m13invoke() {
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
                imVar = new im("getNotificationChannelAsync", new kd[]{kdVar}, new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$4
                    public final Bundle invoke(Object[] objArr) {
                        NotificationChannel notificationChannel;
                        objArr.getClass();
                        String str3 = (String) objArr[0];
                        if (Build.VERSION.SDK_INT < 26 || (notificationChannel = this.this$0.getChannelManager().getNotificationChannel(str3)) == null) {
                            return null;
                        }
                        return this.this$0.getChannelSerializer().toBundle(notificationChannel);
                    }
                }, 1);
            }
            linkedHashMap.put("getNotificationChannelAsync", imVar);
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$5
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m14invoke() {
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
                    z46Var4 = new lh7(q40.H(kz4.a(ev5.class, false, null)), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$6
                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final fk3 m15invoke() {
                            return iz5.d(ev5.class);
                        }
                    });
                } catch (Throwable th3) {
                    z46Var4 = new z46(th3);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var4;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(ev5.class));
                }
                kdVar4 = new kd(lh7VarG3, ih7Var);
            }
            linkedHashMap.put("setNotificationChannelAsync", new im("setNotificationChannelAsync", new kd[]{kdVar3, kdVar4}, new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$7
                public final Bundle invoke(Object[] objArr) {
                    lx3 lx3VarF;
                    objArr.getClass();
                    Object obj2 = objArr[0];
                    ev5 ev5Var = (ev5) objArr[1];
                    String str3 = (String) obj2;
                    if (Build.VERSION.SDK_INT < 26) {
                        return null;
                    }
                    if (!this.this$0.getChannelManager().customSoundExists(ev5Var) && (lx3VarF = this.this$0.getAppContext().f()) != null) {
                        lx3VarF.a("expo-notifications: Custom sound '" + ((d14) ev5Var).b("sound", null) + "' not found in native app. Make sure the sound file (e.g. 'custom_sound.wav') is included in the expo-notifications config plugin sounds array in app config.");
                    }
                    NotificationChannel notificationChannelCreateNotificationChannel = this.this$0.getChannelManager().createNotificationChannel(str3, this.this$0.getNameFromOptions(ev5Var), this.this$0.getImportanceFromOptions(ev5Var), ev5Var);
                    NotificationsChannelSerializer channelSerializer = this.this$0.getChannelSerializer();
                    notificationChannelCreateNotificationChannel.getClass();
                    return channelSerializer.toBundle(notificationChannelCreateNotificationChannel);
                }
            }, 1));
            if (String.class.equals(cd5.class)) {
                imVar2 = new im("deleteNotificationChannelAsync", new kd[0], new Function2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$8
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(Object[] objArr, cd5 cd5Var) {
                        objArr.getClass();
                        cd5Var.getClass();
                        String str3 = (String) cd5Var;
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.this$0.getChannelManager().deleteNotificationChannel(str3);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Object[]) obj2, (cd5) obj3);
                        return Unit.INSTANCE;
                    }
                }, 0);
                str2 = "deleteNotificationChannelAsync";
            } else {
                Map map4 = od.a;
                kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
                if (kdVar5 == null) {
                    try {
                        z46Var3 = new lh7(q40.H(kz4.i), new pj2() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$9
                            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                            public final fk3 m16invoke() {
                                return iz5.d(String.class);
                            }
                        });
                    } catch (Throwable th4) {
                        z46Var3 = new z46(th4);
                    }
                    if (!(z46Var3 instanceof z46)) {
                        obj = z46Var3;
                    }
                    lh7 lh7VarG4 = (lh7) obj;
                    if (lh7VarG4 == null) {
                        lh7VarG4 = x78.G(iz5.d(String.class));
                    }
                    kdVar5 = new kd(lh7VarG4, ih7Var);
                }
                kd[] kdVarArr2 = {kdVar5};
                Function1 function2 = new Function1() { // from class: expo.modules.notifications.notifications.channels.NotificationChannelManagerModule$definition$lambda$7$$inlined$AsyncFunction$10
                    public final Unit invoke(Object[] objArr) {
                        objArr.getClass();
                        String str3 = (String) objArr[0];
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.this$0.getChannelManager().deleteNotificationChannel(str3);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (Unit.class.equals(cls)) {
                    str = "deleteNotificationChannelAsync";
                    j30Var2 = new j30(str, kdVarArr2, function2, false, 3);
                    imVar2 = j30Var2;
                    str2 = str;
                } else {
                    str = "deleteNotificationChannelAsync";
                    if (Unit.class.equals(cls7)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 0);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls3)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 1);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(cls2)) {
                        j30Var2 = new j30(str, kdVarArr2, function2, false, 2);
                        imVar2 = j30Var2;
                        str2 = str;
                    } else if (Unit.class.equals(String.class)) {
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
