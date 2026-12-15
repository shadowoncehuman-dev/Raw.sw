package expo.modules.notifications.notifications.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.s58;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.notifications.enums.NotificationPriority;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 ?2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002?@BE\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010!JN\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b%\u0010\u0010J\u001a\u0010(\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001bR \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010*\u0012\u0004\b/\u0010-\u001a\u0004\b.\u0010\u001bR \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010*\u0012\u0004\b1\u0010-\u001a\u0004\b0\u0010\u001bR \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010*\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010\u001bR \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010*\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010\u001bR\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00106\u0012\u0004\b8\u0010-\u001a\u0004\b7\u0010!R\u0013\u0010<\u001a\u0004\u0018\u0001098F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010>\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b=\u0010\u001b¨\u0006A"},
    d2 = {"Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;", "Lexpo/modules/kotlin/records/Record;", "Landroid/os/Parcelable;", "Laz4;", "", "shouldShowAlert", "shouldShowBanner", "shouldShowList", "shouldPlaySound", "shouldSetBadge", "", "priority", "<init>", "(ZZZZZLjava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Z", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/String;", "copy", "(ZZZZZLjava/lang/String;)Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShouldShowAlert", "getShouldShowAlert$annotations", "()V", "getShouldShowBanner", "getShouldShowBanner$annotations", "getShouldShowList", "getShouldShowList$annotations", "getShouldPlaySound", "getShouldPlaySound$annotations", "getShouldSetBadge", "getShouldSetBadge$annotations", "Ljava/lang/String;", "getPriority", "getPriority$annotations", "Lexpo/modules/notifications/notifications/enums/NotificationPriority;", "getPriorityOverride", "()Lexpo/modules/notifications/notifications/enums/NotificationPriority;", "priorityOverride", "getShouldPresentAlert", "shouldPresentAlert", "Companion", "__Pika", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class NotificationBehaviorRecord implements Record, Parcelable, az4 {
    public String priority;
    public boolean shouldPlaySound;
    public boolean shouldSetBadge;
    public boolean shouldShowAlert;
    public boolean shouldShowBanner;
    public boolean shouldShowList;
    public static final Parcelable.Creator<NotificationBehaviorRecord> CREATOR = new Creator();
    public static final NotificationBehaviorRecord ALLOW_ALL = new NotificationBehaviorRecord(false, true, true, true, true, null, 33, null);

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/notifications/notifications/model/NotificationBehaviorRecord$__Pika;", "", "<init>", "()V", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class __Pika implements dz4 {
        public static final __Pika INSTANCE;
        public static final zy4 __pika$IntrospectionData;

        static {
            __Pika __pika = new __Pika();
            INSTANCE = __pika;
            int i = 24;
            er1 er1Var = er1.x;
            s58[] s58VarArr = {new s58(x05.class, i, er1Var), new s58(by4.class, i, er1Var)};
            Class<Field> cls = Field.class;
            s58[] s58VarArr2 = {new s58(cls, i, er1Var)};
            fz4 fz4Var = kz4.k;
            mz4 mz4Var = mz4.x;
            cz4 cz4Var = new cz4("shouldShowAlert", mz4Var, s58VarArr2, fz4Var, 0, __pika);
            cz4 cz4Var2 = new cz4("shouldShowBanner", mz4Var, new s58[]{new s58(cls, i, er1Var)}, fz4Var, 1, __pika);
            cz4 cz4Var3 = new cz4("shouldShowList", mz4Var, new s58[]{new s58(cls, i, er1Var)}, fz4Var, 2, __pika);
            cz4 cz4Var4 = new cz4("shouldPlaySound", mz4Var, new s58[]{new s58(cls, i, er1Var)}, fz4Var, 3, __pika);
            cz4 cz4Var5 = new cz4("shouldSetBadge", mz4Var, new s58[]{new s58(cls, i, er1Var)}, fz4Var, 4, __pika);
            cz4 cz4Var6 = new cz4("priority", mz4Var, new s58[]{new s58(cls, i, er1Var)}, kz4.j, 5, __pika);
            s58[] s58VarArr3 = un2.b;
            __pika$IntrospectionData = new zy4(NotificationBehaviorRecord.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, cz4Var4, cz4Var5, cz4Var6, new cz4("priorityOverride", mz4Var, s58VarArr3, kz4.a(NotificationPriority.class, true, null), 6, __pika), new cz4("shouldPresentAlert", mz4Var, s58VarArr3, fz4Var, 7, __pika)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
        }

        private __Pika() {
        }

        public Object __pika$PropertyGet(Object obj, int i) {
            switch (i) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    obj.getClass();
                    return Boolean.valueOf(((NotificationBehaviorRecord) obj).getShouldShowAlert());
                case NotificationsService.ERROR_CODE /* 1 */:
                    obj.getClass();
                    return Boolean.valueOf(((NotificationBehaviorRecord) obj).getShouldShowBanner());
                case 2:
                    obj.getClass();
                    return Boolean.valueOf(((NotificationBehaviorRecord) obj).getShouldShowList());
                case 3:
                    obj.getClass();
                    return Boolean.valueOf(((NotificationBehaviorRecord) obj).getShouldPlaySound());
                case 4:
                    obj.getClass();
                    return Boolean.valueOf(((NotificationBehaviorRecord) obj).getShouldSetBadge());
                case 5:
                    obj.getClass();
                    return ((NotificationBehaviorRecord) obj).getPriority();
                case 6:
                    obj.getClass();
                    return ((NotificationBehaviorRecord) obj).getPriorityOverride();
                case 7:
                    obj.getClass();
                    return Boolean.valueOf(((NotificationBehaviorRecord) obj).getShouldPresentAlert());
                default:
                    jf4.k(String.valueOf(i));
                    return null;
            }
        }

        public void __pika$PropertySet(Object obj, int i, Object obj2) {
            switch (i) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    obj.getClass();
                    obj2.getClass();
                    ((NotificationBehaviorRecord) obj).shouldShowAlert = ((Boolean) obj2).booleanValue();
                    break;
                case NotificationsService.ERROR_CODE /* 1 */:
                    obj.getClass();
                    obj2.getClass();
                    ((NotificationBehaviorRecord) obj).shouldShowBanner = ((Boolean) obj2).booleanValue();
                    break;
                case 2:
                    obj.getClass();
                    obj2.getClass();
                    ((NotificationBehaviorRecord) obj).shouldShowList = ((Boolean) obj2).booleanValue();
                    break;
                case 3:
                    obj.getClass();
                    obj2.getClass();
                    ((NotificationBehaviorRecord) obj).shouldPlaySound = ((Boolean) obj2).booleanValue();
                    break;
                case 4:
                    obj.getClass();
                    obj2.getClass();
                    ((NotificationBehaviorRecord) obj).shouldSetBadge = ((Boolean) obj2).booleanValue();
                    break;
                case 5:
                    obj.getClass();
                    ((NotificationBehaviorRecord) obj).priority = (String) obj2;
                    break;
                case 6:
                    c82.r("Property 'priorityOverride' does not have a backing field and cannot be set.");
                    break;
                case 7:
                    c82.r("Property 'shouldPresentAlert' does not have a backing field and cannot be set.");
                    break;
                default:
                    jf4.k(String.valueOf(i));
                    break;
            }
        }
    }

    public /* synthetic */ NotificationBehaviorRecord(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? null : str);
    }

    public static /* synthetic */ NotificationBehaviorRecord copy$default(NotificationBehaviorRecord notificationBehaviorRecord, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationBehaviorRecord.shouldShowAlert;
        }
        if ((i & 2) != 0) {
            z2 = notificationBehaviorRecord.shouldShowBanner;
        }
        if ((i & 4) != 0) {
            z3 = notificationBehaviorRecord.shouldShowList;
        }
        if ((i & 8) != 0) {
            z4 = notificationBehaviorRecord.shouldPlaySound;
        }
        if ((i & 16) != 0) {
            z5 = notificationBehaviorRecord.shouldSetBadge;
        }
        if ((i & 32) != 0) {
            str = notificationBehaviorRecord.priority;
        }
        boolean z6 = z5;
        String str2 = str;
        return notificationBehaviorRecord.copy(z, z2, z3, z4, z6, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldShowAlert() {
        return this.shouldShowAlert;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldShowBanner() {
        return this.shouldShowBanner;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShouldShowList() {
        return this.shouldShowList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldPlaySound() {
        return this.shouldPlaySound;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldSetBadge() {
        return this.shouldSetBadge;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    public final NotificationBehaviorRecord copy(boolean shouldShowAlert, boolean shouldShowBanner, boolean shouldShowList, boolean shouldPlaySound, boolean shouldSetBadge, String priority) {
        return new NotificationBehaviorRecord(shouldShowAlert, shouldShowBanner, shouldShowList, shouldPlaySound, shouldSetBadge, priority);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationBehaviorRecord)) {
            return false;
        }
        NotificationBehaviorRecord notificationBehaviorRecord = (NotificationBehaviorRecord) other;
        return this.shouldShowAlert == notificationBehaviorRecord.shouldShowAlert && this.shouldShowBanner == notificationBehaviorRecord.shouldShowBanner && this.shouldShowList == notificationBehaviorRecord.shouldShowList && this.shouldPlaySound == notificationBehaviorRecord.shouldPlaySound && this.shouldSetBadge == notificationBehaviorRecord.shouldSetBadge && t73.d(this.priority, notificationBehaviorRecord.priority);
    }

    public zy4 getIntrospectionData() {
        return __Pika.__pika$IntrospectionData;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final NotificationPriority getPriorityOverride() {
        String str = this.priority;
        if (str != null) {
            return NotificationPriority.fromEnumValue(str);
        }
        return null;
    }

    public final boolean getShouldPlaySound() {
        return this.shouldPlaySound;
    }

    public final boolean getShouldPresentAlert() {
        return this.shouldShowBanner || this.shouldShowList || this.shouldShowAlert;
    }

    public final boolean getShouldSetBadge() {
        return this.shouldSetBadge;
    }

    public final boolean getShouldShowAlert() {
        return this.shouldShowAlert;
    }

    public final boolean getShouldShowBanner() {
        return this.shouldShowBanner;
    }

    public final boolean getShouldShowList() {
        return this.shouldShowList;
    }

    public int hashCode() {
        int iC = bv0.c(bv0.c(bv0.c(bv0.c(Boolean.hashCode(this.shouldShowAlert) * 31, 31, this.shouldShowBanner), 31, this.shouldShowList), 31, this.shouldPlaySound), 31, this.shouldSetBadge);
        String str = this.priority;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NotificationBehaviorRecord(shouldShowAlert=" + this.shouldShowAlert + ", shouldShowBanner=" + this.shouldShowBanner + ", shouldShowList=" + this.shouldShowList + ", shouldPlaySound=" + this.shouldPlaySound + ", shouldSetBadge=" + this.shouldSetBadge + ", priority=" + this.priority + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.shouldShowAlert ? 1 : 0);
        dest.writeInt(this.shouldShowBanner ? 1 : 0);
        dest.writeInt(this.shouldShowList ? 1 : 0);
        dest.writeInt(this.shouldPlaySound ? 1 : 0);
        dest.writeInt(this.shouldSetBadge ? 1 : 0);
        dest.writeString(this.priority);
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NotificationBehaviorRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NotificationBehaviorRecord createFromParcel(Parcel parcel) {
            parcel.getClass();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new NotificationBehaviorRecord(z, z2, z2, z2, parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NotificationBehaviorRecord[] newArray(int i) {
            return new NotificationBehaviorRecord[i];
        }
    }

    @Field
    public static /* synthetic */ void getPriority$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldPlaySound$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldSetBadge$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldShowAlert$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldShowBanner$annotations() {
    }

    @Field
    public static /* synthetic */ void getShouldShowList$annotations() {
    }

    public NotificationBehaviorRecord(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str) {
        this.shouldShowAlert = z;
        this.shouldShowBanner = z2;
        this.shouldShowList = z3;
        this.shouldPlaySound = z4;
        this.shouldSetBadge = z5;
        this.priority = str;
    }

    public NotificationBehaviorRecord() {
        this(false, false, false, false, false, null, 63, null);
    }
}
