package expo.modules.sharing;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001LBa\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015Jj\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0004\u0010+\u0012\u0004\b/\u00100\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010.R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u00101\u0012\u0004\b5\u00100\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u00104R(\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010+\u0012\u0004\b8\u00100\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u0010.R*\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010+\u0012\u0004\b;\u00100\u001a\u0004\b9\u0010\u0015\"\u0004\b:\u0010.R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010<\u0012\u0004\b@\u00100\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010?R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010A\u0012\u0004\bE\u00100\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010DR*\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010+\u0012\u0004\bH\u00100\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u0010.R*\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010+\u0012\u0004\bK\u00100\u001a\u0004\bI\u0010\u0015\"\u0004\bJ\u0010.¨\u0006M"},
    d2 = {"Lexpo/modules/sharing/ResolvedSharePayload;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "value", "Lexpo/modules/sharing/ShareType;", "shareType", "mimeType", "contentUri", "Lexpo/modules/sharing/ContentType;", "contentType", "", "contentSize", "contentMimeType", "originalName", "<init>", "(Ljava/lang/String;Lexpo/modules/sharing/ShareType;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/sharing/ContentType;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "()Lexpo/modules/sharing/ShareType;", "component3", "component4", "component5", "()Lexpo/modules/sharing/ContentType;", "component6", "()Ljava/lang/Long;", "component7", "component8", "copy", "(Ljava/lang/String;Lexpo/modules/sharing/ShareType;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/sharing/ContentType;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lexpo/modules/sharing/ResolvedSharePayload;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "setValue", "(Ljava/lang/String;)V", "getValue$annotations", "()V", "Lexpo/modules/sharing/ShareType;", "getShareType", "setShareType", "(Lexpo/modules/sharing/ShareType;)V", "getShareType$annotations", "getMimeType", "setMimeType", "getMimeType$annotations", "getContentUri", "setContentUri", "getContentUri$annotations", "Lexpo/modules/sharing/ContentType;", "getContentType", "setContentType", "(Lexpo/modules/sharing/ContentType;)V", "getContentType$annotations", "Ljava/lang/Long;", "getContentSize", "setContentSize", "(Ljava/lang/Long;)V", "getContentSize$annotations", "getContentMimeType", "setContentMimeType", "getContentMimeType$annotations", "getOriginalName", "setOriginalName", "getOriginalName$annotations", "o36", "expo-sharing_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class ResolvedSharePayload implements Record, az4 {
    public String contentMimeType;
    public Long contentSize;
    public ContentType contentType;
    public String contentUri;
    public String mimeType;
    public String originalName;
    public ShareType shareType;
    public String value;

    public /* synthetic */ ResolvedSharePayload(String str, ShareType shareType, String str2, String str3, ContentType contentType, Long l, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? ShareType.Text : shareType, (i & 4) != 0 ? "text/plain" : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : contentType, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5);
    }

    public static /* synthetic */ ResolvedSharePayload copy$default(ResolvedSharePayload resolvedSharePayload, String str, ShareType shareType, String str2, String str3, ContentType contentType, Long l, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resolvedSharePayload.value;
        }
        if ((i & 2) != 0) {
            shareType = resolvedSharePayload.shareType;
        }
        if ((i & 4) != 0) {
            str2 = resolvedSharePayload.mimeType;
        }
        if ((i & 8) != 0) {
            str3 = resolvedSharePayload.contentUri;
        }
        if ((i & 16) != 0) {
            contentType = resolvedSharePayload.contentType;
        }
        if ((i & 32) != 0) {
            l = resolvedSharePayload.contentSize;
        }
        if ((i & 64) != 0) {
            str4 = resolvedSharePayload.contentMimeType;
        }
        if ((i & 128) != 0) {
            str5 = resolvedSharePayload.originalName;
        }
        String str6 = str4;
        String str7 = str5;
        ContentType contentType2 = contentType;
        Long l2 = l;
        return resolvedSharePayload.copy(str, shareType, str2, str3, contentType2, l2, str6, str7);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentUri() {
        return this.contentUri;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContentType getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getContentSize() {
        return this.contentSize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getContentMimeType() {
        return this.contentMimeType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOriginalName() {
        return this.originalName;
    }

    public final ResolvedSharePayload copy(String value, ShareType shareType, String mimeType, String contentUri, ContentType contentType, Long contentSize, String contentMimeType, String originalName) {
        value.getClass();
        shareType.getClass();
        mimeType.getClass();
        return new ResolvedSharePayload(value, shareType, mimeType, contentUri, contentType, contentSize, contentMimeType, originalName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedSharePayload)) {
            return false;
        }
        ResolvedSharePayload resolvedSharePayload = (ResolvedSharePayload) other;
        return t73.d(this.value, resolvedSharePayload.value) && this.shareType == resolvedSharePayload.shareType && t73.d(this.mimeType, resolvedSharePayload.mimeType) && t73.d(this.contentUri, resolvedSharePayload.contentUri) && this.contentType == resolvedSharePayload.contentType && t73.d(this.contentSize, resolvedSharePayload.contentSize) && t73.d(this.contentMimeType, resolvedSharePayload.contentMimeType) && t73.d(this.originalName, resolvedSharePayload.originalName);
    }

    public final String getContentMimeType() {
        return this.contentMimeType;
    }

    public final Long getContentSize() {
        return this.contentSize;
    }

    public final ContentType getContentType() {
        return this.contentType;
    }

    public final String getContentUri() {
        return this.contentUri;
    }

    public zy4 getIntrospectionData() {
        return o36.a;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getOriginalName() {
        return this.originalName;
    }

    public final ShareType getShareType() {
        return this.shareType;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iC = dr0.c((this.shareType.hashCode() + (this.value.hashCode() * 31)) * 31, 31, this.mimeType);
        String str = this.contentUri;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        ContentType contentType = this.contentType;
        int iHashCode2 = (iHashCode + (contentType == null ? 0 : contentType.hashCode())) * 31;
        Long l = this.contentSize;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.contentMimeType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originalName;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setContentMimeType(String str) {
        this.contentMimeType = str;
    }

    public final void setContentSize(Long l) {
        this.contentSize = l;
    }

    public final void setContentType(ContentType contentType) {
        this.contentType = contentType;
    }

    public final void setContentUri(String str) {
        this.contentUri = str;
    }

    public final void setMimeType(String str) {
        str.getClass();
        this.mimeType = str;
    }

    public final void setOriginalName(String str) {
        this.originalName = str;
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
        String str3 = this.contentUri;
        ContentType contentType = this.contentType;
        Long l = this.contentSize;
        String str4 = this.contentMimeType;
        String str5 = this.originalName;
        StringBuilder sb = new StringBuilder("ResolvedSharePayload(value=");
        sb.append(str);
        sb.append(", shareType=");
        sb.append(shareType);
        sb.append(", mimeType=");
        dr0.s(sb, str2, ", contentUri=", str3, ", contentType=");
        sb.append(contentType);
        sb.append(", contentSize=");
        sb.append(l);
        sb.append(", contentMimeType=");
        sb.append(str4);
        sb.append(", originalName=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    @Field
    public static /* synthetic */ void getContentMimeType$annotations() {
    }

    @Field
    public static /* synthetic */ void getContentSize$annotations() {
    }

    @Field
    public static /* synthetic */ void getContentType$annotations() {
    }

    @Field
    public static /* synthetic */ void getContentUri$annotations() {
    }

    @Field
    public static /* synthetic */ void getMimeType$annotations() {
    }

    @Field
    public static /* synthetic */ void getOriginalName$annotations() {
    }

    @Field
    public static /* synthetic */ void getShareType$annotations() {
    }

    @Field
    public static /* synthetic */ void getValue$annotations() {
    }

    public ResolvedSharePayload(String str, ShareType shareType, String str2, String str3, ContentType contentType, Long l, String str4, String str5) {
        str.getClass();
        shareType.getClass();
        str2.getClass();
        this.value = str;
        this.shareType = shareType;
        this.mimeType = str2;
        this.contentUri = str3;
        this.contentType = contentType;
        this.contentSize = l;
        this.contentMimeType = str4;
        this.originalName = str5;
    }

    public ResolvedSharePayload() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
