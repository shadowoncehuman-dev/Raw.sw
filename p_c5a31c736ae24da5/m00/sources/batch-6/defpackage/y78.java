package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y78 extends i4 implements b56 {
    public static final Parcelable.Creator<y78> CREATOR = new cg4(24);
    public final int x;
    public final int y;
    public final Intent z;

    public y78(int i, int i2, Intent intent) {
        this.x = i;
        this.y = i2;
        this.z = intent;
    }

    public final Status a() {
        return this.y == 0 ? Status.B : Status.F;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.g1(parcel, 2, 4);
        parcel.writeInt(this.y);
        q58.b1(parcel, 3, this.z, i);
        q58.i1(parcel, iH1);
    }
}
