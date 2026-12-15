package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SignInHubActivity extends xf2 {
    public static boolean a0 = false;
    public boolean V = false;
    public SignInConfiguration W;
    public boolean X;
    public int Y;
    public Intent Z;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.V) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.y) != null) {
                z98 z98VarS = z98.s(this);
                GoogleSignInOptions googleSignInOptions = this.W.y;
                synchronized (z98VarS) {
                    ((m07) z98VarS.y).c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.X = true;
                this.Y = i2;
                this.Z = intent;
                q();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                r(intExtra);
                return;
            }
        }
        r(8);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            r(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            r(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.W = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.X = z;
            if (z) {
                this.Y = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.Z = intent2;
                    q();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (a0) {
            setResult(0);
            r(12502);
            return;
        }
        a0 = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.W);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.V = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            r(17);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        a0 = false;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.X);
        if (this.X) {
            bundle.putInt("signInResultCode", this.Y);
            bundle.putParcelable("signInResultData", this.Z);
        }
    }

    public final void q() {
        yx7 yx7VarE = e();
        ng2 ng2Var = uu3.d;
        yx7VarE.getClass();
        bx0 bx0Var = bx0.b;
        bx0Var.getClass();
        fk6 fk6Var = new fk6(yx7VarE, ng2Var, bx0Var);
        nh3 nh3VarB = iz5.a.b(uu3.class);
        String strE = nh3VarB.e();
        if (strE == null) {
            p70.s("Local and anonymous classes can not be ViewModels");
            return;
        }
        uu3 uu3Var = (uu3) fk6Var.E(nh3VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strE));
        u77 u77Var = new u77(this);
        boolean z = uu3Var.c;
        rt6 rt6Var = uu3Var.b;
        if (z) {
            a66.m("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            a66.m("initLoader must be called on the main thread");
            return;
        }
        tu3 tu3Var = (tu3) rt6Var.b(0);
        if (tu3Var == null) {
            try {
                uu3Var.c = true;
                Set set = f88.b;
                synchronized (set) {
                }
                q98 q98Var = new q98(this, set);
                if (q98.class.isMemberClass() && !Modifier.isStatic(q98.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + q98Var);
                }
                tu3 tu3Var2 = new tu3(q98Var);
                rt6Var.c(0, tu3Var2);
                uu3Var.c = false;
                b40 b40Var = new b40(tu3Var2.l, u77Var);
                tu3Var2.d(this, b40Var);
                b40 b40Var2 = tu3Var2.n;
                if (b40Var2 != null) {
                    tu3Var2.h(b40Var2);
                }
                tu3Var2.m = this;
                tu3Var2.n = b40Var;
            } catch (Throwable th) {
                uu3Var.c = false;
                throw th;
            }
        } else {
            b40 b40Var3 = new b40(tu3Var.l, u77Var);
            tu3Var.d(this, b40Var3);
            b40 b40Var4 = tu3Var.n;
            if (b40Var4 != null) {
                tu3Var.h(b40Var4);
            }
            tu3Var.m = this;
            tu3Var.n = b40Var3;
        }
        a0 = false;
    }

    public final void r(int i) {
        Status status = new Status(i, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        a0 = false;
    }
}
