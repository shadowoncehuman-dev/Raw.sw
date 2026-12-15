package defpackage;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class un4 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final wn4 a;

    public un4(wn4 wn4Var) {
        this.a = wn4Var;
    }

    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int iC = m5.c(telephonyDisplayInfo);
        this.a.d(iC == 3 || iC == 4 || iC == 5 ? 10 : 5);
    }
}
