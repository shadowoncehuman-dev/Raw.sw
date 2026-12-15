package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class be8 extends b88 {
    public ox h;
    public final int i;

    public be8(ox oxVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 2);
        this.h = oxVar;
        this.i = i;
    }

    @Override // defpackage.b88
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) ld8.a(parcel, Bundle.CREATOR);
            ld8.c(parcel);
            lq7.m(this.h, "onPostInitComplete can be called only once per call to getRemoteService");
            ox oxVar = this.h;
            int i3 = this.i;
            oxVar.getClass();
            ef8 ef8Var = new ef8(oxVar, i2, strongBinder, bundle);
            mc8 mc8Var = oxVar.C;
            mc8Var.sendMessage(mc8Var.obtainMessage(1, i3, -1, ef8Var));
            this.h = null;
        } else if (i == 2) {
            parcel.readInt();
            ld8.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            gj8 gj8Var = (gj8) ld8.a(parcel, gj8.CREATOR);
            ld8.c(parcel);
            ox oxVar2 = this.h;
            lq7.m(oxVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            lq7.l(gj8Var);
            oxVar2.S = gj8Var;
            if (oxVar2.w()) {
                cq0 cq0Var = gj8Var.A;
                k66 k66VarR = k66.r();
                l66 l66Var = cq0Var == null ? null : cq0Var.x;
                synchronized (k66VarR) {
                    try {
                        if (l66Var == null) {
                            l66Var = k66.z;
                            k66VarR.x = l66Var;
                        } else {
                            l66 l66Var2 = (l66) k66VarR.x;
                            if (l66Var2 == null || l66Var2.x < l66Var.x) {
                                k66VarR.x = l66Var;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = gj8Var.x;
            lq7.m(this.h, "onPostInitComplete can be called only once per call to getRemoteService");
            ox oxVar3 = this.h;
            int i5 = this.i;
            oxVar3.getClass();
            ef8 ef8Var2 = new ef8(oxVar3, i4, strongBinder2, bundle2);
            mc8 mc8Var2 = oxVar3.C;
            mc8Var2.sendMessage(mc8Var2.obtainMessage(1, i5, -1, ef8Var2));
            this.h = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
