package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pv implements Parcelable {
    public static final Parcelable.Creator<pv> CREATOR = new ia8(4);
    public final int[] A;
    public final int B;
    public final String C;
    public final int D;
    public final int E;
    public final CharSequence F;
    public final int G;
    public final CharSequence H;
    public final ArrayList I;
    public final ArrayList J;
    public final boolean K;
    public final int[] x;
    public final ArrayList y;
    public final int[] z;

    public pv(ov ovVar) {
        int size = ovVar.a.size();
        this.x = new int[size * 6];
        if (!ovVar.g) {
            a66.m("Not on back stack");
            throw null;
        }
        this.y = new ArrayList(size);
        this.z = new int[size];
        this.A = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            yg2 yg2Var = (yg2) ovVar.a.get(i2);
            int i3 = i + 1;
            this.x[i] = yg2Var.a;
            ArrayList arrayList = this.y;
            uf2 uf2Var = yg2Var.b;
            arrayList.add(uf2Var != null ? uf2Var.B : null);
            int[] iArr = this.x;
            iArr[i3] = yg2Var.c ? 1 : 0;
            iArr[i + 2] = yg2Var.d;
            iArr[i + 3] = yg2Var.e;
            int i4 = i + 5;
            iArr[i + 4] = yg2Var.f;
            i += 6;
            iArr[i4] = yg2Var.g;
            this.z[i2] = yg2Var.h.ordinal();
            this.A[i2] = yg2Var.i.ordinal();
        }
        this.B = ovVar.f;
        this.C = ovVar.i;
        this.D = ovVar.t;
        this.E = ovVar.j;
        this.F = ovVar.k;
        this.G = ovVar.l;
        this.H = ovVar.m;
        this.I = ovVar.n;
        this.J = ovVar.o;
        this.K = ovVar.p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.x);
        parcel.writeStringList(this.y);
        parcel.writeIntArray(this.z);
        parcel.writeIntArray(this.A);
        parcel.writeInt(this.B);
        parcel.writeString(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        TextUtils.writeToParcel(this.F, parcel, 0);
        parcel.writeInt(this.G);
        TextUtils.writeToParcel(this.H, parcel, 0);
        parcel.writeStringList(this.I);
        parcel.writeStringList(this.J);
        parcel.writeInt(this.K ? 1 : 0);
    }

    public pv(Parcel parcel) {
        this.x = parcel.createIntArray();
        this.y = parcel.createStringArrayList();
        this.z = parcel.createIntArray();
        this.A = parcel.createIntArray();
        this.B = parcel.readInt();
        this.C = parcel.readString();
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.F = (CharSequence) creator.createFromParcel(parcel);
        this.G = parcel.readInt();
        this.H = (CharSequence) creator.createFromParcel(parcel);
        this.I = parcel.createStringArrayList();
        this.J = parcel.createStringArrayList();
        this.K = parcel.readInt() != 0;
    }
}
