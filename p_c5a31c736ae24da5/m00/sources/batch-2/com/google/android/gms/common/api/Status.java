package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import defpackage.dr0;
import defpackage.ek8;
import defpackage.q58;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Status extends i4 implements b56, ReflectedParcelable {
    public final xp0 A;
    public final int x;
    public final String y;
    public final PendingIntent z;
    public static final Status B = new Status(0, null, null, null);
    public static final Status C = new Status(14, null, null, null);
    public static final Status D = new Status(8, null, null, null);
    public static final Status E = new Status(15, null, null, null);
    public static final Status F = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new j98(19);

    public Status(int i, String str, PendingIntent pendingIntent, xp0 xp0Var) {
        this.x = i;
        this.y = str;
        this.z = pendingIntent;
        this.A = xp0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.x == status.x && ek8.n(this.y, status.y) && ek8.n(this.z, status.z) && ek8.n(this.A, status.A);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.x), this.y, this.z, this.A});
    }

    public final String toString() {
        be1 be1Var = new be1(25, this);
        String strM = this.y;
        if (strM == null) {
            int i = this.x;
            switch (i) {
                case -1:
                    strM = "SUCCESS_CACHE";
                    break;
                case 0:
                    strM = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strM = dr0.m(new StringBuilder(String.valueOf(i).length() + 21), "unknown status code: ", i);
                    break;
                case 2:
                    strM = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strM = "SERVICE_DISABLED";
                    break;
                case 4:
                    strM = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strM = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strM = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strM = "NETWORK_ERROR";
                    break;
                case 8:
                    strM = "INTERNAL_ERROR";
                    break;
                case 10:
                    strM = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strM = "ERROR";
                    break;
                case 14:
                    strM = "INTERRUPTED";
                    break;
                case 15:
                    strM = "TIMEOUT";
                    break;
                case 16:
                    strM = "CANCELED";
                    break;
                case 17:
                    strM = "API_NOT_CONNECTED";
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                    strM = "DEAD_CLIENT";
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                    strM = "REMOTE_EXCEPTION";
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                    strM = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                    strM = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                    strM = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        be1Var.d(strM, "statusCode");
        be1Var.d(this.z, "resolution");
        return be1Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.c1(parcel, 2, this.y);
        q58.b1(parcel, 3, this.z, i);
        q58.b1(parcel, 4, this.A, i);
        q58.i1(parcel, iH1);
    }

    public final Status a() {
        return this;
    }
}
