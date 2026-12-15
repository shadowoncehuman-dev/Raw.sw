package expo.modules.securestore;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\"B/\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u000f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u000f\u0012\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0019\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u0019\u0012\u0004\b!\u0010\u0015\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006#"}, d2 = {"Lexpo/modules/securestore/SecureStoreOptions;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "", "authenticationPrompt", "keychainService", "", "requireAuthentication", "requireConfirmation", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;", "getAuthenticationPrompt", "()Ljava/lang/String;", "setAuthenticationPrompt", "(Ljava/lang/String;)V", "getAuthenticationPrompt$annotations", "()V", "getKeychainService", "setKeychainService", "getKeychainService$annotations", "Z", "getRequireAuthentication", "()Z", "setRequireAuthentication", "(Z)V", "getRequireAuthentication$annotations", "getRequireConfirmation",
    "setRequireConfirmation", "getRequireConfirmation$annotations", "xh6", "expo-secure-store_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SecureStoreOptions implements Record, Serializable, az4 {
    public String authenticationPrompt;
    public String keychainService;
    public boolean requireAuthentication;
    public boolean requireConfirmation;

    public /* synthetic */ SecureStoreOptions(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? " " : str, (i & 2) != 0 ? "key_v1" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2);
    }

    public final String getAuthenticationPrompt() {
        return this.authenticationPrompt;
    }

    public zy4 getIntrospectionData() {
        return xh6.a;
    }

    public final String getKeychainService() {
        return this.keychainService;
    }

    public final boolean getRequireAuthentication() {
        return this.requireAuthentication;
    }

    public final boolean getRequireConfirmation() {
        return this.requireConfirmation;
    }

    public final void setAuthenticationPrompt(String str) {
        str.getClass();
        this.authenticationPrompt = str;
    }

    public final void setKeychainService(String str) {
        str.getClass();
        this.keychainService = str;
    }

    public final void setRequireAuthentication(boolean z) {
        this.requireAuthentication = z;
    }

    public final void setRequireConfirmation(boolean z) {
        this.requireConfirmation = z;
    }

    @Field
    public static /* synthetic */ void getAuthenticationPrompt$annotations() {
    }

    @Field
    public static /* synthetic */ void getKeychainService$annotations() {
    }

    @Field
    public static /* synthetic */ void getRequireAuthentication$annotations() {
    }

    @Field
    public static /* synthetic */ void getRequireConfirmation$annotations() {
    }

    public SecureStoreOptions(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.authenticationPrompt = str;
        this.keychainService = str2;
        this.requireAuthentication = z;
        this.requireConfirmation = z2;
    }

    public SecureStoreOptions() {
        this(null, null, false, false, 15, null);
    }
}
