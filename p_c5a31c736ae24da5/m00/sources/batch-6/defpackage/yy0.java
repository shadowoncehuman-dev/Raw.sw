package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yy0 implements Parcelable {
    public static final Parcelable.Creator<yy0> CREATOR = new ia8(10);
    public final String A;
    public final int B;
    public final int C;
    public final int D;
    public final int x;
    public final int y;
    public final String z;

    public yy0(Parcel parcel) {
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readString();
        this.A = parcel.readString();
        this.D = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeString(this.z);
        parcel.writeString(this.A);
        parcel.writeInt(this.D);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
    }

    public yy0(int i, int i2, String str, String str2, int i3, int i4, int i5) {
        this.x = i;
        this.y = i2;
        this.z = str;
        this.A = str2;
        this.D = i3;
        this.B = i4;
        this.C = i5;
    }
}
