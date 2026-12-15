package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sg8 extends ox {
    public final int g() {
        return 12451000;
    }

    public final /* synthetic */ IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof bg8 ? (bg8) iInterfaceQueryLocalInterface : new yf8(iBinder);
    }

    public final String t() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    public final String u() {
        return "com.google.android.gms.measurement.START";
    }
}
