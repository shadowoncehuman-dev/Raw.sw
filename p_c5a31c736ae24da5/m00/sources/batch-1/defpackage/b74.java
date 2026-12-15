package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b74 implements Parcelable {
    public static final Parcelable.Creator<b74> CREATOR = new ia8(26);
    public final g54 x;
    public final long y;
    public MediaSession.QueueItem z;

    public b74(g54 g54Var, long j) {
        if (j == -1) {
            p70.s("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.x = g54Var;
        this.y = j;
        this.z = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.x);
        sb.append(", Id=");
        return pa3.m(sb, this.y, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.x.writeToParcel(parcel, i);
        parcel.writeLong(this.y);
    }

    public b74(Parcel parcel) {
        this.x = (g54) g54.CREATOR.createFromParcel(parcel);
        this.y = parcel.readLong();
    }
}
