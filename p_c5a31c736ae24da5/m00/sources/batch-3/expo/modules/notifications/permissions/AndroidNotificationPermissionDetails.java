package expo.modules.notifications.permissions;

import defpackage.s58;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u0012\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lexpo/modules/notifications/permissions/AndroidNotificationPermissionDetails;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "importance", "interruptionFilter", "<init>", "(II)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "I", "getImportance", "()I", "getImportance$annotations", "()V", "getInterruptionFilter", "getInterruptionFilter$annotations", "__Pika", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class AndroidNotificationPermissionDetails implements Record, az4 {
    public int importance;
    public int interruptionFilter;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/permissions/AndroidNotificationPermissionDetails$__Pika;", "", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class __Pika implements dz4 {
        public static final __Pika INSTANCE;
        public static final zy4 __pika$IntrospectionData;

        static {
            __Pika __pika = new __Pika();
            INSTANCE = __pika;
            er1 er1Var = er1.x;
            s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
            s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
            fz4 fz4Var = kz4.a;
            mz4 mz4Var = mz4.x;
            __pika$IntrospectionData = new zy4(AndroidNotificationPermissionDetails.class, s58VarArr, new cz4[]{new cz4("importance", mz4Var, s58VarArr2, fz4Var, 0, __pika), new cz4("interruptionFilter", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, __pika)}, un2.c);
        }

        private __Pika() {
        }

        public Object __pika$PropertyGet(Object obj, int i) {
            if (i == 0) {
                obj.getClass();
                return Integer.valueOf(((AndroidNotificationPermissionDetails) obj).getImportance());
            }
            if (i == 1) {
                obj.getClass();
                return Integer.valueOf(((AndroidNotificationPermissionDetails) obj).getInterruptionFilter());
            }
            jf4.k(String.valueOf(i));
            return null;
        }

        public void __pika$PropertySet(Object obj, int i, Object obj2) {
            if (i == 0) {
                obj.getClass();
                obj2.getClass();
                ((AndroidNotificationPermissionDetails) obj).importance = ((Integer) obj2).intValue();
                return;
            }
            if (i != 1) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj.getClass();
            obj2.getClass();
            ((AndroidNotificationPermissionDetails) obj).interruptionFilter = ((Integer) obj2).intValue();
        }
    }

    public AndroidNotificationPermissionDetails(int i, int i2) {
        this.importance = i;
        this.interruptionFilter = i2;
    }

    public final int getImportance() {
        return this.importance;
    }

    public final int getInterruptionFilter() {
        return this.interruptionFilter;
    }

    public zy4 getIntrospectionData() {
        return __Pika.__pika$IntrospectionData;
    }

    @Field
    public static /* synthetic */ void getImportance$annotations() {
    }

    @Field
    public static /* synthetic */ void getInterruptionFilter$annotations() {
    }
}
