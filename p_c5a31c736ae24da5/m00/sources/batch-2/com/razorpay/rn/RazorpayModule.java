package com.razorpay.rn;

import android.app.Activity;
import android.content.Intent;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.razorpay.Checkout;
import com.razorpay.ExternalWalletListener;
import com.razorpay.PaymentData;
import com.razorpay.PaymentResultWithDataListener;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RazorpayModule extends NativeRazorpayCheckoutSpec implements ActivityEventListener, PaymentResultWithDataListener, ExternalWalletListener {
    private final RazorpayModuleImpl implementation;
    private final ReactApplicationContext reactContext;

    public RazorpayModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        this.implementation = new RazorpayModuleImpl(reactApplicationContext);
        reactApplicationContext.addActivityEventListener(this);
    }

    @Override // com.razorpay.rn.NativeRazorpayCheckoutSpec
    public String getName() {
        return NativeRazorpayCheckoutSpec.NAME;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Checkout.handleActivityResult(getCurrentActivity(), i, i2, intent, this, this);
    }

    @Override // com.razorpay.ExternalWalletListener
    public void onExternalWalletSelected(String str, PaymentData paymentData) {
        this.implementation.onExternalWalletSelected(str, paymentData);
    }

    @Override // com.razorpay.PaymentResultWithDataListener
    public void onPaymentError(int i, String str, PaymentData paymentData) {
        this.implementation.onPaymentError(i, str, paymentData);
    }

    @Override // com.razorpay.PaymentResultWithDataListener
    public void onPaymentSuccess(String str, PaymentData paymentData) {
        this.implementation.onPaymentSuccess(str, paymentData);
    }

    @Override // com.razorpay.rn.NativeRazorpayCheckoutSpec
    public void open(ReadableMap readableMap) {
        this.implementation.open(readableMap);
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        onActivityResult(i, i2, intent);
    }

    public void onNewIntent(Intent intent) {
    }
}
