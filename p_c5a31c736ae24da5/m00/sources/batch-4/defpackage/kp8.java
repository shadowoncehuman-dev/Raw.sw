package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kp8 extends i4 {
    public static final Parcelable.Creator<kp8> CREATOR = new j98(27);
    public final Long A;
    public final String B;
    public final String C;
    public final Double D;
    public final int x;
    public final String y;
    public final long z;

    public kp8(long j, Object obj, String str, String str2) {
        lq7.i(str);
        this.x = 2;
        this.y = str;
        this.z = j;
        this.C = str2;
        if (obj == null) {
            this.A = null;
            this.D = null;
            this.B = null;
            return;
        }
        if (obj instanceof Long) {
            this.A = (Long) obj;
            this.D = null;
            this.B = null;
        } else if (obj instanceof String) {
            this.A = null;
            this.D = null;
            this.B = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                p70.s("User attribute given of un-supported type");
                throw null;
            }
            this.A = null;
            this.D = (Double) obj;
            this.B = null;
        }
    }

    public final Object b() {
        Long l = this.A;
        if (l != null) {
            return l;
        }
        Double d = this.D;
        if (d != null) {
            return d;
        }
        String str = this.B;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        j98.c(this, parcel);
    }

    public kp8(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.x = i;
        this.y = str;
        this.z = j;
        this.A = l;
        this.D = i == 1 ? f != null ? Double.valueOf(f.doubleValue()) : null : d;
        this.B = str2;
        this.C = str3;
    }

    public kp8(mp8 mp8Var) {
        this(mp8Var.d, mp8Var.e, mp8Var.c, mp8Var.b);
    }
}
