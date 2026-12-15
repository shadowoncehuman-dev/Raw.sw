package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b98 extends i4 {
    public static final Parcelable.Creator<b98> CREATOR = new cg4(28);
    public final int x;
    public final xp0 y;
    public final k98 z;

    public b98(int i, xp0 xp0Var, k98 k98Var) {
        this.x = i;
        this.y = xp0Var;
        this.z = k98Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.b1(parcel, 2, this.y, i);
        q58.b1(parcel, 3, this.z, i);
        q58.i1(parcel, iH1);
    }
}
