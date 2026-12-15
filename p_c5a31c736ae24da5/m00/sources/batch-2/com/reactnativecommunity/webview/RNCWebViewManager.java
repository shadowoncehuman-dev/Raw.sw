package com.reactnativecommunity.webview;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.eg6;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RNCWebView")
public class RNCWebViewManager extends ViewGroupManager<zi5> implements jx7 {
    private final yw7 mDelegate = new ha(this, 7);
    private final ui5 mRNCWebViewManagerImpl = new ui5();

    public void addEventEmitters(z97 z97Var, zi5 zi5Var) {
        oi5 webView = zi5Var.getWebView();
        qi5 qi5Var = new qi5();
        qi5Var.a = false;
        qi5Var.b = null;
        qi5Var.c = null;
        webView.setWebViewClient(qi5Var);
    }

    public void clearCache(zi5 zi5Var, boolean z) {
        zi5Var.getWebView().clearCache(z);
    }

    public void clearFormData(zi5 zi5Var) {
        zi5Var.getWebView().clearFormData();
    }

    public void clearHistory(zi5 zi5Var) {
        zi5Var.getWebView().clearHistory();
    }

    public zi5 createViewInstance(z97 z97Var) {
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        z97Var.getClass();
        oi5 oi5Var = new oi5(z97Var);
        oi5Var.A = null;
        oi5Var.B = false;
        oi5Var.F = false;
        oi5Var.H = false;
        oi5Var.I = false;
        oi5Var.M = null;
        oi5Var.D = (RNCWebViewMessagingModule) ((z97) oi5Var.getContext()).a.getJSModule(RNCWebViewMessagingModule.class);
        f21 f21Var = new f21(7);
        f21Var.y = false;
        oi5Var.J = f21Var;
        ui5Var.b(oi5Var);
        z97Var.a.addLifecycleEventListener(oi5Var);
        WebSettings settings = oi5Var.getSettings();
        settings.getClass();
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        oi5Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        oi5Var.setDownloadListener(new ri5(oi5Var, ui5Var));
        return new zi5(z97Var, oi5Var);
    }

    public Map<String, Integer> getCommandsMap() {
        this.mRNCWebViewManagerImpl.getClass();
        b40 b40Var = new b40(8);
        b40Var.s("goBack", 1);
        b40Var.s("goForward", 2);
        b40Var.s("reload", 3);
        b40Var.s("stopLoading", 4);
        b40Var.s("postMessage", 5);
        b40Var.s("injectJavaScript", 6);
        b40Var.s("loadUrl", 7);
        b40Var.s("requestFocus", 8);
        b40Var.s("clearFormData", 1000);
        b40Var.s("clearCache", 1001);
        b40Var.s("clearHistory", 1002);
        if (b40Var.y) {
            b40Var.y = false;
            return (HashMap) b40Var.z;
        }
        a66.m("Underlying map has already been built");
        return null;
    }

    public yw7 getDelegate() {
        return this.mDelegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topLoadingStart", xq7.F("registrationName", "onLoadingStart"));
        exportedCustomDirectEventTypeConstants.put("topLoadingFinish", xq7.F("registrationName", "onLoadingFinish"));
        exportedCustomDirectEventTypeConstants.put("topLoadingError", xq7.F("registrationName", "onLoadingError"));
        exportedCustomDirectEventTypeConstants.put("topLoadingSubResourceError", xq7.F("registrationName", "onLoadingSubResourceError"));
        exportedCustomDirectEventTypeConstants.put("topMessage", xq7.F("registrationName", "onMessage"));
        exportedCustomDirectEventTypeConstants.put("topLoadingProgress", xq7.F("registrationName", "onLoadingProgress"));
        exportedCustomDirectEventTypeConstants.put("topShouldStartLoadWithRequest", xq7.F("registrationName", "onShouldStartLoadWithRequest"));
        eg6.x.getClass();
        exportedCustomDirectEventTypeConstants.put(ck4.h(eg6.A), xq7.F("registrationName", "onScroll"));
        exportedCustomDirectEventTypeConstants.put("topHttpError", xq7.F("registrationName", "onHttpError"));
        exportedCustomDirectEventTypeConstants.put("topRenderProcessGone", xq7.F("registrationName", "onRenderProcessGone"));
        exportedCustomDirectEventTypeConstants.put("topCustomMenuSelection", xq7.F("registrationName", "onCustomMenuSelection"));
        exportedCustomDirectEventTypeConstants.put("topOpenWindow", xq7.F("registrationName", "onOpenWindow"));
        return exportedCustomDirectEventTypeConstants;
    }

    public String getName() {
        return "RNCWebView";
    }

