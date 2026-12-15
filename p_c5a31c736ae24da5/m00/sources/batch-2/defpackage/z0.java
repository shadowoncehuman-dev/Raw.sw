package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class z0 implements Parcelable {
    public final Parcelable x;
    public static final x0 y = new x0();
    public static final Parcelable.Creator<z0> CREATOR = new y0(0);

    public z0(Parcelable parcelable) {
        if (parcelable != null) {
            this.x = parcelable == y ? null : parcelable;
        } else {
            p70.s("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.x, i);
    }

    public z0() {
        this.x = null;
    }

    public z0(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.x = parcelable == null ? y : parcelable;
    }
}
