package com.facebook.react.modules.websocket;

import com.facebook.fbreact.specs.NativeWebSocketModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.dr0;
import defpackage.q58;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = WebSocketModule.NAME)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002\u001eEB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J3\u0010(\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J)\u0010,\u001a\u00020\r2\u0006\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b1\u0010/J\u001d\u00101\u001a\u00020\r2\u0006\u00103\u001a\u0002022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b1\u00104J\u0017\u00105\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u00020&H\u0016¢\u0006\u0004\b:\u00106R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010>¨\u0006F"},
    d2 = {"Lcom/facebook/react/modules/websocket/WebSocketModule;", "Lcom/facebook/fbreact/specs/NativeWebSocketModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "isInspectorNetworkReportingEnabled", "()Z", "", "id", "Lkotlin/Function1;", "", "", "block", "reportToInspector", "(ILkotlin/jvm/functions/Function1;)V", "eventName", "Lcom/facebook/react/bridge/ReadableMap;", "params", "sendEvent", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "message", "notifyWebSocketFailed", "(ILjava/lang/String;)V", "uri", "getCookie", "(Ljava/lang/String;)Ljava/lang/String;", "invalidate", "()V", "Lt18;", "contentHandler", "setContentHandler", "(ILt18;)V", "url", "Lcom/facebook/react/bridge/ReadableArray;", "protocols", "options", "", "socketID", "connect", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;D)V", RazorpayModuleImpl.MAP_KEY_ERROR_CODE, "reason", "close", "(DLjava/lang/String;D)V", "send", "(Ljava/lang/String;D)V", "base64String", "sendBinary", "Lx80;", "byteString", "(Lx80;I)V", "ping", "(D)V", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "", "Lbw5;", "webSocketConnections", "Ljava/util/Map;", "contentHandlers", "Lze2;", "cookieHandler", "Lze2;", "inspectorRequestIds", "Companion", "s18", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebSocketModule extends NativeWebSocketModuleSpec {
    public static final s18 Companion = new s18();
    public static final String NAME = "WebSocketModule";
    private static xy0 customClientBuilder;
    private final Map<Integer, t18> contentHandlers;
    private final ze2 cookieHandler;
    private final Map<Integer, String> inspectorRequestIds;
    private final Map<Integer, bw5> webSocketConnections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.webSocketConnections = new ConcurrentHashMap();
        this.contentHandlers = new ConcurrentHashMap();
        this.cookieHandler = new ze2();
        this.inspectorRequestIds = new ConcurrentHashMap();
    }

    public static final /* synthetic */ xy0 access$getCustomClientBuilder$cp() {
        return null;
    }

    private final String getCookie(String uri) {
        try {
            List<String> list = this.cookieHandler.get(new URI(s18.a(Companion, uri)), new HashMap()).get("Cookie");
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            return null;
        } catch (IOException unused) {
            p70.s(dr0.i("Unable to get cookie from ", uri));
            return null;
        } catch (URISyntaxException unused2) {
            p70.s(dr0.i("Unable to get cookie from ", uri));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInspectorNetworkReportingEnabled() {
        return ak4.c.fuseboxWebSocketEventsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyWebSocketFailed(int id, String message) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", id);
        readableMapBuilder.put("message", message);
        sendEvent("websocketFailed", writableMapCreateMap);
    }

    private final void reportToInspector(int id, Function1 block) {
        String str;
        if (!isInspectorNetworkReportingEnabled() || (str = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) == null) {
            return;
        }
        block.invoke(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(String eventName, ReadableMap params) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        if (reactApplicationContext.hasActiveReactInstance()) {
            reactApplicationContext.emitDeviceEvent(eventName, params);
        }
    }

    public static final void setCustomClientBuilder(xy0 xy0Var) {
        Companion.getClass();
        access$setCustomClientBuilder$cp(xy0Var);
    }

    public void addListener(String eventName) {
        eventName.getClass();
    }

    public void close(double code, String reason, double socketID) {
        int i = (int) socketID;
        bw5 bw5Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (bw5Var == null) {
            return;
        }
        try {
            bw5Var.b((int) code, reason);
            this.webSocketConnections.remove(Integer.valueOf(i));
            this.contentHandlers.remove(Integer.valueOf(i));
        } catch (Exception e) {
            g12.h("ReactNative", "Could not close WebSocket connection for id " + i, e);
        }
    }

    public void connect(String url, ReadableArray protocols, ReadableMap options, double socketID) {
        boolean z;
        url.getClass();
        int i = (int) socketID;
        yv4 yv4VarA = zv4.b;
        if (yv4VarA == null) {
            yv4VarA = zv4.a();
            zv4.b = yv4VarA;
        }
        xv4 xv4VarA = yv4VarA.a();
        xv4VarA.j = du0.e;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        xv4VarA.a(10L, timeUnit);
        xv4VarA.A = rq7.b(10L, timeUnit);
        xv4VarA.b(0L, TimeUnit.MINUTES);
        Companion.getClass();
        access$getCustomClientBuilder$cp();
        yv4 yv4Var = new yv4(xv4VarA);
        nc1 nc1Var = new nc1(5);
        nc1Var.q(Object.class, Integer.valueOf(i));
        nc1Var.r(url);
        String cookie = getCookie(url);
        if (cookie != null) {
            nc1Var.a("Cookie", cookie);
        }
        if (options != null && options.hasKey("headers") && options.getType("headers") == ReadableType.Map) {
            ReadableMap map = options.getMap("headers");
            if (map == null) {
                a66.m("Required value was null.");
                return;
            }
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            z = false;
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (ReadableType.String == map.getType(strNextKey)) {
                    if (u17.b0(strNextKey, "origin", true)) {
                        z = true;
                    }
                    String string = map.getString(strNextKey);
                    if (string == null) {
                        of7.g(dr0.j("value for name ", strNextKey, " == null"));
                        return;
                    }
                    nc1Var.a(strNextKey, string);
                } else {
                    g12.s("ReactNative", "Ignoring: requested " + strNextKey + ", value not a string");
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            nc1Var.a("origin", s18.a(Companion, url));
        }
        String strE = null;
        if (protocols != null && protocols.size() > 0) {
            StringBuilder sb = new StringBuilder("");
            int size = protocols.size();
            for (int i2 = 0; i2 < size; i2++) {
                String string2 = protocols.getString(i2);
                String string3 = string2 != null ? m17.O0(string2).toString() : null;
                if (string3 != null && string3.length() != 0 && !m17.j0(string3, ",", false)) {
                    sb.append(string3);
                    sb.append(",");
                }
            }
            if (sb.length() > 0) {
                sb.replace(sb.length() - 1, sb.length(), "");
                nc1Var.a("Sec-WebSocket-Protocol", sb.toString());
            }
        }
        sa6 sa6VarC = nc1Var.c();
        if (isInspectorNetworkReportingEnabled()) {
            if (options != null && options.hasKey("unstable_devToolsRequestId") && options.getType("unstable_devToolsRequestId") == ReadableType.String) {
                strE = options.getString("unstable_devToolsRequestId");
            }
            if (strE == null) {
                strE = dr0.e();
            }
            this.inspectorRequestIds.put(Integer.valueOf(i), strE);
            InspectorNetworkReporter.reportWebSocketCreated(strE, url);
            InspectorNetworkReporter.reportWebSocketWillSendHandshakeRequest(strE, q58.s0((fr2) sa6VarC.A));
        }
        yv4Var.b(sa6VarC, new u18(this, i));
    }

    public void invalidate() {
        Iterator<bw5> it = this.webSocketConnections.values().iterator();
        while (it.hasNext()) {
            it.next().b(1001, null);
        }
        this.webSocketConnections.clear();
        this.contentHandlers.clear();
        this.inspectorRequestIds.clear();
    }

    public void ping(double socketID) {
        int i = (int) socketID;
        bw5 bw5Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (bw5Var != null) {
            try {
                x80 x80Var = x80.A;
                x80Var.getClass();
                bw5Var.g(x80Var, 2);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("id", i);
        readableMapBuilder2.put(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.webSocketConnections.remove(Integer.valueOf(i));
        this.contentHandlers.remove(Integer.valueOf(i));
        this.inspectorRequestIds.remove(Integer.valueOf(i));
    }

    public void send(String message, double socketID) {
        String str;
        message.getClass();
        int i = (int) socketID;
        bw5 bw5Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (bw5Var != null) {
            try {
                if (isInspectorNetworkReportingEnabled() && (str = (String) this.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(str, message);
                }
                bw5Var.h(message);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("id", i);
        readableMapBuilder2.put(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.webSocketConnections.remove(Integer.valueOf(i));
        this.contentHandlers.remove(Integer.valueOf(i));
        this.inspectorRequestIds.remove(Integer.valueOf(i));
    }

    public void sendBinary(String base64String, double socketID) {
        String str;
        base64String.getClass();
        int i = (int) socketID;
        bw5 bw5Var = this.webSocketConnections.get(Integer.valueOf(i));
        if (bw5Var != null) {
            try {
                x80 x80Var = x80.A;
                x80 x80VarG = pr2.g(base64String);
                if (x80VarG == null) {
                    throw new IllegalStateException("bytes == null");
                }
                if (isInspectorNetworkReportingEnabled() && (str = (String) this.inspectorRequestIds.get(Integer.valueOf(i))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(str, x80VarG);
                }
                bw5Var.g(x80VarG, 2);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(i, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("id", i);
        readableMapBuilder2.put(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.webSocketConnections.remove(Integer.valueOf(i));
        this.contentHandlers.remove(Integer.valueOf(i));
        this.inspectorRequestIds.remove(Integer.valueOf(i));
    }

    public final void setContentHandler(int id, t18 contentHandler) {
        Map<Integer, t18> map = this.contentHandlers;
        if (contentHandler != null) {
            map.put(Integer.valueOf(id), contentHandler);
        } else {
            map.remove(Integer.valueOf(id));
        }
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(xy0 xy0Var) {
    }

    public void removeListeners(double count) {
    }

    public final void sendBinary(x80 byteString, int id) {
        String str;
        byteString.getClass();
        bw5 bw5Var = this.webSocketConnections.get(Integer.valueOf(id));
        if (bw5Var != null) {
            try {
                if (isInspectorNetworkReportingEnabled() && (str = (String) this.inspectorRequestIds.get(Integer.valueOf(id))) != null) {
                    InspectorNetworkReporter.reportWebSocketMessageSent(str, byteString);
                }
                bw5Var.g(byteString, 2);
                return;
            } catch (Exception e) {
                notifyWebSocketFailed(id, e.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", id);
        readableMapBuilder.put("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
        readableMapBuilder2.put("id", id);
        readableMapBuilder2.put(RazorpayModuleImpl.MAP_KEY_ERROR_CODE, 0);
        readableMapBuilder2.put("reason", "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.webSocketConnections.remove(Integer.valueOf(id));
        this.contentHandlers.remove(Integer.valueOf(id));
        this.inspectorRequestIds.remove(Integer.valueOf(id));
    }
}
