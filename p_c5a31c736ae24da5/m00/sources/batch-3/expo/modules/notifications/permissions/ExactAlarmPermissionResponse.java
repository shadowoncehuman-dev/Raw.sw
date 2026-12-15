package expo.modules.notifications.permissions;

import defpackage.s58;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001bB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lexpo/modules/notifications/permissions/ExactAlarmPermissionResponse;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "status", "expires", "", "canAskAgain", "granted", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "getStatus$annotations", "()V", "getExpires", "getExpires$annotations", "Z", "getCanAskAgain", "()Z", "getCanAskAgain$annotations", "getGranted", "getGranted$annotations", "__Pika", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ExactAlarmPermissionResponse implements Record, az4 {
    public boolean canAskAgain;
    public String expires;
    public boolean granted;
    public String status;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/permissions/ExactAlarmPermissionResponse$__Pika;", "", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class __Pika implements dz4 {
        public static final __Pika INSTANCE;
        public static final zy4 __pika$IntrospectionData;

        static {
            __Pika __pika = new __Pika();
            INSTANCE = __pika;
            er1 er1Var = er1.x;
            s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
            s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
            fz4 fz4Var = kz4.i;
            mz4 mz4Var = mz4.x;
            cz4 cz4Var = new cz4("status", mz4Var, s58VarArr2, fz4Var, 0, __pika);
            cz4 cz4Var2 = new cz4("expires", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, __pika);
            s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
            fz4 fz4Var2 = kz4.k;
            __pika$IntrospectionData = new zy4(ExactAlarmPermissionResponse.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, new cz4("canAskAgain", mz4Var, s58VarArr3, fz4Var2, 2, __pika), new cz4("granted", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 3, __pika)}, un2.c);
        }

        private __Pika() {
        }

        public Object __pika$PropertyGet(Object obj, int i) {
            if (i == 0) {
                obj.getClass();
                return ((ExactAlarmPermissionResponse) obj).getStatus();
            }
            if (i == 1) {
                obj.getClass();
                return ((ExactAlarmPermissionResponse) obj).getExpires();
            }
            if (i == 2) {
                obj.getClass();
                return Boolean.valueOf(((ExactAlarmPermissionResponse) obj).getCanAskAgain());
            }
            if (i == 3) {
                obj.getClass();
                return Boolean.valueOf(((ExactAlarmPermissionResponse) obj).getGranted());
            }
            jf4.k(String.valueOf(i));
            return null;
        }

        public void __pika$PropertySet(Object obj, int i, Object obj2) {
            if (i == 0) {
                obj.getClass();
                obj2.getClass();
                ((ExactAlarmPermissionResponse) obj).status = (String) obj2;
                return;
            }
            if (i == 1) {
                obj.getClass();
                obj2.getClass();
                ((ExactAlarmPermissionResponse) obj).expires = (String) obj2;
                return;
            }
            if (i == 2) {
                obj.getClass();
                obj2.getClass();
                ((ExactAlarmPermissionResponse) obj).canAskAgain = ((Boolean) obj2).booleanValue();
                return;
            }
            if (i != 3) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj.getClass();
            obj2.getClass();
            ((ExactAlarmPermissionResponse) obj).granted = ((Boolean) obj2).booleanValue();
        }
    }

    public ExactAlarmPermissionResponse(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.status = str;
        this.expires = str2;
        this.canAskAgain = z;
        this.granted = z2;
    }

    public final boolean getCanAskAgain() {
        return this.canAskAgain;
    }

    public final String getExpires() {
        return this.expires;
    }

    public final boolean getGranted() {
        return this.granted;
    }

    public zy4 getIntrospectionData() {
        return __Pika.__pika$IntrospectionData;
    }

    public final String getStatus() {
        return this.status;
    }

    public /* synthetic */ ExactAlarmPermissionResponse(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "never" : str2, z, z2);
    }

    @Field
    public static /* synthetic */ void getCanAskAgain$annotations() {
    }

    @Field
    public static /* synthetic */ void getExpires$annotations() {
    }

    @Field
    public static /* synthetic */ void getGranted$annotations() {
    }

    @Field
    public static /* synthetic */ void getStatus$annotations() {
    }
}
