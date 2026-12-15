package expo.modules.video.records;

import android.net.Uri;
import defpackage.i33;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.enums.DRMType;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001-B?\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0014\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u001b\u0012\u0004\b \u0010\u001a\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR6\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010!\u0012\u0004\b&\u0010\u001a\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010'\u0012\u0004\b,\u0010\u001a\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006."}, d2 = {"Lexpo/modules/video/records/DRMOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "Lexpo/modules/video/enums/DRMType;", NotificationsService.EVENT_TYPE_KEY, "", "licenseServer", "", "headers", "", "multiKey", "<init>", "(Lexpo/modules/video/enums/DRMType;Ljava/lang/String;Ljava/util/Map;Z)V", "Lr54;", "toDRMConfiguration", "()Lr54;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Lexpo/modules/video/enums/DRMType;",
    "getType", "()Lexpo/modules/video/enums/DRMType;", "setType", "(Lexpo/modules/video/enums/DRMType;)V", "getType$annotations", "()V", "Ljava/lang/String;", "getLicenseServer", "()Ljava/lang/String;", "setLicenseServer", "(Ljava/lang/String;)V", "getLicenseServer$annotations", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getHeaders$annotations", "Z", "getMultiKey", "()Z", "setMultiKey", "(Z)V", "getMultiKey$annotations", "j11", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class DRMOptions implements Record, Serializable, az4 {
    public Map<String, String> headers;
    public String licenseServer;
    public boolean multiKey;
    public DRMType type;

    public /* synthetic */ DRMOptions(DRMType dRMType, String str, Map map, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DRMType.WIDEVINE : dRMType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : map, (i & 8) != 0 ? false : z);
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public zy4 getIntrospectionData() {
        return j11.a;
    }

    public final String getLicenseServer() {
        return this.licenseServer;
    }

    public final boolean getMultiKey() {
        return this.multiKey;
    }

    public final DRMType getType() {
        return this.type;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setLicenseServer(String str) {
        this.licenseServer = str;
    }

    public final void setMultiKey(boolean z) {
        this.multiKey = z;
    }

    public final void setType(DRMType dRMType) {
        dRMType.getClass();
        this.type = dRMType;
    }

    public final r54 toDRMConfiguration() {
        jj2 jj2Var = new jj2(this.type.toUUID());
        String str = this.licenseServer;
        if (str != null) {
            jj2Var.e = Uri.parse(str);
        }
        Map<String, String> map = this.headers;
        if (map != null) {
            jj2Var.f = i33.a(map);
        }
        jj2Var.a = this.multiKey;
        return new r54(jj2Var);
    }

    @Field
    public static /* synthetic */ void getHeaders$annotations() {
    }

    @Field
    public static /* synthetic */ void getLicenseServer$annotations() {
    }

    @Field
    public static /* synthetic */ void getMultiKey$annotations() {
    }

    @Field
    public static /* synthetic */ void getType$annotations() {
    }

    public DRMOptions(DRMType dRMType, String str, Map<String, String> map, boolean z) {
        dRMType.getClass();
        this.type = dRMType;
        this.licenseServer = str;
        this.headers = map;
        this.multiKey = z;
    }

    public DRMOptions() {
        this(null, null, null, false, 15, null);
    }
}
