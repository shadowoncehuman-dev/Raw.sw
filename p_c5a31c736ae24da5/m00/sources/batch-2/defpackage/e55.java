package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e55 implements Parcelable {
    public static final Parcelable.Creator<e55> CREATOR = new cg4(9);
    public final Bundle A;
    public final String x;
    public final CharSequence y;
    public final int z;

    public e55(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.x = string;
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        charSequence.getClass();
        this.y = charSequence;
        this.z = parcel.readInt();
        this.A = parcel.readBundle(d74.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Action:mName='" + ((Object) this.y) + ", mIcon=" + this.z + ", mExtras=" + this.A;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.x);
        TextUtils.writeToParcel(this.y, parcel, i);
        parcel.writeInt(this.z);
        parcel.writeBundle(this.A);
    }

    public e55(String str, Bundle bundle, int i) {
        this.x = str;
        this.y = "";
        this.z = i;
        this.A = bundle;
    }
}
