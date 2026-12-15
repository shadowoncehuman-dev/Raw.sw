package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hw2 implements iw2 {
    public IBinder g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.g;
    }

    @Override // defpackage.iw2
    public final void d(int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcelObtain.writeInt(i);
            if (!this.g.transact(9, parcelObtain, null, 1)) {
                int i2 = z44.h;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.iw2
    public final void g(f55 f55Var) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcelObtain.writeInt(1);
            f55Var.writeToParcel(parcelObtain, 0);
            if (!this.g.transact(3, parcelObtain, null, 1)) {
                int i = z44.h;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.iw2
    public final void z(int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            parcelObtain.writeInt(i);
            if (!this.g.transact(12, parcelObtain, null, 1)) {
                int i2 = z44.h;
            }
        } finally {
            parcelObtain.recycle();
        }
    }
}
