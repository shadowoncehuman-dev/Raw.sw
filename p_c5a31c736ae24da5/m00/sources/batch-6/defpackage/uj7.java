package defpackage;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uj7 implements c73 {
    public ReactContext a;
    public WeakHashMap b;

    public final void a() {
        WeakHashMap weakHashMap = this.b;
        Iterator it = new ArrayList(weakHashMap.values()).iterator();
        while (it.hasNext()) {
            ((LifecycleEventListener) it.next()).onHostDestroy();
        }
        Iterator it2 = weakHashMap.values().iterator();
        while (it2.hasNext()) {
            this.a.removeLifecycleEventListener((LifecycleEventListener) it2.next());
        }
        weakHashMap.clear();
    }

    public final void b(ar3 ar3Var) {
        WeakReference weakReference = new WeakReference(ar3Var);
        WeakHashMap weakHashMap = this.b;
        weakHashMap.put(ar3Var, new u63(2, weakReference));
        this.a.addLifecycleEventListener((LifecycleEventListener) weakHashMap.get(ar3Var));
    }

    public final List c() {
        return Arrays.asList(uj7.class, uj7.class, uj7.class);
    }
}
