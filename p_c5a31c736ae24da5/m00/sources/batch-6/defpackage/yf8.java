package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yf8 extends w78 implements bg8 {
    public yf8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 3);
    }

    public final List A(String str, String str2, uq8 uq8Var) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        yc8.b(parcelI, uq8Var);
        Parcel parcelF = f(parcelI, 16);
        ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(hb8.CREATOR);
        parcelF.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void B(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 18);
    }

    public final List D(String str, String str2, boolean z, uq8 uq8Var) {
        Parcel parcelI = I();
        parcelI.writeString(str);
        parcelI.writeString(str2);
        ClassLoader classLoader = yc8.a;
        parcelI.writeInt(z ? 1 : 0);
        yc8.b(parcelI, uq8Var);
        Parcel parcelF = f(parcelI, 14);
        ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(kp8.CREATOR);
        parcelF.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void F(Bundle bundle, uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, bundle);
        yc8.b(parcelI, uq8Var);
        J(parcelI, 19);
    }

    public final void H(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 27);
    }

    public final void c(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 6);
    }

    public final void h(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 26);
    }

    public final void i(kp8 kp8Var, uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, kp8Var);
        yc8.b(parcelI, uq8Var);
        J(parcelI, 2);
    }

    public final void k(long j, String str, String str2, String str3) {
        Parcel parcelI = I();
        parcelI.writeLong(j);
        parcelI.writeString(str);
        parcelI.writeString(str2);
        parcelI.writeString(str3);
        J(parcelI, 10);
    }

    public final void l(uq8 uq8Var, bb8 bb8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        yc8.b(parcelI, bb8Var);
        J(parcelI, 30);
    }

    public final byte[] m(String str, uc8 uc8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uc8Var);
        parcelI.writeString(str);
        Parcel parcelF = f(parcelI, 9);
        byte[] bArrCreateByteArray = parcelF.createByteArray();
        parcelF.recycle();
        return bArrCreateByteArray;
    }

    public final void n(uc8 uc8Var, uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uc8Var);
        yc8.b(parcelI, uq8Var);
        J(parcelI, 1);
    }

    public final void o(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 4);
    }

    public final List p(String str, String str2, String str3) {
        Parcel parcelI = I();
        parcelI.writeString(null);
        parcelI.writeString(str2);
        parcelI.writeString(str3);
        Parcel parcelF = f(parcelI, 17);
        ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(hb8.CREATOR);
        parcelF.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void q(hb8 hb8Var, uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, hb8Var);
        yc8.b(parcelI, uq8Var);
        J(parcelI, 12);
    }

    public final List r(String str, String str2, boolean z, String str3) {
        Parcel parcelI = I();
        parcelI.writeString(null);
        parcelI.writeString(str2);
        parcelI.writeString(str3);
        ClassLoader classLoader = yc8.a;
        parcelI.writeInt(z ? 1 : 0);
        Parcel parcelF = f(parcelI, 15);
        ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(kp8.CREATOR);
        parcelF.recycle();
        return arrayListCreateTypedArrayList;
    }

    public final void s(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 25);
    }

    public final void t(uq8 uq8Var, jo8 jo8Var, hg8 hg8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        yc8.b(parcelI, jo8Var);
        yc8.c(parcelI, hg8Var);
        J(parcelI, 29);
    }

    public final void u(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        J(parcelI, 20);
    }

    public final String v(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        Parcel parcelF = f(parcelI, 11);
        String string = parcelF.readString();
        parcelF.recycle();
        return string;
    }

    public final ub8 x(uq8 uq8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        Parcel parcelF = f(parcelI, 21);
        ub8 ub8Var = (ub8) yc8.a(parcelF, ub8.CREATOR);
        parcelF.recycle();
        return ub8Var;
    }

    public final void y(uq8 uq8Var, Bundle bundle, eg8 eg8Var) {
        Parcel parcelI = I();
        yc8.b(parcelI, uq8Var);
        yc8.b(parcelI, bundle);
        yc8.c(parcelI, eg8Var);
        J(parcelI, 31);
    }
}
