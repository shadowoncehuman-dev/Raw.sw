package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r07 implements Comparable, Parcelable {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final Parcelable.Creator<r07> CREATOR = new cg4(17);
    public final int x;
    public final int y;
    public final int z;

    static {
        String str = sq7.a;
        A = Integer.toString(0, 36);
        B = Integer.toString(1, 36);
        C = Integer.toString(2, 36);
    }

    public r07(Parcel parcel) {
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r07 r07Var = (r07) obj;
        int i = this.x - r07Var.x;
        return (i == 0 && (i = this.y - r07Var.y) == 0) ? this.z - r07Var.z : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r07.class == obj.getClass()) {
            r07 r07Var = (r07) obj;
            if (this.x == r07Var.x && this.y == r07Var.y && this.z == r07Var.z) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.x * 31) + this.y) * 31) + this.z;
    }

    public final String toString() {
        return this.x + "." + this.y + "." + this.z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
    }

    public r07(int i, int i2, int i3) {
        this.x = i;
        this.y = i2;
        this.z = i3;
    }
}
