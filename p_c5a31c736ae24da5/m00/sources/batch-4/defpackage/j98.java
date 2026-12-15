package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j98 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ j98(int i) {
        this.a = i;
    }

    public static void a(xm2 xm2Var, Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        int i2 = xm2Var.x;
        q58.g1(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = xm2Var.y;
        q58.g1(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = xm2Var.z;
        q58.g1(parcel, 3, 4);
        parcel.writeInt(i4);
        q58.c1(parcel, 4, xm2Var.A);
        q58.a1(parcel, 5, xm2Var.B);
        q58.d1(parcel, 6, xm2Var.C, i);
        q58.Z0(parcel, 7, xm2Var.D);
        q58.b1(parcel, 8, xm2Var.E, i);
        q58.d1(parcel, 10, xm2Var.F, i);
        q58.d1(parcel, 11, xm2Var.G, i);
        boolean z = xm2Var.H;
        q58.g1(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = xm2Var.I;
        q58.g1(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = xm2Var.J;
        q58.g1(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        q58.c1(parcel, 15, xm2Var.K);
        q58.i1(parcel, iH1);
    }

    public static void b(uc8 uc8Var, Parcel parcel, int i) {
        String str = uc8Var.x;
        int iH1 = q58.h1(parcel, 20293);
        q58.c1(parcel, 2, str);
        q58.b1(parcel, 3, uc8Var.y, i);
        q58.c1(parcel, 4, uc8Var.z);
        long j = uc8Var.A;
        q58.g1(parcel, 5, 8);
        parcel.writeLong(j);
        q58.i1(parcel, iH1);
    }

    public static void c(kp8 kp8Var, Parcel parcel) {
        int i = kp8Var.x;
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(i);
        q58.c1(parcel, 2, kp8Var.y);
        long j = kp8Var.z;
        q58.g1(parcel, 3, 8);
        parcel.writeLong(j);
        Long l = kp8Var.A;
        if (l != null) {
            q58.g1(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        q58.c1(parcel, 6, kp8Var.B);
        q58.c1(parcel, 7, kp8Var.C);
        Double d = kp8Var.D;
        if (d != null) {
            q58.g1(parcel, 8, 8);
            parcel.writeDouble(d.doubleValue());
        }
        q58.i1(parcel, iH1);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String strR = "";
        long jL = 0;
        int iK = 0;
        Account account = null;
        ArrayList arrayListT = null;
        String strR2 = null;
        Bundle bundleO = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        Bundle bundleO2 = null;
        Bundle bundleO3 = null;
        Intent intent = null;
        String strR6 = null;
        GoogleSignInAccount googleSignInAccount = null;
        switch (this.a) {
            case 0:
                int iA0 = xq7.a0(parcel);
                int iK2 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < iA0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iK = xq7.K(parcel, i);
                    } else if (c == 2) {
                        account = (Account) xq7.q(parcel, i, Account.CREATOR);
                    } else if (c == 3) {
                        iK2 = xq7.K(parcel, i);
                    } else if (c != 4) {
                        xq7.P(parcel, i);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) xq7.q(parcel, i, GoogleSignInAccount.CREATOR);
                    }
                }
                xq7.x(parcel, iA0);
                return new i98(iK, account, iK2, googleSignInAccount2);
            case 1:
                int iA1 = xq7.a0(parcel);
                int iK3 = 0;
                boolean zI = false;
                boolean zI2 = false;
                IBinder iBinderJ = null;
                xp0 xp0Var = null;
                while (parcel.dataPosition() < iA1) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iK3 = xq7.K(parcel, i2);
                    } else if (c2 == 2) {
                        iBinderJ = xq7.J(parcel, i2);
                    } else if (c2 == 3) {
                        xp0Var = (xp0) xq7.q(parcel, i2, xp0.CREATOR);
                    } else if (c2 == 4) {
                        zI = xq7.I(parcel, i2);
                    } else if (c2 != 5) {
                        xq7.P(parcel, i2);
                    } else {
                        zI2 = xq7.I(parcel, i2);
                    }
                }
                xq7.x(parcel, iA1);
                return new k98(iK3, iBinderJ, xp0Var, zI, zI2);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                int iA2 = xq7.a0(parcel);
                String strR7 = "";
                while (parcel.dataPosition() < iA2) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 4) {
                        strR = xq7.r(parcel, i3);
                    } else if (c3 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) xq7.q(parcel, i3, GoogleSignInAccount.CREATOR);
                    } else if (c3 != '\b') {
                        xq7.P(parcel, i3);
                    } else {
                        strR7 = xq7.r(parcel, i3);
                    }
                }
                xq7.x(parcel, iA2);
                return new SignInAccount(strR, googleSignInAccount, strR7);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                int iA3 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA3) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 1) {
                        xq7.P(parcel, i4);
                    } else {
                        iK = xq7.K(parcel, i4);
                    }
                }
                xq7.x(parcel, iA3);
                return new vm2(iK);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                int iA4 = xq7.a0(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iA4) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 2) {
                        strR6 = xq7.r(parcel, i5);
                    } else if (c4 != 5) {
                        xq7.P(parcel, i5);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) xq7.q(parcel, i5, GoogleSignInOptions.CREATOR);
                    }
                }
                xq7.x(parcel, iA4);
                return new SignInConfiguration(strR6, googleSignInOptions);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                int iA5 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA5) {
                    int i6 = parcel.readInt();
                    if (((char) i6) != 1) {
                        xq7.P(parcel, i6);
                    } else {
                        intent = (Intent) xq7.q(parcel, i6, Intent.CREATOR);
                    }
                }
                xq7.x(parcel, iA5);
                return new hk0(intent);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                int iA6 = xq7.a0(parcel);
                int iK4 = 0;
                int iK5 = 0;
                PendingIntent pendingIntent = null;
                String strR8 = null;
                Integer numValueOf = null;
                while (parcel.dataPosition() < iA6) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        iK4 = xq7.K(parcel, i7);
                    } else if (c5 == 2) {
                        iK5 = xq7.K(parcel, i7);
                    } else if (c5 == 3) {
                        pendingIntent = (PendingIntent) xq7.q(parcel, i7, PendingIntent.CREATOR);
                    } else if (c5 == 4) {
                        strR8 = xq7.r(parcel, i7);
                    } else if (c5 != 5) {
                        xq7.P(parcel, i7);
                    } else {
                        int iM = xq7.M(parcel, i7);
                        if (iM == 0) {
                            numValueOf = null;
                        } else {
                            xq7.d0(parcel, iM, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                xq7.x(parcel, iA6);
                return new xp0(iK4, iK5, pendingIntent, strR8, numValueOf);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                int iA7 = xq7.a0(parcel);
                long jL2 = 0;
                long jL3 = 0;
                int iK6 = 0;
                while (parcel.dataPosition() < iA7) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        jL2 = xq7.L(parcel, i8);
                    } else if (c6 == 2) {
                        iK6 = xq7.K(parcel, i8);
                    } else if (c6 != 3) {
                        xq7.P(parcel, i8);
                    } else {
                        jL3 = xq7.L(parcel, i8);
                    }
                }
                xq7.x(parcel, iA7);
                return new bb8(jL2, jL3, iK6);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                int iA8 = xq7.a0(parcel);
                int iK7 = 0;
                int iK8 = 0;
                int iK9 = 0;
                boolean zI3 = false;
                boolean zI4 = false;
                while (parcel.dataPosition() < iA8) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iK7 = xq7.K(parcel, i9);
                    } else if (c7 == 2) {
                        zI3 = xq7.I(parcel, i9);
                    } else if (c7 == 3) {
                        zI4 = xq7.I(parcel, i9);
                    } else if (c7 == 4) {
                        iK8 = xq7.K(parcel, i9);
                    } else if (c7 != 5) {
                        xq7.P(parcel, i9);
                    } else {
                        iK9 = xq7.K(parcel, i9);
                    }
                }
                xq7.x(parcel, iA8);
                return new l66(iK7, iK8, iK9, zI3, zI4);
            case 9:
                int iA9 = xq7.a0(parcel);
                long jL4 = 0;
                long jL5 = 0;
                long jL6 = 0;
                boolean zI5 = false;
                String strR9 = null;
                String strR10 = null;
                kp8 kp8Var = null;
                String strR11 = null;
                uc8 uc8Var = null;
                uc8 uc8Var2 = null;
                uc8 uc8Var3 = null;
                while (parcel.dataPosition() < iA9) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            strR9 = xq7.r(parcel, i10);
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            strR10 = xq7.r(parcel, i10);
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            kp8Var = (kp8) xq7.q(parcel, i10, kp8.CREATOR);
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            jL4 = xq7.L(parcel, i10);
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            zI5 = xq7.I(parcel, i10);
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            strR11 = xq7.r(parcel, i10);
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            uc8Var = (uc8) xq7.q(parcel, i10, uc8.CREATOR);
                            break;
                        case '\t':
                            jL5 = xq7.L(parcel, i10);
                            break;
                        case '\n':
                            uc8Var2 = (uc8) xq7.q(parcel, i10, uc8.CREATOR);
                            break;
                        case 11:
                            jL6 = xq7.L(parcel, i10);
                            break;
                        case '\f':
                            uc8Var3 = (uc8) xq7.q(parcel, i10, uc8.CREATOR);
                            break;
                        default:
                            xq7.P(parcel, i10);
                            break;
                    }
                }
                xq7.x(parcel, iA9);
                return new hb8(strR9, strR10, kp8Var, jL4, zI5, strR11, uc8Var, jL5, uc8Var2, jL6, uc8Var3);
            case 10:
                int iA10 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA10) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        xq7.P(parcel, i11);
                    } else {
                        bundleO3 = xq7.o(parcel, i11);
                    }
                }
                xq7.x(parcel, iA10);
                return new ub8(bundleO3);
            case 11:
                return new he8(parcel.readStrongBinder());
            case 12:
                int iA11 = xq7.a0(parcel);
                long jL7 = -1;
                boolean zI6 = false;
                int iK10 = 0;
                String strR12 = null;
                while (parcel.dataPosition() < iA11) {
                    int i12 = parcel.readInt();
                    char c8 = (char) i12;
                    if (c8 == 1) {
                        strR12 = xq7.r(parcel, i12);
                    } else if (c8 == 2) {
                        iK10 = xq7.K(parcel, i12);
                    } else if (c8 == 3) {
                        jL7 = xq7.L(parcel, i12);
                    } else if (c8 != 4) {
                        xq7.P(parcel, i12);
                    } else {
                        zI6 = xq7.I(parcel, i12);
                    }
                }
                xq7.x(parcel, iA11);
                return new v22(jL7, strR12, zI6, iK10);
            case 13:
                int iA12 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA12) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        xq7.P(parcel, i13);
                    } else {
                        bundleO2 = xq7.o(parcel, i13);
                    }
                }
                xq7.x(parcel, iA12);
                return new sc8(bundleO2);
            case 14:
                int iA13 = xq7.a0(parcel);
                long jL8 = 0;
                String strR13 = null;
                sc8 sc8Var = null;
                String strR14 = null;
                while (parcel.dataPosition() < iA13) {
                    int i14 = parcel.readInt();
                    char c9 = (char) i14;
                    if (c9 == 2) {
                        strR13 = xq7.r(parcel, i14);
                    } else if (c9 == 3) {
                        sc8Var = (sc8) xq7.q(parcel, i14, sc8.CREATOR);
                    } else if (c9 == 4) {
                        strR14 = xq7.r(parcel, i14);
                    } else if (c9 != 5) {
                        xq7.P(parcel, i14);
                    } else {
                        jL8 = xq7.L(parcel, i14);
                    }
                }
                xq7.x(parcel, iA13);
                return new uc8(strR13, sc8Var, strR14, jL8);
            case 15:
                int iA14 = xq7.a0(parcel);
                boolean zI7 = true;
                int iK11 = 0;
                int iK12 = 0;
                while (parcel.dataPosition() < iA14) {
                    int i15 = parcel.readInt();
                    char c10 = (char) i15;
                    if (c10 == 1) {
                        iK = xq7.K(parcel, i15);
                    } else if (c10 == 2) {
                        iK11 = xq7.K(parcel, i15);
                    } else if (c10 == 3) {
                        iK12 = xq7.K(parcel, i15);
                    } else if (c10 != 4) {
                        xq7.P(parcel, i15);
                    } else {
                        zI7 = xq7.I(parcel, i15);
                    }
                }
                xq7.x(parcel, iA14);
                return new hn0(iK, iK11, iK12, zI7);
            case 16:
                int iA15 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA15) {
                    int i16 = parcel.readInt();
                    char c11 = (char) i16;
                    if (c11 == 1) {
                        iK = xq7.K(parcel, i16);
                    } else if (c11 != 2) {
                        xq7.P(parcel, i16);
                    } else {
                        strR5 = xq7.r(parcel, i16);
                    }
                }
                xq7.x(parcel, iA15);
                return new Scope(iK, strR5);
            case 17:
                int iA16 = xq7.a0(parcel);
                long jL9 = 0;
                long jL10 = 0;
                boolean zI8 = false;
                Bundle bundleO4 = null;
                String strR15 = null;
                while (parcel.dataPosition() < iA16) {
                    int i17 = parcel.readInt();
                    char c12 = (char) i17;
                    if (c12 == 1) {
                        jL9 = xq7.L(parcel, i17);
                    } else if (c12 == 2) {
                        jL10 = xq7.L(parcel, i17);
                    } else if (c12 == 3) {
                        zI8 = xq7.I(parcel, i17);
                    } else if (c12 == 7) {
                        bundleO4 = xq7.o(parcel, i17);
                    } else if (c12 != '\b') {
                        xq7.P(parcel, i17);
                    } else {
                        strR15 = xq7.r(parcel, i17);
                    }
                }
                xq7.x(parcel, iA16);
                return new le8(jL9, jL10, zI8, bundleO4, strR15);
            case 18:
                int iA17 = xq7.a0(parcel);
                Intent intent2 = null;
                while (parcel.dataPosition() < iA17) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 1) {
                        iK = xq7.K(parcel, i18);
                    } else if (c13 == 2) {
                        strR4 = xq7.r(parcel, i18);
                    } else if (c13 != 3) {
                        xq7.P(parcel, i18);
                    } else {
                        intent2 = (Intent) xq7.q(parcel, i18, Intent.CREATOR);
                    }
                }
                xq7.x(parcel, iA17);
                return new me8(iK, strR4, intent2);
            case 19:
                int iA18 = xq7.a0(parcel);
                PendingIntent pendingIntent2 = null;
                xp0 xp0Var2 = null;
                while (parcel.dataPosition() < iA18) {
                    int i19 = parcel.readInt();
                    char c14 = (char) i19;
                    if (c14 == 1) {
                        iK = xq7.K(parcel, i19);
                    } else if (c14 == 2) {
                        strR3 = xq7.r(parcel, i19);
                    } else if (c14 == 3) {
                        pendingIntent2 = (PendingIntent) xq7.q(parcel, i19, PendingIntent.CREATOR);
                    } else if (c14 != 4) {
                        xq7.P(parcel, i19);
                    } else {
                        xp0Var2 = (xp0) xq7.q(parcel, i19, xp0.CREATOR);
                    }
                }
                xq7.x(parcel, iA18);
                return new Status(iK, strR3, pendingIntent2, xp0Var2);
            case 20:
                int iA19 = xq7.a0(parcel);
                v22[] v22VarArr = null;
                cq0 cq0Var = null;
                while (parcel.dataPosition() < iA19) {
                    int i20 = parcel.readInt();
                    char c15 = (char) i20;
                    if (c15 == 1) {
                        bundleO = xq7.o(parcel, i20);
                    } else if (c15 == 2) {
                        v22VarArr = (v22[]) xq7.s(parcel, i20, v22.CREATOR);
                    } else if (c15 == 3) {
                        iK = xq7.K(parcel, i20);
                    } else if (c15 != 4) {
                        xq7.P(parcel, i20);
                    } else {
                        cq0Var = (cq0) xq7.q(parcel, i20, cq0.CREATOR);
                    }
                }
                xq7.x(parcel, iA19);
                gj8 gj8Var = new gj8();
                gj8Var.x = bundleO;
                gj8Var.y = v22VarArr;
                gj8Var.z = iK;
                gj8Var.A = cq0Var;
                return gj8Var;
            case 21:
                int iA20 = xq7.a0(parcel);
                boolean zI9 = false;
                boolean zI10 = false;
                int iK13 = 0;
                l66 l66Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < iA20) {
                    int i21 = parcel.readInt();
                    switch ((char) i21) {
                        case 1:
                            l66Var = (l66) xq7.q(parcel, i21, l66.CREATOR);
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            zI9 = xq7.I(parcel, i21);
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            zI10 = xq7.I(parcel, i21);
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            int iM2 = xq7.M(parcel, i21);
                            int iDataPosition = parcel.dataPosition();
                            if (iM2 == 0) {
                                iArr = null;
                            } else {
                                int[] iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition + iM2);
                                iArr = iArrCreateIntArray;
                            }
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            iK13 = xq7.K(parcel, i21);
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iM3 = xq7.M(parcel, i21);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM3 == 0) {
                                iArr2 = null;
                            } else {
                                int[] iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iM3);
                                iArr2 = iArrCreateIntArray2;
                            }
                            break;
                        default:
                            xq7.P(parcel, i21);
                            break;
                    }
                }
                xq7.x(parcel, iA20);
                return new cq0(l66Var, zI9, zI10, iArr, iK13, iArr2);
            case 22:
                int iA21 = xq7.a0(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = xm2.L;
                v22[] v22VarArr2 = xm2.M;
                v22[] v22VarArr3 = v22VarArr2;
                int iK14 = 0;
                int iK15 = 0;
                int iK16 = 0;
                boolean zI11 = false;
                int iK17 = 0;
                boolean zI12 = false;
                String strR16 = null;
                IBinder iBinderJ2 = null;
                Account account2 = null;
                String strR17 = null;
                while (parcel.dataPosition() < iA21) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            iK14 = xq7.K(parcel, i22);
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            iK15 = xq7.K(parcel, i22);
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            iK16 = xq7.K(parcel, i22);
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            strR16 = xq7.r(parcel, i22);
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            iBinderJ2 = xq7.J(parcel, i22);
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) xq7.s(parcel, i22, Scope.CREATOR);
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            bundle = xq7.o(parcel, i22);
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            account2 = (Account) xq7.q(parcel, i22, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            xq7.P(parcel, i22);
                            break;
                        case '\n':
                            v22VarArr2 = (v22[]) xq7.s(parcel, i22, v22.CREATOR);
                            break;
                        case 11:
                            v22VarArr3 = (v22[]) xq7.s(parcel, i22, v22.CREATOR);
                            break;
                        case '\f':
                            zI11 = xq7.I(parcel, i22);
                            break;
                        case '\r':
                            iK17 = xq7.K(parcel, i22);
                            break;
                        case 14:
                            zI12 = xq7.I(parcel, i22);
                            break;
                        case 15:
                            strR17 = xq7.r(parcel, i22);
                            break;
                    }
                }
                xq7.x(parcel, iA21);
                return new xm2(iK14, iK15, iK16, strR16, iBinderJ2, scopeArr, bundle, account2, v22VarArr2, v22VarArr3, zI11, iK17, zI12, strR17);
            case 23:
                int iA22 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA22) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        strR2 = xq7.r(parcel, i23);
                    } else if (c16 == 2) {
                        jL = xq7.L(parcel, i23);
                    } else if (c16 != 3) {
                        xq7.P(parcel, i23);
                    } else {
                        iK = xq7.K(parcel, i23);
                    }
                }
                xq7.x(parcel, iA22);
                return new ao8(jL, strR2, iK);
            case 24:
                int iA23 = xq7.a0(parcel);
                long jL11 = 0;
                long jL12 = 0;
                int iK18 = 0;
                byte[] bArr = null;
                String strR18 = null;
                Bundle bundleO5 = null;
                String strR19 = null;
                while (parcel.dataPosition() < iA23) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            jL11 = xq7.L(parcel, i24);
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            int iM4 = xq7.M(parcel, i24);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iM4 == 0) {
                                bArr = null;
                            } else {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition3 + iM4);
                                bArr = bArrCreateByteArray;
                            }
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            strR18 = xq7.r(parcel, i24);
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            bundleO5 = xq7.o(parcel, i24);
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            iK18 = xq7.K(parcel, i24);
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            jL12 = xq7.L(parcel, i24);
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            strR19 = xq7.r(parcel, i24);
                            break;
                        default:
                            xq7.P(parcel, i24);
                            break;
                    }
                }
                xq7.x(parcel, iA23);
                return new go8(jL11, bArr, strR18, bundleO5, iK18, jL12, strR19);
            case 25:
                int iA24 = xq7.a0(parcel);
                while (true) {
                    ArrayList arrayList = null;
                    while (true) {
                        if (parcel.dataPosition() >= iA24) {
                            xq7.x(parcel, iA24);
                            return new jo8(arrayList);
                        }
                        int i25 = parcel.readInt();
                        if (((char) i25) != 1) {
                            xq7.P(parcel, i25);
                        } else {
                            int iM5 = xq7.M(parcel, i25);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iM5 == 0) {
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int i26 = parcel.readInt();
                            for (int i27 = 0; i27 < i26; i27++) {
                                arrayList2.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(iDataPosition4 + iM5);
                            arrayList = arrayList2;
                        }
                        break;
                    }
                }
                break;
            case 26:
                int iA25 = xq7.a0(parcel);
                while (parcel.dataPosition() < iA25) {
                    int i28 = parcel.readInt();
                    if (((char) i28) != 1) {
                        xq7.P(parcel, i28);
                    } else {
                        arrayListT = xq7.t(parcel, i28, go8.CREATOR);
                    }
                }
                xq7.x(parcel, iA25);
                return new mo8(arrayListT);
            case 27:
                int iA26 = xq7.a0(parcel);
                long jL13 = 0;
                int iK19 = 0;
                String strR20 = null;
                Long lValueOf = null;
                Float fValueOf = null;
                String strR21 = null;
                String strR22 = null;
                Double dValueOf = null;
                while (parcel.dataPosition() < iA26) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            iK19 = xq7.K(parcel, i29);
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            strR20 = xq7.r(parcel, i29);
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            jL13 = xq7.L(parcel, i29);
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            int iM6 = xq7.M(parcel, i29);
                            if (iM6 == 0) {
                                lValueOf = null;
                            } else {
                                xq7.d0(parcel, iM6, 8);
                                lValueOf = Long.valueOf(parcel.readLong());
                            }
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            int iM7 = xq7.M(parcel, i29);
                            if (iM7 == 0) {
                                fValueOf = null;
                            } else {
                                xq7.d0(parcel, iM7, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            }
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            strR21 = xq7.r(parcel, i29);
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            strR22 = xq7.r(parcel, i29);
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            int iM8 = xq7.M(parcel, i29);
                            if (iM8 == 0) {
                                dValueOf = null;
                            } else {
                                xq7.d0(parcel, iM8, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            }
                            break;
                        default:
                            xq7.P(parcel, i29);
                            break;
                    }
                }
                xq7.x(parcel, iA26);
                return new kp8(iK19, strR20, jL13, lValueOf, fValueOf, strR21, strR22, dValueOf);
            case 28:
                int iA27 = xq7.a0(parcel);
                long jL14 = -1;
                boolean zI13 = false;
                int iK20 = 0;
                int iK21 = 0;
                String strR23 = null;
                while (parcel.dataPosition() < iA27) {
                    int i30 = parcel.readInt();
                    char c17 = (char) i30;
                    if (c17 == 1) {
                        zI13 = xq7.I(parcel, i30);
                    } else if (c17 == 2) {
                        strR23 = xq7.r(parcel, i30);
                    } else if (c17 == 3) {
                        iK20 = xq7.K(parcel, i30);
                    } else if (c17 == 4) {
                        iK21 = xq7.K(parcel, i30);
                    } else if (c17 != 5) {
                        xq7.P(parcel, i30);
                    } else {
                        jL14 = xq7.L(parcel, i30);
                    }
                }
                xq7.x(parcel, iA27);
                return new tq8(zI13, strR23, iK20, iK21, jL14);
            default:
                int iA28 = xq7.a0(parcel);
                int iK22 = 100;
                long jL15 = -2147483648L;
                String strR24 = "";
                String strR25 = strR24;
                String strR26 = strR25;
                String strR27 = strR26;
                long jL16 = 0;
                long jL17 = 0;
                long jL18 = 0;
                long jL19 = 0;
                long jL20 = 0;
                long jL21 = 0;
                long jL22 = 0;
                boolean zI14 = true;
                boolean zI15 = true;
                boolean zI16 = false;
                int iK23 = 0;
                boolean zI17 = false;
                boolean zI18 = false;
                int iK24 = 0;
                int iK25 = 0;
                String strR28 = null;
                String strR29 = null;
                String strR30 = null;
                String strR31 = null;
                String strR32 = null;
                String strR33 = null;
                Boolean boolValueOf = null;
                ArrayList<String> arrayList3 = null;
                String strR34 = null;
                String strR35 = null;
                while (parcel.dataPosition() < iA28) {
                    int i31 = parcel.readInt();
                    switch ((char) i31) {
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            strR28 = xq7.r(parcel, i31);
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            strR29 = xq7.r(parcel, i31);
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            strR30 = xq7.r(parcel, i31);
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            strR31 = xq7.r(parcel, i31);
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            jL16 = xq7.L(parcel, i31);
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            jL17 = xq7.L(parcel, i31);
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            strR32 = xq7.r(parcel, i31);
                            break;
                        case '\t':
                            zI14 = xq7.I(parcel, i31);
                            break;
                        case '\n':
                            zI16 = xq7.I(parcel, i31);
                            break;
                        case 11:
                            jL15 = xq7.L(parcel, i31);
                            break;
                        case '\f':
                            strR33 = xq7.r(parcel, i31);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case 24:
                        case '!':
                        default:
                            xq7.P(parcel, i31);
                            break;
                        case 14:
                            jL18 = xq7.L(parcel, i31);
                            break;
                        case 15:
                            iK23 = xq7.K(parcel, i31);
                            break;
                        case 16:
                            zI15 = xq7.I(parcel, i31);
                            break;
                        case 18:
                            zI17 = xq7.I(parcel, i31);
                            break;
                        case 21:
                            int iM9 = xq7.M(parcel, i31);
                            if (iM9 == 0) {
                                boolValueOf = null;
                            } else {
                                xq7.d0(parcel, iM9, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            }
                            break;
                        case 22:
                            jL19 = xq7.L(parcel, i31);
                            break;
                        case 23:
                            int iM10 = xq7.M(parcel, i31);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iM10 == 0) {
                                arrayList3 = null;
                            } else {
                                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                                parcel.setDataPosition(iDataPosition5 + iM10);
                                arrayList3 = arrayListCreateStringArrayList;
                            }
                            break;
                        case 25:
                            strR24 = xq7.r(parcel, i31);
                            break;
                        case 26:
                            strR25 = xq7.r(parcel, i31);
                            break;
                        case 27:
                            strR34 = xq7.r(parcel, i31);
                            break;
                        case 28:
                            zI18 = xq7.I(parcel, i31);
                            break;
                        case 29:
                            jL20 = xq7.L(parcel, i31);
                            break;
                        case 30:
                            iK22 = xq7.K(parcel, i31);
                            break;
                        case 31:
                            strR26 = xq7.r(parcel, i31);
                            break;
                        case ' ':
                            iK24 = xq7.K(parcel, i31);
                            break;
                        case '\"':
                            jL21 = xq7.L(parcel, i31);
                            break;
                        case '#':
                            strR35 = xq7.r(parcel, i31);
                            break;
                        case '$':
                            strR27 = xq7.r(parcel, i31);
                            break;
                        case '%':
                            jL22 = xq7.L(parcel, i31);
                            break;
                        case '&':
                            iK25 = xq7.K(parcel, i31);
                            break;
                    }
                }
                xq7.x(parcel, iA28);
                return new uq8(strR28, strR29, strR30, strR31, jL16, jL17, strR32, zI14, zI16, jL15, strR33, jL18, iK23, zI15, zI17, boolValueOf, jL19, arrayList3, strR24, strR25, strR34, zI18, jL20, iK22, strR26, iK24, jL21, strR35, strR27, jL22, iK25);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new i98[i];
            case 1:
                return new k98[i];
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new SignInAccount[i];
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new vm2[i];
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return new SignInConfiguration[i];
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return new hk0[i];
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return new xp0[i];
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return new bb8[i];
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return new l66[i];
            case 9:
                return new hb8[i];
            case 10:
                return new ub8[i];
            case 11:
                return new he8[i];
            case 12:
                return new v22[i];
            case 13:
                return new sc8[i];
            case 14:
                return new uc8[i];
            case 15:
                return new hn0[i];
            case 16:
                return new Scope[i];
            case 17:
                return new le8[i];
            case 18:
                return new me8[i];
            case 19:
                return new Status[i];
            case 20:
                return new gj8[i];
            case 21:
                return new cq0[i];
            case 22:
                return new xm2[i];
            case 23:
                return new ao8[i];
            case 24:
                return new go8[i];
            case 25:
                return new jo8[i];
            case 26:
                return new mo8[i];
            case 27:
                return new kp8[i];
            case 28:
                return new tq8[i];
            default:
                return new uq8[i];
        }
    }
}
