package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bb8 extends i4 {
    public static final Parcelable.Creator<bb8> CREATOR = new j98(7);
    public final long x;
    public final int y;
    public final long z;

    public bb8(long j, long j2, int i) {
        this.x = j;
        this.y = i;
        this.z = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 8);
        parcel.writeLong(this.x);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y);
        q58.g1(parcel, 3, 8);
        parcel.writeLong(this.z);
        q58.i1(parcel, iH1);
    }
}
