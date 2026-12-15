package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pu0 implements Iterable {
    public final Object x = new Object();
    public final HashMap y = new HashMap();
    public Set z = Collections.EMPTY_SET;
    public List A = Collections.EMPTY_LIST;

    public final int a(wm1 wm1Var) {
        int iIntValue;
        synchronized (this.x) {
            try {
                iIntValue = this.y.containsKey(wm1Var) ? ((Integer) this.y.get(wm1Var)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.x) {
            it = this.A.iterator();
        }
        return it;
    }
}
