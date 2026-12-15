package io.sentry.android.core;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import io.sentry.l4;
import io.sentry.r5;
import io.sentry.z4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p1 extends ConnectivityManager.NetworkCallback {
    public final o0 b;
    public final z4 e;
    public NetworkCapabilities c = null;
    public long d = 0L;
    public final l4 a = l4.a;

    public p1(o0 o0Var, z4 z4Var) {
        io.sentry.util.c.s(o0Var, "BuildInfoProvider is required");
        this.b = o0Var;
        io.sentry.util.c.s(z4Var, "SentryDateProvider is required");
        this.e = z4Var;
    }

    public static io.sentry.g a(String str) {
        io.sentry.g gVar = new io.sentry.g();
        gVar.B = "system";
        gVar.D = "network.event";
        gVar.d(str, "action");
        gVar.F = r5.INFO;
        return gVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.a.z(a("NETWORK_AVAILABLE"));
        this.c = null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:50:0x00de */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        int i;
        o1 o1Var;
        boolean z;
        boolean z2;
        o1 o1Var2;
        o1 o1Var3;
        long jD = this.e.now().d();
        NetworkCapabilities networkCapabilities2 = this.c;
        long j = this.d;
        o0 o0Var = this.b;
        if (networkCapabilities2 == null) {
            o1Var3 = new o1(networkCapabilities, o0Var, jD);
        } else {
            io.sentry.util.c.s(o0Var, "BuildInfoProvider is required");
            int linkDownstreamBandwidthKbps = networkCapabilities2.getLinkDownstreamBandwidthKbps();
            int linkUpstreamBandwidthKbps = networkCapabilities2.getLinkUpstreamBandwidthKbps();
            int signalStrength = Build.VERSION.SDK_INT >= 29 ? networkCapabilities2.getSignalStrength() : 0;
            if (signalStrength <= -100) {
                signalStrength = 0;
            }
            boolean zHasTransport = networkCapabilities2.hasTransport(4);
            String strB = io.sentry.android.core.internal.util.b.B(networkCapabilities2);
            if (strB == null) {
                strB = "";
            }
            o1 o1Var4 = new o1(networkCapabilities, o0Var, jD);
            int iAbs = Math.abs(signalStrength - o1Var4.c);
            int iAbs2 = Math.abs(linkDownstreamBandwidthKbps - o1Var4.a);
            int iAbs3 = Math.abs(linkUpstreamBandwidthKbps - o1Var4.b);
            boolean z3 = ((double) Math.abs(j - o1Var4.d)) / 1000000.0d < 5000.0d;
            boolean z4 = z3 || iAbs <= 5;
            if (z3) {
                i = linkUpstreamBandwidthKbps;
                o1Var = o1Var4;
            } else {
                o1Var = o1Var4;
                double d = iAbs2;
                i = linkUpstreamBandwidthKbps;
                if (d > Math.max(1000.0d, ((double) Math.abs(linkDownstreamBandwidthKbps)) * 0.1d)) {
                    z = false;
                }
                if (!z3 || iAbs3 <= Math.max(1000.0d, ((double) Math.abs(i)) * 0.1d)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o1Var2 = o1Var;
                if (zHasTransport != o1Var2.e && strB.equals(o1Var2.f) && z4 && z && z2) {
                    o1Var3 = null;
                } else {
                    o1Var3 = o1Var2;
                }
            }
            z = true;
            if (z3) {
                z2 = true;
            } else {
                z2 = true;
            }
            o1Var2 = o1Var;
            if (zHasTransport != o1Var2.e) {
                o1Var3 = o1Var2;
            } else {
                o1Var3 = o1Var2;
            }
        }
        if (o1Var3 == null) {
            return;
        }
        this.c = networkCapabilities;
        this.d = jD;
        io.sentry.g gVarA = a("NETWORK_CAPABILITIES_CHANGED");
        gVarA.d(Integer.valueOf(o1Var3.a), "download_bandwidth");
        gVarA.d(Integer.valueOf(o1Var3.b), "upload_bandwidth");
        gVarA.d(Boolean.valueOf(o1Var3.e), "vpn_active");
        gVarA.d(o1Var3.f, "network_type");
        int i2 = o1Var3.c;
        if (i2 != 0) {
            gVarA.d(Integer.valueOf(i2), "signal_strength");
        }
        io.sentry.l0 l0Var = new io.sentry.l0();
        l0Var.d(o1Var3, "android:networkCapabilities");
        this.a.f(gVarA, l0Var);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.a.z(a("NETWORK_LOST"));
        this.c = null;
    }
}
