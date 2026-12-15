package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v22 extends i4 {
    public static final Parcelable.Creator<v22> CREATOR = new j98(12);
    public final boolean A;
    public final String x;
    public final int y;
    public final long z;

    public v22(long j, String str, boolean z, int i) {
        this.x = str;
        this.y = i;
        this.z = j;
        this.A = z;
    }

    public final long b() {
        long j = this.z;
        return j == -1 ? this.y : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v22) {
            v22 v22Var = (v22) obj;
            if (ek8.n(this.x, v22Var.x) && b() == v22Var.b() && this.A == v22Var.A) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, Long.valueOf(b()), Boolean.valueOf(this.A)});
    }

    public final String toString() {
        be1 be1Var = new be1(25, this);
        be1Var.d(this.x, "name");
        be1Var.d(Long.valueOf(b()), "version");
        be1Var.d(Boolean.valueOf(this.A), "is_fully_rolled_out");
        return be1Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.c1(parcel, 1, this.x);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y);
        long jB = b();
        q58.g1(parcel, 3, 8);
        parcel.writeLong(jB);
        q58.g1(parcel, 4, 4);
        parcel.writeInt(this.A ? 1 : 0);
        q58.i1(parcel, iH1);
    }

    public v22(String str, long j) {
        this(j, str, false, -1);
    }
}
