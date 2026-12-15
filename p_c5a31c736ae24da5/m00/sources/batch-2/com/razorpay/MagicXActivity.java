package com.razorpay;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/razorpay/MagicXActivity;", "Landroid/app/Activity;", "()V", "itemsToBeAddedToCart", "Lorg/json/JSONArray;", "magicxLoaded", "", "parentContainer", "Landroid/view/ViewGroup;", "storefrontUrl", "", "viewCover", "Landroid/view/View;", "webView", "Landroid/webkit/WebView;", "dismissHalfTransparentPage", "", "errorFromJs", "error", "handleShouldInterceptRequest", "url", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setSettingsForWebView", "setWebViewClientForMagicX", "showHalfTransparentPage", "Companion", "checkout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MagicXActivity extends Activity {
    public static final MagicXActivity$O$$$__o0Oo Companion = new MagicXActivity$O$$$__o0Oo(null);
    public static final int MAGICX_REQUEST_CODE = 98001;
    public static final int MAGICX_RESPONSE_CODE = 99002;
    private static final String TAG = "MagicXActivity";
    private JSONArray itemsToBeAddedToCart;
    private boolean magicxLoaded;
    private ViewGroup parentContainer;
    private String storefrontUrl;
    private View viewCover;
    private WebView webView;

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissHalfTransparentPage() {
        if (this.viewCover != null) {
            this.magicxLoaded = true;
            runOnUiThread(new l04(this, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dismissHalfTransparentPage$lambda-1, reason: not valid java name */
    public static final void m29dismissHalfTransparentPage$lambda1(MagicXActivity magicXActivity) {
        magicXActivity.getClass();
        ViewGroup viewGroup = magicXActivity.parentContainer;
        if (viewGroup == null) {
            t73.J("parentContainer");
            throw null;
        }
        View view = magicXActivity.viewCover;
        if (view == null) {
            t73.J("viewCover");
            throw null;
        }
        viewGroup.removeView(view);
        CheckoutUtils.dismissLoader();
    }

    private final void setSettingsForWebView() {
        WebView webView = this.webView;
        if (webView == null) {
            t73.J("webView");
            throw null;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        WebView webView2 = this.webView;
        if (webView2 == null) {
            t73.J("webView");
            throw null;
        }
        webView2.getSettings().setDomStorageEnabled(true);
        WebView webView3 = this.webView;
        if (webView3 != null) {
            webView3.addJavascriptInterface(this, "MagicXBridge");
        } else {
            t73.J("webView");
            throw null;
        }
    }

    private final void setWebViewClientForMagicX() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.setWebViewClient(new WebViewClient() { // from class: com.razorpay.MagicXActivity$_$O0_o
                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: onPageFinished$lambda-0, reason: not valid java name */
                public static final void m31onPageFinished$lambda0(MagicXActivity magicXActivity) {
                    magicXActivity.getClass();
                    WebView webView2 = magicXActivity.webView;
                    if (webView2 == null) {
                        t73.J("webView");
                        throw null;
                    }
                    StringBuilder sb = new StringBuilder("\n                            fetch(window.Shopify.routes.root + 'cart/clear.js')\n                              .then(res => {res.json()}).then(data => {\n                                const stringifiedFormData = { 'items': ");
                    JSONArray jSONArray = magicXActivity.itemsToBeAddedToCart;
                    if (jSONArray == null) {
                        t73.J("itemsToBeAddedToCart");
                        throw null;
                    }
                    sb.append(jSONArray);
                    sb.append("}\n\n\n                                fetch(window.Shopify.routes.root + 'cart/add.js', {\n                                  method: 'POST',\n                                  headers: {\n                                    'Content-Type': 'application/json'\n                                  },\n                                  body: JSON.stringify(stringifiedFormData)\n                                })\n                                .then(response => {\n                                  openRzpLogin();\n                                  return response.json();\n                                }).then(data=>{\n\n                                })\n                                .catch((error) => {\n                                  MagicXBridge.errorFromJs(JSON.stringify(error));\n                                });\n                              }).catch((error)=>{\n                                MagicXBridge.errorFromJs(JSON.stringify(error));\n                              });\n                        ");
                    webView2.evaluateJavascript(n17.T(sb.toString()), null);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    String str = this.this$0.storefrontUrl;
                    if (str == null) {
                        t73.J("storefrontUrl");
                        throw null;
                    }
                    if (str.equalsIgnoreCase(url)) {
                        MagicXActivity magicXActivity = this.this$0;
                        magicXActivity.runOnUiThread(new l04(magicXActivity, 2));
                    }
                    super.onPageFinished(view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                    if (request == null) {
                        return super.shouldInterceptRequest(view, request);
                    }
                    MagicXActivity magicXActivity = this.this$0;
                    if (magicXActivity.magicxLoaded) {
                        String string = request.getUrl().toString();
                        string.getClass();
                        if (u17.h0(string, "https://api.razorpay.com/v1/checkout/public?", false)) {
                            magicXActivity.magicxLoaded = false;
                            magicXActivity.finish();
                            return null;
                        }
                    }
                    String string2 = request.getUrl().toString();
                    string2.getClass();
                    if (u17.h0(string2, "https://api.razorpay.com/v1/magic/order?", false)) {
                        magicXActivity.dismissHalfTransparentPage();
                    }
                    String string3 = request.getUrl().toString();
                    string3.getClass();
                    if (!u17.h0(string3, "https://checkout.razorpay.com/app/shopify/v1/payment/", false)) {
                        return super.shouldInterceptRequest(view, request);
                    }
                    Intent intent = new Intent();
                    intent.putExtra("checkout_url", request.getUrl().toString());
                    magicXActivity.setResult(99002, intent);
                    magicXActivity.finish();
                    return null;
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    Log.d("OVERRIDE", String.valueOf(request != null ? request.getUrl() : null));
                    return super.shouldOverrideUrlLoading(view, request);
                }
            });
        } else {
            t73.J("webView");
            throw null;
        }
    }

    private final void showHalfTransparentPage() {
        if (this.viewCover != null) {
            runOnUiThread(new l04(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showHalfTransparentPage$lambda-0, reason: not valid java name */
    public static final void m30showHalfTransparentPage$lambda0(MagicXActivity magicXActivity) {
        magicXActivity.getClass();
        ViewGroup viewGroup = magicXActivity.parentContainer;
        if (viewGroup == null) {
            t73.J("parentContainer");
            throw null;
        }
        View view = magicXActivity.viewCover;
        if (view == null) {
            t73.J("viewCover");
            throw null;
        }
        viewGroup.addView(view);
        CheckoutUtils.showLoaderForMagicX(magicXActivity, "#000000");
    }

    @JavascriptInterface
    public final void errorFromJs(String error) {
        error.getClass();
        Toast.makeText(this, error, 1).show();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(android.R.id.content);
        viewFindViewById.getClass();
        this.parentContainer = (ViewGroup) viewFindViewById;
        this.webView = new WebView(this);
        setSettingsForWebView();
        setWebViewClientForMagicX();
        View view = new View(this);
        this.viewCover = view;
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view2 = this.viewCover;
        if (view2 == null) {
            t73.J("viewCover");
            throw null;
        }
        view2.setBackgroundColor(Color.parseColor("#cc000000"));
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra != null) {
            this.storefrontUrl = stringExtra;
        }
        String stringExtra2 = getIntent().getStringExtra("itemsJsonArray");
        if (stringExtra2 != null) {
            this.itemsToBeAddedToCart = new JSONArray(stringExtra2);
        }
        if (this.storefrontUrl == null && this.itemsToBeAddedToCart == null) {
            Intent intent = new Intent();
            intent.putExtra("response", new JSONObject("{\n    \"error\":{\n        \"code\":\"BAD_REQUEST_ERROR\",\n        \"description\":\"Storefront URL or Items List not provided\",\n        \"step\":\"initialization\"\n    }\n}").toString());
            setResult(99002, intent);
            finishActivity(98001);
            return;
        }
        ViewGroup viewGroup = this.parentContainer;
        if (viewGroup == null) {
            t73.J("parentContainer");
            throw null;
        }
        WebView webView = this.webView;
        if (webView == null) {
            t73.J("webView");
            throw null;
        }
        viewGroup.addView(webView);
        showHalfTransparentPage();
        WebView webView2 = this.webView;
        if (webView2 == null) {
            t73.J("webView");
            throw null;
        }
        String str = this.storefrontUrl;
        if (str != null) {
            webView2.loadUrl(str);
        } else {
            t73.J("storefrontUrl");
            throw null;
        }
    }

    private final void handleShouldInterceptRequest(String url) {
    }
}
