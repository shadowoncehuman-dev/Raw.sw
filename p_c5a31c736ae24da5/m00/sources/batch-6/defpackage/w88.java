package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w88 extends i4 implements b56 {
    public static final Parcelable.Creator<w88> CREATOR = new cg4(27);
    public final List x;
    public final String y;

    public w88(String str, ArrayList arrayList) {
        this.x = arrayList;
        this.y = str;
    }

    public final Status a() {
        return this.y != null ? Status.B : Status.F;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        List<String> list = this.x;
        if (list != null) {
            int iH2 = q58.h1(parcel, 1);
            parcel.writeStringList(list);
            q58.i1(parcel, iH2);
        }
        q58.c1(parcel, 2, this.y);
        q58.i1(parcel, iH1);
    }
}
