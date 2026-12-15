package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wa0 implements Parcelable {
    public static final Parcelable.Creator<wa0> CREATOR = new ia8(7);
    public final dg4 A;
    public final int B;
    public final int C;
    public final int D;
    public final dg4 x;
    public final dg4 y;
    public final q41 z;

    public wa0(dg4 dg4Var, dg4 dg4Var2, q41 q41Var, dg4 dg4Var3, int i) {
        Objects.requireNonNull(dg4Var, "start cannot be null");
        Objects.requireNonNull(dg4Var2, "end cannot be null");
        Objects.requireNonNull(q41Var, "validator cannot be null");
        this.x = dg4Var;
        this.y = dg4Var2;
        this.A = dg4Var3;
        this.B = i;
        this.z = q41Var;
        if (dg4Var3 != null && dg4Var.x.compareTo(dg4Var3.x) > 0) {
            p70.s("start Month cannot be after current Month");
            throw null;
        }
        if (dg4Var3 != null && dg4Var3.x.compareTo(dg4Var2.x) > 0) {
            p70.s("current Month cannot be after end Month");
            throw null;
        }
        if (i < 0 || i > kq7.c(null).getMaximum(7)) {
            p70.s("firstDayOfWeek is not valid");
            throw null;
        }
        this.D = dg4Var.d(dg4Var2) + 1;
        this.C = (dg4Var2.z - dg4Var.z) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa0)) {
            return false;
        }
        wa0 wa0Var = (wa0) obj;
        return this.x.equals(wa0Var.x) && this.y.equals(wa0Var.y) && Objects.equals(this.A, wa0Var.A) && this.B == wa0Var.B && this.z.equals(wa0Var.z);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.A, Integer.valueOf(this.B), this.z});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.x, 0);
        parcel.writeParcelable(this.y, 0);
        parcel.writeParcelable(this.A, 0);
        parcel.writeParcelable(this.z, 0);
        parcel.writeInt(this.B);
    }
}
