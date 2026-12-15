package defpackage;

import android.os.Handler;
import com.truecaller.android.sdk.common.TrueException;
import com.truecaller.android.sdk.common.VerificationCallback;
import com.truecaller.android.sdk.common.models.CreateInstallationModel;
import com.truecaller.android.sdk.common.models.TrueProfile;
import com.truecaller.android.sdk.common.models.VerifyInstallationModel;
import com.truecaller.android.sdk.legacy.ITrueCallback;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class at7 {
    public final bc5 a;
    public final bt7 b;
    public final ITrueCallback c;
    public final TcOAuthCallback d;
    public final zs7 e;
    public final g36 f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public final Pattern l;
    public final boolean m;

    public at7(ws7 ws7Var, bc5 bc5Var, bt7 bt7Var, ITrueCallback iTrueCallback, g36 g36Var) {
        this.l = Pattern.compile("^(?=.*?[\\w&&[\\D]&&[^_]])[\\w\\W]{1,128}$");
        this.a = bc5Var;
        this.b = bt7Var;
        this.e = ws7Var;
        this.c = iTrueCallback;
        this.f = g36Var;
        this.d = null;
        this.m = false;
    }

    public final void a(String str, String str2, String str3, String str4, String str5, boolean z, VerificationCallback verificationCallback, String str6) {
        this.g = str4;
        this.h = str3;
        this.i = str6;
        CreateInstallationModel createInstallationModel = new CreateInstallationModel(str, str3, str4, str5, z);
        zs7 zs7Var = this.e;
        createInstallationModel.setSimState(zs7Var.c());
        createInstallationModel.setAirplaneModeDisabled(zs7Var.e());
        if (zs7Var.a()) {
            createInstallationModel.setPhonePermission(true);
        }
        Handler handler = zs7Var.getHandler();
        cz2 cz2Var = new cz2(verificationCallback, this, this.f);
        cz2Var.D = handler;
        boolean z2 = this.m;
        bt7 bt7Var = this.b;
        if (z2) {
            bt7Var.a(str2, str6, createInstallationModel).i(cz2Var);
        } else {
            bt7Var.d(str2, str6, createInstallationModel).i(cz2Var);
        }
    }

    public final void b(TrueProfile trueProfile, String str, String str2, VerificationCallback verificationCallback) {
        if (this.g == null || this.j == null || this.h == null) {
            verificationCallback.onRequestFailure(5, new TrueException(3, "Please call createInstallation first"));
            return;
        }
        String str3 = trueProfile.firstName;
        Pattern pattern = this.l;
        boolean zMatches = false;
        if ((str3 == null || str3.trim().isEmpty()) ? false : pattern.matcher(str3).matches()) {
            String str4 = trueProfile.lastName;
            if (str4 != null) {
                zMatches = str4.trim().isEmpty() ? true : pattern.matcher(str4).matches();
            }
            if (zMatches) {
                VerifyInstallationModel verifyInstallationModel = new VerifyInstallationModel(this.j, this.g, this.h, str);
                ct7 ct7Var = new ct7(verificationCallback, true, 5);
                ct7Var.A = trueProfile;
                ct7Var.B = this;
                ct7Var.C = str2;
                ct7Var.D = verifyInstallationModel;
                String str5 = this.i;
                boolean z = this.m;
                bt7 bt7Var = this.b;
                if (z) {
                    bt7Var.b(str2, str5, verifyInstallationModel).i(ct7Var);
                    return;
                } else {
                    bt7Var.c(str2, str5, verifyInstallationModel).i(ct7Var);
                    return;
                }
            }
        }
        verificationCallback.onRequestFailure(5, new TrueException(5, "Please provide a valid name"));
    }

    public at7(xs7 xs7Var, bc5 bc5Var, bt7 bt7Var, TcOAuthCallback tcOAuthCallback, g36 g36Var) {
        this.l = Pattern.compile("^(?=.*?[\\w&&[\\D]&&[^_]])[\\w\\W]{1,128}$");
        this.a = bc5Var;
        this.b = bt7Var;
        this.e = xs7Var;
        this.d = tcOAuthCallback;
        this.f = g36Var;
        this.c = null;
        this.m = true;
    }
}
