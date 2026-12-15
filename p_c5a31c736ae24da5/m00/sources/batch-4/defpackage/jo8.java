package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jo8 extends i4 {
    public static final Parcelable.Creator<jo8> CREATOR = new j98(25);
    public final List x;

    public jo8(ArrayList arrayList) {
        this.x = arrayList;
    }

    public static jo8 b(ol8... ol8VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(ol8VarArr[0].x));
        return new jo8(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        List list = this.x;
        if (list != null) {
            int iH2 = q58.h1(parcel, 1);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(((Integer) list.get(i2)).intValue());
            }
            q58.i1(parcel, iH2);
        }
        q58.i1(parcel, iH1);
    }
}
