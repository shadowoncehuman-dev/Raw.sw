package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ud4 extends i4 {
    public static final Parcelable.Creator<ud4> CREATOR = new cg4(29);
    public final long A;
    public final long B;
    public final String C;
    public final String D;
    public final int E;
    public final int F;
    public final int x;
    public final int y;
    public final int z;

    public ud4(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.x = i;
        this.y = i2;
        this.z = i3;
        this.A = j;
        this.B = j2;
        this.C = str;
        this.D = str2;
        this.E = i4;
        this.F = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z);
        q58.g1(parcel, 4, 8);
        parcel.writeLong(this.A);
        q58.g1(parcel, 5, 8);
        parcel.writeLong(this.B);
        q58.c1(parcel, 6, this.C);
        q58.c1(parcel, 7, this.D);
        q58.g1(parcel, 8, 4);
        parcel.writeInt(this.E);
        q58.g1(parcel, 9, 4);
        parcel.writeInt(this.F);
        q58.i1(parcel, iH1);
    }
}
