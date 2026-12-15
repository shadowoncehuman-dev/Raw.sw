package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uf4 {
    public final HashMap a = new HashMap();
    public final ArrayList b;
    public volatile boolean c;

    public uf4(ArrayList arrayList, List list) {
        new HashMap();
        this.b = new ArrayList();
        this.c = false;
        new WeakReference(null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c73 c73Var = (c73) it.next();
            Iterator it2 = c73Var.c().iterator();
            while (it2.hasNext()) {
                this.a.put((Class) it2.next(), c73Var);
            }
        }
        Iterator it3 = list.iterator();
        if (it3.hasNext()) {
            throw pa3.f(it3);
        }
    }

    public final void a() {
        ArrayList arrayList = new ArrayList(this.a.values());
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            c73 c73Var = (c73) ((WeakReference) it.next()).get();
            if (c73Var != null) {
                arrayList.add(c73Var);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((c73) it2.next()).d(this);
        }
    }
}
