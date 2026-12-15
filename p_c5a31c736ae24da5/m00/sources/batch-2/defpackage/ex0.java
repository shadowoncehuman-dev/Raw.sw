package defpackage;

import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ex0 extends ox0 implements Parcelable {
    public static final Parcelable.Creator<ex0> CREATOR = new ia8(8);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable((Uri) this.z, i);
        parcel.writeParcelable((Uri) this.A, i);
        parcel.writeSerializable((Exception) this.B);
        parcel.writeFloatArray((float[]) this.C);
        parcel.writeParcelable((Rect) this.D, i);
        parcel.writeParcelable((Rect) this.E, i);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
    }
}