    public void goBack(zi5 zi5Var) {
        zi5Var.getWebView().goBack();
    }

    public void goForward(zi5 zi5Var) {
        zi5Var.getWebView().goForward();
    }

    public void injectJavaScript(zi5 zi5Var, String str) {
        zi5Var.getWebView().evaluateJavascript(str, null);
    }

    public void loadUrl(zi5 zi5Var, String str) {
        zi5Var.getWebView().loadUrl(str);
    }

    public void onAfterUpdateTransaction(zi5 zi5Var) {
        byte[] bytes;
        super.onAfterUpdateTransaction((View) zi5Var);
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        ReadableMap readableMap = ui5Var.f;
        if (readableMap != null) {
            oi5 webView = zi5Var.getWebView();
            if (readableMap.hasKey("html")) {
                String string = readableMap.getString("html");
                String string2 = readableMap.hasKey("baseUrl") ? readableMap.getString("baseUrl") : "";
                string.getClass();
                webView.loadDataWithBaseURL(string2, string, "text/html", "UTF-8", null);
            } else if (readableMap.hasKey("uri")) {
                String string3 = readableMap.getString("uri");
                String url = webView.getUrl();
                if (url == null || !url.equals(string3)) {
                    if (readableMap.hasKey("method") && u17.b0(readableMap.getString("method"), "POST", true)) {
                        if (readableMap.hasKey("body")) {
                            String string4 = readableMap.getString("body");
                            try {
                                string4.getClass();
                                Charset charsetForName = Charset.forName("UTF-8");
                                charsetForName.getClass();
                                bytes = string4.getBytes(charsetForName);
                                bytes.getClass();
                            } catch (UnsupportedEncodingException unused) {
                                string4.getClass();
                                bytes = string4.getBytes(qf0.a);
                                bytes.getClass();
                            }
                        } else {
                            bytes = null;
                        }
                        if (bytes == null) {
                            bytes = new byte[0];
                        }
                        string3.getClass();
                        webView.postUrl(string3, bytes);
                    } else {
                        HashMap map = new HashMap();
                        if (readableMap.hasKey("headers")) {
                            ReadableArray array = readableMap.getArray("headers");
                            array.getClass();
                            Iterator it = array.toArrayList().iterator();
                            it.getClass();
                            while (it.hasNext()) {
                                Object next = it.next();
                                next.getClass();
                                HashMap map2 = (HashMap) next;
                                String str = (String) map2.get(RazorpayModuleImpl.MAP_KEY_WALLET_NAME);
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = (String) map2.get("value");
                                if (str2 == null) {
                                    str2 = "";
                                }
                                Locale locale = Locale.ENGLISH;
                                locale.getClass();
                                String lowerCase = str.toLowerCase(locale);
                                lowerCase.getClass();
                                if ("user-agent".equals(lowerCase)) {
                                    webView.getSettings().setUserAgentString(str2);
                                } else {
                                    map.put(str, str2);
                                }
                            }
                        }
                        string3.getClass();
                        webView.loadUrl(string3, map);
                    }
                }
            } else {
                webView.loadUrl("about:blank");
            }
        }
        ui5Var.f = null;
    }

