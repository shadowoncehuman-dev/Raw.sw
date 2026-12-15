package defpackage;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import io.sentry.android.core.internal.util.b;
import io.sentry.r5;
import io.sentry.s0;
import io.sentry.t0;
import io.sentry.util.a;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class km4 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ km4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public void a() {
        ((b) this.b).H.set(false);
        a aVar = ((b) this.b).C;
        aVar.e();
        try {
            ((b) this.b).E = null;
            ((b) this.b).F = null;
            b bVar = (b) this.b;
            bVar.G = io.sentry.time.a.a(bVar.A, 2L, TimeUnit.MINUTES);
            ((b) this.b).y.getLogger().t(r5.DEBUG, "Cache cleared - network lost/unavailable", new Object[0]);
            Iterator it = ((b) this.b).B.iterator();
            while (it.hasNext()) {
                ((t0) it.next()).w(s0.DISCONNECTED);
            }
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

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 0:
                lm4 lm4Var = (lm4) this.b;
                lm4Var.k = network;
                lm4Var.d(250);
                return;
            case 1:
                network.getClass();
                um4 um4Var = (um4) this.b;
                int i = um4Var.b;
                Handler handler = um4Var.a;
                lt1 lt1Var = um4Var.d;
                handler.removeCallbacks(lt1Var);
                handler.postDelayed(lt1Var, i);
                return;
            case 2:
            default:
                super.onAvailable(network);
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                hl0.N().post(new il(this, true));
                return;
            case 4:
                ((b) this.b).F = network;
                if (((b) this.b).H.getAndSet(true)) {
                    return;
                }
                a aVar = b.K;
                aVar.e();
                try {
                    Iterator it = b.L.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onAvailable(network);
                    }
                    aVar.close();
                    return;
                } catch (Throwable th) {
                    try {
                        aVar.close();
                        break;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0082 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        s0 s0VarW;
        a aVar;
        Iterator it;
        switch (this.a) {
            case 0:
                lm4 lm4Var = (lm4) this.b;
                lm4Var.k = network;
                lm4Var.l = networkCapabilities;
                lm4Var.e();
                return;
            case 1:
                network.getClass();
                networkCapabilities.getClass();
                um4 um4Var = (um4) this.b;
                int i = um4Var.b;
                Handler handler = um4Var.a;
                lt1 lt1Var = um4Var.d;
                handler.removeCallbacks(lt1Var);
                handler.postDelayed(lt1Var, i);
                return;
            case 2:
                network.getClass();
                networkCapabilities.getClass();
                fa2.m().a(qn4.a, "Network capabilities changed: " + networkCapabilities);
                pn4 pn4Var = (pn4) this.b;
                pn4Var.b(qn4.a(pn4Var.f));
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
            case 4:
                if (network.equals(((b) this.b).F)) {
                    NetworkCapabilities networkCapabilities2 = ((b) this.b).E;
                    int i2 = 0;
                    if ((networkCapabilities2 == null) != (networkCapabilities == null)) {
                        ((b) this.b).m0(networkCapabilities);
                        s0VarW = ((b) this.b).w();
                        aVar = ((b) this.b).C;
                        aVar.e();
                        try {
                            it = ((b) this.b).B.iterator();
                            while (it.hasNext()) {
                                ((t0) it.next()).w(s0VarW);
                            }
                            aVar.close();
                        } catch (Throwable th) {
                            try {
                                aVar.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } else if (networkCapabilities2 != null || networkCapabilities != null) {
                        int[] iArr = b.N;
                        int length = iArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                int[] iArr2 = b.M;
                                int length2 = iArr2.length;
                                while (true) {
                                    if (i2 < length2) {
                                        int i4 = iArr2[i2];
                                        if (networkCapabilities2.hasTransport(i4) == networkCapabilities.hasTransport(i4)) {
                                            i2++;
                                        }
                                    }
                                }
                            } else {
                                int i5 = iArr[i3];
                                if (i5 == 0 || networkCapabilities2.hasCapability(i5) == networkCapabilities.hasCapability(i5)) {
                                    i3++;
                                }
                            }
                            ((b) this.b).m0(networkCapabilities);
                            s0VarW = ((b) this.b).w();
                            aVar = ((b) this.b).C;
                            aVar.e();
                            try {
                                it = ((b) this.b).B.iterator();
                                while (it.hasNext()) {
                                    ((t0) it.next()).w(s0VarW);
                                }
                                aVar.close();
                            } catch (Throwable th3) {
                                try {
                                    aVar.close();
                                    break;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                    }
                    a aVar2 = b.K;
                    aVar2.e();
                    try {
                        Iterator it2 = b.L.iterator();
                        while (it2.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it2.next()).onCapabilitiesChanged(network, networkCapabilities);
                        }
                        aVar2.close();
                        return;
                    } catch (Throwable th5) {
                        try {
                            aVar2.close();
                            break;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        switch (this.a) {
            case 0:
                lm4 lm4Var = (lm4) this.b;
                if (lm4Var.k != null) {
                    lm4Var.k = network;
                }
                lm4Var.d(250);
                break;
            default:
                super.onLinkPropertiesChanged(network, linkProperties);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLosing(Network network, int i) {
        switch (this.a) {
            case 0:
                lm4 lm4Var = (lm4) this.b;
                lm4Var.k = network;
                lm4Var.e();
                break;
            default:
                super.onLosing(network, i);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.a) {
            case 0:
                lm4 lm4Var = (lm4) this.b;
                lm4Var.k = null;
                lm4Var.l = null;
                lm4Var.e();
                return;
            case 1:
                network.getClass();
                um4 um4Var = (um4) this.b;
                Handler handler = um4Var.a;
                handler.removeCallbacks(um4Var.d);
                handler.post(new j03(um4Var, 19, network));
                return;
            case 2:
                network.getClass();
                fa2.m().a(qn4.a, "Network connection lost");
                pn4 pn4Var = (pn4) this.b;
                pn4Var.b(qn4.a(pn4Var.f));
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                hl0.N().post(new il(this, false));
                return;
            default:
                if (network.equals(((b) this.b).F)) {
                    a();
                    a aVar = b.K;
                    aVar.e();
                    try {
                        Iterator it = b.L.iterator();
                        while (it.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it.next()).onLost(network);
                        }
                        aVar.close();
                        return;
                    } catch (Throwable th) {
                        try {
                            aVar.close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        switch (this.a) {
            case 0:
                lm4 lm4Var = (lm4) this.b;
                lm4Var.k = null;
                lm4Var.l = null;
                lm4Var.e();
                return;
            case 4:
                a();
                a aVar = b.K;
                aVar.e();
                try {
                    Iterator it = b.L.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onUnavailable();
                    }
                    aVar.close();
                    return;
                } catch (Throwable th) {
                    try {
                        aVar.close();
                        break;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                super.onUnavailable();
                return;
        }
    }
}
