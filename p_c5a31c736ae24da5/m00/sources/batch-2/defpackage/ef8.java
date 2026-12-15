package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ef8 extends ka8 {
    public final IBinder g;
    public final /* synthetic */ ox h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef8(ox oxVar, int i, IBinder iBinder, Bundle bundle) {
        super(oxVar, i, bundle);
        this.h = oxVar;
        this.g = iBinder;
    }

    @Override // defpackage.ka8
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            lq7.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            ox oxVar = this.h;
            if (!oxVar.t().equals(interfaceDescriptor)) {
                String strT = oxVar.t();
                StringBuilder sb = new StringBuilder(strT.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(strT);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceM = oxVar.m(iBinder);
            if (iInterfaceM == null || !(oxVar.x(2, 4, iInterfaceM) || oxVar.x(3, 4, iInterfaceM))) {
                return false;
            }
            oxVar.Q = null;
            lx lxVar = oxVar.L;
            if (lxVar == null) {
                return true;
            }
            lxVar.f();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // defpackage.ka8
    public final void b(xp0 xp0Var) {
        mx mxVar = this.h.M;
        if (mxVar != null) {
            mxVar.a(xp0Var);
        }
        System.currentTimeMillis();
    }
}
