package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jz0 extends Binder implements vv2 {
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = vv2.a;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        switch (i) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                parcel.readInt();
                return true;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                parcel.readString();
                return true;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                parcel2.writeNoException();
                return true;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                parcel.readString();
                parcel2.writeNoException();
                return true;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                parcel.readInt();
                parcel.readInt();
                return true;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                parcel.readString();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                parcel.readInt();
                parcel.readInt();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
