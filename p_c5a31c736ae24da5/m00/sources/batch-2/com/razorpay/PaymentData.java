package com.razorpay;

import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PaymentData implements Serializable {
    private JSONObject data = new JSONObject();
    private String externalWallet;
    private String orderId;
    private String paymentId;
    private String signature;
    private String userContact;
    private String userEmail;

    public JSONObject getData() {
        return this.data;
    }

    public String getExternalWallet() {
        return this.externalWallet;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPaymentId() {
        return this.paymentId;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getUserContact() {
        return this.userContact;
    }

    public String getUserEmail() {
        return this.userEmail;
    }

    public void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public void setExternalWallet(String str) {
        this.externalWallet = str;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setPaymentId(String str) {
        this.paymentId = str;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setUserContact(String str) {
        this.userContact = str;
    }

    public void setUserEmail(String str) {
        this.userEmail = str;
    }
}
