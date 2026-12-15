package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class go8 extends i4 {
    public static final Parcelable.Creator<go8> CREATOR = new j98(24);
    public final Bundle A;
    public final int B;
    public final long C;
    public String D;
    public final long x;
    public byte[] y;
    public final String z;

    public go8(long j, byte[] bArr, String str, Bundle bundle, int i, long j2, String str2) {
        this.x = j;
        this.y = bArr;
        this.z = str;
        this.A = bundle;
        this.B = i;
        this.C = j2;
        this.D = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 8);
        parcel.writeLong(this.x);
        byte[] bArr = this.y;
        if (bArr != null) {
            int iH2 = q58.h1(parcel, 2);
            parcel.writeByteArray(bArr);
            q58.i1(parcel, iH2);
        }
        q58.c1(parcel, 3, this.z);
        q58.Z0(parcel, 4, this.A);
        q58.g1(parcel, 5, 4);
        parcel.writeInt(this.B);
        q58.g1(parcel, 6, 8);
        parcel.writeLong(this.C);
        q58.c1(parcel, 7, this.D);
        q58.i1(parcel, iH1);
    }
}
