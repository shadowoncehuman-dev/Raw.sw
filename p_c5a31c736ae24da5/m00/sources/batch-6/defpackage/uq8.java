package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uq8 extends i4 {
    public static final Parcelable.Creator<uq8> CREATOR = new j98(29);
    public final String A;
    public final long B;
    public final long C;
    public final String D;
    public final boolean E;
    public final boolean F;
    public final long G;
    public final String H;
    public final long I;
    public final int J;
    public final boolean K;
    public final boolean L;
    public final Boolean M;
    public final long N;
    public final List O;
    public final String P;
    public final String Q;
    public final String R;
    public final boolean S;
    public final long T;
    public final int U;
    public final String V;
    public final int W;
    public final long X;
    public final String Y;
    public final String Z;
    public final long a0;
    public final int b0;
    public final String x;
    public final String y;
    public final String z;

    public uq8(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, List list, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4) {
        lq7.i(str);
        this.x = str;
        this.y = true == TextUtils.isEmpty(str2) ? null : str2;
        this.z = str3;
        this.G = j;
        this.A = str4;
        this.B = j2;
        this.C = j3;
        this.D = str5;
        this.E = z;
        this.F = z2;
        this.H = str6;
        this.I = j4;
        this.J = i;
        this.K = z3;
        this.L = z4;
        this.M = bool;
        this.N = j5;
        this.O = list;
        this.P = str7;
        this.Q = str8;
        this.R = str9;
        this.S = z5;
        this.T = j6;
        this.U = i2;
        this.V = str10;
        this.W = i3;
        this.X = j7;
        this.Y = str11;
        this.Z = str12;
        this.a0 = j8;
        this.b0 = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.c1(parcel, 2, this.x);
        q58.c1(parcel, 3, this.y);
        q58.c1(parcel, 4, this.z);
        q58.c1(parcel, 5, this.A);
        q58.g1(parcel, 6, 8);
        parcel.writeLong(this.B);
        q58.g1(parcel, 7, 8);
        parcel.writeLong(this.C);
        q58.c1(parcel, 8, this.D);
        q58.g1(parcel, 9, 4);
        parcel.writeInt(this.E ? 1 : 0);
        q58.g1(parcel, 10, 4);
        parcel.writeInt(this.F ? 1 : 0);
        q58.g1(parcel, 11, 8);
        parcel.writeLong(this.G);
        q58.c1(parcel, 12, this.H);
        q58.g1(parcel, 14, 8);
        parcel.writeLong(this.I);
        q58.g1(parcel, 15, 4);
        parcel.writeInt(this.J);
        q58.g1(parcel, 16, 4);
        parcel.writeInt(this.K ? 1 : 0);
        q58.g1(parcel, 18, 4);
        parcel.writeInt(this.L ? 1 : 0);
        Boolean bool = this.M;
        if (bool != null) {
            q58.g1(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        q58.g1(parcel, 22, 8);
        parcel.writeLong(this.N);
        List<String> list = this.O;
        if (list != null) {
            int iH2 = q58.h1(parcel, 23);
            parcel.writeStringList(list);
            q58.i1(parcel, iH2);
        }
        q58.c1(parcel, 25, this.P);
        q58.c1(parcel, 26, this.Q);
        q58.c1(parcel, 27, this.R);
        q58.g1(parcel, 28, 4);
        parcel.writeInt(this.S ? 1 : 0);
        q58.g1(parcel, 29, 8);
        parcel.writeLong(this.T);
        q58.g1(parcel, 30, 4);
        parcel.writeInt(this.U);
        q58.c1(parcel, 31, this.V);
        q58.g1(parcel, 32, 4);
        parcel.writeInt(this.W);
        q58.g1(parcel, 34, 8);
        parcel.writeLong(this.X);
        q58.c1(parcel, 35, this.Y);
        q58.c1(parcel, 36, this.Z);
        q58.g1(parcel, 37, 8);
        parcel.writeLong(this.a0);
        q58.g1(parcel, 38, 4);
        parcel.writeInt(this.b0);
        q58.i1(parcel, iH1);
    }

    public uq8(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, ArrayList arrayList, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4) {
        this.x = str;
        this.y = str2;
        this.z = str3;
        this.G = j3;
        this.A = str4;
        this.B = j;
        this.C = j2;
        this.D = str5;
        this.E = z;
        this.F = z2;
        this.H = str6;
        this.I = j4;
        this.J = i;
        this.K = z3;
        this.L = z4;
        this.M = bool;
        this.N = j5;
        this.O = arrayList;
        this.P = str7;
        this.Q = str8;
        this.R = str9;
        this.S = z5;
        this.T = j6;
        this.U = i2;
        this.V = str10;
        this.W = i3;
        this.X = j7;
        this.Y = str11;
        this.Z = str12;
        this.a0 = j8;
        this.b0 = i4;
    }
}
