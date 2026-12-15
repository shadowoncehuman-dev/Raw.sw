package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import com.testranker.android.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yz4 {
    public static String c;
    public final Context a;
    public final SharedPreferences b;

    static {
        new LinkedHashMap();
    }

    public yz4(Context context) {
        context.getClass();
        this.a = context;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.getClass();
        this.b = defaultSharedPreferences;
        context.getPackageName().getClass();
        c = null;
    }

    public final String a() {
        String strR;
        String str = c;
        if (str != null) {
            return str;
        }
        String string = this.b.getString("debug_http_host", null);
        if (string != null && string.length() != 0) {
            return string;
        }
        lp1 lp1Var = lp1.y;
        Context context = this.a;
        context.getClass();
        lp1 lp1Var2 = lp1.y;
        int integer = context.getResources().getInteger(R.integer.react_native_dev_server_port);
        if (lp1Var2.r().length() > 0) {
            strR = lp1Var2.r();
        } else {
            String str2 = Build.FINGERPRINT;
            str2.getClass();
            if (m17.j0(str2, "vbox", false)) {
                strR = "10.0.3.2";
            } else {
                strR = (m17.j0(str2, "generic", false) || u17.h0(str2, "google/sdk_gphone", false)) ? "10.0.2.2" : "localhost";
            }
        }
        String str3 = String.format(Locale.US, "%s:%d", Arrays.copyOf(new Object[]{strR, Integer.valueOf(integer)}, 2));
        if (str3.equals("localhost")) {
            context.getClass();
            int integer2 = context.getResources().getInteger(R.integer.react_native_dev_server_port);
            g12.s("yz4", "You seem to be running on device. Run '" + bv0.f("adb reverse tcp:", integer2, integer2, " tcp:") + "' to forward the debug server's port to the device.");
        }
        c = str3;
        return str3;
    }
}
