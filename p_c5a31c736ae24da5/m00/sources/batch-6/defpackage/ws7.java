package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.testranker.android.R;
import com.truecaller.android.sdk.common.VerificationCallback;
import com.truecaller.android.sdk.legacy.ITrueCallback;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ws7 extends h87 implements zs7 {
    public final at7 h;
    public final bb0 i;
    public final boolean j;
    public y33 k;
    public Handler l;

    public ws7(Context context, String str, ITrueCallback iTrueCallback, boolean z) {
        super(context, str, iTrueCallback, 2);
        this.j = z;
        String string = context.getString(R.string.sdk_variant);
        String string2 = context.getString(R.string.sdk_variant_version);
        this.h = new at7(this, (bc5) ml6.i("https://outline.truecaller.com/v1/", bc5.class, "2.9.0", string, string2), (bt7) ml6.i("https://sdk-otp-verification-noneu.truecaller.com/v3/otp/installation/", bt7.class, "2.9.0", string, string2), iTrueCallback, new g36(context, 2));
        this.i = Build.VERSION.SDK_INT >= 28 ? new no2(context) : new r21(context);
    }

    @Override // defpackage.zs7
    public final boolean a() {
        if (h("android.permission.READ_PHONE_STATE") && h("android.permission.READ_CALL_LOG")) {
            return Build.VERSION.SDK_INT < 26 ? h("android.permission.CALL_PHONE") : h("android.permission.ANSWER_PHONE_CALLS");
        }
        return false;
    }

    @Override // defpackage.zs7
    public final void b() {
        this.i.B();
    }

    @Override // defpackage.zs7
    public final int c() {
        TelephonyManager telephonyManager = (TelephonyManager) ((h87) this).a.getSystemService("phone");
        if (telephonyManager == null) {
            return 0;
        }
        return telephonyManager.getSimState();
    }

    @Override // defpackage.zs7
    public final boolean e() {
        return Settings.Global.getInt(((h87) this).a.getContentResolver(), "airplane_mode_on", 0) == 0;
    }

    @Override // defpackage.zs7
    public final void f(cz2 cz2Var) {
        TelephonyManager telephonyManager = (TelephonyManager) ((h87) this).a.getSystemService("phone");
        y33 y33Var = new y33(cz2Var);
        this.k = y33Var;
        telephonyManager.listen(y33Var, 32);
    }

    @Override // defpackage.zs7
    public final void g() {
        ((TelephonyManager) ((h87) this).a.getSystemService("phone")).listen(this.k, 0);
    }

    @Override // defpackage.zs7
    public final Handler getHandler() {
        if (this.l == null) {
            this.l = new Handler();
        }
        return this.l;
    }

    public final boolean h(String str) {
        return ((h87) this).a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    @Override // defpackage.zs7
    public final void d(VerificationCallback verificationCallback, long j) {
    }
}
