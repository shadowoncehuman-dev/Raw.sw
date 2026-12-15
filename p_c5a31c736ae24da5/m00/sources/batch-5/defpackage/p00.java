package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.testranker.android.R;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p00 extends uf2 {
    public final Handler t0 = new Handler(Looper.getMainLooper());
    public x00 u0;

    public final void A(int i, int i2, Intent intent) {
        super.A(i, i2, intent);
        if (i == 1) {
            this.u0.m = false;
            if (i2 == -1) {
                i0(new t00(null, 1));
            } else {
                g0(10, t(R.string.generic_error_user_canceled));
            }
        }
    }

    public final void C(Bundle bundle) {
        super.C(bundle);
        if (o() == null) {
            return;
        }
        xf2 xf2VarO = o();
        xf2VarO.getClass();
        yx7 yx7VarE = xf2VarO.e();
        wx7 wx7VarL = xf2VarO.l();
        ei4 ei4VarD = xf2VarO.d();
        wx7VarL.getClass();
        fk6 fk6Var = new fk6(yx7VarE, wx7VarL, ei4VarD);
        nh3 nh3VarB = iz5.a.b(x00.class);
        String strE = nh3VarB.e();
        if (strE == null) {
            p70.s("Local and anonymous classes can not be ViewModels");
            return;
        }
        x00 x00Var = (x00) fk6Var.E(nh3VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strE));
        this.u0 = x00Var;
        if (x00Var.p == null) {
            x00Var.p = new gi4();
        }
        x00Var.p.d(this, new j18(5, this));
        x00 x00Var2 = this.u0;
        if (x00Var2.q == null) {
            x00Var2.q = new gi4();
        }
        x00Var2.q.d(this, new z98(5, this));
        x00 x00Var3 = this.u0;
        if (x00Var3.r == null) {
            x00Var3.r = new gi4();
        }
        x00Var3.r.d(this, new k66(this));
        x00 x00Var4 = this.u0;
        if (x00Var4.s == null) {
            x00Var4.s = new gi4();
        }
        x00Var4.s.d(this, new r21(this));
        x00 x00Var5 = this.u0;
        if (x00Var5.t == null) {
            x00Var5.t = new gi4();
        }
        x00Var5.t.d(this, new no2(this));
        x00 x00Var6 = this.u0;
        if (x00Var6.v == null) {
            x00Var6.v = new gi4();
        }
        x00Var6.v.d(this, new jm4(5, this));
    }

    public final void P() {
        ((uf2) this).c0 = true;
        if (Build.VERSION.SDK_INT == 29 && t73.u(this.u0.c())) {
            x00 x00Var = this.u0;
            x00Var.o = true;
            this.t0.postDelayed(new o00(x00Var, 2), 250L);
        }
    }

    public final void Q() {
        ((uf2) this).c0 = true;
        if (Build.VERSION.SDK_INT >= 29 || this.u0.m) {
            return;
        }
        xf2 xf2VarO = o();
        if (xf2VarO == null || !xf2VarO.isChangingConfigurations()) {
            a0(0);
        }
    }

    public final void a0(int i) {
        if (i == 3 || !this.u0.o) {
            if (e0()) {
                this.u0.j = i;
                if (i == 1) {
                    h0(10, qj8.l(q(), 10));
                }
            }
            x00 x00Var = this.u0;
            if (x00Var.g == null) {
                x00Var.g = new s58(7, false);
            }
            s58 s58Var = x00Var.g;
            CancellationSignal cancellationSignal = (CancellationSignal) s58Var.y;
            if (cancellationSignal != null) {
                try {
                    zc0.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                s58Var.y = null;
            }
            yc0 yc0Var = (yc0) s58Var.z;
            if (yc0Var != null) {
                try {
                    yc0Var.a();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                s58Var.z = null;
            }
        }
    }

    public final void b0() {
        this.u0.k = false;
        c0();
        if (!this.u0.m && w()) {
            ov ovVar = new ov(s());
            ovVar.j(this);
            ovVar.e(true, true);
        }
        Context contextQ = q();
        if (contextQ != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : contextQ.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        x00 x00Var = this.u0;
                        x00Var.n = true;
                        this.t0.postDelayed(new o00(x00Var, 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void c0() {
        this.u0.k = false;
        if (w()) {
            kg2 kg2VarS = s();
            f92 f92Var = (f92) kg2VarS.D("androidx.biometric.FingerprintDialogFragment");
            if (f92Var != null) {
                if (f92Var.w()) {
                    f92Var.a0(true, false);
                    return;
                }
                ov ovVar = new ov(kg2VarS);
                ovVar.j(f92Var);
                ovVar.e(true, true);
            }
        }
    }

    public final boolean d0() {
        return Build.VERSION.SDK_INT <= 28 && t73.u(this.u0.c());
    }

    public final boolean e0() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            xf2 xf2VarO = o();
            if (xf2VarO != null && this.u0.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : xf2VarO.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                            if (!str.equalsIgnoreCase(str3)) {
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : xf2VarO.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context contextQ = q();
            return contextQ == null || contextQ.getPackageManager() == null || !vz4.a(contextQ.getPackageManager());
        }
        return true;
    }

    public final void f0() {
        xf2 xf2VarO = o();
        if (xf2VarO == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManagerA = kl3.a(xf2VarO);
        if (keyguardManagerA == null) {
            g0(12, t(R.string.generic_error_no_keyguard));
            return;
        }
        x00 x00Var = this.u0;
        dk8 dk8Var = x00Var.d;
        CharSequence charSequence = dk8Var != null ? (CharSequence) dk8Var.z : null;
        x00Var.getClass();
        this.u0.getClass();
        Intent intentA = k00.a(keyguardManagerA, charSequence, null);
        if (intentA == null) {
            g0(14, t(R.string.generic_error_no_device_credential));
            return;
        }
        this.u0.m = true;
        if (e0()) {
            c0();
        }
        intentA.setFlags(134742016);
        startActivityForResult(intentA, 1);
    }

    public final void g0(int i, CharSequence charSequence) {
        h0(i, charSequence);
        b0();
    }

    public final void h0(int i, CharSequence charSequence) {
        x00 x00Var = this.u0;
        if (x00Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!x00Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        x00Var.l = false;
        Executor naVar = x00Var.b;
        if (naVar == null) {
            naVar = new na(2);
        }
        naVar.execute(new j00(this, i, charSequence, 0));
    }

    public final void i0(t00 t00Var) {
        x00 x00Var = this.u0;
        if (x00Var.l) {
            x00Var.l = false;
            Executor naVar = x00Var.b;
            if (naVar == null) {
                naVar = new na(2);
            }
            naVar.execute(new jl2(this, t00Var, 6, false));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        b0();
    }

    public final void j0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = t(R.string.default_error_msg);
        }
        this.u0.f(2);
        this.u0.e(charSequence);
    }

    public final void k0() {
        if (this.u0.k) {
            return;
        }
        if (q() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        x00 x00Var = this.u0;
        x00Var.k = true;
        x00Var.l = true;
        if (e0()) {
            g0(12, qj8.l(V().getApplicationContext(), 12));
            return;
        }
        BiometricPrompt.Builder builderD = l00.d(V().getApplicationContext());
        x00 x00Var2 = this.u0;
        dk8 dk8Var = x00Var2.d;
        CharSequence charSequence = null;
        CharSequence charSequence2 = dk8Var != null ? (CharSequence) dk8Var.z : null;
        x00Var2.getClass();
        this.u0.getClass();
        if (charSequence2 != null) {
            l00.f(builderD, charSequence2);
        }
        x00 x00Var3 = this.u0;
        String str = x00Var3.i;
        if (str != null) {
            charSequence = str;
        } else {
            dk8 dk8Var2 = x00Var3.d;
            if (dk8Var2 != null && (charSequence = (CharSequence) dk8Var2.A) == null) {
                charSequence = "";
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            Executor naVar = this.u0.b;
            if (naVar == null) {
                naVar = new na(2);
            }
            x00 x00Var4 = this.u0;
            if (x00Var4.h == null) {
                x00Var4.h = new w00(x00Var4);
            }
            l00.e(builderD, charSequence, naVar, x00Var4.h);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            dk8 dk8Var3 = this.u0.d;
            m00.a(builderD, dk8Var3 == null || dk8Var3.y);
        }
        int iC = this.u0.c();
        if (i >= 30) {
            n00.a(builderD, iC);
        } else if (i >= 29) {
            m00.b(builderD, t73.u(iC));
        }
        BiometricPrompt biometricPromptC = l00.c(builderD);
        Context contextQ = q();
        BiometricPrompt.CryptoObject cryptoObjectN0 = hm5.n0(this.u0.e);
        x00 x00Var5 = this.u0;
        if (x00Var5.g == null) {
            x00Var5.g = new s58(7, false);
        }
        s58 s58Var = x00Var5.g;
        if (((CancellationSignal) s58Var.y) == null) {
            s58Var.y = zc0.b();
        }
        CancellationSignal cancellationSignal = (CancellationSignal) s58Var.y;
        na naVar2 = new na(1);
        x00 x00Var6 = this.u0;
        if (x00Var6.f == null) {
            v00 v00Var = new v00(x00Var6);
            ba5 ba5Var = new ba5();
            ba5Var.y = v00Var;
            x00Var6.f = ba5Var;
        }
        ba5 ba5Var2 = x00Var6.f;
        if (((BiometricPrompt.AuthenticationCallback) ba5Var2.x) == null) {
            ba5Var2.x = os.a((v00) ba5Var2.y);
        }
        BiometricPrompt.AuthenticationCallback authenticationCallback = (BiometricPrompt.AuthenticationCallback) ba5Var2.x;
        try {
            if (cryptoObjectN0 == null) {
                l00.b(biometricPromptC, cancellationSignal, naVar2, authenticationCallback);
            } else {
                l00.a(biometricPromptC, cryptoObjectN0, cancellationSignal, naVar2, authenticationCallback);
            }
        } catch (NullPointerException e) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
            g0(1, contextQ != null ? contextQ.getString(R.string.default_error_msg) : "");
        }
    }
}
