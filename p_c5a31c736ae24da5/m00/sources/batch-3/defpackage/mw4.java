package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mw4 {
    public boolean x;
    public final CopyOnWriteArrayList y = new CopyOnWriteArrayList();
    public pj2 z;

    public mw4(boolean z) {
        this.x = z;
    }

    public abstract void b();

    public void c(nv nvVar) {
        nvVar.getClass();
    }

    public void d(nv nvVar) {
        nvVar.getClass();
    }

    public final void f() {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((uc0) it.next()).cancel();
        }
    }

    public final void g(boolean z) {
        this.x = z;
        pj2 pj2Var = this.z;
        if (pj2Var != null) {
            pj2Var.invoke();
        }
    }

    public void a() {
    }
}
