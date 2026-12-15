package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hn0 extends i4 {
    public static final Parcelable.Creator<hn0> CREATOR = new j98(15);
    public final boolean A;
    public final int x;
    public final int y;
    public final int z;

    public hn0(int i, int i2, int i3, boolean z) {
        this.x = i;
        this.y = i2;
        this.z = i3;
        this.A = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hn0)) {
            return false;
        }
        hn0 hn0Var = (hn0) obj;
        return this.x == hn0Var.x && this.y == hn0Var.y && this.z == hn0Var.z && this.A == hn0Var.A;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.x), Integer.valueOf(this.y), Integer.valueOf(this.z), Boolean.valueOf(this.A)});
    }

    public final String toString() {
        int i = this.x;
        int length = String.valueOf(i).length();
        int i2 = this.y;
        int length2 = String.valueOf(i2).length();
        int i3 = this.z;
        int length3 = String.valueOf(i3).length();
        boolean z = this.A;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i);
        sb.append(", dataOwnerProductId=");
        sb.append(i2);
        sb.append(", processingReason=");
        sb.append(i3);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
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
        q58.g1(parcel, 4, 4);
        parcel.writeInt(this.A ? 1 : 0);
        q58.i1(parcel, iH1);
    }
}
