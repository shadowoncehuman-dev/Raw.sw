package expo.modules.sharing;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001+B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010\u001d\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010 R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010#\u0012\u0004\b'\u0010\"\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010&R(\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u001d\u0012\u0004\b*\u0010\"\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010 ¨\u0006,"}, d2 = {"Lexpo/modules/sharing/SharePayload;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "value", "Lexpo/modules/sharing/ShareType;", "shareType", "mimeType", "<init>", "(Ljava/lang/String;Lexpo/modules/sharing/ShareType;Ljava/lang/String;)V",
    "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "()Lexpo/modules/sharing/ShareType;", "component3", "copy", "(Ljava/lang/String;Lexpo/modules/sharing/ShareType;Ljava/lang/String;)Lexpo/modules/sharing/SharePayload;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "setValue", "(Ljava/lang/String;)V", "getValue$annotations", "()V", "Lexpo/modules/sharing/ShareType;", "getShareType", "setShareType", "(Lexpo/modules/sharing/ShareType;)V", "getShareType$annotations", "getMimeType", "setMimeType", "getMimeType$annotations", "an6", "expo-sharing_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class SharePayload implements Record, az4 {
    public String mimeType;
    public ShareType shareType;
    public String value;

    public /* synthetic */ SharePayload(String str, ShareType shareType, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? ShareType.Text : shareType, (i & 4) != 0 ? "text/plain" : str2);
    }

    public static /* synthetic */ SharePayload copy$default(SharePayload sharePayload, String str, ShareType shareType, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharePayload.value;
        }
        if ((i & 2) != 0) {
            shareType = sharePayload.shareType;
        }
        if ((i & 4) != 0) {
            str2 = sharePayload.mimeType;
        }
        return sharePayload.copy(str, shareType, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ShareType getShareType() {
        return this.shareType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    public final SharePayload copy(String value, ShareType shareType, String mimeType) {
        value.getClass();
        shareType.getClass();
        mimeType.getClass();
        return new SharePayload(value, shareType, mimeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharePayload)) {
            return false;
        }
        SharePayload sharePayload = (SharePayload) other;
        return t73.d(this.value, sharePayload.value) && this.shareType == sharePayload.shareType && t73.d(this.mimeType, sharePayload.mimeType);
    }

    public zy4 getIntrospectionData() {
        return an6.a;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final ShareType getShareType() {
        return this.shareType;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.mimeType.hashCode() + ((this.shareType.hashCode() + (this.value.hashCode() * 31)) * 31);
    }

    public final void setMimeType(String str) {
        str.getClass();
        this.mimeType = str;
    }

    public final void setShareType(ShareType shareType) {
        shareType.getClass();
        this.shareType = shareType;
    }

    public final void setValue(String str) {
        str.getClass();
        this.value = str;
    }

    public String toString() {
        String str = this.value;
        ShareType shareType = this.shareType;
        String str2 = this.mimeType;
        StringBuilder sb = new StringBuilder("SharePayload(value=");
        sb.append(str);
        sb.append(", shareType=");
        sb.append(shareType);
        sb.append(", mimeType=");
        return bv0.j(sb, str2, ")");
    }

    @Field
    public static /* synthetic */ void getMimeType$annotations() {
    }

    @Field
    public static /* synthetic */ void getShareType$annotations() {
    }

    @Field
    public static /* synthetic */ void getValue$annotations() {
    }

    public SharePayload(String str, ShareType shareType, String str2) {
        str.getClass();
        shareType.getClass();
        str2.getClass();
        this.value = str;
        this.shareType = shareType;
        this.mimeType = str2;
    }

    public SharePayload() {
        this(null, null, null, 7, null);
    }
}
