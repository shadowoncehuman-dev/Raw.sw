package com.facebook.react.modules.network;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.CookieManager;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import defpackage.dr0;
import defpackage.eu0;
import defpackage.q58;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "Networking")
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u0000 \u008d\u00012\u00020\u0001:\u0005\u0016\u001b\u001f\u008e\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017" +
    "\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b'\u0010!J[\u00106\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J]\u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u000202H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020+H\u0016¢\u0006\u0004\bG\u0010>J\u0011\u0010J\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\bH\u0010IJ9\u0010T\u001a\u0004\u0018\u00010\u00042\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010M\u001a\u0004\u0018\u00010\u00042\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0001¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020\u00042\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bU" +
    "\u0010VJe\u0010X\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u0002022\u0006\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\bX\u0010YJ#\u0010\\\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b\\\u0010]J'\u0010`\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u0010W\u001a\u00020\u00042\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bd\u0010cJ\u000f\u0010e\u001a\u00020\u0012H\u0002¢\u0006\u0004\be\u0010\u0014J\u0017\u0010f\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bf\u0010cJ1\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010g\u001a\u00020-2\u0006\u0010h\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\bj\u0010kJ%\u0010o\u001a\u0004\u0018\u00010n2\b\u0010l\u001a\u0004\u0018\u00010-2\b\u0010m\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\bo\u0010pJ\u0019\u0010r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020qH\u0002¢\u0006\u0004\br\u0010sJ\u0019\u0010u\u001a\u00020\u00042\b\u0010t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u0002022\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010{R\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001" +
    "R\u001e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R\u001e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "Lyv4;", "client", "", "", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lyv4;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lyv4;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "", "initialize", "()V", "invalidate", "Lbo4;", "handler", "addUriHandler$ReactAndroid", "(Lbo4;)V", "addUriHandler", "Lzn4;", "addRequestBodyHandler$ReactAndroid", "(Lzn4;)V", "addRequestBodyHandler", "Lao4;", "addResponseHandler$ReactAndroid", "(Lao4;)V", "addResponseHandler", "removeUriHandler$ReactAndroid", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid", "removeResponseHandler", "method", "url", "", "requestIdAsDouble", "Lcom/facebook/react/bridge/ReadableArray;", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "data", "responseType", "", "useIncrementalUpdates",
    "timeoutAsDouble", "withCredentials", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "", "requestId", "timeout", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", "eventName", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "getDefaultUserAgentForTest$ReactAndroid", "()Ljava/lang/String;", "getDefaultUserAgentForTest", "Landroid/content/pm/PackageManager;", "pm", "packageName", "Landroid/content/pm/PackageInfo;", "packageInfo", "Landroid/content/pm/ApplicationInfo;", "appInfo", "createDefaultUserAgentInternal$ReactAndroid", "(Landroid/content/pm/PackageManager;Ljava/lang/String;Landroid/content/pm/PackageInfo;Landroid/content/pm/ApplicationInfo;)Ljava/lang/String;", "createDefaultUserAgentInternal", "extractOrGenerateDevToolsRequestId", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;", NetworkingModule.REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID, "sendRequestInternalReal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZLjava/lang/String;)V", "Lk26;", "requestBody", "wrapRequestBodyWithProgressEmitter", "(Lk26;I)Lk26;", "Lo46;", "responseBody", "readWithProgress", "(ILjava/lang/String;Lo46;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "cancelRequest", "body", "contentType", "Lxh4;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;ILjava/lang/String;)Lxh4;", "headersArray", "requestData", "Lfr2;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)Lfr2;", "Landroid/content/Context;", "createDefaultUserAgent", "(Landroid/content/Context;)Ljava/lang/String;",
    "value", "sanitizeToUserAgentToken", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "isUserAgentTokenChar", "(C)Z", "Lyv4;", "Lze2;", "cookieHandler", "Lze2;", "Ljava/lang/String;", "Leu0;", "cookieJarContainer", "Leu0;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "yn4", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    public static final yn4 Companion = new yn4();
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID = "devToolsRequestId";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static xy0 customClientBuilder;
    private final yv4 client;
    private final ze2 cookieHandler;
    private eu0 cookieJarContainer;
    private final String defaultUserAgent;
    private final List<zn4> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<ao4> responseHandlers;
    private boolean shuttingDown;
    private final List<bo4> uriHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, yv4 yv4Var, List<Object> list) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        yv4Var.getClass();
        this.cookieHandler = new ze2();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            xv4 xv4VarA = yv4Var.a();
            Iterator<Object> it = list.iterator();
            if (it.hasNext()) {
                throw pa3.f(it);
            }
            yv4Var = new yv4(xv4VarA);
        }
        this.client = yv4Var;
        du0 du0Var = yv4Var.G;
        this.cookieJarContainer = du0Var instanceof eu0 ? (eu0) du0Var : null;
        if (str == null) {
            Context applicationContext = reactApplicationContext.getApplicationContext();
            str = createDefaultUserAgent(applicationContext != null ? applicationContext : reactApplicationContext);
        }
        this.defaultUserAgent = str;
    }

    public static final /* synthetic */ xy0 access$getCustomClientBuilder$cp() {
        return null;
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        List<ya0> listUnmodifiableList;
        List<ya0> listUnmodifiableList2;
        yv4 yv4Var = this.client;
        Integer numValueOf = Integer.valueOf(requestId);
        yv4Var.getClass();
        c71 c71Var = yv4Var.x;
        synchronized (c71Var) {
            try {
                ArrayDeque arrayDeque = (ArrayDeque) c71Var.d;
                ArrayList arrayList = new ArrayList(il0.j0(arrayDeque, 10));
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    arrayList.add(((nv5) it.next()).z);
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
                listUnmodifiableList.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ya0 ya0Var : listUnmodifiableList) {
            if (numValueOf.equals(Object.class.cast(((Map) ((qv5) ya0Var).y.C).get(Object.class)))) {
                ((qv5) ya0Var).cancel();
                return;
            }
        }
        synchronized (c71Var) {
            try {
                ArrayDeque arrayDeque2 = (ArrayDeque) c71Var.f;
                ArrayDeque arrayDeque3 = (ArrayDeque) c71Var.e;
                ArrayList arrayList2 = new ArrayList(il0.j0(arrayDeque3, 10));
                Iterator it2 = arrayDeque3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((nv5) it2.next()).z);
                }
                listUnmodifiableList2 = Collections.unmodifiableList(gl0.N0(arrayDeque2, arrayList2));
                listUnmodifiableList2.getClass();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (ya0 ya0Var2 : listUnmodifiableList2) {
            if (numValueOf.equals(Object.class.cast(((Map) ((qv5) ya0Var2).y.C).get(Object.class)))) {
                ((qv5) ya0Var2).cancel();
                return;
            }
        }
    }

    private final xh4 constructMultipartBody(ReadableArray body, String contentType, int requestId, String devToolsRequestId) {
        t94 t94VarM;
        t94 t94VarM2;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        xh4 xh4Var = new xh4();
        Pattern pattern = t94.d;
        contentType.getClass();
        try {
            t94VarM = ej2.m(contentType);
        } catch (IllegalArgumentException unused) {
            t94VarM = null;
        }
        if (t94VarM == null) {
            q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Invalid media type.", null);
            return null;
        }
        xh4Var.c(t94VarM);
        int size = body.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = body.getMap(i);
            if (map == null) {
                q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                return null;
            }
            fr2 fr2VarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (fr2VarExtractHeaders == null) {
                q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strA = fr2VarExtractHeaders.a(CONTENT_TYPE_HEADER_NAME);
            if (strA != null) {
                Pattern pattern2 = t94.d;
                try {
                    t94VarM2 = ej2.m(strA);
                } catch (IllegalArgumentException unused2) {
                    t94VarM2 = null;
                }
                rr5 rr5VarC = fr2VarExtractHeaders.c();
                rr5VarC.S(CONTENT_TYPE_HEADER_NAME);
                fr2VarExtractHeaders = rr5VarC.K();
            } else {
                t94VarM2 = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = "";
                }
                k26.Companion.getClass();
                xh4Var.a(fr2VarExtractHeaders, j26.b(string, t94VarM2));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
            } else {
                if (t94VarM2 == null) {
                    q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                reactApplicationContext.getClass();
                InputStream inputStreamR = q40.r(reactApplicationContext, string2);
                if (inputStreamR == null) {
                    q58.z0(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Could not retrieve file for uri ".concat(string2), null);
                    return null;
                }
                xh4Var.a(fr2VarExtractHeaders, new wv0(t94VarM2, 3, inputStreamR));
            }
        }
        return xh4Var;
    }

    private final String createDefaultUserAgent(Context context) {
        String packageName;
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = null;
        if (packageManager == null || (packageName = context.getPackageName()) == null) {
            return null;
        }
        try {
            packageInfo = packageManager.getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        try {
            applicationInfo = packageManager.getApplicationInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        return createDefaultUserAgentInternal$ReactAndroid(packageManager, packageName, packageInfo, applicationInfo);
    }

    private final fr2 extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        String str;
        if (headersArray == null) {
            return null;
        }
        rr5 rr5Var = new rr5(18);
        int size = headersArray.size();
        for (int i = 0; i < size; i++) {
            ReadableArray array = headersArray.getArray(i);
            if (array == null || array.size() != 2) {
                return null;
            }
            String string = array.getString(0);
            if (string != null) {
                StringBuilder sb = new StringBuilder(string.length());
                int length = string.length();
                boolean z = false;
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = string.charAt(i2);
                    if (t73.g(cCharAt, 32) <= 0 || t73.g(cCharAt, 127) >= 0) {
                        z = true;
                    } else {
                        sb.append(cCharAt);
                    }
                }
                if (z) {
                    string = sb.toString();
                }
            }
            String string2 = array.getString(1);
            if (string == null || string2 == null) {
                return null;
            }
            rr5Var.J(string, string2);
        }
        if (rr5Var.N(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            rr5Var.G(USER_AGENT_HEADER_NAME, str);
        }
        if (requestData == null || !requestData.hasKey(REQUEST_BODY_KEY_STRING)) {
            rr5Var.S(CONTENT_ENCODING_HEADER_NAME);
        }
        return rr5Var.K();
    }

    private final String extractOrGenerateDevToolsRequestId(ReadableMap data) {
        String string = (data != null && data.hasKey(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) && data.getType(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) == ReadableType.String) ? data.getString(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) : null;
        return string == null ? dr0.e() : string;
    }

    private final boolean isUserAgentTokenChar(char c) {
        if ('a' <= c && c < '{') {
            return true;
        }
        if ('A' > c || c >= '[') {
            return ('0' <= c && c < ':') || c == '!' || c == '#' || c == '$' || c == '%' || c == '&' || c == '\'' || c == '*' || c == '+' || c == '-' || c == '.' || c == '^' || c == '_' || c == '`' || c == '|' || c == '~';
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, String devToolsRequestId, o46 responseBody) throws IOException {
        long j;
        Charset charset;
        ba5 ba5Var;
        InputStream inputStreamE;
        byte[] bArr;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        long jQ = -1;
        try {
            try {
                responseBody.getClass();
                jc5 jc5Var = (jc5) responseBody;
                j = jc5Var.B;
                try {
                    jQ = jc5Var.y.q();
                    while (true) {
                        int i = inputStreamE.read(bArr);
                        if (i == -1) {
                            inputStreamE.close();
                            return;
                        }
                        String strZ0 = ba5Var.z0(bArr, i);
                        devToolsRequestId.getClass();
                        InspectorNetworkReporter.reportDataReceived(devToolsRequestId, strZ0);
                        InspectorNetworkReporter.maybeStoreResponseBodyIncremental(devToolsRequestId, strZ0);
                        if (reactApplicationContextIfActiveOrWarn != null) {
                            WritableArray writableArrayCreateArray = Arguments.createArray();
                            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
                            readableArrayBuilder.add(requestId);
                            readableArrayBuilder.add(strZ0);
                            readableArrayBuilder.add((int) j);
                            readableArrayBuilder.add((int) jQ);
                            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("didReceiveNetworkIncrementalData", writableArrayCreateArray);
                        }
                    }
                } catch (ClassCastException unused) {
                }
            } catch (ClassCastException unused2) {
                j = -1;
            }
            bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        } catch (Throwable th) {
            inputStreamE.close();
            throw th;
        }
        if (responseBody.w() == null) {
            charset = StandardCharsets.UTF_8;
        } else {
            t94 t94VarW = responseBody.w();
            if (t94VarW != null) {
                Charset charsetForName = StandardCharsets.UTF_8;
                String strA = t94VarW.a("charset");
                if (strA != null) {
                    try {
                        charsetForName = Charset.forName(strA);
                    } catch (IllegalArgumentException unused3) {
                    }
                }
                charset = charsetForName;
            } else {
                charset = null;
            }
            if (charset == null) {
                jf4.i(responseBody.w(), "Null character set for Content-Type: ");
                return;
            }
        }
        charset.getClass();
        ba5Var = new ba5();
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        charsetDecoderNewDecoder.getClass();
        ba5Var.x = charsetDecoderNewDecoder;
        inputStreamE = responseBody.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    private final String sanitizeToUserAgentToken(String value) {
        if (value == null || value.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char cCharAt = value.charAt(i);
            if (isUserAgentTokenChar(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0310 */
    private final void sendRequestInternalReal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials, String devToolsRequestId) {
        IOException e;
        int i;
        String str;
        ReactApplicationContext reactApplicationContext;
        zn4 next;
        k26 k26VarQ;
        t94 t94VarM;
        t94 t94VarM2;
        t94 t94VarM3;
        Charset charset;
        t94 t94VarM4;
        String string;
        String str2;
        int i2;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(url);
            for (bo4 bo4Var : this.uriHandlers) {
                try {
                    uri.getClass();
                    try {
                        ((i20) bo4Var).getClass();
                        responseType.getClass();
                        String scheme = uri.getScheme();
                        if ((t73.d(scheme, "http") || t73.d(scheme, "https") || !responseType.equals("blob")) ? false : true) {
                            Pair pairA = ((i20) bo4Var).a(uri);
                            WritableMap writableMap = (WritableMap) pairA.x;
                            byte[] bArr = (byte[]) pairA.y;
                            byte[] bytes = writableMap.toString().getBytes(qf0.a);
                            bytes.getClass();
                            long length = bytes.length;
                            i = requestId;
                            ReactApplicationContext reactApplicationContext2 = reactApplicationContextIfActiveOrWarn;
                            try {
                                q58.B0(reactApplicationContext2, i, devToolsRequestId, url, 200, er1.x, length);
                                reactApplicationContext = reactApplicationContext2;
                                i2 = i;
                                str2 = devToolsRequestId;
                                try {
                                    q58.u0(reactApplicationContext, i2, str2, writableMap, bArr);
                                    q58.A0(reactApplicationContext, i2, str2, length);
                                    return;
                                } catch (IOException e2) {
                                    e = e2;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                reactApplicationContext = reactApplicationContext2;
                                str2 = devToolsRequestId;
                            }
                        } else {
                            reactApplicationContextIfActiveOrWarn = reactApplicationContextIfActiveOrWarn;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        str2 = devToolsRequestId;
                        reactApplicationContext = reactApplicationContextIfActiveOrWarn;
                        i2 = requestId;
                    }
                } catch (IOException e5) {
                    e = e5;
                }
                str2 = devToolsRequestId;
                reactApplicationContext = reactApplicationContextIfActiveOrWarn;
                i2 = requestId;
                i = i2;
                str = str2;
                q58.z0(reactApplicationContext, i, str, e.getMessage(), e);
                return;
            }
            ReactApplicationContext reactApplicationContext3 = reactApplicationContextIfActiveOrWarn;
            try {
                nc1 nc1Var = new nc1(5);
                nc1Var.r(url == null ? "" : url);
                if (requestId != 0) {
                    nc1Var.q(Object.class, Integer.valueOf(requestId));
                }
                xv4 xv4VarA = this.client.a();
                Companion.getClass();
                access$getCustomClientBuilder$cp();
                if (!withCredentials) {
                    xv4VarA.j = du0.e;
                }
                if (useIncrementalUpdates) {
                    xv4VarA.d.add(new co4(responseType, reactApplicationContext3, requestId));
                }
                if (timeout != this.client.U) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    timeUnit.getClass();
                    xv4VarA.x = rq7.b(timeout, timeUnit);
                }
                yv4 yv4Var = new yv4(xv4VarA);
                fr2 fr2VarExtractHeaders = extractHeaders(headers, data);
                if (fr2VarExtractHeaders == null) {
                    q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Unrecognized headers format", null);
                    return;
                }
                String strA = fr2VarExtractHeaders.a(CONTENT_TYPE_HEADER_NAME);
                String strA2 = fr2VarExtractHeaders.a(CONTENT_ENCODING_HEADER_NAME);
                nc1Var.A = fr2VarExtractHeaders.c();
                if (data == null) {
                    next = null;
                    break;
                }
                Iterator<zn4> it = this.requestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        ((g20) next).getClass();
                    }
                } while (!data.hasKey("blob"));
                if (data != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = method.toLowerCase(locale);
                    lowerCase.getClass();
                    if (lowerCase.equals("get")) {
                        k26VarQ = q40.q(method);
                    } else {
                        String lowerCase2 = method.toLowerCase(locale);
                        lowerCase2.getClass();
                        if (lowerCase2.equals("head")) {
                            k26VarQ = q40.q(method);
                        } else if (next != null) {
                            g20 g20Var = (g20) next;
                            if (data.hasKey("type") && (string = data.getString("type")) != null && string.length() != 0) {
                                strA = data.getString("type");
                            }
                            if (strA == null) {
                                strA = "application/octet-stream";
                            }
                            ReadableMap map = data.getMap("blob");
                            if (map == null) {
                                a66.m("Required value was null.");
                                return;
                            }
                            byte[] bArrResolve = g20Var.a.resolve(map.getString("blobId"), map.getInt("offset"), map.getInt("size"));
                            if (bArrResolve == null) {
                                a66.m("Required value was null.");
                                return;
                            }
                            j26 j26Var = k26.Companion;
                            Pattern pattern = t94.d;
                            try {
                                t94VarM4 = ej2.m(strA);
                            } catch (IllegalArgumentException unused) {
                                t94VarM4 = null;
                            }
                            k26VarQ = j26.c(j26Var, t94VarM4, bArrResolve, 0, 12);
                        } else if (data.hasKey(REQUEST_BODY_KEY_STRING)) {
                            if (strA == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string2 = data.getString(REQUEST_BODY_KEY_STRING);
                            Pattern pattern2 = t94.d;
                            try {
                                t94VarM3 = ej2.m(strA);
                            } catch (IllegalArgumentException unused2) {
                                t94VarM3 = null;
                            }
                            if ("gzip".equalsIgnoreCase(strA2)) {
                                if (t94VarM3 == null || string2 == null) {
                                    k26VarQ = null;
                                } else {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                        byte[] bytes2 = string2.getBytes(qf0.a);
                                        bytes2.getClass();
                                        gZIPOutputStream.write(bytes2);
                                        gZIPOutputStream.close();
                                        j26 j26Var2 = k26.Companion;
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArray.getClass();
                                        k26VarQ = j26.c(j26Var2, t94VarM3, byteArray, 0, 12);
                                    } catch (IOException unused3) {
                                        k26VarQ = null;
                                    }
                                }
                                if (k26VarQ == null) {
                                    q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Failed to gzip request body", null);
                                    return;
                                }
                            } else {
                                if (t94VarM3 == null) {
                                    charset = StandardCharsets.UTF_8;
                                } else {
                                    Charset charsetForName = StandardCharsets.UTF_8;
                                    String strA3 = t94VarM3.a("charset");
                                    if (strA3 != null) {
                                        try {
                                            charsetForName = Charset.forName(strA3);
                                        } catch (IllegalArgumentException unused4) {
                                        }
                                    }
                                    if (charsetForName == null) {
                                        a66.m("Required value was null.");
                                        return;
                                    }
                                    charset = charsetForName;
                                }
                                if (string2 == null) {
                                    q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Received request but body was empty", null);
                                    return;
                                }
                                j26 j26Var3 = k26.Companion;
                                charset.getClass();
                                byte[] bytes3 = string2.getBytes(charset);
                                bytes3.getClass();
                                k26VarQ = j26.c(j26Var3, t94VarM3, bytes3, 0, 12);
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_BASE64)) {
                            if (strA == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string3 = data.getString(REQUEST_BODY_KEY_BASE64);
                            if (string3 == null) {
                                a66.m("Required value was null.");
                                return;
                            }
                            Pattern pattern3 = t94.d;
                            try {
                                t94VarM2 = ej2.m(strA);
                            } catch (IllegalArgumentException unused5) {
                                t94VarM2 = null;
                            }
                            if (t94VarM2 == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Invalid content type specified: ".concat(strA), null);
                                return;
                            }
                            x80 x80Var = x80.A;
                            x80 x80VarG = pr2.g(string3);
                            if (x80VarG == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Request body base64 string was invalid", null);
                                return;
                            } else {
                                k26.Companion.getClass();
                                k26VarQ = new wv0(t94VarM2, 2, x80VarG);
                            }
                        } else if (data.hasKey(REQUEST_BODY_KEY_URI)) {
                            if (strA == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                return;
                            }
                            String string4 = data.getString(REQUEST_BODY_KEY_URI);
                            if (string4 == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Request body URI field was set but null", null);
                                return;
                            }
                            ReactApplicationContext reactApplicationContext4 = getReactApplicationContext();
                            reactApplicationContext4.getClass();
                            InputStream inputStreamR = q40.r(reactApplicationContext4, string4);
                            if (inputStreamR == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Could not retrieve file for uri ".concat(string4), null);
                                return;
                            }
                            Pattern pattern4 = t94.d;
                            try {
                                t94VarM = ej2.m(strA);
                            } catch (IllegalArgumentException unused6) {
                                t94VarM = null;
                            }
                            k26VarQ = new wv0(t94VarM, 3, inputStreamR);
                        } else if (data.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                            if (strA == null) {
                                strA = "multipart/form-data";
                            }
                            ReadableArray array = data.getArray(REQUEST_BODY_KEY_FORMDATA);
                            if (array == null) {
                                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, "Received request but form data was empty", null);
                                return;
                            }
                            xh4 xh4VarConstructMultipartBody = constructMultipartBody(array, strA, requestId, devToolsRequestId);
                            if (xh4VarConstructMultipartBody == null) {
                                return;
                            } else {
                                k26VarQ = xh4VarConstructMultipartBody.b();
                            }
                        } else {
                            k26VarQ = q40.q(method);
                        }
                    }
                } else {
                    k26VarQ = q40.q(method);
                }
                nc1Var.m(method, wrapRequestBodyWithProgressEmitter(k26VarQ, requestId));
                addRequest(requestId);
                sa6 sa6VarC = nc1Var.c();
                String str3 = ((jv2) sa6VarC.y).i;
                String str4 = (String) sa6VarC.z;
                LinkedHashMap linkedHashMapS0 = q58.s0((fr2) sa6VarC.A);
                k26 k26Var = (k26) sa6VarC.B;
                long jContentLength = k26Var != null ? k26Var.contentLength() : 0L;
                devToolsRequestId.getClass();
                str4.getClass();
                InspectorNetworkReporter.reportRequestStart(devToolsRequestId, str3, str4, linkedHashMapS0, "", jContentLength);
                InspectorNetworkReporter.reportConnectionTiming(devToolsRequestId, linkedHashMapS0);
                new qv5(yv4Var, sa6VarC, false).d(new bn(this, requestId, reactApplicationContext3, devToolsRequestId, responseType, useIncrementalUpdates));
            } catch (Exception e6) {
                q58.z0(reactApplicationContext3, requestId, devToolsRequestId, e6.getMessage(), e6);
            }
        } catch (IOException e7) {
            e = e7;
            i = requestId;
            str = devToolsRequestId;
            reactApplicationContext = reactApplicationContextIfActiveOrWarn;
        }
    }

    public static final void setCustomClientBuilder(xy0 xy0Var) {
        Companion.getClass();
        access$setCustomClientBuilder$cp(xy0Var);
    }

    private final k26 wrapRequestBodyWithProgressEmitter(k26 requestBody, int requestId) {
        if (requestBody == null) {
            return null;
        }
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        ud0 ud0Var = new ud0();
        ud0Var.z = reactApplicationContextIfActiveOrWarn;
        ud0Var.x = requestId;
        ud0Var.y = System.nanoTime();
        return new ic5(requestBody, ud0Var);
    }

    public void abortRequest(double requestIdAsDouble) {
        int i = (int) requestIdAsDouble;
        cancelRequest(i);
        removeRequest(i);
    }

    public final void addRequestBodyHandler$ReactAndroid(zn4 handler) {
        handler.getClass();
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid(ao4 handler) {
        handler.getClass();
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid(bo4 handler) {
        handler.getClass();
        this.uriHandlers.add(handler);
    }

    @ReactMethod
    public void clearCookies(Callback callback) {
        callback.getClass();
        ze2 ze2Var = this.cookieHandler;
        ze2Var.getClass();
        CookieManager cookieManagerA = ze2Var.a();
        if (cookieManagerA != null) {
            cookieManagerA.removeAllCookies(new ye2(callback));
        }
    }

    public final String createDefaultUserAgentInternal$ReactAndroid(PackageManager pm, String packageName, PackageInfo packageInfo, ApplicationInfo appInfo) {
        String str;
        String strSanitizeToUserAgentToken;
        CharSequence applicationLabel;
        String str2 = null;
        if (pm == null || packageName == null) {
            return null;
        }
        String strSanitizeToUserAgentToken2 = sanitizeToUserAgentToken((appInfo == null || (applicationLabel = pm.getApplicationLabel(appInfo)) == null) ? null : applicationLabel.toString());
        if (strSanitizeToUserAgentToken2.length() == 0) {
            strSanitizeToUserAgentToken2 = sanitizeToUserAgentToken(packageName);
        }
        if (strSanitizeToUserAgentToken2.length() == 0) {
            return null;
        }
        if (packageInfo != null && (str = packageInfo.versionName) != null && (strSanitizeToUserAgentToken = sanitizeToUserAgentToken(str)) != null && strSanitizeToUserAgentToken.length() > 0) {
            str2 = strSanitizeToUserAgentToken;
        }
        return str2 != null ? bv0.i(strSanitizeToUserAgentToken2, "/", str2) : strSanitizeToUserAgentToken2;
    }

    /* JADX INFO: renamed from: getDefaultUserAgentForTest$ReactAndroid, reason: from getter */
    public final String getDefaultUserAgent() {
        return this.defaultUserAgent;
    }

    public void initialize() {
        eu0 eu0Var = this.cookieJarContainer;
        if (eu0Var != null) {
            ((qn5) eu0Var).x = new jm4(this.cookieHandler);
        }
    }

    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.getClass();
        eu0 eu0Var = this.cookieJarContainer;
        if (eu0Var != null) {
            ((qn5) eu0Var).x = null;
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    public final void removeRequestBodyHandler$ReactAndroid(zn4 handler) {
        handler.getClass();
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid(ao4 handler) {
        handler.getClass();
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid(bo4 handler) {
        handler.getClass();
        this.uriHandlers.remove(handler);
    }

    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        method.getClass();
        url.getClass();
        responseType.getClass();
        int i = (int) requestIdAsDouble;
        int i2 = (int) timeoutAsDouble;
        String strExtractOrGenerateDevToolsRequestId = extractOrGenerateDevToolsRequestId(data);
        try {
            sendRequestInternalReal(method, url, i, headers, data, responseType, useIncrementalUpdates, i2, withCredentials, strExtractOrGenerateDevToolsRequestId);
        } catch (Throwable th) {
            g12.h("Networking", "Failed to send url request: ".concat(url), th);
            q58.z0(getReactApplicationContextIfActiveOrWarn(), i, strExtractOrGenerateDevToolsRequestId, th.getMessage(), th);
        }
    }

    public final void sendRequestInternal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials) {
        method.getClass();
        responseType.getClass();
        sendRequestInternalReal(method, url, requestId, headers, data, responseType, useIncrementalUpdates, timeout, withCredentials, extractOrGenerateDevToolsRequestId(data));
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(xy0 xy0Var) {
    }

    public void addListener(String eventName) {
    }

    public void removeListeners(double count) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, yv4 yv4Var) {
        this(reactApplicationContext, str, yv4Var, null);
        reactApplicationContext.getClass();
        yv4Var.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        applicationContext.getClass();
        this(reactApplicationContext, null, zv4.b(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, List<Object> list) {
        reactApplicationContext.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        applicationContext.getClass();
        this(reactApplicationContext, null, zv4.b(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str) {
        reactApplicationContext.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        applicationContext.getClass();
        this(reactApplicationContext, str, zv4.b(applicationContext), null);
    }
}
