package defpackage;

import com.truecaller.android.sdk.common.ErrorResponse;
import com.truecaller.android.sdk.common.TrueException;
import com.truecaller.android.sdk.common.VerificationCallback;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rw implements ib0 {
    public final VerificationCallback x;
    public final int y;
    public boolean z;

    public rw(VerificationCallback verificationCallback, boolean z, int i) {
        this.x = verificationCallback;
        this.z = z;
        this.y = i;
    }

    public final void D(xa0 xa0Var, l46 l46Var) {
        ErrorResponse errorResponse;
        Object obj;
        if (l46Var.a.i() && (obj = l46Var.b) != null) {
            b(obj);
        }
        o46 o46Var = l46Var.c;
        VerificationCallback verificationCallback = this.x;
        int i = this.y;
        if (o46Var == null) {
            verificationCallback.onRequestFailure(i, new TrueException(1, TrueException.TYPE_UNKNOWN_MESSAGE));
            return;
        }
        ErrorResponse errorResponse2 = new ErrorResponse();
        try {
            errorResponse = (ErrorResponse) new vp2().b(o46Var.p(), ErrorResponse.class);
            try {
                if (errorResponse == null || errorResponse.getMessage().isEmpty()) {
                    errorResponse2 = new ErrorResponse();
                    errorResponse = errorResponse2;
                }
            } catch (te3 | wd3 unused) {
                errorResponse2 = errorResponse;
            }
        } catch (te3 | wd3 unused2) {
        }
        if (this.z && TrueException.TYPE_INTERNAL_SERVER_ERROR.equalsIgnoreCase(errorResponse.getMessage())) {
            this.z = false;
            a();
            return;
        }
        switch (errorResponse.getCode()) {
            case 4003:
                verificationCallback.onRequestFailure(i, new TrueException(4, errorResponse.getMessage()));
                break;
            case 4004:
                verificationCallback.onRequestFailure(i, new TrueException(6, errorResponse.getMessage()));
                break;
            case 4005:
                verificationCallback.onRequestFailure(i, new TrueException(7, errorResponse.getMessage()));
                break;
            default:
                verificationCallback.onRequestFailure(i, new TrueException(2, errorResponse.getMessage()));
                break;
        }
    }

    public final void P(xa0 xa0Var, Throwable th) {
        this.x.onRequestFailure(this.y, new TrueException(2, th.getMessage()));
    }

    public abstract void a();

    public abstract void b(Object obj);
}
