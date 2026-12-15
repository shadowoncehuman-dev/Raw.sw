package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qm1 implements Parcelable {
    public static final Parcelable.Creator<qm1> CREATOR = new ia8(13);
    public final String A;
    public final byte[] B;
    public int x;
    public final UUID y;
    public final String z;

    public qm1(Parcel parcel) {
        this.y = new UUID(parcel.readLong(), parcel.readLong());
        this.z = parcel.readString();
        String string = parcel.readString();
        String str = sq7.a;
        this.A = string;
        this.B = parcel.createByteArray();
    }

    public final boolean a(UUID uuid) {
        UUID uuid2 = a90.a;
        UUID uuid3 = this.y;
        return uuid2.equals(uuid3) || uuid.equals(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qm1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        qm1 qm1Var = (qm1) obj;
        return Objects.equals(this.z, qm1Var.z) && Objects.equals(this.A, qm1Var.A) && Objects.equals(this.y, qm1Var.y) && Arrays.equals(this.B, qm1Var.B);
    }

    public final int hashCode() {
        if (this.x == 0) {
            int iHashCode = this.y.hashCode() * 31;
            String str = this.z;
            this.x = Arrays.hashCode(this.B) + dr0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.A);
        }
        return this.x;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.y;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.z);
        parcel.writeString(this.A);
        parcel.writeByteArray(this.B);
    }

    public qm1(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.y = uuid;
        this.z = str;
        str2.getClass();
        this.A = je4.p(str2);
        this.B = bArr;
    }
}
