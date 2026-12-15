package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y0 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ y0(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return z0.y;
                }
                a66.m("superState must be null");
                return null;
            case 1:
                return new le(parcel, classLoader);
            case 2:
                return new e40(parcel, classLoader);
            case 3:
                return new zf0(parcel, classLoader);
            case 4:
                return new ku0(parcel, classLoader);
            case 5:
                return new km1(parcel, classLoader);
            case 6:
                return new t24(parcel, classLoader);
            case 7:
                return new wl4(parcel, classLoader);
            case 8:
                return new w05(parcel, classLoader);
            case 9:
                return new kx5(parcel, classLoader);
            case 10:
                return new mh6(parcel, classLoader);
            case 11:
                return new ep6(parcel, classLoader);
            case 12:
                return new g97(parcel, classLoader);
            default:
                return new hc7(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z0[i];
            case 1:
                return new le[i];
            case 2:
                return new e40[i];
            case 3:
                return new zf0[i];
            case 4:
                return new ku0[i];
            case 5:
                return new km1[i];
            case 6:
                return new t24[i];
            case 7:
                return new wl4[i];
            case 8:
                return new w05[i];
            case 9:
                return new kx5[i];
            case 10:
                return new mh6[i];
            case 11:
                return new ep6[i];
            case 12:
                return new g97[i];
            default:
                return new hc7[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return z0.y;
                }
                a66.m("superState must be null");
                return null;
            case 1:
                return new le(parcel, null);
            case 2:
                return new e40(parcel, null);
            case 3:
                return new zf0(parcel, null);
            case 4:
                return new ku0(parcel, null);
            case 5:
                return new km1(parcel, null);
            case 6:
                return new t24(parcel, null);
            case 7:
                return new wl4(parcel, null);
            case 8:
                return new w05(parcel, null);
            case 9:
                return new kx5(parcel, null);
            case 10:
                return new mh6(parcel, null);
            case 11:
                return new ep6(parcel, null);
            case 12:
                return new g97(parcel, null);
            default:
                return new hc7(parcel, null);
        }
    }
}
