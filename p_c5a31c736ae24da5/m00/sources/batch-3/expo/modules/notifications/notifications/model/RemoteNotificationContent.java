package expo.modules.notifications.notifications.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.h16;
import defpackage.i16;
import expo.modules.notifications.notifications.enums.NotificationPriority;
import expo.modules.notifications.notifications.interfaces.INotificationContent;
import expo.modules.notifications.notifications.presentation.builders.DownloadImageKt;
import expo.modules.notifications.notifications.presentation.builders.ExpoNotificationBuilder;
import expo.modules.notifications.service.NotificationsService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0005\u0018\u0000 J2\u00020\u0001:\u0001JB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010$\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R\u001c\u0010'\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00103\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b3\u0010\u0010R\u0017\u00104\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b4\u0010\u0010R\u001c\u00105\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010\u001f\u001a\u0004\b6\u0010!R\u001c\u00107\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010\u001f\u001a\u0004\b8\u0010!R\u001a\u00109\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b9\u0010\u0010R\u001c\u0010:\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010\u001f\u001a\u0004\b;\u0010!R\u001c\u0010<\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0010R\u0014\u0010E\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010I\u001a\u0004\u0018\u00010F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006K"},
    d2 = {"Lexpo/modules/notifications/notifications/model/RemoteNotificationContent;", "Lexpo/modules/notifications/notifications/interfaces/INotificationContent;", "Li16;", "remoteMessage", "<init>", "(Li16;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "getImage", "(Landroid/content/Context;Lrt0;)Ljava/lang/Object;", "", "containsImage", "()Z", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Li16;", "Lexpo/modules/notifications/notifications/model/NotificationData;", "notificationData", "Ljava/util/Map;", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "text", "getText", "shouldPlayDefaultSound", "Z", "getShouldPlayDefaultSound", "soundName", "getSoundName", "", "vibrationPattern", "[J", "getVibrationPattern", "()[J", "Lorg/json/JSONObject;", ExpoNotificationBuilder.EXTRAS_BODY_KEY, "Lorg/json/JSONObject;", "getBody", "()Lorg/json/JSONObject;", "isAutoDismiss", "isDataOnly", "categoryId", "getCategoryId", "group", "getGroup", "isSticky", "subText", "getSubText", "badgeCount", "Ljava/lang/Integer;", "getBadgeCount", "()Ljava/lang/Integer;", "getShouldUseDefaultVibrationPattern", "shouldUseDefaultVibrationPattern", "Lexpo/modules/notifications/notifications/enums/NotificationPriority;", "getPriority", "()Lexpo/modules/notifications/notifications/enums/NotificationPriority;", "priority", "", "getColor", "()Ljava/lang/Number;", "color", "CREATOR", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class RemoteNotificationContent implements INotificationContent {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer badgeCount;
    private final JSONObject body;
    private final String categoryId;
    private final String group;
    private final boolean isAutoDismiss;
    private final boolean isDataOnly;
    private final boolean isSticky;
    private final Map<String, ? extends String> notificationData;
    private final i16 remoteMessage;
    private final boolean shouldPlayDefaultSound;
    private final String soundName;
    private final String subText;
    private final String text;
    private final String title;
    private final long[] vibrationPattern;

    public RemoteNotificationContent(i16 i16Var) {
        long[] jArr;
        String str;
        String str2;
        String str3;
        i16Var.getClass();
        this.remoteMessage = i16Var;
        Map mapB = i16Var.b();
        mapB.getClass();
        Map<String, ? extends String> mapM26constructorimpl = NotificationData.m26constructorimpl(mapB);
        this.notificationData = mapM26constructorimpl;
        h16 h16VarD = i16Var.d();
        this.title = (h16VarD == null || (str3 = h16VarD.a) == null) ? NotificationData.m40getTitleimpl(mapM26constructorimpl) : str3;
        h16 h16VarD2 = i16Var.d();
        this.text = (h16VarD2 == null || (str2 = h16VarD2.d) == null) ? NotificationData.m35getMessageimpl(mapM26constructorimpl) : str2;
        h16 h16VarD3 = i16Var.d();
        this.shouldPlayDefaultSound = (h16VarD3 != null ? h16VarD3.i : null) == null && NotificationData.m36getShouldPlayDefaultSoundimpl(mapM26constructorimpl);
        h16 h16VarD4 = i16Var.d();
        this.soundName = (h16VarD4 == null || (str = h16VarD4.i) == null) ? NotificationData.m38getSoundimpl(mapM26constructorimpl) : str;
        h16 h16VarD5 = i16Var.d();
        this.vibrationPattern = (h16VarD5 == null || (jArr = h16VarD5.z) == null) ? NotificationData.m41getVibrationPatternimpl(mapM26constructorimpl) : jArr;
        this.body = NotificationData.m31getBodyimpl(mapM26constructorimpl);
        this.isAutoDismiss = NotificationData.m29getAutoDismissimpl(mapM26constructorimpl);
        this.isDataOnly = i16Var.d() == null;
        this.categoryId = NotificationData.m32getCategoryIdimpl(mapM26constructorimpl);
        this.group = NotificationData.m34getGroupimpl(mapM26constructorimpl);
        this.isSticky = NotificationData.m43isStickyimpl(mapM26constructorimpl);
        this.subText = NotificationData.m39getSubTextimpl(mapM26constructorimpl);
        this.badgeCount = NotificationData.m30getBadgeimpl(mapM26constructorimpl);
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public boolean containsImage() {
        h16 h16VarD = this.remoteMessage.d();
        return (h16VarD != null ? h16VarD.a() : null) != null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public JSONObject getBody() {
        return this.body;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public String getCategoryId() {
        return this.categoryId;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public Number getColor() {
        String strM33getColorimpl;
        h16 h16VarD = this.remoteMessage.d();
        if (h16VarD == null || (strM33getColorimpl = h16VarD.k) == null) {
            strM33getColorimpl = NotificationData.m33getColorimpl(this.notificationData);
        }
        if (strM33getColorimpl != null) {
            return Integer.valueOf(Color.parseColor(strM33getColorimpl));
        }
        return null;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public String getGroup() {
        return this.group;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public Object getImage(Context context, rt0<? super Bitmap> rt0Var) {
        h16 h16VarD = this.remoteMessage.d();
        Uri uriA = h16VarD != null ? h16VarD.a() : null;
        if (uriA == null) {
            return null;
        }
        Object objDownloadImage$default = DownloadImageKt.downloadImage$default(uriA, 0L, 0L, rt0Var, 6, null);
        return objDownloadImage$default == ov0.x ? objDownloadImage$default : (Bitmap) objDownloadImage$default;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public NotificationPriority getPriority() {
        return this.remoteMessage.f() == 1 ? NotificationPriority.HIGH : NotificationPriority.DEFAULT;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public boolean getShouldPlayDefaultSound() {
        return this.shouldPlayDefaultSound;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public boolean getShouldUseDefaultVibrationPattern() {
        h16 h16VarD = this.remoteMessage.d();
        return h16VarD != null ? h16VarD.x : NotificationData.m37getShouldUseDefaultVibrationPatternimpl(this.notificationData);
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public String getSoundName() {
        return this.soundName;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public String getSubText() {
        return this.subText;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public String getText() {
        return this.text;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public String getTitle() {
        return this.title;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public long[] getVibrationPattern() {
        return this.vibrationPattern;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public boolean isAutoDismiss() {
        return this.isAutoDismiss;
    }

    /* JADX INFO: renamed from: isDataOnly, reason: from getter */
    public final boolean getIsDataOnly() {
        return this.isDataOnly;
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public boolean isSticky() {
        return this.isSticky;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeParcelable(this.remoteMessage, flags);
    }

    /* JADX INFO: renamed from: expo.modules.notifications.notifications.model.RemoteNotificationContent$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lexpo/modules/notifications/notifications/model/RemoteNotificationContent$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lexpo/modules/notifications/notifications/model/RemoteNotificationContent;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lexpo/modules/notifications/notifications/model/RemoteNotificationContent;", "expo-notifications_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    public static final class Companion implements Parcelable.Creator<RemoteNotificationContent> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteNotificationContent createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RemoteNotificationContent(parcel);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteNotificationContent[] newArray(int size) {
            return new RemoteNotificationContent[size];
        }
    }

    @Override // expo.modules.notifications.notifications.interfaces.INotificationContent
    public Integer getBadgeCount() {
        return this.badgeCount;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RemoteNotificationContent(Parcel parcel) {
        parcel.getClass();
        Parcelable parcelable = parcel.readParcelable(i16.class.getClassLoader());
        parcelable.getClass();
        this((i16) parcelable);
    }
}
