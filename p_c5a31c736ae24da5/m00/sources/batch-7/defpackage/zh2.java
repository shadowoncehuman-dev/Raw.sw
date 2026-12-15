package defpackage;

import android.app.Activity;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zh2 {
    public volatile yh2 a;

    public final yh2 a() {
        WeakReference weakReference;
        Activity activity;
        Window window;
        synchronized (bi2.a) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = bi2.d;
                ArrayList arrayList = new ArrayList();
                for (Object obj : copyOnWriteArrayList) {
                    zh2 zh2Var = (zh2) ((WeakReference) obj).get();
                    if (zh2Var == this || zh2Var == null) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    bi2.d.removeAll(arrayList);
                }
                bi2.a();
                if (bi2.d.isEmpty()) {
                    ai2 ai2Var = bi2.b;
                    if (ai2Var != null && (weakReference = bi2.c) != null && (activity = (Activity) weakReference.get()) != null && (window = activity.getWindow()) != null) {
                        window.removeOnFrameMetricsAvailableListener(ai2Var);
                    }
                    bi2.b = null;
                    bi2.c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        yh2 yh2Var = this.a;
        this.a = new yh2();
        return yh2Var;
    }
}
