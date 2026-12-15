package com.razorpay;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RzpPluginCompatibilityResponse {
    private String __l1_;
    private boolean l$1_I$l$;

    public RzpPluginCompatibilityResponse(boolean z, String str) {
        this.l$1_I$l$ = z;
        this.__l1_ = str;
    }

    public String getErrorMessage() {
        String str = this.__l1_;
        return str == null ? "" : str;
    }

    public boolean isCompatible() {
        return this.l$1_I$l$;
    }
}
