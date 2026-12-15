package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fp6 extends so2 {
    public final boolean W;
    public final sa6 X;
    public final Bundle Y;
    public final Integer Z;

    public fp6(Context context, Looper looper, sa6 sa6Var, Bundle bundle, xo2 xo2Var, yo2 yo2Var) {
        super(context, looper, 44, sa6Var, xo2Var, yo2Var, 0);
        this.W = true;
        this.X = sa6Var;
        this.Y = bundle;
        this.Z = (Integer) sa6Var.D;
    }

    @Override // defpackage.ox, defpackage.ud
    public final int g() {
        return 12451000;
    }

    @Override // defpackage.ox, defpackage.ud
    public final boolean j() {
        return this.W;
    }

    @Override // defpackage.ox
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof s88 ? (s88) iInterfaceQueryLocalInterface : new s88(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // defpackage.ox
    public final Bundle q() {
        sa6 sa6Var = this.X;
        boolean zEquals = this.z.getPackageName().equals((String) sa6Var.A);
        Bundle bundle = this.Y;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) sa6Var.A);
        }
        return bundle;
    }

    @Override // defpackage.ox
    public final String t() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // defpackage.ox
    public final String u() {
        return "com.google.android.gms.signin.service.START";
    }
}
