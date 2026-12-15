package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hk0 extends i4 {
    public static final Parcelable.Creator<hk0> CREATOR = new j98(5);
    public final Intent x;

    public hk0(Intent intent) {
        this.x = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.b1(parcel, 1, this.x, i);
        q58.i1(parcel, iH1);
    }
}
