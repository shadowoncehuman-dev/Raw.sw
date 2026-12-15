package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.testranker.android.R;
import com.truecaller.android.sdk.common.VerificationCallback;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xs7 extends yw implements zs7 {
    public final at7 j;
    public final bb0 k;
    public final boolean l;
    public y33 m;
    public Handler n;
    public t58 o;

    public xs7(Context context, String str, TcOAuthCallback tcOAuthCallback, boolean z) {
        super(context, str, tcOAuthCallback, 2);
        this.l = z;
        String string = context.getString(R.string.sdk_variant);
        String string2 = context.getString(R.string.sdk_variant_version);
        this.j = new at7(this, (bc5) ml6.i("https://outline.truecaller.com/v1/", bc5.class, "3.2.1", string, string2), (bt7) ml6.i("https://sdk-otp-verification-noneu.truecaller.com/v2/otp/client/installation/", bt7.class, "3.2.1", string, string2), tcOAuthCallback, new g36(context, 2));
        this.k = Build.VERSION.SDK_INT >= 28 ? new no2(context) : new r21(context);
        this.o = new t58(context);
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
        this.k.B();
    }

    @Override // defpackage.zs7
    public final int c() {
        TelephonyManager telephonyManager = (TelephonyManager) ((yw) this).a.getSystemService("phone");
        if (telephonyManager == null) {
            return 0;
        }
        return telephonyManager.getSimState();
    }

    @Override // defpackage.zs7
    public final void d(VerificationCallback verificationCallback, long j) {
        byte[] bArrDigest;
        t58 t58Var = this.o;
        if (t58Var != null) {
            String str = ((yw) this).h;
            WeakReference weakReference = sg6.a;
            String str2 = ((yw) this).d;
            str2.getClass();
            str.getClass();
            byte[] bytes = (str2 + "&" + str).getBytes(qf0.a);
            bytes.getClass();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(bytes);
                bArrDigest = messageDigest.digest();
                bArrDigest.getClass();
            } catch (NoSuchAlgorithmException unused) {
                bArrDigest = null;
            }
            String strEncodeToString = Base64.encodeToString(bArrDigest, 9);
            strEncodeToString.getClass();
            String strM0 = m17.M0(10, strEncodeToString);
            verificationCallback.getClass();
            WeakReference weakReference2 = (WeakReference) t58Var.y;
            if (weakReference2.get() != null) {
                t58Var.W();
                t58Var.z = new dg7(verificationCallback, 0);
                Context context = (Context) weakReference2.get();
                if (context != null) {
                    lq7.F(context, (dg7) t58Var.z, new IntentFilter(strM0));
                }
            }
            t58 t58Var2 = this.o;
            dz2 dz2Var = (dz2) t58Var2.A;
            if (dz2Var != null) {
                dz2Var.cancel();
            }
            t58Var2.A = null;
            t58Var2.A = new dz2(j, t58Var2);
        }
    }

    @Override // defpackage.zs7
    public final boolean e() {
        return Settings.Global.getInt(((yw) this).a.getContentResolver(), "airplane_mode_on", 0) == 0;
    }

    @Override // defpackage.zs7
    public final void f(cz2 cz2Var) {
        TelephonyManager telephonyManager = (TelephonyManager) ((yw) this).a.getSystemService("phone");
        y33 y33Var = new y33(cz2Var);
        this.m = y33Var;
        telephonyManager.listen(y33Var, 32);
    }

    @Override // defpackage.zs7
    public final void g() {
        ((TelephonyManager) ((yw) this).a.getSystemService("phone")).listen(this.m, 0);
    }

    @Override // defpackage.zs7
    public final Handler getHandler() {
        if (this.n == null) {
            this.n = new Handler();
        }
        return this.n;
    }

    public final boolean h(String str) {
        return ((yw) this).a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
