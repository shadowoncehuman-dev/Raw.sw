package defpackage;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tl5 implements Parcelable {
    public static final Parcelable.Creator<tl5> CREATOR = new cg4(10);
    public final int x;
    public final float y;
    public Rating z;

    public tl5(float f, int i) {
        this.x = i;
        this.y = f;
    }

    public static tl5 c(float f) {
        if (f >= 0.0f && f <= 100.0f) {
            return new tl5(f, 6);
        }
        q40.l("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static tl5 d(float f, int i) {
        float f2;
        if (i == 3) {
            f2 = 3.0f;
        } else if (i == 4) {
            f2 = 4.0f;
        } else {
            if (i != 5) {
                q40.l("Rating", "Invalid rating style (" + i + ") for a star rating");
                return null;
            }
            f2 = 5.0f;
        }
        if (f >= 0.0f && f <= f2) {
            return new tl5(f, i);
        }
        q40.l("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    public final float a() {
        int i = this.x;
        if ((i == 3 || i == 4 || i == 5) && b()) {
            return this.y;
        }
        return -1.0f;
    }

    public final boolean b() {
        return this.y >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.x;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.x);
        sb.append(" rating=");
        float f = this.y;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.x);
        parcel.writeFloat(this.y);
    }
}
