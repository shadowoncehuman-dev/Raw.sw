package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l98 extends b88 {
    public final /* synthetic */ int h = 1;
    public final Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l98(m98 m98Var, t77 t77Var) {
        super("com.google.android.gms.auth.api.identity.internal.IGetPhoneNumberHintIntentCallback", 1);
        this.i = t77Var;
    }

    public final boolean I(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        String strD;
        int i2 = this.h;
        Object obj = this.i;
        switch (i2) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) r98.a(parcel, Status.CREATOR);
                PendingIntent pendingIntent = (PendingIntent) r98.a(parcel, PendingIntent.CREATOR);
                r98.c(parcel);
                un2.P(status, pendingIntent, (t77) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    L();
                    z98.s(revocationBoundService).t();
                    return true;
                }
                L();
                m07 m07VarA = m07.a(revocationBoundService);
                GoogleSignInAccount googleSignInAccountB = m07VarA.b();
                GoogleSignInOptions googleSignInOptionsB = GoogleSignInOptions.H;
                if (googleSignInAccountB != null) {
                    String strD2 = m07VarA.d("defaultGoogleSignInAccount");
                    if (TextUtils.isEmpty(strD2) || (strD = m07VarA.d(m07.f("googleSignInOptions", strD2))) == null) {
                        googleSignInOptionsB = null;
                    } else {
                        try {
                            googleSignInOptionsB = GoogleSignInOptions.b(strD);
                        } catch (JSONException unused) {
                            googleSignInOptionsB = null;
                        }
                    }
                }
                GoogleSignInOptions googleSignInOptions = googleSignInOptionsB;
                lq7.l(googleSignInOptions);
                d98 d98Var = new d98(revocationBoundService, null, ms.a, googleSignInOptions, new to2(new o71(14), Looper.getMainLooper()));
                Context context = ((uo2) d98Var).a;
                f88 f88Var = ((uo2) d98Var).h;
                if (googleSignInAccountB == null) {
                    boolean z = d98Var.f() == 3;
                    qi2 qi2Var = y98.a;
                    if (qi2Var.y <= 3) {
                        Log.d((String) qi2Var.z, ((String) qi2Var.A).concat("Signing out"));
                    }
                    y98.a(context);
                    if (z) {
                        j07 j07Var = new j07(f88Var);
                        j07Var.e(Status.B);
                        basePendingResult = j07Var;
                    } else {
                        x98 x98Var = new x98(f88Var, 0);
                        f88Var.a(x98Var);
                        basePendingResult = x98Var;
                    }
                    basePendingResult.a(new z78(basePendingResult, new t77(), new de4(12)));
                    return true;
                }
                boolean z2 = d98Var.f() == 3;
                qi2 qi2Var2 = y98.a;
                if (qi2Var2.y <= 3) {
                    Log.d((String) qi2Var2.z, ((String) qi2Var2.A).concat("Revoking access"));
                }
                String strD3 = m07.a(context).d("refreshToken");
                y98.a(context);
                if (!z2) {
                    x98 x98Var2 = new x98(f88Var, 1);
                    f88Var.a(x98Var2);
                    basePendingResult2 = x98Var2;
                } else if (strD3 == null) {
                    qi2 qi2Var3 = p98.z;
                    Status status2 = new Status(4, null, null, null);
                    lq7.f("Status code must not be SUCCESS", !false);
                    x88 x88Var = new x88(status2);
                    x88Var.e(status2);
                    basePendingResult2 = x88Var;
                } else {
                    p98 p98Var = new p98(strD3);
                    new Thread(p98Var).start();
                    basePendingResult2 = p98Var.y;
                }
                basePendingResult2.a(new z78(basePendingResult2, new t77(), new de4(12)));
                return true;
        }
    }

    public void L() {
        if (ak4.r((RevocationBoundService) this.i, Binder.getCallingUid())) {
            return;
        }
        int callingUid = Binder.getCallingUid();
        StringBuilder sb = new StringBuilder(String.valueOf(callingUid).length() + 41);
        sb.append("Calling UID ");
        sb.append(callingUid);
        sb.append(" is not Google Play services.");
        throw new SecurityException(sb.toString());
    }

    public l98(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 1);
        this.i = revocationBoundService;
    }
}
