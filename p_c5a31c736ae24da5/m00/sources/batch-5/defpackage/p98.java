package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p98 implements Runnable {
    public static final qi2 z = new qi2("RevokeAccessOperation", new String[0]);
    public final String x;
    public final j07 y;

    public p98(String str) {
        lq7.i(str);
        this.x = str;
        this.y = new j07(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        qi2 qi2Var = z;
        Status status = Status.D;
        try {
            String str = this.x;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
            sb.append("https://accounts.google.com/o/oauth2/revoke?token=");
            sb.append(str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sb.toString()).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.B;
            } else {
                Log.e((String) qi2Var.z, ((String) qi2Var.A).concat("Unable to revoke access!"));
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb2.append("Response Code: ");
            sb2.append(responseCode);
            String string = sb2.toString();
            if (qi2Var.y <= 3) {
                Log.d((String) qi2Var.z, ((String) qi2Var.A).concat(string));
            }
        } catch (IOException e) {
            Log.e((String) qi2Var.z, ((String) qi2Var.A).concat("IOException when revoking access: ".concat(String.valueOf(e.toString()))));
        } catch (Exception e2) {
            Log.e((String) qi2Var.z, ((String) qi2Var.A).concat("Exception when revoking access: ".concat(String.valueOf(e2.toString()))));
        }
        this.y.e(status);
    }
}
