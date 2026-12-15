package expo.modules.image.records;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import defpackage.ft6;
import defpackage.go2;
import defpackage.gq7;
import defpackage.ho2;
import defpackage.hr2;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001VBU\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u001e\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001fJ^\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002" +
    "\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010\u001fJ\u0010\u0010+\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b+\u0010!J\u001a\u0010.\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010\u0012J\u000f\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u0012J\u000f\u00102\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\u0010H\u0002¢\u0006\u0004\b3\u0010\u0012J\u000f\u00104\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u0010\u0012J\u000f\u00105\u001a\u00020\u0010H\u0002¢\u0006\u0004\b5\u0010\u0012J\u000f\u00106\u001a\u00020\u0010H\u0002¢\u0006\u0004\b6\u0010\u0012J\u0017\u00108\u001a\u0002072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u0004\u0018\u00010=2\u0006\u0010@\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010BR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010C\u0012\u0004\bE\u0010F\u001a\u0004\bD\u0010\u001fR \u0010\u0007\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010G\u0012\u0004\bI\u0010F\u001a\u0004\bH\u0010!R \u0010\b\u001a\u00020\u00068\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\b\u0010G\u0012\u0004\bK\u0010F\u001a\u0004\bJ\u0010!R \u0010\n\u001a\u00020\t8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\n\u0010L\u0012\u0004\bN\u0010F\u001a\u0004\bM\u0010$R.\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f" +
    "\u0010O\u0012\u0004\bQ\u0010F\u001a\u0004\bP\u0010&R\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010C\u0012\u0004\bS\u0010F\u001a\u0004\bR\u0010\u001fR\u0018\u0010T\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lexpo/modules/image/records/SourceMap;", "Lbt6;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "uri", "", "width", "height", "", "scale", "", "headers", "cacheKey", "<init>", "(Ljava/lang/String;IIDLjava/util/Map;Ljava/lang/String;)V", "", "usesPlaceholderContentFit", "()Z", "Landroid/content/Context;", "context", "Lco2;", "createGlideModelProvider", "(Landroid/content/Context;)Lco2;", "Lc36;", "createGlideOptions", "(Landroid/content/Context;)Lc36;", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "()D", "component5", "()Ljava/util/Map;", "component6", "copy", "(Ljava/lang/String;IIDLjava/util/Map;Ljava/lang/String;)Lexpo/modules/image/records/SourceMap;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "isDataUrl", "isContentUrl", "isResourceUri", "isLocalResourceUri", "isLocalFileUri", "isBlurhash", "isThumbhash", "", "parseUri", "(Landroid/content/Context;)V", "Lhr2;", "getCustomHeaders", "()Lhr2;", "Landroid/net/Uri;", "computeUri", "(Landroid/content/Context;)Landroid/net/Uri;", "stringUri", "computeLocalUri", "(Ljava/lang/String;Landroid/content/Context;)Landroid/net/Uri;", "Ljava/lang/String;", "getUri", "getUri$annotations", "()V", "I", "getWidth", "getWidth$annotations", "getHeight", "getHeight$annotations", "D", "getScale", "getScale$annotations", "Ljava/util/Map;", "getHeaders", "getHeaders$annotations", "getCacheKey", "getCacheKey$annotations", "parsedUri", "Landroid/net/Uri;", "ft6", "expo-image_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class SourceMap implements bt6, Record, az4 {
    public String cacheKey;
    public Map<String, String> headers;
    public int height;
    public Uri parsedUri;
    public double scale;
    public String uri;
    public int width;

    public /* synthetic */ SourceMap(String str, int i, int i2, double d, Map map, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 1.0d : d, (i3 & 16) != 0 ? null : map, (i3 & 32) != 0 ? null : str2);
    }

    private final Uri computeLocalUri(String stringUri, Context context) {
        int iIntValue;
        z36 z36Var = z36.a;
        context.getClass();
        stringUri.getClass();
        Uri uriC = w36.c(context, stringUri);
        if (!uriC.equals(Uri.EMPTY)) {
            return uriC;
        }
        if (stringUri.length() == 0) {
            iIntValue = -1;
        } else {
            Locale locale = Locale.ROOT;
            locale.getClass();
            String lowerCase = stringUri.toLowerCase(locale);
            lowerCase.getClass();
            String strF0 = u17.f0(lowerCase, "-", "_");
            synchronized (z36Var) {
                LinkedHashMap linkedHashMap = z36.b;
                Integer num = (Integer) linkedHashMap.get(strF0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    int identifier = context.getResources().getIdentifier(strF0, "raw", context.getPackageName());
                    linkedHashMap.put(strF0, Integer.valueOf(identifier));
                    iIntValue = identifier;
                }
            }
        }
        if (iIntValue > 0) {
            return new Uri.Builder().scheme("res").path(String.valueOf(iIntValue)).build();
        }
        return null;
    }

    private final Uri computeUri(Context context) {
        String str = this.uri;
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            uri.getClass();
            return uri.getScheme() == null ? computeLocalUri(str, context) : uri;
        } catch (Exception unused) {
            return computeLocalUri(str, context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceMap copy$default(SourceMap sourceMap, String str, int i, int i2, double d, Map map, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sourceMap.uri;
        }
        if ((i3 & 2) != 0) {
            i = sourceMap.width;
        }
        if ((i3 & 4) != 0) {
            i2 = sourceMap.height;
        }
        if ((i3 & 8) != 0) {
            d = sourceMap.scale;
        }
        if ((i3 & 16) != 0) {
            map = sourceMap.headers;
        }
        if ((i3 & 32) != 0) {
            str2 = sourceMap.cacheKey;
        }
        double d2 = d;
        int i4 = i2;
        return sourceMap.copy(str, i, i4, d2, map, str2);
    }

    private final hr2 getCustomHeaders() {
        if (this.headers == null) {
            wo3 wo3Var = hr2.a;
            wo3Var.getClass();
            return wo3Var;
        }
        uo3 uo3Var = new uo3();
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            uo3Var.a(entry.getKey(), entry.getValue());
        }
        uo3Var.a = true;
        return new wo3(uo3Var.b);
    }

    private final boolean isBlurhash() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "blurhash", false);
    }

    private final boolean isContentUrl() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "content", false);
    }

    private final boolean isDataUrl() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "data", false);
    }

    private final boolean isLocalFileUri() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "file", false);
    }

    private final boolean isLocalResourceUri() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "res", false);
    }

    private final boolean isResourceUri() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "android.resource", false);
    }

    private final boolean isThumbhash() {
        String scheme;
        Uri uri = this.parsedUri;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return u17.h0(scheme, "thumbhash", false);
    }

    private final void parseUri(Context context) {
        if (this.parsedUri == null) {
            this.parsedUri = computeUri(context);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getScale() {
        return this.scale;
    }

    public final Map<String, String> component5() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final SourceMap copy(String uri, int width, int height, double scale, Map<String, String> headers, String cacheKey) {
        return new SourceMap(uri, width, height, scale, headers, cacheKey);
    }

    public co2 createGlideModelProvider(Context context) {
        context.getClass();
        String str = this.uri;
        if (str == null || m17.s0(str)) {
            return null;
        }
        parseUri(context);
        if (isContentUrl() || isDataUrl()) {
            return new xl5(this.uri);
        }
        if (isBlurhash()) {
            Uri uri = this.parsedUri;
            uri.getClass();
            return new c30(uri, getWidth(), getHeight());
        }
        if (isThumbhash()) {
            Uri uri2 = this.parsedUri;
            uri2.getClass();
            return new sa7(uri2);
        }
        if (isResourceUri()) {
            Uri uri3 = this.parsedUri;
            uri3.getClass();
            return new cq7(uri3);
        }
        if (!isLocalResourceUri()) {
            if (!isLocalFileUri()) {
                String str2 = this.cacheKey;
                String str3 = this.uri;
                return new gq7(str2 == null ? new go2(str3, getCustomHeaders()) : new ho2(str3, getCustomHeaders(), this.cacheKey, null));
            }
            Uri uri4 = this.parsedUri;
            uri4.getClass();
            String string = uri4.toString();
            string.getClass();
            return new xl5(string);
        }
        Uri uri5 = this.parsedUri;
        uri5.getClass();
        String string2 = uri5.toString();
        string2.getClass();
        Uri uri6 = Uri.parse(u17.f0(string2, "res:/", "android.resource://" + context.getPackageName() + "/"));
        uri6.getClass();
        return new cq7(uri6);
    }

    public c36 createGlideOptions(Context context) {
        PackageInfo packageInfo;
        context.getClass();
        parseUri(context);
        c36 c36Var = new c36();
        if (getWidth() != 0 && getHeight() != 0) {
            qy qyVarJ = c36Var.j((int) (getScale() * ((double) getWidth())), (int) (getScale() * ((double) getHeight())));
            qyVarJ.getClass();
            c36Var = (c36) qyVarJ;
        }
        if (!isResourceUri() && !isLocalResourceUri()) {
            return c36Var;
        }
        ConcurrentHashMap concurrentHashMap = uj.a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = uj.a;
        rk3 vu4Var = (rk3) concurrentHashMap2.get(packageName);
        if (vu4Var == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
                packageInfo = null;
            }
            vu4Var = new vu4(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            rk3 rk3Var = (rk3) concurrentHashMap2.putIfAbsent(packageName, vu4Var);
            if (rk3Var != null) {
                vu4Var = rk3Var;
            }
        }
        qy qyVarA = c36Var.a((c36) new c36().n(vu4Var));
        qyVarA.getClass();
        return (c36) qyVarA;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceMap)) {
            return false;
        }
        SourceMap sourceMap = (SourceMap) other;
        return t73.d(this.uri, sourceMap.uri) && this.width == sourceMap.width && this.height == sourceMap.height && Double.compare(this.scale, sourceMap.scale) == 0 && t73.d(this.headers, sourceMap.headers) && t73.d(this.cacheKey, sourceMap.cacheKey);
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public int getHeight() {
        return this.height;
    }

    public zy4 getIntrospectionData() {
        return ft6.a;
    }

    public double getPixelCount() {
        return getScale() * getScale() * ((double) (getHeight() * getWidth()));
    }

    public double getScale() {
        return this.scale;
    }

    public final String getUri() {
        return this.uri;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (Double.hashCode(this.scale) + d37.d(this.height, d37.d(this.width, (str == null ? 0 : str.hashCode()) * 31, 31), 31)) * 31;
        Map<String, String> map = this.headers;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.cacheKey;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SourceMap(uri=" + this.uri + ", width=" + this.width + ", height=" + this.height + ", scale=" + this.scale + ", headers=" + this.headers + ", cacheKey=" + this.cacheKey + ")";
    }

    public boolean usesPlaceholderContentFit() {
        return (isBlurhash() || isThumbhash()) ? false : true;
    }

    @Field
    public static /* synthetic */ void getCacheKey$annotations() {
    }

    @Field
    public static /* synthetic */ void getHeaders$annotations() {
    }

    @Field
    public static /* synthetic */ void getHeight$annotations() {
    }

    @Field
    public static /* synthetic */ void getScale$annotations() {
    }

    @Field
    public static /* synthetic */ void getUri$annotations() {
    }

    @Field
    public static /* synthetic */ void getWidth$annotations() {
    }

    public SourceMap(String str, int i, int i2, double d, Map<String, String> map, String str2) {
        this.uri = str;
        this.width = i;
        this.height = i2;
        this.scale = d;
        this.headers = map;
        this.cacheKey = str2;
    }

    public SourceMap() {
        this(null, 0, 0, 0.0d, null, null, 63, null);
    }
}
