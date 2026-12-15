package io.sentry.android.core;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g0 implements DefaultLifecycleObserver {
    public final f0 x = new f0(0, this);
    public final /* synthetic */ h0 y;

    public g0(h0 h0Var) {
        this.y = h0Var;
    }

    public final void onStart(gr3 gr3Var) {
        this.y.A = Boolean.FALSE;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).e();
        }
    }

    public final void onStop(gr3 gr3Var) {
        this.y.A = Boolean.TRUE;
        Iterator it = this.x.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).i();
        }
    }
}
