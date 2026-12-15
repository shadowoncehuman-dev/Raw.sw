package io.sentry;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends TimerTask {
    public final /* synthetic */ ArrayList x;
    public final /* synthetic */ u y;

    public s(u uVar, ArrayList arrayList) {
        this.y = uVar;
        this.x = arrayList;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.x.clear();
        p3 p3Var = new p3(this.y.g.getDateProvider().now().d());
        Iterator it = this.y.d.iterator();
        while (it.hasNext()) {
            ((c1) it.next()).a(p3Var);
        }
        for (t tVar : this.y.c.values()) {
            long j = p3Var.g;
            synchronized (tVar.a) {
                tVar.a.add(p3Var);
            }
            q1 q1Var = tVar.b;
            if (q1Var != null && j > tVar.c + 30000000000L) {
                this.x.add(q1Var);
            }
        }
        Iterator it2 = this.x.iterator();
        while (it2.hasNext()) {
            this.y.f((q1) it2.next());
        }
    }
}
