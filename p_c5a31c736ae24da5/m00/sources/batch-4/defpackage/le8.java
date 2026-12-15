package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class le8 extends i4 {
    public static final Parcelable.Creator<le8> CREATOR = new j98(17);
    public final Bundle A;
    public final String B;
    public final long x;
    public final long y;
    public final boolean z;

    public le8(long j, long j2, boolean z, Bundle bundle, String str) {
        this.x = j;
        this.y = j2;
        this.z = z;
        this.A = bundle;
        this.B = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 8);
        parcel.writeLong(this.x);
        q58.g1(parcel, 2, 8);
        parcel.writeLong(this.y);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z ? 1 : 0);
        q58.Z0(parcel, 7, this.A);
        q58.c1(parcel, 8, this.B);
        q58.i1(parcel, iH1);
    }
}
