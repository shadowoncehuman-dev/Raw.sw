package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cq0 extends i4 {
    public static final Parcelable.Creator<cq0> CREATOR = new j98(21);
    public final int[] A;
    public final int B;
    public final int[] C;
    public final l66 x;
    public final boolean y;
    public final boolean z;

    public cq0(l66 l66Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.x = l66Var;
        this.y = z;
        this.z = z2;
        this.A = iArr;
        this.B = i;
        this.C = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.b1(parcel, 1, this.x, i);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y ? 1 : 0);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z ? 1 : 0);
        int[] iArr = this.A;
        if (iArr != null) {
            int iH2 = q58.h1(parcel, 4);
            parcel.writeIntArray(iArr);
            q58.i1(parcel, iH2);
        }
        q58.g1(parcel, 5, 4);
        parcel.writeInt(this.B);
        int[] iArr2 = this.C;
        if (iArr2 != null) {
            int iH3 = q58.h1(parcel, 6);
            parcel.writeIntArray(iArr2);
            q58.i1(parcel, iH3);
        }
        q58.i1(parcel, iH1);
    }
}
