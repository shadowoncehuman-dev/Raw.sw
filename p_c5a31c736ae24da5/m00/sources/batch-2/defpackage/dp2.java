package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dp2 extends i4 {
    public static final Parcelable.Creator<dp2> CREATOR = new cg4(22);
    public final int x;
    public final int y;
    public final Bundle z;

    public dp2(int i, int i2, Bundle bundle) {
        this.x = i;
        this.y = i2;
        this.z = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y);
        q58.Z0(parcel, 3, this.z);
        q58.i1(parcel, iH1);
    }
}
