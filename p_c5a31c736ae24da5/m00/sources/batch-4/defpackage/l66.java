package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l66 extends i4 {
    public static final Parcelable.Creator<l66> CREATOR = new j98(8);
    public final int A;
    public final int B;
    public final int x;
    public final boolean y;
    public final boolean z;

    public l66(int i, int i2, int i3, boolean z, boolean z2) {
        this.x = i;
        this.y = z;
        this.z = z2;
        this.A = i2;
        this.B = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y ? 1 : 0);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z ? 1 : 0);
        q58.g1(parcel, 4, 4);
        parcel.writeInt(this.A);
        q58.g1(parcel, 5, 4);
        parcel.writeInt(this.B);
        q58.i1(parcel, iH1);
    }
}
