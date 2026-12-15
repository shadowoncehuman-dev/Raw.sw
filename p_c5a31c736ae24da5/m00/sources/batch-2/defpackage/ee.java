package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ee extends i4 {
    public static final ee A;
    public static final Parcelable.Creator<ee> CREATOR = ia8.b;
    public final hn0 x;
    public final boolean y;
    public boolean z;

    static {
        ee eeVar = new ee(null, false);
        eeVar.z = false;
        A = eeVar;
    }

    public ee(hn0 hn0Var, boolean z) {
        this.x = hn0Var;
        this.y = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ee)) {
            return false;
        }
        ee eeVar = (ee) obj;
        return ek8.n(this.x, eeVar.x) && this.z == eeVar.z && this.y == eeVar.y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, Boolean.valueOf(this.z), Boolean.valueOf(this.y)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.x);
        return pa3.n(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.z) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iH1 = q58.h1(parcel, 20293);
        q58.b1(parcel, 1, this.x, i);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y ? 1 : 0);
        q58.i1(parcel, iH1);
    }
}
