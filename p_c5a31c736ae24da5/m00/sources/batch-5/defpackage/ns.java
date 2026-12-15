package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ns extends BiometricPrompt.AuthenticationCallback {
    public final /* synthetic */ qs a;

    public ns(qs qsVar) {
        this.a = qsVar;
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationError(int i, CharSequence charSequence) {
        WeakReference weakReference = ((v00) this.a).a;
        if (weakReference.get() == null || ((x00) weakReference.get()).m || !((x00) weakReference.get()).l) {
            return;
        }
        ((x00) weakReference.get()).d(new i00(i, charSequence));
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationFailed() {
        WeakReference weakReference = ((v00) this.a).a;
        if (weakReference.get() == null || !((x00) weakReference.get()).l) {
            return;
        }
        x00 x00Var = (x00) weakReference.get();
        if (x00Var.s == null) {
            x00Var.s = new gi4();
        }
        x00.h(x00Var.s, Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050 */
    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        int iA;
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential identityCredentialB;
        r57 r57Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher cipherD = hy0.d(cryptoObject);
            if (cipherD != null) {
                r57Var = new r57(cipherD);
            } else {
                Signature signatureF = hy0.f(cryptoObject);
                if (signatureF != null) {
                    r57Var = new r57(signatureF);
                } else {
                    Mac macE = hy0.e(cryptoObject);
                    if (macE != null) {
                        r57Var = new r57(macE);
                    } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialB = iy0.b(cryptoObject)) != null) {
                        r57Var = new r57(identityCredentialB);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            if (authenticationResult != null) {
                iA = ps.a(authenticationResult);
            } else {
                iA = -1;
            }
        } else if (i == 29) {
            iA = -1;
        } else {
            iA = 2;
        }
        t00 t00Var = new t00(r57Var, iA);
        WeakReference weakReference = ((v00) this.a).a;
        if (weakReference.get() == null || !((x00) weakReference.get()).l) {
            return;
        }
        if (iA == -1) {
            int iC = ((x00) weakReference.get()).c();
            t00Var = new t00(r57Var, ((iC & 32767) == 0 || t73.u(iC)) ? -1 : 2);
        }
        x00 x00Var = (x00) weakReference.get();
        if (x00Var.p == null) {
            x00Var.p = new gi4();
        }
        x00.h(x00Var.p, t00Var);
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}
