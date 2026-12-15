package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i77 implements er3 {
    public final Set x = Collections.newSetFromMap(new WeakHashMap());

    public final void a() {
        Iterator it = hl0.M(this.x).iterator();
        while (it.hasNext()) {
            ((h77) it.next()).a();
        }
    }

    public final void b() {
        Iterator it = hl0.M(this.x).iterator();
        while (it.hasNext()) {
            ((h77) it.next()).b();
        }
    }

    public final void l() {
        Iterator it = hl0.M(this.x).iterator();
        while (it.hasNext()) {
            ((h77) it.next()).l();
        }
    }
}
