package defpackage;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lm4 extends gq0 {
    public final km4 j;
    public Network k;
    public NetworkCapabilities l;

    public lm4(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.k = null;
        this.l = null;
        this.j = new km4(0, this);
    }

    public final void d(int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new lt1(25, this), i);
    }

    public final void e() {
        boolean z;
        int i;
        boolean z2;
        Network network = this.k;
        NetworkCapabilities networkCapabilities = this.l;
        int i2 = 0;
        int i3 = 4;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(2)) {
                i = 1;
            } else if (networkCapabilities.hasTransport(0)) {
                i = 2;
            } else if (networkCapabilities.hasTransport(3)) {
                i = 3;
            } else if (networkCapabilities.hasTransport(1)) {
                i = 6;
            } else {
                i = networkCapabilities.hasTransport(4) ? 8 : 5;
            }
            NetworkInfo networkInfo = null;
            if (network != null) {
                try {
                    networkInfo = ((gq0) this).a.getNetworkInfo(network);
                } catch (SecurityException unused) {
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                z2 = !networkCapabilities.hasCapability(21);
            } else {
                z2 = (network == null || networkInfo == null || networkInfo.getDetailedState().equals(NetworkInfo.DetailedState.CONNECTED)) ? false : true;
            }
            z = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && !z2;
            if (networkCapabilities.hasTransport(4)) {
                z = z && networkCapabilities.getLinkDownstreamBandwidthKbps() != 0;
            }
            if (network != null && i == 2 && z && networkInfo != null) {
                int subtype = networkInfo.getSubtype();
                if (subtype != 20) {
                    switch (subtype) {
                        case 1:
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        case 11:
                            i2 = 1;
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                            i2 = 2;
                            break;
                        case 13:
                        case 15:
                            i2 = 3;
                            break;
                    }
                } else {
                    i2 = 4;
                }
            }
            i3 = i;
        } else {
            z = false;
        }
        c(i3, i2, z);
    }
}
