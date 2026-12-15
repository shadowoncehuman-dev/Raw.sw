package com.razorpay;

import android.webkit.JavascriptInterface;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class __Oo_ extends CheckoutBridge {
    private final PluginCheckoutInteractor pluginCheckoutInteractor;

    public __Oo_(PluginCheckoutInteractor pluginCheckoutInteractor, int i) {
        super(pluginCheckoutInteractor, i);
        this.pluginCheckoutInteractor = pluginCheckoutInteractor;
    }

    @Override // com.razorpay.CheckoutBridge
    @JavascriptInterface
    public /* bridge */ /* synthetic */ void invokePopup(String str) {
        super.invokePopup(str);
    }

    @Override // com.razorpay.CheckoutBridge
    @JavascriptInterface
    public /* bridge */ /* synthetic */ void onCheckoutBackPress() {
        super.onCheckoutBackPress();
    }

    @JavascriptInterface
    public void processPayment(final String str) {
        HashMap map = new HashMap();
        map.put("data", str);
        AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PLUGIN_PROCESS_PAYMENT_CALLED, AnalyticsUtil.getJSONResponse(map));
        super.isWebViewSafeOnUI(new CheckoutBridge.WebViewSafeCheckCallback() { // from class: com.razorpay.__Oo_.1
            @Override // com.razorpay.CheckoutBridge.WebViewSafeCheckCallback
            public void secure() {
                __Oo_.this.pluginCheckoutInteractor.processPayment(str);
            }

            @Override // com.razorpay.CheckoutBridge.WebViewSafeCheckCallback
            public void unSecure() {
            }
        });
    }

    @JavascriptInterface
    public void triggerExternalSdkFunc(final String str) {
        super.isWebViewSafeOnUI(new CheckoutBridge.WebViewSafeCheckCallback() { // from class: com.razorpay.__Oo_.2
            @Override // com.razorpay.CheckoutBridge.WebViewSafeCheckCallback
            public void secure() {
                __Oo_.this.pluginCheckoutInteractor.triggerExternalSdkFunc(str);
            }

            @Override // com.razorpay.CheckoutBridge.WebViewSafeCheckCallback
            public void unSecure() {
            }
        });
    }
}
