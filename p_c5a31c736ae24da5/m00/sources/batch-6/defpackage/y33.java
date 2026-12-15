package defpackage;

import android.os.Handler;
import android.telephony.PhoneStateListener;
import com.truecaller.android.sdk.common.TrueException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y33 extends PhoneStateListener {
    public final cz2 a;

    public y33(cz2 cz2Var) {
        this.a = cz2Var;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        super.onCallStateChanged(i, str);
        if (i == 1) {
            cz2 cz2Var = this.a;
            cz2Var.getClass();
            if (str != null && str.length() != 0) {
                cz2Var.F = str;
                cz2Var.c(false);
                return;
            }
            Handler handler = cz2Var.D;
            if (handler != null) {
                handler.removeCallbacks(cz2Var.C);
                cz2Var.D = null;
            }
            ((rw) cz2Var).x.onRequestFailure(4, new TrueException(4, "Required permissions missing"));
        }
    }
}
