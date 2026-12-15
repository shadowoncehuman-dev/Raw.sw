package com.razorpay;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class AnalyticsProperty {
    Scope scope;
    Object value;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public enum Scope {
        PAYMENT,
        ORDER
    }

    public AnalyticsProperty(int i, Scope scope) {
        this.value = Integer.valueOf(i);
        this.scope = scope;
    }

    public AnalyticsProperty(long j, Scope scope) {
        this.value = Long.valueOf(j);
        this.scope = scope;
    }

    public AnalyticsProperty(String str, Scope scope) {
        this.value = str;
        this.scope = scope;
    }

    public AnalyticsProperty(boolean z, Scope scope) {
        this.value = Boolean.valueOf(z);
        this.scope = scope;
    }

    public AnalyticsProperty(JSONObject jSONObject, Scope scope) {
        this.value = jSONObject;
        this.scope = scope;
    }
}
