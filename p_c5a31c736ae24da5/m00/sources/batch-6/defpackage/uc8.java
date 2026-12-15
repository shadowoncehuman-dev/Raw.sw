package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uc8 extends i4 {
    public static final Parcelable.Creator<uc8> CREATOR = new j98(14);
    public final long A;
    public final String x;
    public final sc8 y;
    public final String z;

    public uc8(uc8 uc8Var, long j) {
        lq7.l(uc8Var);
        this.x = uc8Var.x;
        this.y = uc8Var.y;
        this.z = uc8Var.z;
        this.A = j;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.y);
        String str = this.z;
        int length = String.valueOf(str).length();
        String str2 = this.x;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        dr0.s(sb, "origin=", str, ",name=", str2);
        return bv0.j(sb, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        j98.b(this, parcel, i);
    }

    public uc8(String str, sc8 sc8Var, String str2, long j) {
        this.x = str;
        this.y = sc8Var;
        this.z = str2;
        this.A = j;
    }
}
