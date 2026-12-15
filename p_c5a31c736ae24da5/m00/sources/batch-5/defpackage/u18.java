package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.network.InspectorNetworkReporter;
import com.facebook.react.modules.websocket.WebSocketModule;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u18 extends t73 {
    public final /* synthetic */ WebSocketModule d;
    public final /* synthetic */ int e;

    public u18(WebSocketModule webSocketModule, int i) {
        this.d = webSocketModule;
        this.e = i;
    }

    public final void A(bw5 bw5Var, Exception exc) {
        String str;
        WebSocketModule webSocketModule = this.d;
        boolean zAccess$isInspectorNetworkReportingEnabled = WebSocketModule.access$isInspectorNetworkReportingEnabled(webSocketModule);
        int i = this.e;
        if (zAccess$isInspectorNetworkReportingEnabled && (str = (String) WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketClosed(str);
        }
        WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).remove(Integer.valueOf(i));
        WebSocketModule.access$notifyWebSocketFailed(webSocketModule, i, exc.getMessage());
    }

    public final void B(bw5 bw5Var, x80 x80Var) {
        String str;
        bw5Var.getClass();
        WebSocketModule webSocketModule = this.d;
        boolean zAccess$isInspectorNetworkReportingEnabled = WebSocketModule.access$isInspectorNetworkReportingEnabled(webSocketModule);
        int i = this.e;
        if (zAccess$isInspectorNetworkReportingEnabled && (str = (String) WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketMessageReceived(str, x80Var);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString("type", "binary");
        t18 t18Var = (t18) WebSocketModule.access$getContentHandlers$p(webSocketModule).get(Integer.valueOf(i));
        if (t18Var != null) {
            byte[] bArrJ = x80Var.j();
            BlobModule blobModule = ((j20) t18Var).a;
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap2);
            readableMapBuilder.put("blobId", blobModule.store(bArrJ));
            readableMapBuilder.put("offset", 0);
            readableMapBuilder.put("size", bArrJ.length);
            writableMapCreateMap.putMap("data", writableMapCreateMap2);
            writableMapCreateMap.putString("type", "blob");
        } else {
            writableMapCreateMap.putString("data", x80Var.a());
        }
        WebSocketModule.access$sendEvent(webSocketModule, "websocketMessage", writableMapCreateMap);
    }

    public final void C(bw5 bw5Var, String str) {
        String str2;
        bw5Var.getClass();
        WebSocketModule webSocketModule = this.d;
        boolean zAccess$isInspectorNetworkReportingEnabled = WebSocketModule.access$isInspectorNetworkReportingEnabled(webSocketModule);
        int i = this.e;
        if (zAccess$isInspectorNetworkReportingEnabled && (str2 = (String) WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketMessageReceived(str2, str);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i);
        writableMapCreateMap.putString("type", "text");
        if (((t18) WebSocketModule.access$getContentHandlers$p(webSocketModule).get(Integer.valueOf(i))) != null) {
            writableMapCreateMap.putString("data", str);
        } else {
            writableMapCreateMap.putString("data", str);
        }
        WebSocketModule.access$sendEvent(webSocketModule, "websocketMessage", writableMapCreateMap);
    }

    public final void D(bw5 bw5Var, m46 m46Var) {
        String str;
        fr2 fr2Var = m46Var.C;
        WebSocketModule webSocketModule = this.d;
        Map mapAccess$getWebSocketConnections$p = WebSocketModule.access$getWebSocketConnections$p(webSocketModule);
        int i = this.e;
        mapAccess$getWebSocketConnections$p.put(Integer.valueOf(i), bw5Var);
        if (WebSocketModule.access$isInspectorNetworkReportingEnabled(webSocketModule) && (str = (String) WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).get(Integer.valueOf(i))) != null) {
            InspectorNetworkReporter.reportWebSocketHandshakeResponseReceived(str, m46Var.A, q58.s0(fr2Var));
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", i);
        String strA = fr2Var.a("Sec-WebSocket-Protocol");
        if (strA == null) {
            strA = "";
        }
        readableMapBuilder.put("protocol", strA);
        WebSocketModule.access$sendEvent(webSocketModule, "websocketOpen", writableMapCreateMap);
    }

    public final void y(bw5 bw5Var, int i, String str) {
        String str2;
        bw5Var.getClass();
        WebSocketModule webSocketModule = this.d;
        boolean zAccess$isInspectorNetworkReportingEnabled = WebSocketModule.access$isInspectorNetworkReportingEnabled(webSocketModule);
        int i2 = this.e;
        if (zAccess$isInspectorNetworkReportingEnabled && (str2 = (String) WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).get(Integer.valueOf(i2))) != null) {
            InspectorNetworkReporter.reportWebSocketClosed(str2);
        }
        WebSocketModule.access$getInspectorRequestIds$p(webSocketModule).remove(Integer.valueOf(i2));
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("id", i2);
        readableMapBuilder.put("code", i);
        readableMapBuilder.put("reason", str);
        WebSocketModule.access$sendEvent(webSocketModule, "websocketClosed", writableMapCreateMap);
    }

    public final void z(bw5 bw5Var, int i, String str) {
        bw5Var.getClass();
        bw5Var.b(i, str);
    }
}
