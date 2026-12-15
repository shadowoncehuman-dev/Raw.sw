package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gj8 extends i4 {
    public static final Parcelable.Creator<gj8> CREATOR = new j98(20);
    public cq0 A;
    public Bundle x;
    public v22[] y;
    public int z;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.Z0(parcel, 1, this.x);
        q58.d1(parcel, 2, this.y, i);
        int i2 = this.z;
        q58.g1(parcel, 3, 4);
        parcel.writeInt(i2);
        q58.b1(parcel, 4, this.A, i);
        q58.i1(parcel, iH1);
    }
}
