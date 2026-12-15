package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class tx7 {
    public final ux7 a = new ux7();

    public final void a() {
        ux7 ux7Var = this.a;
        if (ux7Var != null && !ux7Var.d) {
            ux7Var.d = true;
            synchronized (ux7Var.a) {
                try {
                    Iterator it = ux7Var.b.values().iterator();
                    while (it.hasNext()) {
                        ux7.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = ux7Var.c.iterator();
                    while (it2.hasNext()) {
                        ux7.a((AutoCloseable) it2.next());
                    }
                    ux7Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
