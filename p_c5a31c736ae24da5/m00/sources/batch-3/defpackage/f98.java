package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f98 extends so2 {
    public final k87 W;

    public f98(Context context, Looper looper, sa6 sa6Var, k87 k87Var, d88 d88Var, d88 d88Var2) {
        super(context, looper, 270, sa6Var, d88Var, d88Var2, 0);
        this.W = k87Var;
    }

    @Override // defpackage.ox, defpackage.ud
    public final int g() {
        return 203400000;
    }

    @Override // defpackage.ox
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof z88 ? (z88) iInterfaceQueryLocalInterface : new z88(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // defpackage.ox
    public final v22[] p() {
        return ve2.o;
    }

    @Override // defpackage.ox
    public final Bundle q() {
        k87 k87Var = this.W;
        k87Var.getClass();
        Bundle bundle = new Bundle();
        String str = k87Var.x;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // defpackage.ox
    public final String t() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.ox
    public final String u() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.ox
    public final boolean v() {
        return true;
    }
}
