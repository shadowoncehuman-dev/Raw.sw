package io.sentry.android.core.internal.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.e0;
import io.sentry.android.core.h0;
import io.sentry.android.core.o0;
import io.sentry.r5;
import io.sentry.s0;
import io.sentry.t0;
import io.sentry.u0;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements u0, e0 {
    public static volatile ConnectivityManager J;
    public final io.sentry.time.c A;
    public final ArrayList B;
    public volatile km4 D;
    public volatile NetworkCapabilities E;
    public volatile Network F;
    public volatile io.sentry.time.a G;
    public final Context x;
    public final SentryAndroidOptions y;
    public final o0 z;
    public static final io.sentry.util.a I = new io.sentry.util.a();
    public static final io.sentry.util.a K = new io.sentry.util.a();
    public static final ArrayList L = new ArrayList();
    public static final int[] M = {1, 0, 3, 2};
    public static final int[] N = new int[2];
    public final io.sentry.util.a C = new io.sentry.util.a();
    public final AtomicBoolean H = new AtomicBoolean(false);

    public b(Context context, SentryAndroidOptions sentryAndroidOptions, o0 o0Var, io.sentry.time.c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.x = applicationContext != null ? applicationContext : context;
        this.y = sentryAndroidOptions;
        this.z = o0Var;
        this.A = cVar;
        this.G = new io.sentry.time.a(cVar, cVar.a());
        this.B = new ArrayList();
        int[] iArr = N;
        iArr[0] = 12;
        iArr[1] = 16;
        K(new a(this, 0));
        h0.B.e(this);
    }

    public static String B(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        return null;
    }

    public static ConnectivityManager J(Context context, ILogger iLogger) {
        if (J != null) {
            return J;
        }
        io.sentry.util.a aVar = I;
        aVar.e();
        try {
            if (J != null) {
                ConnectivityManager connectivityManager = J;
                aVar.close();
                return connectivityManager;
            }
            J = (ConnectivityManager) context.getSystemService("connectivity");
            if (J == null) {
                iLogger.t(r5.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
            }
            ConnectivityManager connectivityManager2 = J;
            aVar.close();
            return connectivityManager2;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean p(Context context, ILogger iLogger, o0 o0Var, ConnectivityManager.NetworkCallback networkCallback) {
        o0Var.getClass();
        if (!io.sentry.config.a.w(context)) {
            iLogger.t(r5.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        io.sentry.util.a aVar = K;
        aVar.e();
        try {
            L.add(networkCallback);
            aVar.close();
            return true;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final String G() {
        NetworkCapabilities networkCapabilities = this.E;
        if (networkCapabilities != null) {
            return B(networkCapabilities);
        }
        Context context = this.x;
        ILogger logger = this.y.getLogger();
        o0 o0Var = this.z;
        ConnectivityManager connectivityManagerJ = J(context, logger);
        if (connectivityManagerJ != null) {
            if (!io.sentry.config.a.w(context)) {
                logger.t(r5.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                return null;
            }
            try {
                o0Var.getClass();
                Network activeNetwork = connectivityManagerJ.getActiveNetwork();
                if (activeNetwork == null) {
                    logger.t(r5.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities2 = connectivityManagerJ.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities2 == null) {
                    logger.t(r5.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean zHasTransport = networkCapabilities2.hasTransport(3);
                boolean zHasTransport2 = networkCapabilities2.hasTransport(1);
                boolean zHasTransport3 = networkCapabilities2.hasTransport(0);
                if (zHasTransport) {
                    return "ethernet";
                }
                if (zHasTransport2) {
                    return "wifi";
                }
                if (zHasTransport3) {
                    return "cellular";
                }
            } catch (Throwable th) {
                logger.m(r5.ERROR, "Failed to retrieve network info", th);
                return null;
            }
        }
        return null;
    }

    public final void K(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.y;
        try {
            sentryAndroidOptions.getExecutorService().submit(runnable);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "AndroidConnectionStatusProvider submit failed", th);
        }
    }

    public final void Z(boolean z) {
        io.sentry.util.a aVar = this.C;
        aVar.e();
        try {
            if (z) {
                this.B.clear();
            }
            km4 km4Var = this.D;
            this.D = null;
            if (km4Var != null) {
                Context context = this.x;
                ILogger logger = this.y.getLogger();
                ConnectivityManager connectivityManagerJ = J(context, logger);
                if (connectivityManagerJ != null) {
                    try {
                        connectivityManagerJ.unregisterNetworkCallback(km4Var);
                    } catch (Throwable th) {
                        logger.m(r5.WARNING, "unregisterNetworkCallback failed", th);
                    }
                }
            }
            this.E = null;
            this.F = null;
            io.sentry.time.c cVar = this.A;
            this.G = new io.sentry.time.a(cVar, cVar.a());
            aVar.close();
            this.y.getLogger().t(r5.DEBUG, "Network callback unregistered", new Object[0]);
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.u0
    public final s0 b0() {
        if (this.G.b()) {
            m0(null);
        }
        return w();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        K(new a(this, 1));
    }

    @Override // io.sentry.android.core.e0
    public final void e() {
        if (this.D != null) {
            return;
        }
        K(new a(this, 3));
    }

    @Override // io.sentry.u0
    public final boolean e0(t0 t0Var) {
        io.sentry.util.a aVar = this.C;
        aVar.e();
        try {
            this.B.add(t0Var);
            aVar.close();
            q();
            return this.D != null;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.e0
    public final void i() {
        if (this.D == null) {
            return;
        }
        K(new a(this, 2));
    }

    @Override // io.sentry.u0
    public final void l0(t0 t0Var) {
        io.sentry.util.a aVar = this.C;
        aVar.e();
        try {
            this.B.remove(t0Var);
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void m0(NetworkCapabilities networkCapabilities) {
        io.sentry.util.a aVar = this.C;
        aVar.e();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        try {
            if (networkCapabilities != null) {
                this.E = networkCapabilities;
            } else {
                if (!io.sentry.config.a.w(this.x)) {
                    this.y.getLogger().t(r5.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                    this.E = null;
                    this.G = io.sentry.time.a.a(this.A, 2L, timeUnit);
                    aVar.close();
                    return;
                }
                this.z.getClass();
                ConnectivityManager connectivityManagerJ = J(this.x, this.y.getLogger());
                if (connectivityManagerJ != null) {
                    Network activeNetwork = connectivityManagerJ.getActiveNetwork();
                    this.E = activeNetwork != null ? connectivityManagerJ.getNetworkCapabilities(activeNetwork) : null;
                } else {
                    this.E = null;
                }
            }
            this.G = io.sentry.time.a.a(this.A, 2L, timeUnit);
            this.y.getLogger().t(r5.DEBUG, "Cache updated - Status: " + w() + ", Type: " + G(), new Object[0]);
        } catch (Throwable th) {
            try {
                this.y.getLogger().m(r5.WARNING, "Failed to update connection status cache", th);
                this.E = null;
                this.G = io.sentry.time.a.a(this.A, 2L, timeUnit);
            } catch (Throwable th2) {
                try {
                    aVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        aVar.close();
    }

    public final void q() {
        if (io.sentry.android.core.s0.k() && this.D == null) {
            io.sentry.util.a aVar = this.C;
            aVar.e();
            try {
                if (this.D != null) {
                    aVar.close();
                    return;
                }
                km4 km4Var = new km4(4, this);
                Context context = this.x;
                ILogger logger = this.y.getLogger();
                this.z.getClass();
                ConnectivityManager connectivityManagerJ = J(context, logger);
                if (connectivityManagerJ == null) {
                    this.y.getLogger().t(r5.WARNING, "Failed to register network callback", new Object[0]);
                } else if (io.sentry.config.a.w(context)) {
                    try {
                        connectivityManagerJ.registerDefaultNetworkCallback(km4Var);
                        this.D = km4Var;
                        this.y.getLogger().t(r5.DEBUG, "Network callback registered successfully", new Object[0]);
                    } catch (Throwable th) {
                        logger.m(r5.WARNING, "registerDefaultNetworkCallback failed", th);
                        this.y.getLogger().t(r5.WARNING, "Failed to register network callback", new Object[0]);
                    }
                } else {
                    logger.t(r5.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                    this.y.getLogger().t(r5.WARNING, "Failed to register network callback", new Object[0]);
                }
                aVar.close();
            } catch (Throwable th2) {
                try {
                    aVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public final s0 w() {
        if (this.E != null) {
            NetworkCapabilities networkCapabilities = this.E;
            if (networkCapabilities != null) {
                boolean zHasCapability = networkCapabilities.hasCapability(12);
                this.z.getClass();
                if (zHasCapability && networkCapabilities.hasCapability(16)) {
                    for (int i : M) {
                        if (networkCapabilities.hasTransport(i)) {
                            return s0.CONNECTED;
                        }
                    }
                }
            }
            return s0.DISCONNECTED;
        }
        ConnectivityManager connectivityManagerJ = J(this.x, this.y.getLogger());
        if (connectivityManagerJ == null) {
            return s0.UNKNOWN;
        }
        Context context = this.x;
        ILogger logger = this.y.getLogger();
        if (!io.sentry.config.a.w(context)) {
            logger.t(r5.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return s0.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManagerJ.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? s0.CONNECTED : s0.DISCONNECTED;
            }
            logger.t(r5.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return s0.DISCONNECTED;
        } catch (Throwable th) {
            logger.m(r5.WARNING, "Could not retrieve Connection Status", th);
            return s0.UNKNOWN;
        }
    }

    @Override // io.sentry.u0
    public final String z() {
        if (this.G.b()) {
            m0(null);
        }
        return G();
    }
}
