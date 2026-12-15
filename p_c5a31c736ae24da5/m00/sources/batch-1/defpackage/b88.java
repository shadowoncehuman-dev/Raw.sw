package defpackage;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class b88 extends Binder implements IInterface {
    public final /* synthetic */ int g;

    public b88(String str, int i) {
        this.g = i;
        switch (i) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public abstract boolean I(int i, Parcel parcel, Parcel parcel2);

    public boolean J(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract void K(Status status);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.g;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.g) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                n88 n88Var = (n88) this;
                switch (i) {
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        i88.b(parcel);
                        break;
                    case 4:
                        i88.b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        i88.b(parcel);
                        break;
                    case 7:
                        i88.b(parcel);
                        break;
                    case 8:
                        b98 b98Var = (b98) i88.a(parcel, b98.CREATOR);
                        i88.b(parcel);
                        n88Var.i.post(new jl2(n88Var, b98Var, 29, false));
                        break;
                    case 9:
                        i88.b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return I(i, parcel, parcel2);
            case 2:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return J(i, parcel, parcel2);
            default:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator creator = Status.CREATOR;
                int i3 = kd8.a;
                Status status = (Status) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    throw new BadParcelableException(pa3.g(iDataAvail, "Parcel data not fully consumed, unread size: "));
                }
                K(status);
                return true;
        }
    }

    public b88(int i) {
        this.g = i;
        switch (i) {
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                attachInterface(this, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
                break;
        }
    }
}
