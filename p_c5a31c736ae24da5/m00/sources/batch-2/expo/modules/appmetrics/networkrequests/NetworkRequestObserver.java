package expo.modules.appmetrics.networkrequests;

import expo.modules.kotlin.sharedobjects.SharedObject;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/appmetrics/networkrequests/NetworkRequestObserver;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkRequestObserver extends SharedObject {
    public final AtomicReference A;
    public final AtomicBoolean B;
    public final in4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRequestObserver(mh mhVar, NetworkRequestFilter networkRequestFilter) {
        super(mhVar.b);
        mhVar.getClass();
        in4 in4Var = in4.f;
        this.z = in4Var;
        this.A = new AtomicReference(networkRequestFilter);
        this.B = new AtomicBoolean(false);
        in4Var.getClass();
        synchronized (in4Var.a) {
            ml0.p0(in4Var.c, new hn4(this, 0));
            in4Var.c.add(new WeakReference(this));
        }
    }

    public final boolean D0(String str, String str2) {
        str2.getClass();
        if (this.B.get()) {
            return false;
        }
        NetworkRequestFilter networkRequestFilter = (NetworkRequestFilter) this.A.get();
        return networkRequestFilter != null ? networkRequestFilter.matches(str, str2) : true;
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        this.B.set(true);
        in4 in4Var = this.z;
        in4Var.getClass();
        synchronized (in4Var.a) {
            ml0.p0(in4Var.c, new hn4(this, 1));
        }
    }
}
