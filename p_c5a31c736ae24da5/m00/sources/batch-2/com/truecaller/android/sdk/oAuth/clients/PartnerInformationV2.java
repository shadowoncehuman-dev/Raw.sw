package com.truecaller.android.sdk.oAuth.clients;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PartnerInformationV2 implements Parcelable {
    public static final Parcelable.Creator<PartnerInformationV2> CREATOR = new cg4(6);
    private static final String MIN_SDK_VERSION_FOR_ENABLING_VERSIONING = "3.2.0";
    private static final int VERSION = 0;
    private final String appFingerprint;
    private final String clientId;
    private final String codeChallenge;
    private final Locale locale;
    private final String packageName;
    private final String[] scopes;
    private final String sdkVariant;
    private final String sdkVariantVersion;
    private final String state;
    private final int theme;
    private final String trueSdkVersion;

    public PartnerInformationV2(Parcel parcel) {
        this.clientId = parcel.readString();
        this.packageName = parcel.readString();
        this.appFingerprint = parcel.readString();
        String string = parcel.readString();
        this.trueSdkVersion = string;
        this.codeChallenge = parcel.readString();
        this.locale = (Locale) parcel.readSerializable();
        this.sdkVariant = parcel.readString();
        this.sdkVariantVersion = parcel.readString();
        this.scopes = parcel.createStringArray();
        this.state = parcel.readString();
        if (string == null || !isEqualOrGreater(string)) {
            this.theme = 0;
        } else if (parcel.readInt() >= 0) {
            this.theme = parcel.readInt();
        } else {
            this.theme = 0;
        }
    }

    private boolean isEqualOrGreater(String str) {
        return str.compareTo(MIN_SDK_VERSION_FOR_ENABLING_VERSIONING) >= 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppFingerprint() {
        return this.appFingerprint;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getCodeChallenge() {
        return this.codeChallenge;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String[] getScopes() {
        return this.scopes;
    }

    public String getSdkVariant() {
        return this.sdkVariant;
    }

    public String getSdkVariantVersion() {
        return this.sdkVariantVersion;
    }

    public String getState() {
        return this.state;
    }

    public int getTheme() {
        return this.theme;
    }

    public String getTrueSdkVersion() {
        return this.trueSdkVersion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.clientId);
        parcel.writeString(this.packageName);
        parcel.writeString(this.appFingerprint);
        parcel.writeString(this.trueSdkVersion);
        parcel.writeString(this.codeChallenge);
        parcel.writeSerializable(this.locale);
        parcel.writeString(this.sdkVariant);
        parcel.writeString(this.sdkVariantVersion);
        parcel.writeStringArray(this.scopes);
        parcel.writeString(this.state);
        if (isEqualOrGreater(this.trueSdkVersion)) {
            parcel.writeInt(0);
            parcel.writeInt(this.theme);
        }
    }

    public PartnerInformationV2(String str, String str2, String str3, String str4, Locale locale, String str5, String str6, String str7, String[] strArr, String str8, int i) {
        this.clientId = str2;
        this.packageName = str3;
        this.appFingerprint = str4;
        this.trueSdkVersion = str;
        this.codeChallenge = str7;
        this.locale = locale;
        this.sdkVariant = str5;
        this.sdkVariantVersion = str6;
        this.scopes = strArr;
        this.state = str8;
        this.theme = i;
    }
}
