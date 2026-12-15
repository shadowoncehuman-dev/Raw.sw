package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rm1 implements Comparator, Parcelable {
    public static final Parcelable.Creator<rm1> CREATOR = new ia8(12);
    public final int A;
    public final qm1[] x;
    public int y;
    public final String z;

    public rm1(Parcel parcel) {
        this.z = parcel.readString();
        qm1[] qm1VarArr = (qm1[]) parcel.createTypedArray(qm1.CREATOR);
        String str = sq7.a;
        this.x = qm1VarArr;
        this.A = qm1VarArr.length;
    }

    public final rm1 a(String str) {
        return Objects.equals(this.z, str) ? this : new rm1(str, false, this.x);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        qm1 qm1Var = (qm1) obj;
        qm1 qm1Var2 = (qm1) obj2;
        UUID uuid = a90.a;
        if (uuid.equals(qm1Var.y)) {
            return uuid.equals(qm1Var2.y) ? 0 : 1;
        }
        return qm1Var.y.compareTo(qm1Var2.y);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rm1.class == obj.getClass()) {
            rm1 rm1Var = (rm1) obj;
            if (Objects.equals(this.z, rm1Var.z) && Arrays.equals(this.x, rm1Var.x)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.y == 0) {
            String str = this.z;
            this.y = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.x);
        }
        return this.y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.z);
        parcel.writeTypedArray(this.x, 0);
    }

    public rm1(qm1... qm1VarArr) {
        this(null, true, qm1VarArr);
    }

    public rm1(String str, boolean z, qm1... qm1VarArr) {
        this.z = str;
        qm1VarArr = z ? (qm1[]) qm1VarArr.clone() : qm1VarArr;
        this.x = qm1VarArr;
        this.A = qm1VarArr.length;
        Arrays.sort(qm1VarArr, this);
    }

    public rm1(String str, ArrayList arrayList) {
        this(str, false, (qm1[]) arrayList.toArray(new qm1[0]));
    }
}
