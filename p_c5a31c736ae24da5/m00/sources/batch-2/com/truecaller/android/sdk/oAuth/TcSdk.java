package com.truecaller.android.sdk.oAuth;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Handler;
import com.truecaller.android.sdk.common.TrueException;
import com.truecaller.android.sdk.common.VerificationCallback;
import com.truecaller.android.sdk.common.models.TrueProfile;
import com.truecaller.android.sdk.legacy.ITrueCallback;
import defpackage.dz2;
import defpackage.to;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TcSdk {
    private static TcSdk sInstance;
    private final a mTcClientManager;

    private TcSdk(a aVar) {
        this.mTcClientManager = aVar;
    }

    public static void clear() {
        TcSdk tcSdk = sInstance;
        if (tcSdk != null) {
            yw ywVar = tcSdk.mTcClientManager.a;
            if (ywVar != null && ywVar.c == 2) {
                xs7 xs7Var = (xs7) ywVar;
                t58 t58Var = xs7Var.o;
                if (t58Var != null) {
                    t58Var.W();
                    t58 t58Var2 = xs7Var.o;
                    dz2 dz2Var = (dz2) t58Var2.A;
                    if (dz2Var != null) {
                        dz2Var.cancel();
                    }
                    t58Var2.A = null;
                    xs7Var.o = null;
                }
                if (xs7Var.m != null) {
                    xs7Var.g();
                    xs7Var.m = null;
                }
                Handler handler = xs7Var.n;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    xs7Var.n = null;
                }
            }
            sInstance.mTcClientManager.a = null;
            a.b = null;
            sInstance = null;
        }
    }

    public static TcSdk getInstance() {
        TcSdk tcSdk = sInstance;
        if (tcSdk != null) {
            return tcSdk;
        }
        of7.n("Please call init() on TcSdk first");
        return null;
    }

    public static synchronized void init(TcSdkOptions tcSdkOptions) {
        sInstance = new TcSdk(a.a(tcSdkOptions));
    }

    public void getAuthorizationCode(uf2 uf2Var, s7 s7Var) {
        if (!isOAuthFlowUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        yw ywVar = this.mTcClientManager.a;
        if (ywVar.c != 1) {
            sg6.c(uf2Var.o());
            at7 at7Var = ((xs7) ywVar).j;
            ITrueCallback iTrueCallback = at7Var.c;
            if (iTrueCallback != null) {
                iTrueCallback.onVerificationRequired(null);
                return;
            }
            TcOAuthCallback tcOAuthCallback = at7Var.d;
            if (tcOAuthCallback != null) {
                tcOAuthCallback.onVerificationRequired(null);
                return;
            }
            return;
        }
        fr4 fr4Var = (fr4) ywVar;
        String str = ((yw) fr4Var).i;
        if (str == null || str.trim().isEmpty()) {
            of7.n("Code challenge cannot be null or empty");
            return;
        }
        String[] strArr = ((yw) fr4Var).g;
        if (strArr == null || strArr.length == 0) {
            of7.n("OAuth scopes cannot be null or empty");
            return;
        }
        String str2 = ((yw) fr4Var).h;
        if (str2 == null || str2.trim().isEmpty()) {
            of7.n("OAuth state cannot be null or empty");
            return;
        }
        xf2 xf2VarO = uf2Var.o();
        if (xf2VarO != null) {
            try {
                Intent intentH = fr4Var.h(xf2VarO);
                if (intentH == null) {
                    fr4Var.i(xf2VarO, TcOAuthError.TruecallerNotInstalledError.INSTANCE);
                } else {
                    s7Var.a(intentH);
                }
            } catch (ActivityNotFoundException unused) {
                ((yw) fr4Var).b.onFailure(TcOAuthError.TruecallerActivityNotFoundError.INSTANCE);
            }
        }
    }

    public boolean isOAuthFlowUsable() {
        return this.mTcClientManager.a != null;
    }

    public boolean onActivityResultObtained(xf2 xf2Var, int i, Intent intent) {
        if (!isOAuthFlowUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return false;
        }
        yw ywVar = this.mTcClientManager.a;
        if (ywVar.c == 1) {
            fr4 fr4Var = (fr4) ywVar;
            TcOAuthCallback tcOAuthCallback = ((yw) fr4Var).b;
            if (intent == null || intent.getExtras() == null) {
                tcOAuthCallback.onFailure(TcOAuthError.TruecallerClosedError.INSTANCE);
            } else {
                OAuthResponse oAuthResponse = (OAuthResponse) intent.getParcelableExtra(OAuthResponse.OAUTH_RESPONSE_EXTRA);
                if (oAuthResponse != null) {
                    if (-1 == i && oAuthResponse.getIsSuccessful()) {
                        tcOAuthCallback.onSuccess(((OAuthResponse.SuccessResponse) oAuthResponse).getTcOAuthData());
                        return true;
                    }
                    TcOAuthError tcOAuthError = ((OAuthResponse.FailureResponse) oAuthResponse).getTcOAuthError();
                    if (tcOAuthError == TcOAuthError.UserDeniedError.INSTANCE || tcOAuthError == TcOAuthError.UserDeniedByPressingFooterError.INSTANCE || tcOAuthError == TcOAuthError.UserDeniedWhileLoadingError.INSTANCE || tcOAuthError == TcOAuthError.InvalidAccountStateError.INSTANCE) {
                        fr4Var.i(xf2Var, tcOAuthError);
                        return true;
                    }
                    tcOAuthCallback.onFailure(tcOAuthError);
                    return true;
                }
                tcOAuthCallback.onFailure(TcOAuthError.RequestCodeCollisionError.INSTANCE);
            }
        }
        return false;
    }

    public void requestVerification(String str, String str2, VerificationCallback verificationCallback, xf2 xf2Var) {
        if (!isOAuthFlowUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        yw ywVar = this.mTcClientManager.a;
        if (ywVar.c == 2) {
            xs7 xs7Var = (xs7) ywVar;
            sg6.a(xf2Var);
            str2.getClass();
            if (!sg6.b.matcher(str2).matches()) {
                of7.n(TrueException.TYPE_INVALID_NUMBER);
            } else {
                xs7Var.j.a(((yw) xs7Var).h, ((yw) xs7Var).d, str, str2, sg6.b(xf2Var), xs7Var.l, verificationCallback, to.l(xf2Var));
            }
        }
    }

    public void setCodeChallenge(String str) {
        if (isOAuthFlowUsable()) {
            this.mTcClientManager.a.i = str;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void setLocale(Locale locale) {
        if (isOAuthFlowUsable()) {
            this.mTcClientManager.a.e = locale;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void setOAuthScopes(String[] strArr) {
        if (isOAuthFlowUsable()) {
            this.mTcClientManager.a.g = strArr;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void setOAuthState(String str) {
        if (isOAuthFlowUsable()) {
            this.mTcClientManager.a.h = str;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void setTheme(int i) {
        if (isOAuthFlowUsable()) {
            this.mTcClientManager.a.f = i;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void verifyMissedCall(TrueProfile trueProfile, VerificationCallback verificationCallback) {
        if (!isOAuthFlowUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        yw ywVar = this.mTcClientManager.a;
        if (ywVar.c == 2) {
            xs7 xs7Var = (xs7) ywVar;
            at7 at7Var = xs7Var.j;
            String str = ((yw) xs7Var).d;
            String str2 = at7Var.k;
            if (str2 != null) {
                at7Var.b(trueProfile, str2, str, verificationCallback);
            } else {
                verificationCallback.onRequestFailure(5, new TrueException(3, TrueException.TYPE_MISSING_CREATE_CALL_MESSAGE));
            }
        }
    }

    public void verifyOtp(TrueProfile trueProfile, String str, VerificationCallback verificationCallback) {
        if (!isOAuthFlowUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        yw ywVar = this.mTcClientManager.a;
        if (ywVar.c == 2) {
            xs7 xs7Var = (xs7) ywVar;
            xs7Var.j.b(trueProfile, str, ((yw) xs7Var).d, verificationCallback);
        }
    }

    public void getAuthorizationCode(xf2 xf2Var, s7 s7Var) {
        if (isOAuthFlowUsable()) {
            yw ywVar = this.mTcClientManager.a;
            if (ywVar.c == 1) {
                fr4 fr4Var = (fr4) ywVar;
                String str = ((yw) fr4Var).i;
                if (str != null && !str.trim().isEmpty()) {
                    String[] strArr = ((yw) fr4Var).g;
                    if (strArr != null && strArr.length != 0) {
                        String str2 = ((yw) fr4Var).h;
                        if (str2 != null && !str2.trim().isEmpty()) {
                            try {
                                Intent intentH = fr4Var.h(xf2Var);
                                if (intentH == null) {
                                    fr4Var.i(xf2Var, TcOAuthError.TruecallerNotInstalledError.INSTANCE);
                                    return;
                                } else {
                                    s7Var.a(intentH);
                                    return;
                                }
                            } catch (ActivityNotFoundException unused) {
                                ((yw) fr4Var).b.onFailure(TcOAuthError.TruecallerActivityNotFoundError.INSTANCE);
                                return;
                            }
                        }
                        of7.n("OAuth state cannot be null or empty");
                        return;
                    }
                    of7.n("OAuth scopes cannot be null or empty");
                    return;
                }
                of7.n("Code challenge cannot be null or empty");
                return;
            }
            sg6.c(xf2Var);
            at7 at7Var = ((xs7) ywVar).j;
            ITrueCallback iTrueCallback = at7Var.c;
            if (iTrueCallback != null) {
                iTrueCallback.onVerificationRequired(null);
                return;
            }
            TcOAuthCallback tcOAuthCallback = at7Var.d;
            if (tcOAuthCallback != null) {
                tcOAuthCallback.onVerificationRequired(null);
                return;
            }
            return;
        }
        of7.n(TrueException.TYPE_CLIENT_MISSING);
    }
}
