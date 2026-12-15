package defpackage;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qi5 extends WebViewClient {
    public boolean a;
    public f21 b;
    public gi5 c;

    public final WritableMap a(WebView webView, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", zi5.a(webView));
        writableMapCreateMap.putString("url", str);
        writableMapCreateMap.putBoolean("loading", (this.a || webView.getProgress() == 100) ? false : true);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        return writableMapCreateMap;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
        ((oi5) webView).a(webView, new km5(zi5.a(webView), a(webView, str), 7, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String str2;
        super.onPageFinished(webView, str);
        if (CookieManager.getInstance().getCookie(str) != null) {
            CookieManager.getInstance().flush();
        }
        if (this.a) {
            return;
        }
        oi5 oi5Var = (oi5) webView;
        if (oi5Var.getSettings().getJavaScriptEnabled() && (str2 = oi5Var.x) != null && !TextUtils.isEmpty(str2)) {
            oi5Var.evaluateJavascript("(function() {\n" + oi5Var.x + ";\n})();", null);
            oi5Var.b();
        }
        t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), a(webView, str), 5, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        super.onPageStarted(webView, str, bitmap);
        this.a = false;
        oi5 oi5Var = (oi5) webView;
        if (!oi5Var.getSettings().getJavaScriptEnabled() || (str2 = oi5Var.y) == null || TextUtils.isEmpty(str2)) {
            return;
        }
        oi5Var.evaluateJavascript("(function() {\n" + oi5Var.y + ";\n})();", null);
        oi5Var.b();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.a = true;
        t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), a(webView, str2), 5, false));
        WritableMap writableMapA = a(webView, str2);
        writableMapA.putDouble("code", i);
        writableMapA.putString("description", str);
        t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), writableMapA, 4, false));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        gi5 gi5Var = this.c;
        if (gi5Var != null) {
            httpAuthHandler.proceed(gi5Var.a, gi5Var.b);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            WritableMap writableMapA = a(webView, webResourceRequest.getUrl().toString());
            writableMapA.putInt("statusCode", webResourceResponse.getStatusCode());
            writableMapA.putString("description", webResourceResponse.getReasonPhrase());
            t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), writableMapA, 3, false));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String str;
        String url = webView.getUrl();
        String url2 = sslError.getUrl();
        sslErrorHandler.cancel();
        int primaryError = sslError.getPrimaryError();
        if (primaryError == 0) {
            str = "The certificate is not yet valid";
        } else if (primaryError == 1) {
            str = "The certificate has expired";
        } else if (primaryError == 2) {
            str = "Hostname mismatch";
        } else if (primaryError == 3) {
            str = "The certificate authority is not trusted";
        } else if (primaryError != 4) {
            str = primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred";
        } else {
            str = "The date of the certificate is invalid";
        }
        String strConcat = "SSL error: ".concat(str);
        if (url.equalsIgnoreCase(url2)) {
            onReceivedError(webView, primaryError, strConcat, url2);
            return;
        }
        Log.w("RNCWebViewClient", "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
        WritableMap writableMapA = a(webView, url2);
        writableMapA.putDouble("code", (double) primaryError);
        writableMapA.putString("description", strConcat);
        t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), writableMapA, 1, false));
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (renderProcessGoneDetail.didCrash()) {
            Log.e("RNCWebViewClient", "The WebView rendering process crashed.");
        } else {
            Log.w("RNCWebViewClient", "The WebView rendering process was killed by the system.");
        }
        if (webView == null) {
            return true;
        }
        WritableMap writableMapA = a(webView, webView.getUrl());
        writableMapA.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
        t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), writableMapA, 10, false));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        double d;
        AtomicReference atomicReference;
        Double dValueOf;
        oi5 oi5Var = (oi5) webView;
        if (oi5Var.getReactApplicationContext().getJavaScriptContextHolder().get() == 0 || oi5Var.D == null) {
            g12.s("RNCWebViewClient", "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
            this.b.y = true;
            t73.o((ReactContext) webView.getContext()).e(new km5(zi5.a(webView), a(webView, str), 11));
            return true;
        }
        xi5 xi5Var = yi5.C;
        synchronized (xi5Var) {
            d = xi5Var.a;
            xi5Var.a = 1.0d + d;
            atomicReference = new AtomicReference(wi5.x);
            xi5Var.b.put(Double.valueOf(d), atomicReference);
            dValueOf = Double.valueOf(d);
        }
        WritableMap writableMapA = a(webView, str);
        writableMapA.putDouble("lockIdentifier", d);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMapA);
        writableNativeMap.putString("messagingModuleName", oi5Var.C);
        oi5Var.D.onShouldStartLoadWithRequest(writableNativeMap);
        try {
            synchronized (atomicReference) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                while (atomicReference.get() == wi5.x) {
                    if (SystemClock.elapsedRealtime() - jElapsedRealtime > 250) {
                        g12.s("RNCWebViewClient", "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                        xi5 xi5Var2 = yi5.C;
                        synchronized (xi5Var2) {
                            xi5Var2.b.remove(dValueOf);
                        }
                        return false;
                    }
                    atomicReference.wait(250L);
                }
                boolean z = atomicReference.get() == wi5.y;
                xi5 xi5Var3 = yi5.C;
                synchronized (xi5Var3) {
                    xi5Var3.b.remove(dValueOf);
                }
                return z;
            }
        } catch (InterruptedException e) {
            g12.h("RNCWebViewClient", "shouldOverrideUrlLoading was interrupted while waiting for result.", e);
            xi5 xi5Var4 = yi5.C;
            synchronized (xi5Var4) {
                xi5Var4.b.remove(dValueOf);
                return false;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
