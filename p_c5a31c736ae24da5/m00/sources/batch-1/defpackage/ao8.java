package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ao8 extends i4 {
    public static final Parcelable.Creator<ao8> CREATOR = new j98(23);
    public final String x;
    public final long y;
    public final int z;

    public ao8(long j, String str, int i) {
        this.x = str;
        this.y = j;
        this.z = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.c1(parcel, 1, this.x);
        q58.g1(parcel, 2, 8);
        parcel.writeLong(this.y);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z);
        q58.i1(parcel, iH1);
    }
}
