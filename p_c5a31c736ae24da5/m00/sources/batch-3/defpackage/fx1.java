package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fx1 extends u45 {
    public final int G;
    public final String H;
    public final int I;
    public final ue2 J;
    public final int K;
    public final z84 L;
    public final boolean M;

    /* JADX WARN: Illegal instructions before constructor call */
    public fx1(int i, Exception exc, int i2, String str, int i3, ue2 ue2Var, int i4, z84 z84Var, boolean z) {
        String str2;
        int i5;
        ue2 ue2Var2;
        String string;
        String str3;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            ue2Var2 = ue2Var;
            string = "Source error";
        } else if (i != 1) {
            string = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            ue2Var2 = ue2Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            ue2Var2 = ue2Var;
            sb.append(ue2Var2);
            sb.append(", format_supported=");
            String str4 = sq7.a;
            if (i4 == 0) {
                str3 = "NO";
            } else if (i4 == 1) {
                str3 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    a2.f();
                    throw null;
                }
                str3 = "YES";
            }
            sb.append(str3);
            string = sb.toString();
        }
        this(TextUtils.isEmpty(null) ? string : string.concat(": null"), exc, i2, i, str2, i5, ue2Var2, i4, z84Var, SystemClock.elapsedRealtime(), z);
    }

    public final fx1 a(z84 z84Var) {
        String message = getMessage();
        String str = sq7.a;
        return new fx1(message, getCause(), this.x, this.G, this.H, this.I, this.J, this.K, z84Var, this.y, this.M);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx1(String str, Throwable th, int i, int i2, String str2, int i3, ue2 ue2Var, int i4, z84 z84Var, long j, boolean z) {
        super(str, th, i, j);
        Bundle bundle = Bundle.EMPTY;
        t78.g(!z || i2 == 1);
        t78.g(th != null || i2 == 3);
        this.G = i2;
        this.H = str2;
        this.I = i3;
        this.J = ue2Var;
        this.K = i4;
        this.L = z84Var;
        this.M = z;
    }

    public fx1(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
