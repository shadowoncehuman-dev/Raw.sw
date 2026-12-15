package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q47 extends View.BaseSavedState {
    public static final Parcelable.Creator<q47> CREATOR = new cg4(18);
    public final boolean x;

    public q47(Parcel parcel) {
        super(parcel);
        this.x = parcel.readByte() != 0;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
    }

    public q47(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.x = z;
    }
}
