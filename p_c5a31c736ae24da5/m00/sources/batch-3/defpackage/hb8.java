package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hb8 extends i4 {
    public static final Parcelable.Creator<hb8> CREATOR = new j98(9);
    public long A;
    public boolean B;
    public String C;
    public final uc8 D;
    public long E;
    public uc8 F;
    public final long G;
    public final uc8 H;
    public String x;
    public String y;
    public kp8 z;

    public hb8(hb8 hb8Var) {
        lq7.l(hb8Var);
        this.x = hb8Var.x;
        this.y = hb8Var.y;
        this.z = hb8Var.z;
        this.A = hb8Var.A;
        this.B = hb8Var.B;
        this.C = hb8Var.C;
        this.D = hb8Var.D;
        this.E = hb8Var.E;
        this.F = hb8Var.F;
        this.G = hb8Var.G;
        this.H = hb8Var.H;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.c1(parcel, 2, this.x);
        q58.c1(parcel, 3, this.y);
        q58.b1(parcel, 4, this.z, i);
        long j = this.A;
        q58.g1(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z = this.B;
        q58.g1(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        q58.c1(parcel, 7, this.C);
        q58.b1(parcel, 8, this.D, i);
        long j2 = this.E;
        q58.g1(parcel, 9, 8);
        parcel.writeLong(j2);
        q58.b1(parcel, 10, this.F, i);
        q58.g1(parcel, 11, 8);
        parcel.writeLong(this.G);
        q58.b1(parcel, 12, this.H, i);
        q58.i1(parcel, iH1);
    }

    public hb8(String str, String str2, kp8 kp8Var, long j, boolean z, String str3, uc8 uc8Var, long j2, uc8 uc8Var2, long j3, uc8 uc8Var3) {
        this.x = str;
        this.y = str2;
        this.z = kp8Var;
        this.A = j;
        this.B = z;
        this.C = str3;
        this.D = uc8Var;
        this.E = j2;
        this.F = uc8Var2;
        this.G = j3;
        this.H = uc8Var3;
    }
}
