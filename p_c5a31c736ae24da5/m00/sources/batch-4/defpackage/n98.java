package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n98 extends so2 {
    public final Bundle W;

    public n98(Context context, Looper looper, sa6 sa6Var, d88 d88Var, d88 d88Var2) {
        super(context, looper, 212, sa6Var, d88Var, d88Var2, 0);
        this.W = new Bundle();
    }

    public final int g() {
        return 17895000;
    }

    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof ba8 ? (ba8) iInterfaceQueryLocalInterface : new ba8(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", 1);
    }

    public final v22[] p() {
        return bj2.f;
    }

    public final Bundle q() {
        return this.W;
    }

    public final String t() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    public final String u() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    public final boolean v() {
        return true;
    }

    public final boolean w() {
        return true;
    }
}