    public void onDropViewInstance(zi5 zi5Var) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        z97 themedReactContext = webView.getThemedReactContext();
        themedReactContext.getClass();
        themedReactContext.a.removeLifecycleEventListener(webView);
        webView.setWebViewClient(null);
        webView.destroy();
        webView.L = null;
        super.onDropViewInstance((View) zi5Var);
    }

    public void postMessage(zi5 zi5Var, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", str);
            zi5Var.getWebView().evaluateJavascript("(function () {var event;var data = " + jSONObject.toString() + ";try {event = new MessageEvent('message', data);} catch (e) {event = document.createEvent('MessageEvent');event.initMessageEvent('message', true, true, data.data, data.origin, data.lastEventId, data.source);}document.dispatchEvent(event);})();", null);
        } catch (JSONException e) {
            c82.o(e);
        }
    }

    public void reload(zi5 zi5Var) {
        zi5Var.getWebView().reload();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void requestFocus(View view) {
        requestFocus((zi5) view);
    }

    @ls5(name = "allowFileAccess")
    public void setAllowFileAccess(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setAllowFileAccess(z);
    }

    @ls5(name = "allowFileAccessFromFileURLs")
    public void setAllowFileAccessFromFileURLs(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setAllowFileAccessFromFileURLs(z);
    }

    @ls5(name = "allowUniversalAccessFromFileURLs")
    public void setAllowUniversalAccessFromFileURLs(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setAllowUniversalAccessFromFileURLs(z);
    }

    public /* bridge */ void setAllowingReadAccessToURL(View view, String str) {
        setAllowingReadAccessToURL((zi5) view, str);
    }

    public /* bridge */ void setAllowsAirPlayForMediaPlayback(View view, boolean z) {
        setAllowsAirPlayForMediaPlayback((zi5) view, z);
    }

    public /* bridge */ void setAllowsBackForwardNavigationGestures(View view, boolean z) {
        setAllowsBackForwardNavigationGestures((zi5) view, z);
    }

    @ls5(name = "allowsFullscreenVideo")
    public void setAllowsFullscreenVideo(zi5 zi5Var, boolean z) {
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        ui5Var.a = z;
        ui5Var.b(webView);
    }

    public /* bridge */ void setAllowsInlineMediaPlayback(View view, boolean z) {
        setAllowsInlineMediaPlayback((zi5) view, z);
    }

    public /* bridge */ void setAllowsLinkPreview(View view, boolean z) {
        setAllowsLinkPreview((zi5) view, z);
    }

    public /* bridge */ void setAllowsPictureInPictureMediaPlayback(View view, boolean z) {
        setAllowsPictureInPictureMediaPlayback((zi5) view, z);
    }

    @ls5(name = "allowsProtectedMedia")
    public void setAllowsProtectedMedia(zi5 zi5Var, boolean z) {
        WebChromeClient webChromeClient;
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        ui5Var.b = z;
        if (Build.VERSION.SDK_INT < 26 || (webChromeClient = webView.getWebChromeClient()) == null || !(webChromeClient instanceof ki5)) {
            return;
        }
        ((ki5) webChromeClient).H = z;
    }

    @ls5(name = "androidLayerType")
    public void setAndroidLayerType(zi5 zi5Var, String str) {
        int i;
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        if (t73.d(str, "hardware")) {
            i = 2;
        } else {
            i = t73.d(str, "software") ? 1 : 0;
        }
        webView.setLayerType(i, null);
    }

    @ls5(name = "applicationNameForUserAgent")
    public void setApplicationNameForUserAgent(zi5 zi5Var, String str) {
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        if (str != null) {
            ui5Var.h = bv0.i(WebSettings.getDefaultUserAgent(zi5Var.getWebView().getContext()), " ", str);
        } else {
            ui5Var.h = null;
        }
        ui5Var.a(zi5Var);
    }

    public /* bridge */ void setAutoManageStatusBarEnabled(View view, boolean z) {
        setAutoManageStatusBarEnabled((zi5) view, z);
    }

    public /* bridge */ void setAutomaticallyAdjustContentInsets(View view, boolean z) {
        setAutomaticallyAdjustContentInsets((zi5) view, z);
    }

    @ls5(name = "basicAuthCredential")
    public void setBasicAuthCredential(zi5 zi5Var, ReadableMap readableMap) {
        gi5 gi5Var;
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        if (readableMap != null && readableMap.hasKey("username") && readableMap.hasKey("password")) {
            String string = readableMap.getString("username");
            String string2 = readableMap.getString("password");
            gi5Var = new gi5();
            gi5Var.a = string;
            gi5Var.b = string2;
        } else {
            gi5Var = null;
        }
        zi5Var.getWebView().setBasicAuthCredential(gi5Var);
    }

    public /* bridge */ void setBounces(View view, boolean z) {
        setBounces((zi5) view, z);
    }

    @ls5(name = "cacheEnabled")
    public void setCacheEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setCacheMode(z ? -1 : 2);
    }

    @ls5(name = "cacheMode")
    public void setCacheMode(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        WebSettings settings = zi5Var.getWebView().getSettings();
        int i = -1;
        if (str != null) {
            switch (str.hashCode()) {
                case -2059164003:
                    if (str.equals("LOAD_NO_CACHE")) {
                        i = 2;
                    }
                    break;
                case -1215135800:
                    str.equals("LOAD_DEFAULT");
                    break;
                case -873877826:
                    if (str.equals("LOAD_CACHE_ELSE_NETWORK")) {
                        i = 1;
                    }
                    break;
                case 1548620642:
                    if (str.equals("LOAD_CACHE_ONLY")) {
                        i = 3;
                    }
                    break;
            }
        }
        settings.setCacheMode(i);
    }

    public /* bridge */ void setContentInset(View view, ReadableMap readableMap) {
        setContentInset((zi5) view, readableMap);
    }

    public /* bridge */ void setContentInsetAdjustmentBehavior(View view, String str) {
        setContentInsetAdjustmentBehavior((zi5) view, str);
    }

    public /* bridge */ void setContentMode(View view, String str) {
        setContentMode((zi5) view, str);
    }

    public /* bridge */ void setDataDetectorTypes(View view, ReadableArray readableArray) {
        setDataDetectorTypes((zi5) view, readableArray);
    }

    public /* bridge */ void setDecelerationRate(View view, double d) {
        setDecelerationRate((zi5) view, d);
    }

    public /* bridge */ void setDirectionalLockEnabled(View view, boolean z) {
        setDirectionalLockEnabled((zi5) view, z);
    }

    @ls5(name = "domStorageEnabled")
    public void setDomStorageEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setDomStorageEnabled(z);
    }

    @ls5(name = "downloadingMessage")
    public /* bridge */ void setDownloadingMessage(View view, String str) {
        setDownloadingMessage((zi5) view, str);
    }

    public /* bridge */ void setEnableApplePay(View view, boolean z) {
        setEnableApplePay((zi5) view, z);
    }

    @ls5(name = "forceDarkOn")
    public void setForceDarkOn(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        if (Build.VERSION.SDK_INT > 28) {
            if (j93.z("FORCE_DARK")) {
                int i = z ? 2 : 0;
                WebSettings settings = webView.getSettings();
                be beVar = c28.c;
                if (beVar.a()) {
                    g5.o(settings, i);
                } else {
                    if (!beVar.b()) {
                        c82.r("This method is not supported by the current version of the framework and the current WebView APK");
                        return;
                    }
                    p18.a(settings).i(i);
                }
            }
            if (z && j93.z("FORCE_DARK_STRATEGY")) {
                WebSettings settings2 = webView.getSettings();
                if (c28.d.b()) {
                    p18.a(settings2).j();
                } else {
                    c82.r("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public /* bridge */ void setFraudulentWebsiteWarningEnabled(View view, boolean z) {
        setFraudulentWebsiteWarningEnabled((zi5) view, z);
    }

    @ls5(name = "geolocationEnabled")
    public void setGeolocationEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setGeolocationEnabled(z);
    }

    public /* bridge */ void setHasOnFileDownload(View view, boolean z) {
        setHasOnFileDownload((zi5) view, z);
    }

    @ls5(name = "hasOnOpenWindowEvent")
    public void setHasOnOpenWindowEvent(zi5 zi5Var, boolean z) {
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        ui5Var.e = z;
        ui5Var.b(webView);
    }

    @ls5(name = "hasOnScroll")
    public void setHasOnScroll(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().setHasScrollEvent(z);
    }

    public /* bridge */ void setHideKeyboardAccessoryView(View view, boolean z) {
        setHideKeyboardAccessoryView((zi5) view, z);
    }

    @ls5(name = "incognito")
    public void setIncognito(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        if (z) {
            CookieManager.getInstance().removeAllCookies(null);
            webView.getSettings().setCacheMode(2);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    public /* bridge */ void setIndicatorStyle(View view, String str) {
        setIndicatorStyle((zi5) view, str);
    }

    @ls5(name = "injectedJavaScript")
    public void setInjectedJavaScript(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().x = str;
    }

    @ls5(name = "injectedJavaScriptBeforeContentLoaded")
    public void setInjectedJavaScriptBeforeContentLoaded(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().y = str;
    }

    @ls5(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getClass();
    }

    @ls5(name = "injectedJavaScriptForMainFrameOnly")
    public void setInjectedJavaScriptForMainFrameOnly(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getClass();
    }

    @ls5(name = "injectedJavaScriptObject")
    public void setInjectedJavaScriptObject(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().setInjectedJavaScriptObject(str);
    }

    @ls5(name = "javaScriptCanOpenWindowsAutomatically")
    public void setJavaScriptCanOpenWindowsAutomatically(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
    }

    @ls5(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setJavaScriptEnabled(z);
    }

    public /* bridge */ void setKeyboardDisplayRequiresUserAction(View view, boolean z) {
        setKeyboardDisplayRequiresUserAction((zi5) view, z);
    }

    @ls5(name = "lackPermissionToDownloadMessage")
    public /* bridge */ void setLackPermissionToDownloadMessage(View view, String str) {
        setLackPermissionToDownloadMessage((zi5) view, str);
    }

    public /* bridge */ void setLimitsNavigationsToAppBoundDomains(View view, boolean z) {
        setLimitsNavigationsToAppBoundDomains((zi5) view, z);
    }

    public /* bridge */ void setMediaCapturePermissionGrantType(View view, String str) {
        setMediaCapturePermissionGrantType((zi5) view, str);
    }

    @ls5(name = "mediaPlaybackRequiresUserAction")
    public void setMediaPlaybackRequiresUserAction(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setMediaPlaybackRequiresUserGesture(z);
    }

    @ls5(name = "menuItems")
    public void setMenuItems(zi5 zi5Var, ReadableArray readableArray) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        if (readableArray == null) {
            webView.setMenuCustomItems(null);
            return;
        }
        ArrayList arrayList = readableArray.toArrayList();
        arrayList.getClass();
        webView.setMenuCustomItems(arrayList);
    }

    @ls5(name = "messagingEnabled")
    public void setMessagingEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().setMessagingEnabled(z);
    }

    @ls5(name = "messagingModuleName")
    public void setMessagingModuleName(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().C = str;
    }

    @ls5(name = "minimumFontSize")
    public void setMinimumFontSize(zi5 zi5Var, int i) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setMinimumFontSize(i);
    }

    @ls5(name = "mixedContentMode")
    public void setMixedContentMode(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        if (str == null || "never".equals(str)) {
            webView.getSettings().setMixedContentMode(1);
        } else if ("always".equals(str)) {
            webView.getSettings().setMixedContentMode(0);
        } else if ("compatibility".equals(str)) {
            webView.getSettings().setMixedContentMode(2);
        }
    }

    @ls5(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().I = z;
    }

    @ls5(name = "newSource")
    public void setNewSource(zi5 zi5Var, ReadableMap readableMap) {
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        ui5Var.f = readableMap;
    }

    @ls5(name = "overScrollMode")
    public void setOverScrollMode(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        int i = 0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1414557169) {
                str.equals("always");
            } else if (iHashCode != 104712844) {
                if (iHashCode == 951530617 && str.equals("content")) {
                    i = 1;
                }
            } else if (str.equals("never")) {
                i = 2;
            }
        }
        webView.setOverScrollMode(i);
    }

    public /* bridge */ void setPagingEnabled(View view, boolean z) {
        setPagingEnabled((zi5) view, z);
    }

    @ls5(name = "paymentRequestEnabled")
    public void setPaymentRequestEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        if (j93.z("PAYMENT_REQUEST")) {
            WebSettings settings = webView.getSettings();
            if (c28.g.b()) {
                p18.a(settings).l(z);
            } else {
                c82.r("This method is not supported by the current version of the framework and the current WebView APK");
            }
        }
    }

    public /* bridge */ void setPullToRefreshEnabled(View view, boolean z) {
        setPullToRefreshEnabled((zi5) view, z);
    }

    public /* bridge */ void setRefreshControlLightMode(View view, boolean z) {
        setRefreshControlLightMode((zi5) view, z);
    }

    public /* bridge */ void setRemoveIosKeyboardObserver(View view, boolean z) {
        setRemoveIosKeyboardObserver((zi5) view, z);
    }

    @ls5(name = "saveFormDataDisabled")
    public void setSaveFormDataDisabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setSaveFormData(!z);
    }

    @ls5(name = "scalesPageToFit")
    public void setScalesPageToFit(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        oi5 webView = zi5Var.getWebView();
        webView.getSettings().setLoadWithOverviewMode(z);
        webView.getSettings().setUseWideViewPort(z);
    }

    public /* bridge */ void setScrollEnabled(View view, boolean z) {
        setScrollEnabled((zi5) view, z);
    }

    @ls5(name = "setBuiltInZoomControls")
    public void setSetBuiltInZoomControls(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setBuiltInZoomControls(z);
    }

    @ls5(name = "setDisplayZoomControls")
    public void setSetDisplayZoomControls(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setDisplayZoomControls(z);
    }

    @ls5(name = "setSupportMultipleWindows")
    public void setSetSupportMultipleWindows(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setSupportMultipleWindows(z);
    }

    public /* bridge */ void setSharedCookiesEnabled(View view, boolean z) {
        setSharedCookiesEnabled((zi5) view, z);
    }

    @ls5(name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().setHorizontalScrollBarEnabled(z);
    }

    @ls5(name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().setVerticalScrollBarEnabled(z);
    }

    @ls5(name = "suppressMenuItems")
    public /* bridge */ void setSuppressMenuItems(View view, ReadableArray readableArray) {
        setSuppressMenuItems((zi5) view, readableArray);
    }

    public /* bridge */ void setTextInteractionEnabled(View view, boolean z) {
        setTextInteractionEnabled((zi5) view, z);
    }

    @ls5(name = "textZoom")
    public void setTextZoom(zi5 zi5Var, int i) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        zi5Var.getWebView().getSettings().setTextZoom(i);
    }

    @ls5(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        CookieManager.getInstance().setAcceptThirdPartyCookies(zi5Var.getWebView(), z);
    }

    public /* bridge */ void setUseSharedProcessPool(View view, boolean z) {
        setUseSharedProcessPool((zi5) view, z);
    }

    @ls5(name = "userAgent")
    public void setUserAgent(zi5 zi5Var, String str) {
        ui5 ui5Var = this.mRNCWebViewManagerImpl;
        ui5Var.getClass();
        zi5Var.getClass();
        ui5Var.g = str;
        ui5Var.a(zi5Var);
    }

    @ls5(name = "webviewDebuggingEnabled")
    public void setWebviewDebuggingEnabled(zi5 zi5Var, boolean z) {
        this.mRNCWebViewManagerImpl.getClass();
        zi5Var.getClass();
        WebView.setWebContentsDebuggingEnabled(z);
    }

    public void stopLoading(zi5 zi5Var) {
        zi5Var.getWebView().stopLoading();
    }

    public void receiveCommand(zi5 zi5Var, String str, ReadableArray readableArray) {
        super.receiveCommand((View) zi5Var, str, readableArray);
    }

    public void requestFocus(zi5 zi5Var) {
        zi5Var.requestFocus();
    }

    public void setAllowingReadAccessToURL(zi5 zi5Var, String str) {
    }

    public void setAllowsAirPlayForMediaPlayback(zi5 zi5Var, boolean z) {
    }

    public void setAllowsBackForwardNavigationGestures(zi5 zi5Var, boolean z) {
    }

    public void setAllowsInlineMediaPlayback(zi5 zi5Var, boolean z) {
    }

    public void setAllowsLinkPreview(zi5 zi5Var, boolean z) {
    }

    public void setAllowsPictureInPictureMediaPlayback(zi5 zi5Var, boolean z) {
    }

    public void setAutoManageStatusBarEnabled(zi5 zi5Var, boolean z) {
    }

    public void setAutomaticallyAdjustContentInsets(zi5 zi5Var, boolean z) {
    }

    public void setBounces(zi5 zi5Var, boolean z) {
    }

    public void setContentInset(zi5 zi5Var, ReadableMap readableMap) {
    }

    public void setContentInsetAdjustmentBehavior(zi5 zi5Var, String str) {
    }

    public void setContentMode(zi5 zi5Var, String str) {
    }

    public void setDataDetectorTypes(zi5 zi5Var, ReadableArray readableArray) {
    }

    public void setDecelerationRate(zi5 zi5Var, double d) {
    }

    public void setDirectionalLockEnabled(zi5 zi5Var, boolean z) {
    }

    @ls5(name = "downloadingMessage")
    public void setDownloadingMessage(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.c = str;
    }

    public void setEnableApplePay(zi5 zi5Var, boolean z) {
    }

    public void setFraudulentWebsiteWarningEnabled(zi5 zi5Var, boolean z) {
    }

    public void setHasOnFileDownload(zi5 zi5Var, boolean z) {
    }

    public void setHideKeyboardAccessoryView(zi5 zi5Var, boolean z) {
    }

    public void setIndicatorStyle(zi5 zi5Var, String str) {
    }

    public void setKeyboardDisplayRequiresUserAction(zi5 zi5Var, boolean z) {
    }

    @ls5(name = "lackPermissionToDownloadMessage")
    public void setLackPermissionToDownloadMessage(zi5 zi5Var, String str) {
        this.mRNCWebViewManagerImpl.d = str;
    }

    public void setLimitsNavigationsToAppBoundDomains(zi5 zi5Var, boolean z) {
    }

    public void setMediaCapturePermissionGrantType(zi5 zi5Var, String str) {
    }

    public void setPagingEnabled(zi5 zi5Var, boolean z) {
    }

    public void setPullToRefreshEnabled(zi5 zi5Var, boolean z) {
    }

    public void setRefreshControlLightMode(zi5 zi5Var, boolean z) {
    }

    public void setRemoveIosKeyboardObserver(zi5 zi5Var, boolean z) {
    }

    public void setScrollEnabled(zi5 zi5Var, boolean z) {
    }

    public void setSharedCookiesEnabled(zi5 zi5Var, boolean z) {
    }

    @ls5(name = "suppressMenuItems")
    public void setSuppressMenuItems(zi5 zi5Var, ReadableArray readableArray) {
    }

    public void setTextInteractionEnabled(zi5 zi5Var, boolean z) {
    }

    public void setUseSharedProcessPool(zi5 zi5Var, boolean z) {
    }

    public /* bridge */ void clearCache(View view, boolean z) {
        clearCache((zi5) view, z);
    }

    public /* bridge */ void clearFormData(View view) {
        clearFormData((zi5) view);
    }

    public /* bridge */ void clearHistory(View view) {
        clearHistory((zi5) view);
    }

    public /* bridge */ void goBack(View view) {
        goBack((zi5) view);
    }

    public /* bridge */ void goForward(View view) {
        goForward((zi5) view);
    }

    public /* bridge */ void loadUrl(View view, String str) {
        loadUrl((zi5) view, str);
    }

    public /* bridge */ void reload(View view) {
        reload((zi5) view);
    }

    public /* bridge */ void stopLoading(View view) {
        stopLoading((zi5) view);
    }

    public /* bridge */ void injectJavaScript(View view, String str) {
        injectJavaScript((zi5) view, str);
    }

    @ls5(name = "newSource")
    public /* bridge */ void setNewSource(View view, ReadableMap readableMap) {
        setNewSource((zi5) view, readableMap);
    }

    @ls5(name = "webviewDebuggingEnabled")
    public /* bridge */ void setWebviewDebuggingEnabled(View view, boolean z) {
        setWebviewDebuggingEnabled((zi5) view, z);
    }

    @ls5(name = "userAgent")
    public /* bridge */ void setUserAgent(View view, String str) {
        setUserAgent((zi5) view, str);
    }

    @ls5(name = "injectedJavaScript")
    public /* bridge */ void setInjectedJavaScript(View view, String str) {
        setInjectedJavaScript((zi5) view, str);
    }

    @ls5(name = "injectedJavaScriptBeforeContentLoaded")
    public /* bridge */ void setInjectedJavaScriptBeforeContentLoaded(View view, String str) {
        setInjectedJavaScriptBeforeContentLoaded((zi5) view, str);
    }

    @ls5(name = "messagingModuleName")
    public /* bridge */ void setMessagingModuleName(View view, String str) {
        setMessagingModuleName((zi5) view, str);
    }

    @ls5(name = "nestedScrollEnabled")
    public /* bridge */ void setNestedScrollEnabled(View view, boolean z) {
        setNestedScrollEnabled((zi5) view, z);
    }

    @ls5(name = "hasOnScroll")
    public /* bridge */ void setHasOnScroll(View view, boolean z) {
        setHasOnScroll((zi5) view, z);
    }

    @ls5(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public /* bridge */ void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(View view, boolean z) {
        setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly((zi5) view, z);
    }

    @ls5(name = "injectedJavaScriptForMainFrameOnly")
    public /* bridge */ void setInjectedJavaScriptForMainFrameOnly(View view, boolean z) {
        setInjectedJavaScriptForMainFrameOnly((zi5) view, z);
    }

    @ls5(name = "injectedJavaScriptObject")
    public /* bridge */ void setInjectedJavaScriptObject(View view, String str) {
        setInjectedJavaScriptObject((zi5) view, str);
    }

    @ls5(name = "messagingEnabled")
    public /* bridge */ void setMessagingEnabled(View view, boolean z) {
        setMessagingEnabled((zi5) view, z);
    }

    @ls5(name = "showsHorizontalScrollIndicator")
    public /* bridge */ void setShowsHorizontalScrollIndicator(View view, boolean z) {
        setShowsHorizontalScrollIndicator((zi5) view, z);
    }

    @ls5(name = "showsVerticalScrollIndicator")
    public /* bridge */ void setShowsVerticalScrollIndicator(View view, boolean z) {
        setShowsVerticalScrollIndicator((zi5) view, z);
    }

    @ls5(name = "allowsFullscreenVideo")
    public /* bridge */ void setAllowsFullscreenVideo(View view, boolean z) {
        setAllowsFullscreenVideo((zi5) view, z);
    }

    @ls5(name = "hasOnOpenWindowEvent")
    public /* bridge */ void setHasOnOpenWindowEvent(View view, boolean z) {
        setHasOnOpenWindowEvent((zi5) view, z);
    }

    @ls5(name = "allowFileAccess")
    public /* bridge */ void setAllowFileAccess(View view, boolean z) {
        setAllowFileAccess((zi5) view, z);
    }

    @ls5(name = "allowFileAccessFromFileURLs")
    public /* bridge */ void setAllowFileAccessFromFileURLs(View view, boolean z) {
        setAllowFileAccessFromFileURLs((zi5) view, z);
    }

    @ls5(name = "allowUniversalAccessFromFileURLs")
    public /* bridge */ void setAllowUniversalAccessFromFileURLs(View view, boolean z) {
        setAllowUniversalAccessFromFileURLs((zi5) view, z);
    }

    @ls5(name = "domStorageEnabled")
    public /* bridge */ void setDomStorageEnabled(View view, boolean z) {
        setDomStorageEnabled((zi5) view, z);
    }

    @ls5(name = "geolocationEnabled")
    public /* bridge */ void setGeolocationEnabled(View view, boolean z) {
        setGeolocationEnabled((zi5) view, z);
    }

    @ls5(name = "javaScriptCanOpenWindowsAutomatically")
    public /* bridge */ void setJavaScriptCanOpenWindowsAutomatically(View view, boolean z) {
        setJavaScriptCanOpenWindowsAutomatically((zi5) view, z);
    }

    @ls5(name = "javaScriptEnabled")
    public /* bridge */ void setJavaScriptEnabled(View view, boolean z) {
        setJavaScriptEnabled((zi5) view, z);
    }

    @ls5(name = "mediaPlaybackRequiresUserAction")
    public /* bridge */ void setMediaPlaybackRequiresUserAction(View view, boolean z) {
        setMediaPlaybackRequiresUserAction((zi5) view, z);
    }

    @ls5(name = "minimumFontSize")
    public /* bridge */ void setMinimumFontSize(View view, int i) {
        setMinimumFontSize((zi5) view, i);
    }

    @ls5(name = "setBuiltInZoomControls")
    public /* bridge */ void setSetBuiltInZoomControls(View view, boolean z) {
        setSetBuiltInZoomControls((zi5) view, z);
    }

    @ls5(name = "setDisplayZoomControls")
    public /* bridge */ void setSetDisplayZoomControls(View view, boolean z) {
        setSetDisplayZoomControls((zi5) view, z);
    }

    @ls5(name = "setSupportMultipleWindows")
    public /* bridge */ void setSetSupportMultipleWindows(View view, boolean z) {
        setSetSupportMultipleWindows((zi5) view, z);
    }

    @ls5(name = "textZoom")
    public /* bridge */ void setTextZoom(View view, int i) {
        setTextZoom((zi5) view, i);
    }

    @ls5(name = "thirdPartyCookiesEnabled")
    public /* bridge */ void setThirdPartyCookiesEnabled(View view, boolean z) {
        setThirdPartyCookiesEnabled((zi5) view, z);
    }

    @ls5(name = "saveFormDataDisabled")
    public /* bridge */ void setSaveFormDataDisabled(View view, boolean z) {
        setSaveFormDataDisabled((zi5) view, z);
    }

    @ls5(name = "cacheEnabled")
    public /* bridge */ void setCacheEnabled(View view, boolean z) {
        setCacheEnabled((zi5) view, z);
    }

    @ls5(name = "scalesPageToFit")
    public /* bridge */ void setScalesPageToFit(View view, boolean z) {
        setScalesPageToFit((zi5) view, z);
    }

    @ls5(name = "menuItems")
    public /* bridge */ void setMenuItems(View view, ReadableArray readableArray) {
        setMenuItems((zi5) view, readableArray);
    }

    @ls5(name = "allowsProtectedMedia")
    public /* bridge */ void setAllowsProtectedMedia(View view, boolean z) {
        setAllowsProtectedMedia((zi5) view, z);
    }

    @ls5(name = "androidLayerType")
    public /* bridge */ void setAndroidLayerType(View view, String str) {
        setAndroidLayerType((zi5) view, str);
    }

    @ls5(name = "applicationNameForUserAgent")
    public /* bridge */ void setApplicationNameForUserAgent(View view, String str) {
        setApplicationNameForUserAgent((zi5) view, str);
    }

    @ls5(name = "paymentRequestEnabled")
    public /* bridge */ void setPaymentRequestEnabled(View view, boolean z) {
        setPaymentRequestEnabled((zi5) view, z);
    }

    public /* bridge */ void postMessage(View view, String str) {
        postMessage((zi5) view, str);
    }

    @ls5(name = "basicAuthCredential")
    public /* bridge */ void setBasicAuthCredential(View view, ReadableMap readableMap) {
        setBasicAuthCredential((zi5) view, readableMap);
    }

    @ls5(name = "incognito")
    public /* bridge */ void setIncognito(View view, boolean z) {
        setIncognito((zi5) view, z);
    }

    @ls5(name = "mixedContentMode")
    public /* bridge */ void setMixedContentMode(View view, String str) {
        setMixedContentMode((zi5) view, str);
    }

    @ls5(name = "overScrollMode")
    public /* bridge */ void setOverScrollMode(View view, String str) {
        setOverScrollMode((zi5) view, str);
    }

    @ls5(name = "cacheMode")
    public /* bridge */ void setCacheMode(View view, String str) {
        setCacheMode((zi5) view, str);
    }

    @ls5(name = "forceDarkOn")
    public /* bridge */ void setForceDarkOn(View view, boolean z) {
        setForceDarkOn((zi5) view, z);
    }
}
