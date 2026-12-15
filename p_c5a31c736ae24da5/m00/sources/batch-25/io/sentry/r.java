package io.sentry;

import java.util.Iterator;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r extends TimerTask {
    public final /* synthetic */ u x;

    public r(u uVar) {
        this.x = uVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Iterator it = this.x.d.iterator();
        while (it.hasNext()) {
            ((c1) it.next()).c();
        }
    }
}
