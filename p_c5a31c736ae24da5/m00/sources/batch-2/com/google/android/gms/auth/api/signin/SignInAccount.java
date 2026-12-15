package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.q58;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SignInAccount extends i4 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new j98(2);
    public final String x;
    public final GoogleSignInAccount y;
    public final String z;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.y = googleSignInAccount;
        lq7.j(str, "8.3 and 8.4 SDKs require non-null email");
        this.x = str;
        lq7.j(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.z = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.c1(parcel, 4, this.x);
        q58.b1(parcel, 7, this.y, i);
        q58.c1(parcel, 8, this.z);
        q58.i1(parcel, iH1);
    }
}
