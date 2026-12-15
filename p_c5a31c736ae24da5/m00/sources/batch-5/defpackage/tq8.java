package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tq8 extends i4 {
    public static final Parcelable.Creator<tq8> CREATOR = new j98(28);
    public final int A;
    public final long B;
    public final boolean x;
    public final String y;
    public final int z;

    public tq8(boolean z, String str, int i, int i2, long j) {
        this.x = z;
        this.y = str;
        this.z = a51.y(i) - 1;
        this.A = q58.f1(i2) - 1;
        this.B = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x ? 1 : 0);
        q58.c1(parcel, 2, this.y);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z);
        q58.g1(parcel, 4, 4);
        parcel.writeInt(this.A);
        q58.g1(parcel, 5, 8);
        parcel.writeLong(this.B);
        q58.i1(parcel, iH1);
    }
}
