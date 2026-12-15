package com.truecaller.android.sdk.legacy;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.truecaller.android.sdk.common.TrueException;
import com.truecaller.android.sdk.common.VerificationCallback;
import com.truecaller.android.sdk.common.models.TrueProfile;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TruecallerSDK {
    public static final int SHARE_PROFILE_REQUEST_CODE = 100;
    private static TruecallerSDK sInstance;
    private final a mTcClientManager;

    private TruecallerSDK(a aVar) {
        this.mTcClientManager = aVar;
    }

    public static void clear() {
        TruecallerSDK truecallerSDK = sInstance;
        if (truecallerSDK != null) {
            h87 h87Var = truecallerSDK.mTcClientManager.a;
            if (h87Var != null && h87Var.c == 2) {
                ws7 ws7Var = (ws7) h87Var;
                if (ws7Var.k != null) {
                    ws7Var.g();
                    ws7Var.k = null;
                }
                Handler handler = ws7Var.l;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    ws7Var.l = null;
                }
            }
            sInstance.mTcClientManager.a = null;
            a.b = null;
            sInstance = null;
        }
    }

    public static TruecallerSDK getInstance() {
        TruecallerSDK truecallerSDK = sInstance;
        if (truecallerSDK != null) {
            return truecallerSDK;
        }
        of7.n(TrueException.TYPE_SDK_NOT_INITIALIZED);
        return null;
    }

    public static synchronized void init(TruecallerSdkScope truecallerSdkScope) {
        sInstance = new TruecallerSDK(a.a(truecallerSdkScope));
    }

    public void getUserProfile(uf2 uf2Var) {
        if (!isUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        h87 h87Var = this.mTcClientManager.a;
        if (h87Var.c != 1) {
            sg6.c(uf2Var.o());
            at7 at7Var = ((ws7) h87Var).h;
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
        bg7 bg7Var = (bg7) h87Var;
        xf2 xf2VarO = uf2Var.o();
        if (xf2VarO != null) {
            try {
                Intent intentH = bg7Var.h(xf2VarO);
                if (intentH == null) {
                    bg7Var.i(xf2VarO, 11);
                } else {
                    uf2Var.startActivityForResult(intentH, 100);
                }
            } catch (ActivityNotFoundException unused) {
                bg7Var.i(xf2VarO, 15);
            }
        }
    }

    public boolean isUsable() {
        return this.mTcClientManager.a != null;
    }

    public boolean onActivityResultObtained(xf2 xf2Var, int i, int i2, Intent intent) {
        if (i == 100) {
            if (!isUsable()) {
                of7.n(TrueException.TYPE_CLIENT_MISSING);
                return false;
            }
            h87 h87Var = this.mTcClientManager.a;
            if (h87Var.c == 1) {
                bg7 bg7Var = (bg7) h87Var;
                if (intent != null && intent.getExtras() != null) {
                    Bundle extras = intent.getExtras();
                    TrueResponse trueResponse = extras.containsKey(TrueResponse.TRUESDK_VERSION) ? new TrueResponse(extras) : (TrueResponse) extras.getParcelable(TrueResponse.TRUECALLER_RESPONSE_EXTRA);
                    if (trueResponse == null) {
                        ((h87) bg7Var).b.onFailureProfileShared(new TrueError(7));
                        return false;
                    }
                    if (-1 == i2) {
                        TrueProfile trueProfile = trueResponse.trueProfile;
                        if (trueProfile != null) {
                            ((h87) bg7Var).b.onSuccessProfileShared(trueProfile);
                            return true;
                        }
                    } else {
                        TrueError trueError = trueResponse.trueError;
                        if (trueError != null) {
                            int errorType = trueError.getErrorType();
                            if (errorType != 10 && errorType != 2 && errorType != 14 && errorType != 13) {
                                ((h87) bg7Var).b.onFailureProfileShared(trueError);
                                return true;
                            }
                            bg7Var.i(xf2Var, errorType);
                        }
                    }
                    return true;
                }
                ((h87) bg7Var).b.onFailureProfileShared(new TrueError(5));
            }
        }
        return false;
    }

    public void requestVerification(String str, String str2, VerificationCallback verificationCallback, xf2 xf2Var) {
        if (!isUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        h87 h87Var = this.mTcClientManager.a;
        if (h87Var.c == 2) {
            ws7 ws7Var = (ws7) h87Var;
            sg6.a(xf2Var);
            str2.getClass();
            if (!sg6.b.matcher(str2).matches()) {
                of7.n(TrueException.TYPE_INVALID_NUMBER);
                return;
            }
            String strJ = qj8.j(xf2Var);
            at7 at7Var = ws7Var.h;
            if (TextUtils.isEmpty(((h87) ws7Var).e)) {
                ((h87) ws7Var).e = UUID.randomUUID().toString();
            }
            at7Var.a(((h87) ws7Var).e, ((h87) ws7Var).d, str, str2, sg6.b(xf2Var), ws7Var.j, verificationCallback, strJ);
        }
    }

    public void setLocale(Locale locale) {
        if (isUsable()) {
            this.mTcClientManager.a.f = locale;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void setRequestNonce(String str) {
        if (isUsable()) {
            this.mTcClientManager.a.e = str;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void setTheme(int i) {
        if (isUsable()) {
            this.mTcClientManager.a.g = i;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void updateCallback(ITrueCallback iTrueCallback) {
        if (isUsable()) {
            a.b.a.b = iTrueCallback;
        } else {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
        }
    }

    public void verifyMissedCall(TrueProfile trueProfile, VerificationCallback verificationCallback) {
        if (!isUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        h87 h87Var = this.mTcClientManager.a;
        if (h87Var.c == 2) {
            ws7 ws7Var = (ws7) h87Var;
            at7 at7Var = ws7Var.h;
            String str = ((h87) ws7Var).d;
            String str2 = at7Var.k;
            if (str2 != null) {
                at7Var.b(trueProfile, str2, str, verificationCallback);
            } else {
                verificationCallback.onRequestFailure(5, new TrueException(3, TrueException.TYPE_MISSING_CREATE_CALL_MESSAGE));
            }
        }
    }

    public void verifyOtp(TrueProfile trueProfile, String str, VerificationCallback verificationCallback) {
        if (!isUsable()) {
            of7.n(TrueException.TYPE_CLIENT_MISSING);
            return;
        }
        h87 h87Var = this.mTcClientManager.a;
        if (h87Var.c == 2) {
            ws7 ws7Var = (ws7) h87Var;
            ws7Var.h.b(trueProfile, str, ((h87) ws7Var).d, verificationCallback);
        }
    }

    public void getUserProfile(xf2 xf2Var) {
        if (isUsable()) {
            h87 h87Var = this.mTcClientManager.a;
            if (h87Var.c == 1) {
                bg7 bg7Var = (bg7) h87Var;
                try {
                    Intent intentH = bg7Var.h(xf2Var);
                    if (intentH == null) {
                        bg7Var.i(xf2Var, 11);
                        return;
                    } else {
                        xf2Var.startActivityForResult(intentH, 100);
                        return;
                    }
                } catch (ActivityNotFoundException unused) {
                    bg7Var.i(xf2Var, 15);
                    return;
                }
            }
            sg6.c(xf2Var);
            at7 at7Var = ((ws7) h87Var).h;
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
