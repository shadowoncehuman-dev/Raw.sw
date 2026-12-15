package defpackage;

import android.app.Service;
import android.content.Intent;
import expo.modules.webview.DomWebView;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sk1 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public sk1(int i, DomWebView domWebView, String str, dc6 dc6Var) {
        this.y = i;
        this.z = domWebView;
        this.A = str;
        this.B = dc6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.B;
        Object obj2 = this.A;
        int i2 = this.y;
        Object obj3 = this.z;
        switch (i) {
            case 0:
                dc6 dc6Var = (dc6) obj;
                DomWebView domWebView = (DomWebView) obj3;
                String strF0 = u17.f0(u17.f0(u17.f0("\n// browserScripts/NativeEvalWrapper/index.ts\n(function() {\n  const result = \"%%SOURCE%%\";\n  if (result instanceof Promise) {\n    result.then((resolved) => {\n      const resolvedString = JSON.stringify(resolved);\n      const script = 'window.ExpoDomWebView.resolveDeferred(\"%%DEFERRED_ID%%\", ' + resolvedString + \")\";\n      globalThis.expo.modules.ExpoDomWebViewModule.evalJsForWebViewAsync(\"%%WEBVIEW_ID%%\", script);\n    }).catch((error) => {\n      const errorString = JSON.stringify(error);\n      const script = 'window.ExpoDomWebView.rejectDeferred(\"%%DEFERRED_ID%%\", ' + errorString + \")\";\n      globalThis.expo.modules.ExpoDomWebViewModule.evalJsForWebViewAsync(\"%%WEBVIEW_ID%%\", script);\n    });\n    return JSON.stringify({ isPromise: true, value: null });\n  } else {\n    return JSON.stringify({ isPromise: false, value: result });\n  }\n})();\n\n", "\"%%DEFERRED_ID%%\"", String.valueOf(i2)), "\"%%WEBVIEW_ID%%\"", String.valueOf(domWebView.getWebViewId())), "\"%%SOURCE%%\"", (String) obj2);
                try {
                    r04 r04Var = domWebView.getAppContext().b;
                    r04Var.getClass();
                    dc6Var.resumeWith(r04Var.d().evaluateScript(strF0).getString());
                } catch (Exception e) {
                    dc6Var.resumeWith(new z46(e));
                    return;
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((il8) ((gy7) obj3).A).a(i2, (Exception) obj2, (byte[]) obj);
                break;
            default:
                yg8 yg8Var = (yg8) obj2;
                Intent intent = (Intent) obj;
                Service service = (Service) ((ax5) obj3).x;
                fn8 fn8Var = (fn8) service;
                if (fn8Var.a(i2)) {
                    yg8Var.L.c(Integer.valueOf(i2), "Local AppMeasurementService processed last upload request. StartId");
                    yg8 yg8Var2 = ni8.m(service, null, null).C;
                    ni8.g(yg8Var2);
                    yg8Var2.L.b("Completed wakeful intent.");
                    fn8Var.b(intent);
                }
                break;
        }
    }

    public /* synthetic */ sk1(ax5 ax5Var, int i, yg8 yg8Var, Intent intent) {
        this.z = ax5Var;
        this.y = i;
        this.A = yg8Var;
        this.B = intent;
    }

    public /* synthetic */ sk1(gy7 gy7Var, int i, Exception exc, byte[] bArr, Map map) {
        this.z = gy7Var;
        this.y = i;
        this.A = exc;
        this.B = bArr;
    }
}
