package expo.modules.observe;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lexpo/modules/observe/BundleDefaults;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "environment", "", "isJsDev", "<init>", "(Ljava/lang/String;Z)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;", "getEnvironment", "()Ljava/lang/String;", "getEnvironment$annotations", "()V", "Z", "()Z", "isJsDev$annotations", "m70", "expo-observe_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class BundleDefaults implements Record, az4 {
    public String environment;
    public boolean isJsDev;

    public /* synthetic */ BundleDefaults(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z);
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public zy4 getIntrospectionData() {
        return m70.a;
    }

    /* JADX INFO: renamed from: isJsDev, reason: from getter */
    public final boolean getIsJsDev() {
        return this.isJsDev;
    }

    public BundleDefaults(String str, boolean z) {
        str.getClass();
        this.environment = str;
        this.isJsDev = z;
    }

    public BundleDefaults() {
        this(null, false, 3, null);
    }

    @Field
    public static /* synthetic */ void getEnvironment$annotations() {
    }

    @Field
    public static /* synthetic */ void isJsDev$annotations() {
    }
}
