package com.truecaller.android.sdk.common.models;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CreateInstallationModel {
    private static final int CLIENT_ID = 15;
    private static final String CLIENT_OS = "android";

    @ak6("airplaneModeDisabled")
    private boolean airplaneModeDisabled;

    @ak6("countryCodeName")
    public final String countryCodeName;

    @ak6("deviceId")
    public final String deviceId;

    @ak6("hasTruecaller")
    public final boolean hasTruecaller;

    @ak6("phoneNumber")
    public final String phoneNumber;

    @ak6("phonePermission")
    private boolean phonePermission;

    @ak6("requestNonce")
    public final String requestNonce;

    @ak6("simState")
    private int simState;

    @ak6("clientId")
    private final int clientId = 15;

    @ak6("osId")
    private final int osId = 15;

    @ak6("os")
    private final String os = CLIENT_OS;

    @ak6("version")
    private final String version = Build.VERSION.RELEASE;

    public CreateInstallationModel(String str, String str2, String str3, String str4, boolean z) {
        this.phoneNumber = str3;
        this.countryCodeName = str2;
        this.deviceId = str4;
        this.hasTruecaller = z;
        this.requestNonce = str;
    }

    public void setAirplaneModeDisabled(boolean z) {
        this.airplaneModeDisabled = z;
    }

    public void setPhonePermission(boolean z) {
        this.phonePermission = z;
    }

    public void setSimState(int i) {
        this.simState = i;
    }
}
