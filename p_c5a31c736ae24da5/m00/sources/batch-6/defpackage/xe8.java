package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xe8 implements ServiceConnection {
    public final int x;
    public final /* synthetic */ ox y;

    public xe8(ox oxVar, int i) {
        this.y = oxVar;
        this.x = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        int i2;
        ox oxVar = this.y;
        if (iBinder == null) {
            synchronized (oxVar.D) {
                i = oxVar.K;
            }
            if (i == 3) {
                oxVar.R = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            mc8 mc8Var = oxVar.C;
            mc8Var.sendMessage(mc8Var.obtainMessage(i2, oxVar.T.get(), 16));
            return;
        }
        synchronized (oxVar.E) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                oxVar.F = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ma8)) ? new ma8(iBinder) : (ma8) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        ox oxVar2 = this.y;
        int i3 = this.x;
        oxVar2.getClass();
        zf8 zf8Var = new zf8(oxVar2, 0, null);
        mc8 mc8Var2 = oxVar2.C;
        mc8Var2.sendMessage(mc8Var2.obtainMessage(7, i3, -1, zf8Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ox oxVar = this.y;
        synchronized (oxVar.E) {
            oxVar.F = null;
        }
        ox oxVar2 = this.y;
        int i = this.x;
        mc8 mc8Var = oxVar2.C;
        mc8Var.sendMessage(mc8Var.obtainMessage(6, i, 1));
    }
}
