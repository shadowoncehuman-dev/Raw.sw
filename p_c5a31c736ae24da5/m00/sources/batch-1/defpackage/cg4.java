package defpackage;

import android.accounts.Account;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.truecaller.android.sdk.PartnerInformation;
import com.truecaller.android.sdk.legacy.TrueError;
import com.truecaller.android.sdk.legacy.TrueResponse;
import com.truecaller.android.sdk.oAuth.SdkOptionsDataBundle;
import com.truecaller.android.sdk.oAuth.TcOAuthData;
import com.truecaller.android.sdk.oAuth.clients.PartnerInformationV2;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cg4 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ cg4(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundleO = null;
        xp0 xp0Var = null;
        ArrayList arrayListT = null;
        Intent intent = null;
        ArrayList arrayListT2 = null;
        Bundle bundleO2 = null;
        rx2 rx2Var = null;
        int iK = 0;
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return dg4.a(parcel.readInt(), parcel.readInt());
            case 1:
                rl4 rl4Var = new rl4();
                rl4Var.x = parcel.readInt();
                rl4Var.y = (w05) parcel.readParcelable(rl4.class.getClassLoader());
                return rl4Var;
            case 2:
                am4 am4Var = new am4(parcel);
                am4Var.x = parcel.readInt();
                return am4Var;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return new ParcelImpl(parcel);
            case 4:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.x = parcel.readInt();
                parcelableVolumeInfo.z = parcel.readInt();
                parcelableVolumeInfo.A = parcel.readInt();
                parcelableVolumeInfo.B = parcel.readInt();
                parcelableVolumeInfo.y = parcel.readInt();
                return parcelableVolumeInfo;
            case 5:
                return new PartnerInformation(parcel, 0);
            case 6:
                return new PartnerInformationV2(parcel);
            case 7:
                return new f55(parcel);
            case 8:
                return new PlaybackStateCompat(parcel);
            case 9:
                return new e55(parcel);
            case 10:
                return new tl5(parcel.readFloat(), parcel.readInt());
            case 11:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
            case 12:
                int iA0 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA0) {
                    int i = parcel.readInt();
                    if (((char) i) != 2) {
                        xq7.P(parcel, i);
                    } else {
                        bundleO = xq7.o(parcel, i);
                    }
                }
                xq7.x(parcel, iA0);
                return new i16(bundleO);
            case 13:
                d56 d56Var = new d56();
                IBinder strongBinder = parcel.readStrongBinder();
                int i2 = c56.h;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(rx2.f);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rx2)) {
                        qx2 qx2Var = new qx2();
                        qx2Var.g = strongBinder;
                        rx2Var = qx2Var;
                    } else {
                        rx2Var = (rx2) iInterfaceQueryLocalInterface;
                    }
                }
                d56Var.x = rx2Var;
                return d56Var;
            case 14:
                return new SdkOptionsDataBundle(parcel);
            case 15:
                jy6 jy6Var = new jy6();
                jy6Var.x = parcel.readInt();
                jy6Var.y = parcel.readInt();
                jy6Var.A = parcel.readInt() == 1;
                int i3 = parcel.readInt();
                if (i3 > 0) {
                    int[] iArr = new int[i3];
                    jy6Var.z = iArr;
                    parcel.readIntArray(iArr);
                }
                return jy6Var;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ky6 ky6Var = new ky6();
                ky6Var.x = parcel.readInt();
                ky6Var.y = parcel.readInt();
                int i4 = parcel.readInt();
                ky6Var.z = i4;
                if (i4 > 0) {
                    int[] iArr2 = new int[i4];
                    ky6Var.A = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i5 = parcel.readInt();
                ky6Var.B = i5;
                if (i5 > 0) {
                    int[] iArr3 = new int[i5];
                    ky6Var.C = iArr3;
                    parcel.readIntArray(iArr3);
                }
                ky6Var.E = parcel.readInt() == 1;
                ky6Var.F = parcel.readInt() == 1;
                ky6Var.G = parcel.readInt() == 1;
                ky6Var.D = parcel.readArrayList(jy6.class.getClassLoader());
                return ky6Var;
            case 17:
                return new r07(parcel);
            case 18:
                return new q47(parcel);
            case 19:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                int i6 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i6);
                while (iK != i6) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                    iK++;
                }
                return new TcOAuthData(string, string2, arrayListCreateStringArrayList, linkedHashMap);
            case 20:
                return new TrueError(parcel, 0);
            case 21:
                return new TrueResponse(parcel, 0);
            case 22:
                int iA1 = xq7.a0(parcel);
                int iK2 = 0;
                while (parcel.dataPosition() < iA1) {
                    int i7 = parcel.readInt();
                    char c = (char) i7;
                    if (c == 1) {
                        iK = xq7.K(parcel, i7);
                    } else if (c == 2) {
                        iK2 = xq7.K(parcel, i7);
                    } else if (c != 3) {
                        xq7.P(parcel, i7);
                    } else {
                        bundleO2 = xq7.o(parcel, i7);
                    }
                }
                xq7.x(parcel, iA1);
                return new dp2(iK, iK2, bundleO2);
            case 23:
                int iA2 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA2) {
                    int i8 = parcel.readInt();
                    char c2 = (char) i8;
                    if (c2 == 1) {
                        iK = xq7.K(parcel, i8);
                    } else if (c2 != 2) {
                        xq7.P(parcel, i8);
                    } else {
                        arrayListT2 = xq7.t(parcel, i8, ud4.CREATOR);
                    }
                }
                xq7.x(parcel, iA2);
                return new j87(iK, arrayListT2);
            case 24:
                int iA3 = xq7.a0(parcel);
                int iK3 = 0;
                while (parcel.dataPosition() < iA3) {
                    int i9 = parcel.readInt();
                    char c3 = (char) i9;
                    if (c3 == 1) {
                        iK = xq7.K(parcel, i9);
                    } else if (c3 == 2) {
                        iK3 = xq7.K(parcel, i9);
                    } else if (c3 != 3) {
                        xq7.P(parcel, i9);
                    } else {
                        intent = (Intent) xq7.q(parcel, i9, Intent.CREATOR);
                    }
                }
                xq7.x(parcel, iA3);
                return new y78(iK, iK3, intent);
            case 25:
                int iA4 = xq7.a0(parcel);
                long jL = 0;
                String strR = null;
                String strR2 = null;
                String strR3 = null;
                String strR4 = null;
                Uri uri = null;
                String strR5 = null;
                String strR6 = null;
                ArrayList arrayListT3 = null;
                String strR7 = null;
                String strR8 = null;
                int iK4 = 0;
                while (parcel.dataPosition() < iA4) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 1:
                            iK4 = xq7.K(parcel, i10);
                            break;
                        case 2:
                            strR = xq7.r(parcel, i10);
                            break;
                        case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                            strR2 = xq7.r(parcel, i10);
                            break;
                        case 4:
                            strR3 = xq7.r(parcel, i10);
                            break;
                        case 5:
                            strR4 = xq7.r(parcel, i10);
                            break;
                        case 6:
                            uri = (Uri) xq7.q(parcel, i10, Uri.CREATOR);
                            break;
                        case 7:
                            strR5 = xq7.r(parcel, i10);
                            break;
                        case '\b':
                            jL = xq7.L(parcel, i10);
                            break;
                        case '\t':
                            strR6 = xq7.r(parcel, i10);
                            break;
                        case '\n':
                            arrayListT3 = xq7.t(parcel, i10, Scope.CREATOR);
                            break;
                        case 11:
                            strR7 = xq7.r(parcel, i10);
                            break;
                        case '\f':
                            strR8 = xq7.r(parcel, i10);
                            break;
                        default:
                            xq7.P(parcel, i10);
                            break;
                    }
                }
                xq7.x(parcel, iA4);
                return new GoogleSignInAccount(iK4, strR, strR2, strR3, strR4, uri, strR5, jL, strR6, arrayListT3, strR7, strR8);
            case 26:
                int iA5 = xq7.a0(parcel);
                ArrayList arrayListT4 = null;
                Account account = null;
                String strR9 = null;
                String strR10 = null;
                String strR11 = null;
                int iK5 = 0;
                boolean zI = false;
                boolean zI2 = false;
                boolean zI3 = false;
                while (parcel.dataPosition() < iA5) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iK5 = xq7.K(parcel, i11);
                            break;
                        case 2:
                            arrayListT4 = xq7.t(parcel, i11, Scope.CREATOR);
                            break;
                        case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                            account = (Account) xq7.q(parcel, i11, Account.CREATOR);
                            break;
                        case 4:
                            zI = xq7.I(parcel, i11);
                            break;
                        case 5:
                            zI2 = xq7.I(parcel, i11);
                            break;
                        case 6:
                            zI3 = xq7.I(parcel, i11);
                            break;
                        case 7:
                            strR9 = xq7.r(parcel, i11);
                            break;
                        case '\b':
                            strR10 = xq7.r(parcel, i11);
                            break;
                        case '\t':
                            arrayListT = xq7.t(parcel, i11, dp2.CREATOR);
                            break;
                        case '\n':
                            strR11 = xq7.r(parcel, i11);
                            break;
                        default:
                            xq7.P(parcel, i11);
                            break;
                    }
                }
                xq7.x(parcel, iA5);
                return new GoogleSignInOptions(iK5, arrayListT4, account, zI, zI2, zI3, strR9, strR10, GoogleSignInOptions.c(arrayListT), strR11);
            case 27:
                int iA6 = xq7.a0(parcel);
                ArrayList<String> arrayList = null;
                String strR12 = null;
                while (parcel.dataPosition() < iA6) {
                    int i12 = parcel.readInt();
                    char c4 = (char) i12;
                    if (c4 == 1) {
                        int iM = xq7.M(parcel, i12);
                        int iDataPosition = parcel.dataPosition();
                        if (iM == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iM);
                            arrayList = arrayListCreateStringArrayList2;
                        }
                    } else if (c4 != 2) {
                        xq7.P(parcel, i12);
                    } else {
                        strR12 = xq7.r(parcel, i12);
                    }
                }
                xq7.x(parcel, iA6);
                return new w88(strR12, arrayList);
            case 28:
                int iA7 = xq7.a0(parcel);
                k98 k98Var = null;
                while (parcel.dataPosition() < iA7) {
                    int i13 = parcel.readInt();
                    char c5 = (char) i13;
                    if (c5 == 1) {
                        iK = xq7.K(parcel, i13);
                    } else if (c5 == 2) {
                        xp0Var = (xp0) xq7.q(parcel, i13, xp0.CREATOR);
                    } else if (c5 != 3) {
                        xq7.P(parcel, i13);
                    } else {
                        k98Var = (k98) xq7.q(parcel, i13, k98.CREATOR);
                    }
                }
                xq7.x(parcel, iA7);
                return new b98(iK, xp0Var, k98Var);
            default:
                int iA8 = xq7.a0(parcel);
                long jL2 = 0;
                long jL3 = 0;
                int iK6 = -1;
                String strR13 = null;
                String strR14 = null;
                int iK7 = 0;
                int iK8 = 0;
                int iK9 = 0;
                int iK10 = 0;
                while (parcel.dataPosition() < iA8) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iK7 = xq7.K(parcel, i14);
                            break;
                        case 2:
                            iK8 = xq7.K(parcel, i14);
                            break;
                        case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                            iK9 = xq7.K(parcel, i14);
                            break;
                        case 4:
                            jL2 = xq7.L(parcel, i14);
                            break;
                        case 5:
                            jL3 = xq7.L(parcel, i14);
                            break;
                        case 6:
                            strR13 = xq7.r(parcel, i14);
                            break;
                        case 7:
                            strR14 = xq7.r(parcel, i14);
                            break;
                        case '\b':
                            iK10 = xq7.K(parcel, i14);
                            break;
                        case '\t':
                            iK6 = xq7.K(parcel, i14);
                            break;
                        default:
                            xq7.P(parcel, i14);
                            break;
                    }
                }
                xq7.x(parcel, iA8);
                return new ud4(iK7, iK8, iK9, jL2, jL3, strR13, strR14, iK10, iK6);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new dg4[i];
            case 1:
                return new rl4[i];
            case 2:
                return new am4[i];
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return new ParcelImpl[i];
            case 4:
                return new ParcelableVolumeInfo[i];
            case 5:
                return new PartnerInformation[i];
            case 6:
                return new PartnerInformationV2[i];
            case 7:
                return new f55[i];
            case 8:
                return new PlaybackStateCompat[i];
            case 9:
                return new e55[i];
            case 10:
                return new tl5[i];
            case 11:
                return new RatingCompat[i];
            case 12:
                return new i16[i];
            case 13:
                return new d56[i];
            case 14:
                return new SdkOptionsDataBundle[i];
            case 15:
                return new jy6[i];
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return new ky6[i];
            case 17:
                return new r07[i];
            case 18:
                return new q47[i];
            case 19:
                return new TcOAuthData[i];
            case 20:
                return new TrueError[i];
            case 21:
                return new TrueResponse[i];
            case 22:
                return new dp2[i];
            case 23:
                return new j87[i];
            case 24:
                return new y78[i];
            case 25:
                return new GoogleSignInAccount[i];
            case 26:
                return new GoogleSignInOptions[i];
            case 27:
                return new w88[i];
            case 28:
                return new b98[i];
            default:
                return new ud4[i];
        }
    }
}
