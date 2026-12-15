package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ej4 {
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public fj4 b;

    /* JADX WARN: Code duplicated, block: B:17:0x002d */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 */
    /* JADX WARN: Code duplicated, block: B:32:0x0033 */
    /* JADX WARN: Code duplicated, block: B:34:0x002b */
    public final void a(long j, pj4 pj4Var) {
        fj4 fj4Var;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.a;
        ArrayList<fj4> arrayList = null;
        if (!concurrentLinkedQueue.isEmpty() || this.b != null) {
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                fj4 fj4Var2 = this.b;
                if (fj4Var2 == null) {
                    fj4Var = (fj4) concurrentLinkedQueue.poll();
                    if (fj4Var != null) {
                        break;
                    }
                    if (fj4Var.a > j) {
                        this.b = fj4Var;
                        break;
                    }
                    arrayList2.add(fj4Var);
                } else {
                    if (fj4Var2.a > j) {
                        break;
                    }
                    arrayList2.add(fj4Var2);
                    this.b = null;
                    fj4Var = (fj4) concurrentLinkedQueue.poll();
                    if (fj4Var != null) {
                        break;
                        break;
                    } else {
                        if (fj4Var.a > j) {
                            this.b = fj4Var;
                            break;
                        }
                        arrayList2.add(fj4Var);
                    }
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            for (fj4 fj4Var3 : arrayList) {
                if (pj4Var == null) {
                    a66.m("Required value was null.");
                    return;
                }
                fj4Var3.a(pj4Var);
            }
        }
    }
}
