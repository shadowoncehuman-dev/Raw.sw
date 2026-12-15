package expo.modules.video.records;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import defpackage.f31;
import defpackage.fk6;
import defpackage.g06;
import defpackage.ga1;
import defpackage.gl0;
import defpackage.gu7;
import defpackage.hn7;
import defpackage.ka0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.enums.ContentType;
import expo.modules.video.enums.DRMType;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001EBW\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016¢\u0006\u0004\b \u0010!R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010)\u0012\u0004\b.\u0010(\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010/\u0012\u0004\b4\u0010(\u001a\u0004\b0\u00101\"\u0004\b2\u00103R6\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u00105\u0012\u0004\b:\u0010(\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010;\u0012\u0004\b@\u0010(\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010A\u0012\u0004\bD\u0010(\u001a\u0004\bB\u0010C¨\u0006F"},
    d2 = {"Lexpo/modules/video/records/VideoSource;", "Lexpo/modules/kotlin/records/Record;", "Ljava/io/Serializable;", "Laz4;", "Landroid/net/Uri;", "uri", "Lexpo/modules/video/records/DRMOptions;", "drm", "Lexpo/modules/video/records/VideoMetadata;", "metadata", "", "", "headers", "", "useCaching", "Lexpo/modules/video/enums/ContentType;", "contentType", "<init>", "(Landroid/net/Uri;Lexpo/modules/video/records/DRMOptions;Lexpo/modules/video/records/VideoMetadata;Ljava/util/Map;ZLexpo/modules/video/enums/ContentType;)V", "toMediaId", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "parseLocalAssetId", "(Landroid/net/Uri;Landroid/content/Context;)Landroid/net/Uri;", "Lb94;", "toMediaSource", "(Landroid/content/Context;)Lb94;", "Ly54;", "toMediaItem", "(Landroid/content/Context;)Ly54;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "getUri$annotations", "()V", "Lexpo/modules/video/records/DRMOptions;", "getDrm", "()Lexpo/modules/video/records/DRMOptions;", "setDrm", "(Lexpo/modules/video/records/DRMOptions;)V", "getDrm$annotations", "Lexpo/modules/video/records/VideoMetadata;", "getMetadata", "()Lexpo/modules/video/records/VideoMetadata;", "setMetadata", "(Lexpo/modules/video/records/VideoMetadata;)V", "getMetadata$annotations", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getHeaders$annotations", "Z", "getUseCaching", "()Z", "setUseCaching", "(Z)V", "getUseCaching$annotations", "Lexpo/modules/video/enums/ContentType;", "getContentType", "()Lexpo/modules/video/enums/ContentType;", "getContentType$annotations", "ov7", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class VideoSource implements Record, Serializable, az4 {
    public ContentType contentType;
    public DRMOptions drm;
    public Map<String, String> headers;
    public VideoMetadata metadata;
    public Uri uri;
    public boolean useCaching;

    public /* synthetic */ VideoSource(Uri uri, DRMOptions dRMOptions, VideoMetadata videoMetadata, Map map, boolean z, ContentType contentType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : uri, (i & 2) != 0 ? null : dRMOptions, (i & 4) != 0 ? null : videoMetadata, (i & 8) != 0 ? null : map, (i & 16) != 0 ? false : z, (i & 32) != 0 ? ContentType.AUTO : contentType);
    }

    private final Uri parseLocalAssetId(Uri uri, Context context) {
        if (uri != null && uri.getScheme() == null) {
            try {
                f31 f31Var = new f31(new Uri.Builder().scheme("android.resource").appendPath(String.valueOf(context.getResources().getIdentifier(uri.toString(), "raw", context.getPackageName()))).build());
                zl5 zl5Var = new zl5(context);
                zl5Var.e(f31Var);
                return zl5Var.b();
            } catch (yl5 e) {
                Log.e("ExpoVideo", "Error parsing local asset id, falling back to original uri", e);
            }
        }
        return uri;
    }

    private final String toMediaId() {
        Uri artwork;
        Map<String, String> headers;
        Collection<String> collectionValues;
        Map<String, String> headers2;
        Set<String> setKeySet;
        Uri uri = this.uri;
        Map<String, String> map = this.headers;
        DRMOptions dRMOptions = this.drm;
        String path = null;
        DRMType type = dRMOptions != null ? dRMOptions.getType() : null;
        DRMOptions dRMOptions2 = this.drm;
        String licenseServer = dRMOptions2 != null ? dRMOptions2.getLicenseServer() : null;
        DRMOptions dRMOptions3 = this.drm;
        Boolean boolValueOf = dRMOptions3 != null ? Boolean.valueOf(dRMOptions3.getMultiKey()) : null;
        DRMOptions dRMOptions4 = this.drm;
        String strH0 = (dRMOptions4 == null || (headers2 = dRMOptions4.getHeaders()) == null || (setKeySet = headers2.keySet()) == null) ? null : gl0.H0(setKeySet, null, null, null, new kj6(24), 31);
        DRMOptions dRMOptions5 = this.drm;
        String strH1 = (dRMOptions5 == null || (headers = dRMOptions5.getHeaders()) == null || (collectionValues = headers.values()) == null) ? null : gl0.H0(collectionValues, null, null, null, new kj6(25), 31);
        VideoMetadata videoMetadata = this.metadata;
        String title = videoMetadata != null ? videoMetadata.getTitle() : null;
        VideoMetadata videoMetadata2 = this.metadata;
        String artist = videoMetadata2 != null ? videoMetadata2.getArtist() : null;
        VideoMetadata videoMetadata3 = this.metadata;
        if (videoMetadata3 != null && (artwork = videoMetadata3.getArtwork()) != null) {
            path = artwork.getPath();
        }
        String value = this.contentType.getValue();
        StringBuilder sb = new StringBuilder("uri:");
        sb.append(uri);
        sb.append("Headers: ");
        sb.append(map);
        sb.append("DrmType:");
        sb.append(type);
        sb.append("DrmLicenseServer:");
        sb.append(licenseServer);
        sb.append("DrmMultiKey:");
        sb.append(boolValueOf);
        sb.append("DRMHeadersKeys:");
        sb.append(strH0);
        sb.append("}DRMHeadersValues:");
        dr0.s(sb, strH1, "}NotificationDataTitle:", title, "NotificationDataSecondaryText:");
        dr0.s(sb, artist, "NotificationDataArtwork:", path, "ContentType:");
        sb.append(value);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toMediaId$lambda$0(String str) {
        str.getClass();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toMediaId$lambda$1(String str) {
        str.getClass();
        return str;
    }

    public final ContentType getContentType() {
        return this.contentType;
    }

    public final DRMOptions getDrm() {
        return this.drm;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public zy4 getIntrospectionData() {
        return ov7.a;
    }

    public final VideoMetadata getMetadata() {
        return this.metadata;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final boolean getUseCaching() {
        return this.useCaching;
    }

    public final void setDrm(DRMOptions dRMOptions) {
        this.drm = dRMOptions;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setMetadata(VideoMetadata videoMetadata) {
        this.metadata = videoMetadata;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    public final void setUseCaching(boolean z) {
        this.useCaching = z;
    }

    public final y54 toMediaItem(Context context) throws hn7 {
        u54 u54Var;
        context.getClass();
        o54 o54Var = new o54();
        jj2 jj2Var = new jj2();
        List list = Collections.EMPTY_LIST;
        g06 g06Var = g06.B;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        Uri localAssetId = parseLocalAssetId(this.uri, context);
        String mimeTypeString = this.contentType.toMimeTypeString();
        if (mimeTypeString == null) {
            mimeTypeString = null;
        }
        DRMOptions dRMOptions = this.drm;
        if (dRMOptions != null) {
            if (!dRMOptions.getType().isSupported()) {
                throw new hn7(dRMOptions.getType());
            }
            r54 dRMConfiguration = dRMOptions.toDRMConfiguration();
            jj2Var = dRMConfiguration != null ? dRMConfiguration.a() : new jj2();
        }
        UUID uuid = (UUID) jj2Var.d;
        c64 c64Var = new c64();
        VideoMetadata videoMetadata = this.metadata;
        if (videoMetadata != null) {
            c64Var.a = videoMetadata.getTitle();
            c64Var.b = videoMetadata.getArtist();
            Uri artwork = videoMetadata.getArtwork();
            if (artwork != null) {
                c64Var.m = artwork;
            }
        }
        d64 d64Var = new d64(c64Var);
        t78.s(((Uri) jj2Var.e) == null || uuid != null);
        if (localAssetId != null) {
            u54Var = new u54(localAssetId, mimeTypeString, uuid != null ? new r54(jj2Var) : null, null, list, null, g06Var, -9223372036854775807L);
        } else {
            u54Var = null;
        }
        return new y54("", new q54(o54Var), u54Var, new t54(s54Var), d64Var, v54Var);
    }

    public final b94 toMediaSource(Context context) {
        t21 t21VarC;
        context.getClass();
        if (this.uri == null) {
            return null;
        }
        if (getUseCaching()) {
            Map<String, String> headers = getHeaders();
            if (headers == null) {
                headers = er1.x;
            }
            Uri uri = getUri();
            String string = uri != null ? uri.toString() : null;
            ma0 ma0VarL = string != null ? oa0.a.l(string, headers, context) : null;
            String str = ma0VarL != null ? ma0VarL.a : null;
            if (ma0VarL == null || ma0VarL.c) {
                if ((ma0VarL == null || !ma0VarL.b) && string != null && str != null) {
                    lq7.w(string, str);
                }
                wd7 wd7Var = new wd7();
                wd7Var.A = new wo4(24);
                wd7Var.B = ka0.c;
                gu7 gu7Var = gu7.a;
                wd7Var.z = (pp6) gu7.c().C;
                wd7Var.y = 2;
                fk6 fk6Var = new fk6();
                fk6Var.y = context;
                fk6Var.z = headers;
                fk6Var.x = string;
                fk6Var.A = str;
                wd7Var.B = fk6Var;
                wd7Var.C = lq7.c(context, this, str);
                t21VarC = wd7Var;
            } else {
                if (string != null && str != null) {
                    lq7.w(string, str);
                }
                t21VarC = lq7.c(context, this, str);
            }
        } else {
            t21VarC = lq7.c(context, this, null);
        }
        boolean useCaching = getUseCaching();
        ga1 ga1Var = new ga1(context);
        ga1Var.b = t21VarC;
        ea1 ea1Var = ga1Var.a;
        if (t21VarC != ea1Var.d) {
            ea1Var.d = t21VarC;
            ea1Var.b.clear();
            ea1Var.c.clear();
        }
        if (useCaching) {
            ga1Var.g(new nf7(20));
        }
        b94 b94VarD = ga1Var.d(toMediaItem(context));
        b94VarD.getClass();
        return b94VarD;
    }

    @Field
    public static /* synthetic */ void getContentType$annotations() {
    }

    @Field
    public static /* synthetic */ void getDrm$annotations() {
    }

    @Field
    public static /* synthetic */ void getHeaders$annotations() {
    }

    @Field
    public static /* synthetic */ void getMetadata$annotations() {
    }

    @Field
    public static /* synthetic */ void getUri$annotations() {
    }

    @Field
    public static /* synthetic */ void getUseCaching$annotations() {
    }

    public VideoSource(Uri uri, DRMOptions dRMOptions, VideoMetadata videoMetadata, Map<String, String> map, boolean z, ContentType contentType) {
        contentType.getClass();
        this.uri = uri;
        this.drm = dRMOptions;
        this.metadata = videoMetadata;
        this.headers = map;
        this.useCaching = z;
        this.contentType = contentType;
    }

    public VideoSource() {
        this(null, null, null, null, false, null, 63, null);
    }
}
