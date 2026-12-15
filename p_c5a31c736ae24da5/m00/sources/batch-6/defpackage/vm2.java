package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vm2 extends i4 {
    public static final Parcelable.Creator<vm2> CREATOR = new j98(3);
    public final int x;

    public vm2(int i) {
        this.x = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vm2) {
            return ek8.n(Integer.valueOf(this.x), Integer.valueOf(((vm2) obj).x));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.x)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.i1(parcel, iH1);
    }
}
