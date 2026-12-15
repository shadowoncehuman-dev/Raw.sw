package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k98 extends i4 {
    public static final Parcelable.Creator<k98> CREATOR = new j98(1);
    public final boolean A;
    public final boolean B;
    public final int x;
    public final IBinder y;
    public final xp0 z;

    public k98(int i, IBinder iBinder, xp0 xp0Var, boolean z, boolean z2) {
        this.x = i;
        this.y = iBinder;
        this.z = xp0Var;
        this.A = z;
        this.B = z2;
    }

    public final boolean equals(Object obj) {
        Object kr8Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k98)) {
            return false;
        }
        k98 k98Var = (k98) obj;
        if (!this.z.equals(k98Var.z)) {
            return false;
        }
        Object kr8Var2 = null;
        IBinder iBinder = this.y;
        if (iBinder == null) {
            kr8Var = null;
        } else {
            int i = g6.h;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            kr8Var = iInterfaceQueryLocalInterface instanceof tv2 ? (tv2) iInterfaceQueryLocalInterface : new kr8(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
        }
        IBinder iBinder2 = k98Var.y;
        if (iBinder2 != null) {
            int i2 = g6.h;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            kr8Var2 = iInterfaceQueryLocalInterface2 instanceof tv2 ? (tv2) iInterfaceQueryLocalInterface2 : new kr8(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 2);
        }
        return ek8.n(kr8Var, kr8Var2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.a1(parcel, 2, this.y);
        q58.b1(parcel, 3, this.z, i);
        q58.g1(parcel, 4, 4);
        parcel.writeInt(this.A ? 1 : 0);
        q58.g1(parcel, 5, 4);
        parcel.writeInt(this.B ? 1 : 0);
        q58.i1(parcel, iH1);
    }
}
