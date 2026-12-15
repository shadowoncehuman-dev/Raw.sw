package com.razorpay;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class OtpElfData {
    public static String versionKey = "otpelf_version";
    Activity activity;
    private String l$1_I$l$;

    public OtpElfData(Activity activity) {
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l$1_I$l$(final String str) {
        Owl.get(GlobalUrlConfig.instance().getOtpelfJsUrl(), new Callback() { // from class: com.razorpay.OtpElfData.2
            @Override // com.razorpay.Callback
            public void run(ResponseObject responseObject) {
                if (responseObject.getResponseResult() != null) {
                    if (!BaseUtils.storeFileInInternal(OtpElfData.this.activity, BaseUtils.getVersionedAssetName(str, CoreConfig.getInstance().getOTPElfJsFileName()), responseObject.getResponseResult())) {
                        AnalyticsUtil.trackEvent(AnalyticsEvent.OTPELF_LOCAL_SAVE_FAILED);
                        return;
                    }
                    OtpElfData.this.l$1_I$l$ = responseObject.getResponseResult();
                    BaseUtils.updateLocalVersion(OtpElfData.this.activity, OtpElfData.versionKey, str);
                }
            }
        });
    }

    public void checkForUpdates() {
        Owl.get(GlobalUrlConfig.instance().getOtpelfVersionUrl(), new Callback() { // from class: com.razorpay.OtpElfData.1
            @Override // com.razorpay.Callback
            public void run(ResponseObject responseObject) {
                if (responseObject.getResponseResult() == null) {
                    Logger.d("No version received");
                    return;
                }
                try {
                    String versionFromJsonString = BaseUtils.getVersionFromJsonString(responseObject.getResponseResult(), OtpElfData.versionKey);
                    String localVersion = BaseUtils.getLocalVersion(OtpElfData.this.activity, OtpElfData.versionKey);
                    if (localVersion.equals(versionFromJsonString)) {
                        Logger.d("OTPElf on latest version: ".concat(localVersion));
                        return;
                    }
                    Logger.d("Updating OTPElf");
                    AnalyticsUtil.trackEvent(AnalyticsEvent.OTPELF_UPDATE_CALLED);
                    OtpElfData.this.l$1_I$l$(versionFromJsonString);
                } catch (Exception unused) {
                    AnalyticsUtil.reportError(getClass().getName(), "S1", "Could not extract version from server json");
                    Logger.e("Could not extract version from server json");
                }
            }
        });
    }

    public String getOtpElfJs() {
        if (this.l$1_I$l$ == null) {
            boolean zEquals = BaseUtils.getLocalVersion(this.activity, versionKey).equals(BaseUtils.getVersionFromJsonString("{\n  \"hash\" : \"c4171614448e750850bd4daca2c7e8d1\",\n  \"magic_hash\": \"e1ff492228196aa72f4892db1e05624e\"\n}\n", versionKey));
            Activity activity = this.activity;
            if (zEquals) {
                this.l$1_I$l$ = BaseConfig.getOtpelfJsFromFile(activity, R.raw.otpelf);
            } else {
                try {
                    String fileFromInternal = BaseUtils.getFileFromInternal(activity, CoreConfig.getInstance().getOTPElfJsFileName(), versionKey);
                    this.l$1_I$l$ = fileFromInternal;
                    if (fileFromInternal.equals("")) {
                        this.l$1_I$l$ = BaseConfig.getOtpelfJsFromFile(this.activity, R.raw.otpelf);
                    }
                } catch (Exception unused) {
                    this.l$1_I$l$ = BaseConfig.getOtpelfJsFromFile(this.activity, R.raw.otpelf);
                }
            }
        }
        return this.l$1_I$l$;
    }
}
