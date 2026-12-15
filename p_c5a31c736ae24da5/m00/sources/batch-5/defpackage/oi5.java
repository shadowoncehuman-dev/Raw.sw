package defpackage;

import android.view.ActionMode;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.reactnativecommunity.webview.RNCWebViewMessagingModule;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oi5 extends WebView implements LifecycleEventListener {
    public z98 A;
    public boolean B;
    public String C;
    public RNCWebViewMessagingModule D;
    public qi5 E;
    public boolean F;
    public hx4 G;
    public boolean H;
    public boolean I;
    public f21 J;
    public List K;
    public WebChromeClient L;
    public String M;
    public String x;
    public String y;
    public ni5 z;

    public final void a(WebView webView, ku1 ku1Var) {
        z97 themedReactContext = getThemedReactContext();
        zi5.a(webView);
        t73.o(themedReactContext).e(ku1Var);
    }

    public final void b() {
        if (getSettings().getJavaScriptEnabled()) {
            StringBuilder sb = new StringBuilder("(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return ");
            sb.append(this.M == null ? null : bv0.j(new StringBuilder("`"), this.M, "`"));
            sb.append("; };\n})();");
            evaluateJavascript(sb.toString(), null);
        }
    }

    public final void c(String str, String str2) {
        RNCWebViewMessagingModule rNCWebViewMessagingModule = this.D;
        getThemedReactContext();
        if (this.E != null) {
            post(new rd0(this, this, str2, str, 1));
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("data", str);
        if (rNCWebViewMessagingModule == null) {
            a(this, new km5(zi5.a(this), writableMapCreateMap, 8, false));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMapCreateMap);
        writableNativeMap.putString("messagingModuleName", this.C);
        rNCWebViewMessagingModule.onMessage(writableNativeMap);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        WebChromeClient webChromeClient = this.L;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
        super.destroy();
    }

    public boolean getMessagingEnabled() {
        return this.B;
    }

    public qi5 getRNCWebViewClient() {
        return this.E;
    }

    public ReactApplicationContext getReactApplicationContext() {
        return getThemedReactContext().a;
    }

    public z97 getThemedReactContext() {
        return (z97) getContext();
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.L;
    }

    public final void onHostDestroy() {
        setWebViewClient(null);
        destroy();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.H) {
            if (this.G == null) {
                this.G = new hx4();
            }
            if (this.G.a(i, i2)) {
                hx4 hx4Var = this.G;
                float f = hx4Var.c;
                float f2 = hx4Var.d;
                int iComputeHorizontalScrollRange = computeHorizontalScrollRange();
                int iComputeVerticalScrollRange = computeVerticalScrollRange();
                int width = getWidth();
                int height = getHeight();
                d95 d95Var = dg6.k;
                a(this, vl8.F(-1, zi5.a(this), eg6.A, i, i2, f, f2, iComputeHorizontalScrollRange, iComputeVerticalScrollRange, width, height));
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.F) {
            a(this, new ft0(zi5.a(this), i, i2));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBasicAuthCredential(gi5 gi5Var) {
        this.E.c = gi5Var;
    }

    public void setHasScrollEvent(boolean z) {
        this.H = z;
    }

    public void setInjectedJavaScriptObject(String str) {
        this.M = str;
        b();
    }

    public void setMenuCustomItems(List<Map<String, String>> list) {
        this.K = list;
    }

    public void setMessagingEnabled(boolean z) {
        f28 f28Var;
        if (this.B == z) {
            return;
        }
        this.B = z;
        if (z) {
            if (j93.z("WEB_MESSAGE_LISTENER")) {
                if (this.A == null) {
                    this.A = new z98(27, this);
                    HashSet hashSet = new HashSet(1);
                    Object obj = new Object[]{"*"}[0];
                    Objects.requireNonNull(obj);
                    if (!hashSet.add(obj)) {
                        p70.s(pa3.h(obj, "duplicate element: "));
                        return;
                    }
                    Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
                    z98 z98Var = this.A;
                    boolean z2 = z18.a;
                    if (!c28.e.b()) {
                        c82.r("This method is not supported by the current version of the framework and the current WebView APK");
                        return;
                    }
                    if (c28.f.b() && z18.a) {
                        WeakHashMap weakHashMap = z18.b;
                        f28Var = (f28) weakHashMap.get(this);
                        if (f28Var == null) {
                            f28Var = new f28(e28.a.j(this));
                            weakHashMap.put(this, f28Var);
                        }
                    } else {
                        f28Var = new f28(e28.a.j(this));
                    }
                    f28Var.a.addWebMessageListener("ReactNativeWebView", (String[]) setUnmodifiableSet.toArray(new String[0]), new p40(new j18(0, z98Var)));
                }
            } else if (this.z == null) {
                ni5 ni5Var = new ni5();
                ni5Var.a = this;
                this.z = ni5Var;
                addJavascriptInterface(ni5Var, "ReactNativeWebView");
            }
            b();
        }
    }

    public void setNestedScrollEnabled(boolean z) {
        this.I = z;
    }

    public void setSendContentSizeChangeEvents(boolean z) {
        this.F = z;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.L = webChromeClient;
        super.setWebChromeClient(webChromeClient);
        if (webChromeClient instanceof ki5) {
            ((ki5) webChromeClient).G = this.J;
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof qi5) {
            qi5 qi5Var = (qi5) webViewClient;
            this.E = qi5Var;
            qi5Var.b = this.J;
        }
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return this.K == null ? super.startActionMode(callback, i) : super.startActionMode(new mi5(this, callback), i);
    }

    public final void onHostPause() {
    }

    public final void onHostResume() {
    }
}
