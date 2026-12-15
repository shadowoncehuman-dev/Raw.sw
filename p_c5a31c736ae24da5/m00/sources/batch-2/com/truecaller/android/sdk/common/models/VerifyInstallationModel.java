package com.truecaller.android.sdk.common.models;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class VerifyInstallationModel {

    @ak6("countryCodeName")
    private final String mCountryCodeName;

    @ak6("phoneNumber")
    private final String mPhoneNumber;

    @ak6("secretToken")
    public final String mSecretToken;

    @ak6("verificationToken")
    private final String mVerificationToken;

    public VerifyInstallationModel(String str, String str2, String str3, String str4) {
        this.mVerificationToken = str;
        this.mPhoneNumber = str2;
        this.mCountryCodeName = str3;
        this.mSecretToken = str4;
    }
}
