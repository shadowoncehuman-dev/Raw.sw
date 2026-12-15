package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s98 extends so2 {
    public final t98 W;

    public s98(Context context, Looper looper, sa6 sa6Var, t98 t98Var, d88 d88Var, d88 d88Var2) {
        super(context, looper, 68, sa6Var, d88Var, d88Var2, 0);
        t98Var = t98Var == null ? t98.z : t98Var;
        p07 p07Var = new p07();
        p07Var.x = Boolean.FALSE;
        p07Var.x = Boolean.valueOf(t98Var.x);
        p07Var.y = t98Var.y;
        byte[] bArr = new byte[16];
        o98.a.nextBytes(bArr);
        p07Var.y = Base64.encodeToString(bArr, 11);
        this.W = new t98(p07Var);
    }

    public final int g() {
        return 12800000;
    }

    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof u98 ? (u98) iInterfaceQueryLocalInterface : new u98(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 1);
    }

    public final Bundle q() {
        t98 t98Var = this.W;
        t98Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", t98Var.x);
        bundle.putString("log_session_id", t98Var.y);
        return bundle;
    }

    public final String t() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    public final String u() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
