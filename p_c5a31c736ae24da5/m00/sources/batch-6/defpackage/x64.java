package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x64 extends Binder implements kw2 {
    public static final /* synthetic */ int h = 0;
    public final WeakReference g;

    public x64(y64 y64Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.g = new WeakReference(y64Var);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        int i3;
        Bundle bundle;
        iw2 iw2Var = null;
        bundle = null;
        Bundle bundle2 = null;
        f55 f55Var = null;
        iw2 iw2Var2 = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof iw2)) {
                    hw2 hw2Var = new hw2();
                    hw2Var.g = strongBinder;
                    iw2Var = hw2Var;
                } else {
                    iw2Var = (iw2) iInterfaceQueryLocalInterface;
                }
            }
            y64 y64Var = (y64) this.g.get();
            if (y64Var != null && iw2Var != null) {
                y64Var.f.register(iw2Var, new y74("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (y64Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof iw2)) {
                    hw2 hw2Var2 = new hw2();
                    hw2Var2.g = strongBinder2;
                    iw2Var2 = hw2Var2;
                } else {
                    iw2Var2 = (iw2) iInterfaceQueryLocalInterface2;
                }
            }
            y64 y64Var2 = (y64) this.g.get();
            if (y64Var2 != null && iw2Var2 != null) {
                y64Var2.f.unregister(iw2Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (y64Var2.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i != 28) {
            if (i == 37) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                y64 y64Var3 = (y64) this.g.get();
                i3 = y64Var3 != null ? y64Var3.j : -1;
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            }
            if (i == 45) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            }
            if (i == 47) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                y64 y64Var4 = (y64) this.g.get();
                i3 = y64Var4 != null ? y64Var4.k : -1;
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            }
            if (i != 50) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.getClass();
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            y64 y64Var5 = (y64) this.g.get();
            if (y64Var5 != null && (bundle = y64Var5.e) != null) {
                bundle2 = new Bundle(bundle);
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (bundle2 == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            bundle2.writeToParcel(parcel2, 1);
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        y64 y64Var6 = (y64) this.g.get();
        if (y64Var6 != null) {
            f55Var = y64Var6.g;
            e64 e64Var = y64Var6.i;
            if (f55Var != null) {
                float f = f55Var.A;
                long j2 = f55Var.E;
                int i4 = f55Var.x;
                long j3 = f55Var.y;
                long j4 = -1;
                if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j5 = ((long) (f * (jElapsedRealtime - j2))) + j3;
                    if (e64Var != null) {
                        Bundle bundle3 = e64Var.x;
                        if (bundle3.containsKey("android.media.metadata.DURATION")) {
                            j4 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                        }
                    }
                    if (j4 < 0 || j5 <= j4) {
                        j = j5 < 0 ? 0L : j5;
                    } else {
                        j = j4;
                    }
                    ArrayList arrayList = new ArrayList();
                    long j6 = f55Var.z;
                    long j7 = f55Var.B;
                    int i5 = f55Var.C;
                    CharSequence charSequence = f55Var.D;
                    List list = f55Var.F;
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    f55Var = new f55(f55Var.x, j, j6, f55Var.A, j7, i5, charSequence, jElapsedRealtime, arrayList, f55Var.G, f55Var.H);
                }
            }
        }
        parcel2.getClass();
        parcel2.writeNoException();
        if (f55Var == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        f55Var.writeToParcel(parcel2, 1);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
