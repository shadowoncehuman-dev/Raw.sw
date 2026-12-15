package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vq6 implements eq0 {
    public final /* synthetic */ wq6 a;

    public vq6(wq6 wq6Var) {
        this.a = wq6Var;
    }

    public final void a(boolean z) {
        ArrayList arrayList;
        hl0.g();
        synchronized (this.a) {
            arrayList = new ArrayList((HashSet) this.a.z);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((eq0) it.next()).a(z);
        }
    }
}
