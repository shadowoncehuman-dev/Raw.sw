package io.sentry.android.core.internal.util;

import android.net.ConnectivityManager;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.core.h0;
import io.sentry.s0;
import io.sentry.t0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ b y;

    public /* synthetic */ a(b bVar, int i) {
        this.x = i;
        this.y = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        b bVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                bVar.q();
                return;
            case 1:
                bVar.Z(true);
                io.sentry.util.a aVar = b.K;
                aVar.e();
                try {
                    b.L.clear();
                    aVar.close();
                    io.sentry.util.a aVar2 = b.I;
                    aVar2.e();
                    try {
                        b.J = null;
                        aVar2.close();
                        h0.B.q(bVar);
                        return;
                    } catch (Throwable th) {
                        try {
                            aVar2.close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        aVar.close();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            case BinaryTag.INT /* 2 */:
                bVar.Z(false);
                return;
            default:
                bVar.m0(null);
                s0 s0VarW = bVar.w();
                if (s0VarW == s0.DISCONNECTED) {
                    bVar.H.set(false);
                    io.sentry.util.a aVar3 = b.K;
                    aVar3.e();
                    try {
                        Iterator it = b.L.iterator();
                        while (it.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it.next()).onLost(null);
                        }
                        aVar3.close();
                    } catch (Throwable th5) {
                        try {
                            aVar3.close();
                            break;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
                io.sentry.util.a aVar4 = bVar.C;
                aVar4.e();
                try {
                    Iterator it2 = bVar.B.iterator();
                    while (it2.hasNext()) {
                        ((t0) it2.next()).w(s0VarW);
                    }
                    aVar4.close();
                    bVar.q();
                    return;
                } catch (Throwable th7) {
                    try {
                        aVar4.close();
                        break;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
        }
    }
}
