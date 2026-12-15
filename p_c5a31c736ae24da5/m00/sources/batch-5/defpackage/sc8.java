package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sc8 extends i4 implements Iterable {
    public static final Parcelable.Creator<sc8> CREATOR = new j98(13);
    public final Bundle x;

    public sc8(Bundle bundle) {
        this.x = bundle;
    }

    public final Object b(String str) {
        return this.x.get(str);
    }

    public final Double c() {
        return Double.valueOf(this.x.getDouble("value"));
    }

    public final String d() {
        return this.x.getString("currency");
    }

    public final Bundle f() {
        return new Bundle(this.x);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gm7(this);
    }

    public final String toString() {
        return this.x.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.Z0(parcel, 2, f());
        q58.i1(parcel, iH1);
    }
}
