package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lh4 extends Binder implements nw2 {
    public final /* synthetic */ MultiInstanceInvalidationService g;

    public lh4(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.g = multiInstanceInvalidationService;
        attachInterface(this, nw2.d);
    }

    @Override // defpackage.nw2
    public final void G(int i, String[] strArr) {
        strArr.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.g;
        synchronized (multiInstanceInvalidationService.z) {
            try {
                String str = (String) multiInstanceInvalidationService.y.get(Integer.valueOf(i));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.z.beginBroadcast();
                int i2 = 0;
                while (true) {
                    mh4 mh4Var = multiInstanceInvalidationService.z;
                    if (i2 >= iBeginBroadcast) {
                        mh4Var.finishBroadcast();
                        return;
                    }
                    try {
                        Object broadcastCookie = mh4Var.getBroadcastCookie(i2);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.y.get(num);
                        if (i != iIntValue && str.equals(str2)) {
                            try {
                                ((mw2) multiInstanceInvalidationService.z.getBroadcastItem(i2)).j(strArr);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i2++;
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.z.finishBroadcast();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = nw2.d;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        mw2 mw2Var = null;
        mw2 mw2Var2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                G(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(mw2.c);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof mw2)) {
                    lw2 lw2Var = new lw2();
                    lw2Var.g = strongBinder;
                    mw2Var2 = lw2Var;
                } else {
                    mw2Var2 = (mw2) iInterfaceQueryLocalInterface;
                }
            }
            int i3 = parcel.readInt();
            mw2Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.g;
            synchronized (multiInstanceInvalidationService.z) {
                multiInstanceInvalidationService.z.unregister(mw2Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(mw2.c);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof mw2)) {
                lw2 lw2Var2 = new lw2();
                lw2Var2.g = strongBinder2;
                mw2Var = lw2Var2;
            } else {
                mw2Var = (mw2) iInterfaceQueryLocalInterface2;
            }
        }
        String string = parcel.readString();
        mw2Var.getClass();
        int i4 = 0;
        if (string != null) {
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.g;
            synchronized (multiInstanceInvalidationService2.z) {
                try {
                    int i5 = multiInstanceInvalidationService2.x + 1;
                    multiInstanceInvalidationService2.x = i5;
                    if (multiInstanceInvalidationService2.z.register(mw2Var, Integer.valueOf(i5))) {
                        multiInstanceInvalidationService2.y.put(Integer.valueOf(i5), string);
                        i4 = i5;
                    } else {
                        multiInstanceInvalidationService2.x--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        parcel2.writeInt(i4);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
