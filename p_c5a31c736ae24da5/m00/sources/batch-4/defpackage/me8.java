package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class me8 extends i4 {
    public static final Parcelable.Creator<me8> CREATOR = new j98(18);
    public final int x;
    public final String y;
    public final Intent z;

    public me8(int i, String str, Intent intent) {
        this.x = i;
        this.y = str;
        this.z = intent;
    }

    public static me8 b(Activity activity) {
        return new me8(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me8)) {
            return false;
        }
        me8 me8Var = (me8) obj;
        return this.x == me8Var.x && Objects.equals(this.y, me8Var.y) && Objects.equals(this.z, me8Var.z);
    }

    public final int hashCode() {
        return this.x;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.c1(parcel, 2, this.y);
        q58.b1(parcel, 3, this.z, i);
        q58.i1(parcel, iH1);
    }
}
