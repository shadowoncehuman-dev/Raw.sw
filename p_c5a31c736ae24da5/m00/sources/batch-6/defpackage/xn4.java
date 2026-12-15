package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xn4 {
    public static final String a = um4.class.getSimpleName();

    public static boolean a(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        NetworkInfo networkInfo;
        boolean zHasCapability;
        int i = Build.VERSION.SDK_INT;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        if (i >= 29) {
            zHasCapability = networkCapabilities.hasCapability(21);
        } else {
            try {
                networkInfo = connectivityManager.getNetworkInfo(activeNetwork);
            } catch (SecurityException e) {
                Log.w(a, "expo-network could not read network state: missing ACCESS_NETWORK_STATE permission", e);
                networkInfo = null;
            }
            zHasCapability = (networkInfo != null ? networkInfo.getDetailedState() : null) == NetworkInfo.DetailedState.CONNECTED;
        }
        boolean z2 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && zHasCapability;
        if (!networkCapabilities.hasTransport(4)) {
            return z2;
        }
        if (z2 && networkCapabilities.getLinkDownstreamBandwidthKbps() != 0) {
            z = true;
        }
        return z;
    }
}
